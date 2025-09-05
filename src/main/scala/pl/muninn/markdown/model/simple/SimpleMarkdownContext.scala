package pl.muninn.markdown.model.simple

import pl.muninn.markdown.model.common.CommonMarkdownContext
import pl.muninn.markdown.model.common.node.block.Heading.*
import pl.muninn.markdown.model.common.node.block.List.*
import pl.muninn.markdown.model.common.node.block.{Blockquotes, BreakLine, CodeBlock, Heading, HorizontalLine, List, Paragraph}
import pl.muninn.markdown.model.common.node.span.*

trait SimpleMarkdownContext:
  export CommonMarkdownContext.add
  export Text.text
  export TextFragment.div
  export Blockquotes.blockquotes
  export BreakLine.br
  export HorizontalLine.hr
  export Heading.{h, h1, h2, h3, h4, h5, h6, setLevel}
  export Paragraph.p
  export Bold.b
  export Code.code
  export Emphasis.em
  export CodeBlock.codeBlock
  export Image.img
  export Italic.i
  export Link.a
  export List.{ul, ol, li, nested, add}
