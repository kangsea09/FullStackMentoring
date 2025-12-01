package sea.gangsea817.getdata.domain.test.controller

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import sea.gangsea817.getdata.domain.test.service.CalculateService

@RestController
class CalculateController(private val calculationService: CalculateService) {

    @GetMapping("/sum")
    fun sum(@RequestParam("a") a: String,  @RequestParam("b") b: String) = calculationService.calcSum(a,b)

    @GetMapping("/sub")
    fun sub(@RequestParam("a") a: String, @RequestParam("b") b: String) = calculationService.calcSubstract(a,b)

    @GetMapping("/mul")
    fun mul(@RequestParam("a") a: String, @RequestParam("b") b: String) = calculationService.calcMultiply(a,b)

    @GetMapping("/div")
    fun div(@RequestParam("a") a: String, @RequestParam("b") b: String) = calculationService.calcDivision(a,b)
}