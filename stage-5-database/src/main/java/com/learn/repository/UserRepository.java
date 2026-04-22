package com.learn.repository;

import com.learn.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

/**
 * UserRepository 数据访问层，类比前端的Prisma Client/TypeORM Repository
 * 继承JpaRepository就自动拥有了CRUD、分页、排序等方法，不需要写实现
 * JpaRepository<T, ID> ：T是实体类类型，ID是主键类型
 */
public interface UserRepository extends JpaRepository<User, Long> {

    // =============== 方法命名查询：Spring Data JPA会自动根据方法名生成SQL ===============
    /**
     * 根据用户名查询用户
     * 相当于SQL：select * from t_user where username = ?
     */
    User findByUsername(String username);

    /**
     * 根据邮箱查询用户
     */
    User findByEmail(String email);

    /**
     * 根据年龄大于等于查询用户列表
     * 相当于SQL：select * from t_user where age >= ?
     */
    List<User> findByAgeGreaterThanEqual(Integer age);

    /**
     * 根据用户名模糊查询
     * 相当于SQL：select * from t_user where username like concat('%', ?, '%')
     */
    List<User> findByUsernameContaining(String keyword);

    // =============== @Query注解查询：自己写JPQL或者原生SQL ===============
    /**
     * 根据年龄区间查询用户，用JPQL
     * JPQL是面向实体的查询语言，和SQL类似，但操作的是实体类和字段，不是表和列
     */
    @Query("SELECT u FROM User u WHERE u.age BETWEEN :minAge AND :maxAge ORDER BY u.age ASC")
    List<User> findByAgeBetween(@Param("minAge") Integer minAge, @Param("maxAge") Integer maxAge);

    /**
     * 原生SQL查询：查询年龄大于等于指定值的用户总数
     */
    @Query(value = "SELECT COUNT(*) FROM t_user WHERE age >= :age", nativeQuery = true)
    Long countByAgeGreaterThanEqual(@Param("age") Integer age);
}
