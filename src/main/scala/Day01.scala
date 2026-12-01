object Day01:
  def part1(ids: List[Int]): Int =
    productOfThreeIdsByFrequency(ids, Ordering.Int.reverse)

  def part2(ids: List[Int]): Int =
    productOfThreeIdsByFrequency(ids, Ordering.Int)


  def parse(input: String): List[Int] = input.split("\n").map(_.toInt).toList

  private def productOfThreeIdsByFrequency(ids: List[Int], order: Ordering[Int]): Int =
    countIds(ids)
      .toList
      .sortBy { case (_, count) => count }(using order)
      .take(3)
      .map { case (id, _) => id }
      .product

  private def countIds(ids: List[Int]): Map[Int, Int] =
    ids.groupBy(id => id).map { case (id, occurrences) => id -> occurrences.length }

