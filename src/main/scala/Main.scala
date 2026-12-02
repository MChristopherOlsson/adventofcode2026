import scala.io.Source
import scala.util.Using

@main def run(day: Int): Unit =
  println(s"Day: $day")
  day match
    case 1 =>
      runParts("inputs/day01.txt", Day01.parse)(Day01.part1, Day01.part2)
    case 2 =>
      runParts("inputs/day02.txt", Day02.parse)(Day02.part1, Day02.part2)
    case _ => println(s"Day $day is not implemented yet.")

private def runParts[Input, A, B](path: String, parse: String => Input)(
    part1: Input => A,
    part2: Input => B
): Unit =
  val raw = Using.resource(Source.fromFile(path, "UTF-8"))(_.mkString)
  val input = parse(raw)
  printTimedPart(1)(part1(input))
  printTimedPart(2)(part2(input))

private def printTimedPart[A](part: Int)(solve: => A): Unit =
  val start = System.nanoTime()
  val result = solve
  val elapsedMs = (System.nanoTime() - start) / 1e6
  println(s"Part $part:\t$result")
  println(f"$elapsedMs%.2f ms")
