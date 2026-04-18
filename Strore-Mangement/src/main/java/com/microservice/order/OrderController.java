package com.microservice.order;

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
@RequestMapping("/store/order")
public class OrderController {
	
	private final RestTemplate restTemplate=new RestTemplate();
	private final String apigateway="http://localhost:8080/api/order";
	
	@GetMapping("")
	public String getOrder(@RequestParam(defaultValue="0",required=false)int page,
			               @RequestParam(defaultValue="5",required=false)int size,
			               @RequestParam(value="keyword",required=false)String keyword,
			               HttpServletRequest request,Model model) {
		try {
			String url=apigateway+"?page="+page+"&size="+size;
			if(keyword!=null && !keyword.isEmpty()) {
				url+="&keyword="+keyword;
			}
			
			ResponseEntity<PageResponse<Order>> response=restTemplate.exchange(
					url,HttpMethod.GET,null,
					new ParameterizedTypeReference<PageResponse<Order>>(){});
			if(response.getStatusCode()==HttpStatus.OK) {
				PageResponse<Order> data=response.getBody();
				
				model.addAttribute("orderdetails",data.getContent());
				
				model.addAttribute("keyword", keyword);
				model.addAttribute("currentpage",page);
				model.addAttribute("totalpage", data.getPage().getTotalPages());
				if("XMLHttpRequest".equals(request.getHeader("X-Requested-With"))) {
					return "order/index::#orderTable";
				}
				return "order/index";
			}else {
				return "error/500InternalServerError";
			}
			
		}catch(Exception e) {
			System.out.println(e);
			e.printStackTrace();
			return "error/500InternalServerError";
		}
		
	}
	@GetMapping("/addorder")
	public String addOrder(Model model) {
		Order order=new Order();
		model.addAttribute("order", order);
		return "order/create";
	}
	
	@PostMapping("/addorder")
	public String addProduct(@ModelAttribute("order") Order order,RedirectAttributes res,Model model) {
		try {
			ResponseEntity<Order> response=restTemplate.postForEntity(apigateway,order,Order.class);
			if(response.getStatusCode()==HttpStatus.NO_CONTENT) {
				res.addFlashAttribute("msg","Order Confirmed...");
				return "redirect:/store/order/addorder";
			}else {
				model.addAttribute("err","Order Not Confirmed...");
				return "order/create";
			}
		}catch(Exception e) {
			model.addAttribute("err", "Something Is Issue ["+e.getMessage()+"]");
			return "order/create";
		}
	}
	@GetMapping("edit/{id}")
	public String editOrder(@PathVariable int id,Model model) {
		try {
			ResponseEntity<Order> response=restTemplate.getForEntity(apigateway+"/"+id,Order.class);
			if(response.getStatusCode()==HttpStatus.OK) {
				Order order=response.getBody();
				model.addAttribute("order", order);
				return "order/edit";
			}else {
				model.addAttribute("err","Something Is Issue ! try again..");
				return "order/edit";
			}
		}catch(Exception e) {
			model.addAttribute("err","Something Is Error ["+e.getMessage()+"]");
			return "order/index";
		}
	}
	@PostMapping("/editorder")
	public String editProduct(@ModelAttribute("order") Order order,RedirectAttributes res,Model model) {
		try {
			ResponseEntity<Order> response=restTemplate.exchange(apigateway+"/"+order.getOrderId(),HttpMethod.PUT,
					                new HttpEntity<>(order),Order.class);
			if(response.getStatusCode()==HttpStatus.NO_CONTENT) {
				res.addFlashAttribute("msg","This Order Details Is Changed..");
				return "order/edit";
			}else {
				model.addAttribute("err","Something Isssue !try Again");
				return "order/edit";
			}
		}catch(Exception e) {
			model.addAttribute("err","Something Is Error ["+e.getMessage()+"]");
			return "order/edit";
		}
	}
	
	@PostMapping("/delete/{id}")
	public ResponseEntity<?> deleteOrder(@PathVariable int id){
		try {
			ResponseEntity<Void> response=restTemplate.exchange(apigateway+"/"+id,HttpMethod.DELETE,null,Void.class);
			if(response.getStatusCode()==HttpStatus.NO_CONTENT) {
				return ResponseEntity.ok("Order Is Cancel");
			}else {
				return ResponseEntity.badRequest().body("Something Issue ! try again");
			}		
		}catch(Exception e) {
			return ResponseEntity.badRequest().body(e.getMessage());
		}
	}
	

}
