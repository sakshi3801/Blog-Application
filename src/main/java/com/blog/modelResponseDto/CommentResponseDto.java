package com.blog.modelResponseDto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CommentResponseDto {

	private Integer commentId;

	private Integer commentByUserId;

	private String commentByUserName;

	private String content;

	private LocalDate date;

}
