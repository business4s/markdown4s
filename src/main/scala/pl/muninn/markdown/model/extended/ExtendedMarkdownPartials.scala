package pl.muninn.markdown.model.extended

import pl.muninn.markdown.model.common.node.block
import pl.muninn.markdown.model.common.node.block.*
import pl.muninn.markdown.model.common.node.span.*
import pl.muninn.markdown.model.extended.node.block.{Table, TaskList}

trait ExtendedMarkdownPartials:

  export Bold.Partial.*
  export Code.Partial.*
  export Emphasis.Partial.*
  export Image.Partial.*
  export Italic.Partial.*
  export Link.Partial.*
  export Strikethrough.Partial.*
  export Text.Partial.*
  export TextFragment.Partial.*
  export Blockquotes.Partial.*
  export BreakLine.Partial.*
  export CodeBlock.Partial.*
  export Heading.Partial.*
  export block.List.Partial.*
  export Paragraph.Partial.*
  export Table.Partial.*
  export TaskList.Partial.*
  export HorizontalLine.Partial.*

end ExtendedMarkdownPartials

object ExtendedMarkdownPartials extends ExtendedMarkdownPartials
