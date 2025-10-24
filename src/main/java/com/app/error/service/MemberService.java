package com.app.error.service;

import org.springframework.stereotype.Service;

public interface MemberService {
    // 회원가입
    public void join();
    // 로그인
    public void login();
    // 회원수정
    public void modify();
    // 회원탈퇴
    public void withdraw();
}
