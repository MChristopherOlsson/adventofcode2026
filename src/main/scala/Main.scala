import scala.io.Source
import scala.util.Using

@main def run(day: Int): Unit =
  println(s"Day: $day")
  day match
    case 1 => runParts("inputs/day01.txt", Day01.parse)(Day01.part1, Day01.part2)
    case _ => println(s"Day $day is not implemented yet.")

private def runParts[Input, A, B](path: String, parse: String => Input)(
    part1: Input => A,
    part2: Input => B
): Unit =
  val raw = Using.resource(Source.fromFile(path, "UTF-8")) { source =>
    source.mkString
  }
  val input = parse(raw)
  println(s"Part 1:\t${part1(input)}")
  println(s"Part 2:\t${part2(input)}")
