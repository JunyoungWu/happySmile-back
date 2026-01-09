package com.happysmile.controller.member;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.happysmile.service.member.MemberService;

import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/user")
public class MemberController {
	private final MemberService mbrService;
	
	@GetMapping
	public String testMethod () {
		return "test";
	}
	
}
