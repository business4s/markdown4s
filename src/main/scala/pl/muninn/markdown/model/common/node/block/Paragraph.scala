package pl.muninn.markdown.model.common.node.block

import pl.muninn.markdown.model.common.MarkdownFragment.BlockFragment
import pl.muninn.markdown.model.common.MarkdownContext.{BasicContextFn, createBlockPartialContext}
import pl.muninn.markdown.model.common.Configuration

class Paragraph extends BlockFragment

object Paragraph:

  object Partial:
    def p(init: BasicContextFn)(using configuration: Configuration): Paragraph = createBlockPartialContext(Paragraph(), init)

  def p(init: BasicContextFn)(using md: BlockFragment, configuration: Configuration) = md += Partial.p(init)

  def print(body: String): String = s"\n$body\n"
