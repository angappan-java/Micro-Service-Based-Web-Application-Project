package com.microservice.product;



import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


import com.microservice.page.PageResponse;

import jakarta.servlet.http.HttpServletRequest;



@Controller
@RequestMapping("/store/product")
public class ProductController {
	
	private final RestTemplate restTemplate=new RestTemplate();
	private final String apigateway="http://localhost:8080/api/product";
	
	
	@GetMapping("")
	public String getProduct(@RequestParam(defaultValue="0",required=false)int page,
			                 @RequestParam(defaultValue="5",required=false)int size,
			                 @RequestParam(value="keyword",required=false)String keyword,
			                 HttpServletRequest request,Model model) {
		try {
			String url=apigateway+"?page="+page+"&size="+size;
			if(keyword!=null && !keyword.isEmpty()) {
				url+="&keyword="+keyword;
			}
			ResponseEntity<PageResponse<Product>> response=restTemplate.exchange(
					url,HttpMethod.GET,null,
					new ParameterizedTypeReference<PageResponse<Product>>(){});
			if(response.getStatusCode()==HttpStatus.OK) {
			    PageResponse<Product> product=response.getBody();
				model.addAttribute("productdetails", product.getContent());
				model.addAttribute("keyword",keyword);
				model.addAttribute("currentpage", page);
				model.addAttribute("totalpage", product.getPage().getTotalPages());
				if("XMLHttpRequest".equals(request.getHeader("X-Requested-With"))) {
					return "product/index::#productTable";
				}
				return "product/index";
			}else {
				return "error/500InternalserverError";
			}
		}catch(Exception e) {
			e.printStackTrace();
			return "error/500InternalServerError";
		}
	}
	@GetMapping("/addproduct")
	public String addProduct(Model model) {
		Product product=new Product();
		model.addAttribute("product", product);
		return "product/create";
	}
	@PostMapping("/addproduct")
	public String Product(@ModelAttribute Product product,Model model,RedirectAttributes res) {
		try {
			ResponseEntity<Product> response=restTemplate.postForEntity(apigateway,product,Product.class);
			if(response.getStatusCode()==HttpStatus.NO_CONTENT) {
				res.addFlashAttribute("msg","["+product.getProductName()+"] This Product Is Added...");
				return "redirect:/store/product/addproduct";
			}else {
				model.addAttribute("err","["+product.getProductName()+"] Not Added For This Product");
				return "product/create";
			}
		}catch(Exception e) {
			e.printStackTrace();
			model.addAttribute("err","["+product.getProductName()+"] Not Added Because ["+e.getMessage()+"]");
			return "product/create";
		}
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getProduct(@PathVariable int id){
		try {
			ResponseEntity<Product> response=restTemplate.getForEntity(apigateway+"/"+id,Product.class);
			if(response.getStatusCode()==HttpStatus.OK) {
				Product product=response.getBody();
				return new ResponseEntity<>(product,HttpStatus.OK);
			}else {
				return ResponseEntity.badRequest().body("Something Issue!try Again....");
			}
		}catch(Exception e) {
			return ResponseEntity.badRequest().body("Something Issue :"+e.getMessage());
		}
	}
	
	@GetMapping("/edit/{id}")
	public String editProduct(@PathVariable int id,Model model) {
		try {
			ResponseEntity<Product> response=restTemplate.getForEntity(apigateway+"/"+id,Product.class);
			if(response.getStatusCode()==HttpStatus.OK) {
				Product product=response.getBody();
				model.addAttribute("product", product);
				return "product/edit";
			}else {
				model.addAttribute("err","["+id+"] This Product Not Getedd");
				return "product/index";
			}
		}catch(Exception e) {
			model.addAttribute("err","["+id+"] This Id Something Issue :["+e.getMessage()+"]");
			return "product/index";
		}
	}
	
	@PostMapping("/editproduct")
	public String editProduct(@ModelAttribute("product") Product product,RedirectAttributes res,Model model) {
		try {
			ResponseEntity<Product> response=
					restTemplate.exchange(apigateway+"/"+product.getProductId(), HttpMethod.PUT,
							new HttpEntity<>(product),Product.class);
			if(response.getStatusCode()==HttpStatus.NO_CONTENT) {
				model.addAttribute("msg","Product Details Updated...");
				return "product/edit";
			}else {
				model.addAttribute("err","Not Updated...");
				return "product/edit";
			}
		}catch(Exception e) {
			model.addAttribute("err", "["+product.getProductId()+"] This Not Updated..");
			return "product/edit";
		}
	}
	
	@PostMapping("/delete/{id}")
	public ResponseEntity<?> deleteProduct(@PathVariable int id) {
		try {
			ResponseEntity<Void> response=
					restTemplate.exchange(apigateway+"/"+id, 
							HttpMethod.DELETE,null,Void.class);
			if(response.getStatusCode()==HttpStatus.NO_CONTENT) {
				return ResponseEntity.ok("This Product Is Deleted");
			}else {
				return ResponseEntity.badRequest().body("Not Deleted..");
			}
		}catch(Exception e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
	
	

}
