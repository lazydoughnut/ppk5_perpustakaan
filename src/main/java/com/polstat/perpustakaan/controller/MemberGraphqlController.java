package com.polstat.perpustakaan.controller;

import com.polstat.perpustakaan.dto.MemberDto;
import com.polstat.perpustakaan.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class MemberGraphqlController {

    @Autowired
    private MemberService memberService;

    // Handler untuk Query "members"
    @QueryMapping
    public List<MemberDto> members() {
        return memberService.getMembers();
    }

    // Handler untuk Query "memberById"
    @QueryMapping
    public MemberDto memberById(@Argument Long id) {
        return memberService.getMember(id);
    }

    // Handler untuk Mutation "createMember"
    @MutationMapping
    public MemberDto createMember(@Argument String memberID, @Argument String name, @Argument String address, @Argument String phoneNumber) {
        MemberDto memberDto = MemberDto.builder()
                .memberID(memberID)
                .name(name)
                .address(address)
                .phoneNumber(phoneNumber)
                .build();
        return memberService.createMember(memberDto);
    }

    // Handler untuk Mutation "updateMember"
    @MutationMapping
    public MemberDto updateMember(@Argument Long id, @Argument String memberID, @Argument String name, @Argument String address, @Argument String phoneNumber) {
        MemberDto memberDto = MemberDto.builder()
                .id(id)
                .memberID(memberID)
                .name(name)
                .address(address)
                .phoneNumber(phoneNumber)
                .build();
        return memberService.updateMember(memberDto);
    }

    // Handler untuk Mutation "deleteMember"
    @MutationMapping
    public MemberDto deleteMember(@Argument Long id) {
        // Ambil dulu data member yang akan dihapus untuk dikembalikan sebagai respons
        MemberDto memberToDelete = memberService.getMember(id);
        memberService.deleteMember(memberToDelete);
        return memberToDelete; // Mengembalikan data yang baru saja dihapus
    }
}