package com.SUNData.DataApp.Service;

import com.SUNData.DataApp.Dao.MemberDao;
import com.SUNData.DataApp.Model.Member;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // fetches data from Dao
public class MemberService {

    @Autowired
    MemberDao memberDao;

    public List<Member> getAllMembers() {
        return memberDao.findAll();
    }
}
