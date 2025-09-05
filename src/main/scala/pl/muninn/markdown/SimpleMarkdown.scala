package pl.muninn.markdown

import pl.muninn.markdown.model.common.{CommonMarkdownContext, Configuration}
import pl.muninn.markdown.model.simple.{SimpleMarkdownContext, SimpleMarkdownPartials}

// Implementation of https://daringfireball.net/projects/markdown/syntax
object SimpleMarkdown extends CommonMarkdownContext with SimpleMarkdownContext:
  type MarkdownConfig = Configuration
  val partial: SimpleMarkdownPartials = SimpleMarkdownPartials
