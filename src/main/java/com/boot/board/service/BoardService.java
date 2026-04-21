package com.boot.board.service;

import com.boot.board.mapper.BoardMapper;
import com.boot.board.model.Board;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Service
public class BoardService {

    private final BoardMapper mapper;
    private final String uploadDir = "C:/upload"; // 업로드 폴더 경로

    public BoardService(BoardMapper mapper) {
        this.mapper = mapper;

        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs(); // 폴더 없으면 생성
    }

    public List<Board> findAll() {
        return mapper.findAll();
    }

    public Board findById(Long board_no) {
        return mapper.findById(board_no);
    }

    public void insertWithFile(Board board, MultipartFile file) {

        if (file != null && !file.isEmpty()) {

            String originalName = file.getOriginalFilename();
            String savedName = UUID.randomUUID() + "_" + originalName;

            board.setFilename(savedName);
            board.setOriginalName(originalName);

            try {
                file.transferTo(new File(uploadDir, savedName));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        } 
        // ❌ 여기 else에서 null 넣는 거 삭제 (DB 덮어쓰기 방지)

        mapper.insert(board);
    }

    public void updateWithFile(Board board, MultipartFile file) {

        if (file != null && !file.isEmpty()) {

            // 기존 파일 삭제
            Board old = mapper.findById(board.getBoard_no());

            if (old != null && old.getFilename() != null) {
                File f = new File(uploadDir, old.getFilename());
                if (f.exists()) f.delete();
            }

            // 새 파일 저장
            String originalName = file.getOriginalFilename();
            String savedName = UUID.randomUUID() + "_" + originalName;

            board.setFilename(savedName);
            board.setOriginalName(originalName);

            try {
                file.transferTo(new File(uploadDir, savedName));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

        }
        // ❗ 핵심: 파일 없으면 기존 값 유지 (null 세팅 절대 금지)

        mapper.update(board);
    }

    public void delete(Long board_no) {

        Board b = mapper.findById(board_no);

        if (b != null && b.getFilename() != null) {
            File f = new File(uploadDir, b.getFilename());
            if (f.exists()) f.delete();
        }

        mapper.delete(board_no);
    }

    public void increaseViewCount(Long board_no) {
        mapper.increaseViewCount(board_no);
    }
}