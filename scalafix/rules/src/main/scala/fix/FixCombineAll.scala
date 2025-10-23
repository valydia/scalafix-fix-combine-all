package fix

import metaconfig.Configured
import scala.meta._
import scalafix.v1._

class FixCombineAll extends SyntacticRule("FixCombineAll") {
  override def fix(implicit doc: SyntacticDocument): Patch = {
    doc.tree.collect {
      case sel @ Term.Select(tuple @ Term.Tuple(args), Name("combineAll")) =>
        val rewritten =
          s"List(${args.map(_.toString).mkString("\n", ",\n", "\n")}).combineAll"
        Patch.replaceTree(sel, rewritten)
    }.asPatch
  }
}
