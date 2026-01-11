package com.SUNData.DataApp.Dao;

import com.SUNData.DataApp.Model.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // skips JDBC seven steps
public interface MemberDao extends JpaRepository<Member, String> {
}
