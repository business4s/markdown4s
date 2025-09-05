package pl.muninn.markdown.model.common.node.span

import pl.muninn.markdown.model.common.MarkdownFragment.SpanFragment
import pl.muninn.markdown.model.common.MarkdownContext.{AnyMarkdownFragment, SpanContextFn, createSpanPartialContext}
import pl.muninn.markdown.model.common.Configuration

class Bold extends SpanFragment

object Bold:

  object Partial:
    def b(init: SpanContextFn)(using configuration: Configuration): Bold = createSpanPartialContext(Bold(), init)

  def b(init: SpanContextFn)(using md: AnyMarkdownFragment, configuration: Configuration) = md += Partial.b(init)

  def print(body: String): String = s"**${body}**"
