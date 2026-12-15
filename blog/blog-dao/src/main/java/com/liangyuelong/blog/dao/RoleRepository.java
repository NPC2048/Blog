package com.liangyuelong.blog.dao;

import com.liangyuelong.blog.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * 角色数据访问
 * 使用原生 SQL 兼容 H2 / PostgreSQL 的关联查询
 */
public interface RoleRepository extends JpaRepository<Role, Long> {

    @Query(value = "select distinct r.name from blog_role r "
            + "join blog_user_role ur on ur.role_id = r.id "
            + "join blog_user u on u.id = ur.user_id "
            + "where u.username = :username and u.state = 1", nativeQuery = true)
    List<String> findRoleNamesByUsername(@Param("username") String username);

    @Query(value = "select distinct r.name from blog_role r "
            + "join blog_user_role ur on ur.role_id = r.id "
            + "join blog_user u on u.id = ur.user_id "
            + "where u.id = :userId and u.state = 1", nativeQuery = true)
    List<String> findRoleNamesByUserId(@Param("userId") long userId);
}
