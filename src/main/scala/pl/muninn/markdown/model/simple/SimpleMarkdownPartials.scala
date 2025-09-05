package pl.muninn.markdown.model.simple

import pl.muninn.markdown.model.common.node.block.{Blockquotes, BreakLine, CodeBlock, Heading, HorizontalLine, List, Paragraph}
import pl.muninn.markdown.model.common.node.span.*

trait SimpleMarkdownPartials:
  export Bold.Partial.*
  export Code.Partial.*
  export Emphasis.Partial.*
  export Image.Partial.*
  export Italic.Partial.*
  export Link.Partial.*
  export Text.Partial.*
  export TextFragment.Partial.*
  export Blockquotes.Partial.*
  export BreakLine.Partial.*
  export CodeBlock.Partial.*
  export Heading.Partial.*
  export List.Partial.*
  export Paragraph.Partial.*
  export HorizontalLine.Partial.*

object SimpleMarkdownPartials extends SimpleMarkdownPartials
