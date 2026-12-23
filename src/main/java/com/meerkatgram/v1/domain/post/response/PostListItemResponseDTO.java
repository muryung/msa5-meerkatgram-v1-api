package com.meerkatgram.v1.domain.post.response;

import com.meerkatgram.v1.domain.post.entity.Post;

public record PostListItemResponseDTO(
    Long id,
    String image
) {
    // 팩토리 메소드
    public static PostListItemResponseDTO from(Post post) {
        return new PostListItemResponseDTO(post.getId(), post.getImage());
    }
}
