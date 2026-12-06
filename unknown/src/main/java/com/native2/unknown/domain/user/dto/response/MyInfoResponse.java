package com.native2.unknown.domain.user.dto.response;

import com.native2.unknown.domain.user.entity.Gender;
import com.native2.unknown.domain.user.entity.User;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder(access = AccessLevel.PRIVATE)
public class MyInfoResponse {

    private final Long userId;
    private final String name;
    private final Gender gender;

    public static MyInfoResponse from(User user) {
        return MyInfoResponse.builder()
            .userId(user.getId())
            .name(user.getName())
            .gender(user.getGender())
            .build();
    }
}
