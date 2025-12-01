package sea.gangsea817.getdata.domain.board.repository

import org.springframework.data.jpa.repository.JpaRepository
import sea.gangsea817.getdata.domain.board.entity.Board

interface BoardRepository : JpaRepository<Board, Long>  {


    fun findByTitleContains(title: String): List<Board>
}