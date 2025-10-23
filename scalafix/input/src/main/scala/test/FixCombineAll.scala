/*
rule = FixCombineAll
 */
package test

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
}
