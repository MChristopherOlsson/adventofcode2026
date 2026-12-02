import java.util.stream.Collectors
object Day02:
  def part1(program: String): Int =
    var waypoints = generateWaypoints("roygbv", program.length())
    var traveled = 0
    program
      .chars()
      .forEach(c => {
        val (distance, remaining) = travel(c, waypoints)
        traveled += distance
        waypoints = remaining
      })

    traveled

  def part2(program: String): Int =
    var waypoints = generateWaypoints("roygbv", program.length())
    var traveled = 0
    rearrange(program)
      .chars()
      .forEach(c => {
        val (distance, remaining) = travel(c, waypoints)
        traveled += distance
        waypoints = remaining
      })
    traveled

  def travel(
      waypoint: Int,
      waypoints: String
  ): (distance: Int, remaining: String) =
    val distance = waypoints.indexOf(waypoint) + 1
    (distance, waypoints.substring(distance))

  def rearrange(program: String): String =
    val order = Map('r' -> 0, 'o' -> 5, 'y' -> 4, 'g' -> 3, 'b' -> 2, 'v' -> 1)
    program
      .toCharArray()
      .map(c => (c -> order.get(c).get))
      .sortBy { case (_, order) => order }(using Ordering[Int])
      .map(c => c._1)
      .toArray
      .mkString

  def parse(input: String): String = input.trim()

  def generateWaypoints(pattern: String, programLength: Int): String =
    pattern.substring(1, pattern.length()) + pattern * programLength
