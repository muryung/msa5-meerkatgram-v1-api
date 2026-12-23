package com.meerkatgram.v1.domain.post.response;

import com.meerkatgram.v1.domain.post.entity.Post;

import java.util.List;
import java.util.stream.Collectors;

public record PostPaginationResponseDTO(
    List<PostListItemResponseDTO> posts,
    int page,
    boolean hasNext
) {
    // 정적 팩토리 메소드
    public static PostPaginationResponseDTO from(List<Post> posts, int page, boolean hasNext) {
        return new PostPaginationResponseDTO(posts
            .stream()
            .map(PostListItemResponseDTO::from)
            .collect(Collectors.toList()), page, hasNext);
    }
}
