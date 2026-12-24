package com.my.pharmacy_back.service;

import com.my.pharmacy_back.dto.MemberDto;
import com.my.pharmacy_back.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;
    public List<MemberDto> findAll() {
        return memberRepository.findAll()
                .stream()
                .map(x -> MemberDto.toDto(x))
                .toList();
    }
}
