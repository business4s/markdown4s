package pl.muninn.markdown.model.common.node.span

import pl.muninn.markdown.model.common.MarkdownContext.{AnyMarkdownFragment, SpanContextFn, createSpanPartialContext}
import pl.muninn.markdown.model.common.MarkdownFragment.SpanFragment
import pl.muninn.markdown.model.common.Configuration

class Emphasis extends SpanFragment

object Emphasis:
  object Partial:
    def em(init: SpanContextFn)(using configuration: Configuration): Emphasis = createSpanPartialContext(Emphasis(), init)

  def em(init: SpanContextFn)(using md: AnyMarkdownFragment, configuration: Configuration) = md += Partial.em(init)

  def print(body: String): String = s"*${body}*"
