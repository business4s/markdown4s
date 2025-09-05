package pl.muninn.markdown.model.common.node.block

import pl.muninn.markdown.model.common.MarkdownFragment.BlockFragment
import pl.muninn.markdown.model.common.Configuration
import pl.muninn.markdown.model.common.MarkdownNode.Block

class HorizontalLine extends Block

object HorizontalLine:

  object Partial:
    def hr(using configuration: Configuration): HorizontalLine = HorizontalLine()

  def hr(using md: BlockFragment, configuration: Configuration) = md += Partial.hr

  def print: String = "---\n"
