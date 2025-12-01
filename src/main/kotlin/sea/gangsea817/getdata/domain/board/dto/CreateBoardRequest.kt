package sea.gangsea817.getdata.domain.board.dto

data class CreateBoardRequest(
    val title: String,
    val content: String,
    val author: String,
)
