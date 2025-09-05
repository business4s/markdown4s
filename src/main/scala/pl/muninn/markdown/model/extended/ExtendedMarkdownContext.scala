package pl.muninn.markdown.model.extended

import pl.muninn.markdown.model.common.{CommonMarkdownContext, Configuration}
import pl.muninn.markdown.model.common.MarkdownContext.AnyMarkdownFragment
import pl.muninn.markdown.model.common.MarkdownFragment.{BlockFragment, SpanFragment}
import pl.muninn.markdown.model.common.MarkdownNode.{Block, Span}
import pl.muninn.markdown.model.common.node.block
import pl.muninn.markdown.model.common.node.block.*
import pl.muninn.markdown.model.common.node.span.*
import pl.muninn.markdown.model.extended.node.block.{Table, TaskList}

trait ExtendedMarkdownContext:
  export CommonMarkdownContext.add
  export Text.text
  export TextFragment.div
  export Blockquotes.blockquotes
  export BreakLine.br
  export HorizontalLine.hr
  export Heading.{h, h1, h2, h3, h4, h5, h6, setId, setLevel}
  export Paragraph.p
  export Bold.b
  export Code.code
  export Emphasis.em
  export CodeBlock.codeBlock
  export Image.img
  export Italic.i
  export Link.a
  export Strikethrough.s
  export block.List.{ul, ol, li, nested, add}
  export Table.{table, tableAligned, headers, header, row, col, add, setDefaultAlignment}
  export TaskList.{tasks, task, check, add}

end ExtendedMarkdownContext
