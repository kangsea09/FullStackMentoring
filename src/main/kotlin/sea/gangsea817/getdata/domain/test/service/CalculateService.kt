package sea.gangsea817.getdata.domain.test.service

import org.springframework.stereotype.Service
import java.math.BigDecimal

@Service
class CalculateService {

    fun calcSum(a: String,b: String):String {
        val result = BigDecimal(a) + BigDecimal(b)
        return "$a + $b = ${result} "
    }

    fun calcSubstract(a: String,b: String):String {
        val result = BigDecimal(a) - BigDecimal(b)
        return "$a - $b = ${result} "
    }

    fun calcMultiply(a: String,b: String):String {
        val result = BigDecimal(a) * BigDecimal(b)
        return "$a * $b = ${result} "
    }

    fun calcDivision(a: String,b: String):String {
        if (b == "0")
            return("0으로 나눌 수 없습니다.")
        val result = BigDecimal(a) / BigDecimal(b)
            return "$a / $b = ${result} "
    }

}