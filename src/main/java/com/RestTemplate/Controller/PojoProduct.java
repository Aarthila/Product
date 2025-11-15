package com.RestTemplate.Controller;

public class PojoProduct {
		private int id;
		private String name;
		private int price;
		private String category;
		private int hsnCode;
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public int getPrice() {
			return price;
		}
		public void setPrice(int price) {
			this.price = price;
		}
		public String getCategory() {
			return category;
		}
		public void setCategory(String category) {
			this.category = category;
		}
		public int getHsnCode() {
			return hsnCode;
		}
		public void setHsnCode(int hsnCode) {
			this.hsnCode = hsnCode;
		}		
}
