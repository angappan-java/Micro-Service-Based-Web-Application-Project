package com.microservice.page;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
@JsonIgnoreProperties(ignoreUnknown=true)
public class PageResponse<T> {
	
	private List<T> content;
	
	private PageMetadata page;
	
	public PageResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

	public PageResponse(List<T> content, PageMetadata page) {
		super();
		this.content = content;
		this.page=page;
	}

	public List<T> getContent() {
		return content;
	}

	public void setContent(List<T> content) {
		this.content = content;
	}

	public PageMetadata getPage() {
		return page;
	}

	public void setPage(PageMetadata page) {
		this.page = page;
	}
	
   @JsonIgnoreProperties(ignoreUnknown=true)
   public static class PageMetadata {
		
		private Integer number;
		
		private Integer size;
		
		private Long totalPages;

		public Integer getNumber() {
			return number;
		}

		public void setNumber(Integer number) {
			this.number = number;
		}

		public Integer getSize() {
			return size;
		}

		public void setSize(Integer size) {
			this.size = size;
		}

		public Long getTotalPages() {
			return totalPages;
		}

		public void setTotalPages(Long totalPages) {
			this.totalPages = totalPages;
		}
		
		
	}
	
	

}
