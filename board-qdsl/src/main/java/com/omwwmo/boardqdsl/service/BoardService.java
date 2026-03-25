package com.omwwmo.boardqdsl.service;

import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.omwwmo.boardqdsl.domain.Board;
import com.omwwmo.boardqdsl.domain.QBoard;
import com.omwwmo.boardqdsl.repository.BoardRepository;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.impl.JPAQueryFactory;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BoardService {
	private final BoardRepository boardRepository;
	
	@PersistenceContext
	private EntityManager entityManager;
	
	public List<Board> listArticles() throws DataAccessException {
		JPAQueryFactory queryFactory = new JPAQueryFactory(entityManager);
		QBoard board = QBoard.board;
//		List<Board> boardList = boardRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
		List<Board> boardList = queryFactory.selectFrom(board).orderBy(board.writeDate.desc()).fetch();
		return boardList;
	}
	
	public void addArticle(Board board) throws DataAccessException {
		boardRepository.save(board);
	}
	
	public Board viewArticle(int articleNo) throws DataAccessException {
		QBoard board = QBoard.board;
		Predicate predicate = board.id.eq(articleNo);
		Board data = null;
		Optional<Board> _board = boardRepository.findOne(predicate);
		if(_board.isPresent()) {
			data = _board.get();
		}
		return data;
	}
	
	public void editArticle(Board inBoard) throws DataAccessException {
		QBoard board = QBoard.board;
		Predicate predicate = board.id.eq(inBoard.getId());
		Board data = null;
		Optional<Board> _board = boardRepository.findOne(predicate);

		if(_board.isPresent()) {
			data = _board.get();
			data.setTitle(inBoard.getTitle());
			data.setContent(inBoard.getContent());
			boardRepository.save(data);
		}
	}
	
	public void removeArticle(int articleNo) throws DataAccessException {
		boardRepository.deleteById(articleNo);
	}
}
