package com.example.demo.service;

import com.example.demo.dao.ArticleDao;
import com.example.demo.dao.MemberDao;
import com.example.demo.domain.Member;
import com.example.demo.dto.MemberRequest;
import com.example.demo.dto.MemberResponse;
import com.example.demo.exception.CustomException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class MemberService {

    private final MemberDao memberDao;
    private final ArticleDao articleDao;

    public MemberService(MemberDao memberDao, ArticleDao articleDao) {
        this.memberDao = memberDao;
        this.articleDao = articleDao;
    }

    public MemberResponse findById(Long id) {
        return MemberResponse.from(getMember(id));
    }

    @Transactional
    public MemberResponse create(MemberRequest request) {
        if (request.getName() == null || request.getEmail() == null || request.getPassword() == null) {
            throw new CustomException(HttpStatus.BAD_REQUEST, "이름, 이메일, 비밀번호는 필수 값입니다.");
        }
        if (memberDao.existsByEmail(request.getEmail())) {
            throw new CustomException(HttpStatus.CONFLICT, "이미 사용 중인 이메일입니다.");
        }
        Member member = memberDao.save(
                new Member(request.getName(), request.getEmail(), request.getPassword()));
        return MemberResponse.from(member);
    }

    @Transactional
    public MemberResponse update(Long id, MemberRequest request) {
        Member member = getMember(id);
        String name = (request.getName() != null) ? request.getName() : member.getName();
        String email = (request.getEmail() != null) ? request.getEmail() : member.getEmail();
        String password = (request.getPassword() != null) ? request.getPassword() : member.getPassword();

        if (memberDao.existsByEmailExceptId(email, id)) {
            throw new CustomException(HttpStatus.CONFLICT, "이미 사용 중인 이메일입니다.");
        }
        member.update(name, email, password);
        return MemberResponse.from(member);
    }

    @Transactional
    public void delete(Long id) {
        Member member = getMember(id);
        if (articleDao.existsByAuthorId(id)) {
            throw new CustomException(HttpStatus.BAD_REQUEST, "작성한 게시물이 있는 사용자는 삭제할 수 없습니다.");
        }
        memberDao.delete(member);
    }

    private Member getMember(Long id) {
        Member member = memberDao.findById(id);
        if (member == null) {
            throw new CustomException(HttpStatus.NOT_FOUND, "존재하지 않는 사용자입니다.");
        }
        return member;
    }
}
