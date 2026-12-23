package com.meerkatgram.v1.domain.user.mapper;

import com.meerkatgram.v1.domain.user.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Optional;

@Mapper
public interface UserMapper {
    Optional<User> findByEmail(@Param("email") String email);

    Optional<User> findByEmailWithDeleted(@Param("email") String email);

    Optional<User> findByNicknameWithDeleted(@Param("nickname") String nickname);

    Optional<User> findById(@Param("id") long id);

    int insert(User user);

    int updateRefreshToken(@Param("id") long id, @Param("refreshToken") String refreshToken);

    int rotateRefreshToken(
        @Param("id") long id,
        @Param("oldRefreshToken") String oldRefreshToken,
        @Param("newRefreshToken") String newRefreshToken
    );
}
