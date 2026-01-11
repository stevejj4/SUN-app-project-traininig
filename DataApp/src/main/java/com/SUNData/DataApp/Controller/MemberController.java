package com.SUNData.DataApp.Controller;

import com.SUNData.DataApp.Model.Member;
import com.SUNData.DataApp.Service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController // define the controller class
@RequestMapping("Member") // base url
public class MemberController {

    @Autowired
    MemberService memberService;

    @GetMapping("/allMembers")
    public List<Member> getAllMembers() {
        return memberService.getAllMembers(); // return members who are in the database
    }
}

// client - Controller - Service - Dao - Database
