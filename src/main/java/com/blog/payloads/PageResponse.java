package com.blog.payloads;

import java.util.List;

import com.blog.modelResponseDto.PostResponseDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PageResponse {

	private List<PostResponseDto> content;

	private Integer pageNumber;

	private Integer pageSize;

	private Integer totalPages;

	private Long totalPosts;

	private boolean lastPage;
}
