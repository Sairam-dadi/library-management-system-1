package com.library.service;

import com.library.model.Member;
import com.library.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MemberService {

    @Autowired
    private MemberRepository memberRepo;

    public List<Member> getAllMembers() {
        return memberRepo.findAll();
    }

    public Member getMemberById(Long id) {
        return memberRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Member not found with id: " + id));
    }

    public Member addMember(Member member) {
        if (memberRepo.existsByEmail(member.getEmail()))
            throw new RuntimeException("Email already registered: " + member.getEmail());
        return memberRepo.save(member);
    }

    public Member updateMember(Long id, Member updated) {
        Member existing = getMemberById(id);
        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setPhone(updated.getPhone());
        existing.setActive(updated.isActive());
        return memberRepo.save(existing);
    }

    public void deleteMember(Long id) {
        memberRepo.deleteById(id);
    }

    public List<Member> searchByName(String name) {
        return memberRepo.findByNameContainingIgnoreCase(name);
    }
}
