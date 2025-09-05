package pl.muninn.markdown.model.common.node.block

import pl.muninn.markdown.model.common.MarkdownContext.{BasicContextFn, createBlockPartialContext}
import pl.muninn.markdown.model.common.MarkdownFragment.BlockFragment
import pl.muninn.markdown.model.common.Configuration

import scala.io.Source

class Blockquotes extends BlockFragment

object Blockquotes:

  object Partial:
    def blockquotes(init: BasicContextFn)(using configuration: Configuration): Blockquotes = createBlockPartialContext(Blockquotes(), init)

  def blockquotes(init: BasicContextFn)(using md: BlockFragment, configuration: Configuration) = md += Partial.blockquotes(init)

  def print(body: String): String =
    Source
      .fromString(body)
      .getLines()
      .map(line => s"s> $line")
      .mkString("\n")
