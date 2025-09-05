package pl.muninn.markdown.model.common.node.span

import pl.muninn.markdown.model.common.MarkdownContext.{AnyMarkdownFragment, SpanContextFn, createSpanPartialContext}
import pl.muninn.markdown.model.common.MarkdownFragment.SpanFragment
import pl.muninn.markdown.model.common.Configuration

// Important - TextFragment is SpanFragment but during rendering is not dividing nodes with " "
class TextFragment extends SpanFragment

object TextFragment:

  object Partial:
    def div(init: SpanContextFn)(using configuration: Configuration) = createSpanPartialContext(TextFragment(), init)

  def div(init: SpanContextFn)(using md: AnyMarkdownFragment, configuration: Configuration) = md += Partial.div(init)
