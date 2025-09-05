package pl.muninn.markdown.model.common.node.span

import pl.muninn.markdown.model.common.MarkdownFragment.SpanFragment
import pl.muninn.markdown.model.common.MarkdownContext.{AnyMarkdownFragment, SpanContextFn, createSpanPartialContext}
import pl.muninn.markdown.model.common.Configuration

class Italic extends SpanFragment

object Italic:

  object Partial:
    def i(init: SpanContextFn)(using configuration: Configuration): Italic = createSpanPartialContext(Italic(), init)

  def i(init: SpanContextFn)(using md: AnyMarkdownFragment, configuration: Configuration) = md += Partial.i(init)

  def print(body: String): String = s"_${body}_"
