package pl.muninn.markdown.model.common.node.span

import pl.muninn.markdown.model.common.MarkdownNode.Span
import pl.muninn.markdown.model.common.MarkdownContext.AnyMarkdownFragment
import pl.muninn.markdown.model.common.Configuration

case class Code(text: Text) extends Span

object Code:
  object Partial:
    def code(value: String)(using configuration: Configuration): Code = Code(Text(value))

  def code(value: String)(using md: AnyMarkdownFragment, configuration: Configuration) = md += Partial.code(value)

  def print(node: Code): String = s"`${node.text.value}`"
