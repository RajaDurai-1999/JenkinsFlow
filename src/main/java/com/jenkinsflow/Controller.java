package com.jenkinsflow;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
	@GetMapping("Get")
	public String get() {
			return "Hello World";
		}
		@GetMapping("GetMax/{a}/{b}")
	public String getmax(@PathVariable int a, @PathVariable int b) {
			if(a>b)
			{
				return a+" is Maximum";
			}
			else {
				return b+" is Maximum";
			}
		}
	}

