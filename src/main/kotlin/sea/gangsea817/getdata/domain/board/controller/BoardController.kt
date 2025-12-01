package sea.gangsea817.getdata.domain.board.controller

import com.mysql.cj.Query
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import sea.gangsea817.getdata.domain.board.dto.CreateBoardRequest
import sea.gangsea817.getdata.domain.board.dto.UpdateBoardRequest
import sea.gangsea817.getdata.domain.board.entity.Board
import sea.gangsea817.getdata.domain.board.service.BoardService

@RestController
@RequestMapping("/board")
class BoardController(private val boardService: BoardService) {
    @PostMapping
    fun createBoard(@RequestBody req: CreateBoardRequest): Board {
        return boardService.createBoard(req)
    }

    @GetMapping
    fun getBoards(@RequestParam id: Long): Board {
        return boardService.getBoard(id)
    }
    @GetMapping("/all")
    fun getAllboard(): List<Board> {
        return boardService.getAllBoard()
    }

    @GetMapping("/search")
    fun searchBoard(@RequestParam query: String): List<Board> {
        return boardService.selectBoard(query)
    }

    @PutMapping
    fun updateBoard(@RequestParam id: Long, @RequestBody req: UpdateBoardRequest) {
        boardService.updateBoard(id, req)
    }

    @DeleteMapping
    fun deleteBoard(@RequestBody id: Long) {
        boardService.deleteBoard(id)
    }
}