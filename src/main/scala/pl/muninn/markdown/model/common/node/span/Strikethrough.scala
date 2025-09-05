package pl.muninn.markdown.model.common.node.span

import pl.muninn.markdown.model.common.MarkdownFragment.SpanFragment
import pl.muninn.markdown.model.common.MarkdownContext.{AnyMarkdownFragment, SpanContextFn, createSpanPartialContext}
import pl.muninn.markdown.model.common.Configuration

class Strikethrough extends SpanFragment

object Strikethrough:

  object Partial:
    def s(init: SpanContextFn)(using configuration: Configuration): Strikethrough = createSpanPartialContext(Strikethrough(), init)

  def s(init: SpanContextFn)(using md: AnyMarkdownFragment, configuration: Configuration) = md += Partial.s(init)

  def print(body: String): String = s"~~$body~~"
