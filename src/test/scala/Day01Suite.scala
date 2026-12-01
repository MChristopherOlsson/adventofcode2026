// For more information on writing tests, see
// https://scalameta.org/munit/docs/getting-started.html
class Day01Suite extends munit.FunSuite {
  test("can parse input") {
    val input =  "57\n43\n57\n"
    val obtained = Day01.parse(input)
    val expected = List(57, 43, 57)
    assertEquals(obtained, expected)
  }

  test("can solve part 1") {
    val obtained = Day01.part1(List(99, 2, 2, 2, 7, 7, 5, 5, 5, 5))
    val expected = 70
    assertEquals(obtained, expected)
  }

  test("can solve part 2") {
    val obtained = Day01.part2(List(99, 2, 2, 2, 7, 7, 5, 5, 5, 5))
    val expected = 1386
    assertEquals(obtained, expected)
  }
}
