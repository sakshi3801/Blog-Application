package com.blog.service;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

import org.springframework.web.multipart.MultipartFile;

import com.blog.exceptions.FileTypeNotValidException;
import com.blog.payloads.ImageResponse;

public interface FileService {

	ImageResponse updatePostImage(String path, MultipartFile multipartFile) throws IOException, FileTypeNotValidException;

	InputStream servePostImage(String path, String imageName) throws FileNotFoundException;

	boolean delete(String filename) throws IOException;

}
