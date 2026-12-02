// For more information on writing tests, see
import scala.annotation.internal.exceptCapability
// https://scalameta.org/munit/docs/getting-started.html
class Day02Suite extends munit.FunSuite {
  test("can parse input") {
    val input = " abcdefg "
    val obtained = Day02.parse(input)
    val expected = "abcdefg"
    assertEquals(obtained, expected)
  }

  test("can get waypoints that fits a program") {
    val pattern = "roygbv"
    val program = "rr"
    val obtained = Day02.generateWaypoints(pattern, program.length())
    val expected = "oygbvroygbvroygbv"
    assertEquals(obtained, expected)
  }

  test("returns totalt steps and remaining waypoints") {
    val instruction = 'r'
    val waypoints = "oygbvroygbv"
    val obtained = Day02.travel(instruction, waypoints)
    val expected = (6, "oygbv")
    assertEquals(obtained, expected)
  }

  test("can solve part 1") {
    val tests = List(
      ("obbvb", 16),
      ("roygbv", 11),
      ("vbgyor", 30),
      ("vvvvvv", 35)
    )

    tests.foreach((test, expected) => {
      val obtained = Day02.part1(test)
      assertEquals(obtained, expected)
    })
  }

  test("can rearrange") {
    val tests = List(
      ("rybryb", "rrbbyy"),
      ("vrvbvg", "rvvvbg")
    )

    tests.foreach((test, expected) => {
      val obtained = Day02.rearrange(test)
      assertEquals(obtained, expected)
    })
  }

  test("can solve part 2") {
    val tests = List(
      ("groovyyoyo", 55),
      ("roygbvroygbvroygbv", 103)
    )

    tests.foreach((test, expected) => {
      val obtained = Day02.part2(test)
      assertEquals(obtained, expected)
    })
  }
}
