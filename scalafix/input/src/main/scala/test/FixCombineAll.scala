/*
rule = FixCombineAll
 */
package test

import cats.effect.IO
import cats.syntax.all._
import weaver.SimpleIOSuite

object FixCombineAll extends SimpleIOSuite {
  pureTest("Should rewrite combineAll on tuple") {
    // format: off
    (
      expect.same(2, 1 + 1),
      expect.same("olleh", "hello".reverse)
    ).combineAll
    // format: on
  }

  test("Should rewrite combineAll on tuple within for comprehension") {
    // format: off
    for {
      _ <- IO.unit
      _ <- IO.unit
    } yield (
      expect.same(2, 1 + 1),
      expect.same("olleh", "hello".reverse)
    ).combineAll
    // format: on
  }

}
