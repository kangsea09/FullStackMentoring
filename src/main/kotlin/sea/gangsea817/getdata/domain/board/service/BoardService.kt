package sea.gangsea817.getdata.domain.board.service

import jakarta.transaction.Transactional
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import sea.gangsea817.getdata.domain.board.dto.CreateBoardRequest
import sea.gangsea817.getdata.domain.board.dto.UpdateBoardRequest
import sea.gangsea817.getdata.domain.board.entity.Board
import sea.gangsea817.getdata.domain.board.repository.BoardRepository

@Service
class BoardService(private val boardRepository: BoardRepository) {
    fun getAllBoard(): List<Board> {
        return boardRepository.findAll()
    }
    fun getBoard(id: Long): Board {
        return boardRepository.findByIdOrNull(id) ?: throw NullPointerException("글 못찾음")
    }

    fun createBoard(req: CreateBoardRequest): Board {
        return boardRepository.save(Board(0, req.title, req.content, req.author))
    }

    fun deleteBoard(id: Long) {
        boardRepository.deleteById(id)
    }

    @Transactional
    fun updateBoard(id: Long, req: UpdateBoardRequest) {
        val board = this.getBoard(id)
        board.title = req.title
        board.content = req.content
    }

    fun selectBoard(query : String): List<Board> {
        return boardRepository.findByTitleContains(query)
    }
}