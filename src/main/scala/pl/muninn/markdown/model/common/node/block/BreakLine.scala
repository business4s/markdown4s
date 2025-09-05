package pl.muninn.markdown.model.common.node.block

import pl.muninn.markdown.model.common.MarkdownFragment.BlockFragment
import pl.muninn.markdown.model.common.Configuration
import pl.muninn.markdown.model.common.MarkdownNode.Block

case class BreakLine(hard: Boolean) extends Block

object BreakLine:

  object Partial:
    def br(hard: Boolean = false)(using configuration: Configuration): BreakLine = BreakLine(hard)

  def br(hard: Boolean)(using md: BlockFragment, configuration: Configuration) = md += Partial.br(hard)
  def br(using md: BlockFragment, configuration: Configuration)                = md += Partial.br(false)

  def print(node: BreakLine): String =
    if node.hard then "  \n" else "\n"
