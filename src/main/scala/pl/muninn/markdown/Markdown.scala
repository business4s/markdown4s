package pl.muninn.markdown

import pl.muninn.markdown.model.common.{CommonMarkdownContext, Configuration}
import pl.muninn.markdown.model.extended.{ExtendedMarkdownContext, ExtendedMarkdownPartials}

// Implementation of https://www.markdownguide.org/extended-syntax/#overview
// Without:
// * https://www.markdownguide.org/extended-syntax/#definition-lists
// * https://www.markdownguide.org/extended-syntax/#footnotes
// * https://www.markdownguide.org/extended-syntax/#subscript
// * https://www.markdownguide.org/extended-syntax/#superscript
// Those components are not supported because they are not so popular
object Markdown extends CommonMarkdownContext with ExtendedMarkdownContext:
  type MarkdownConfig = Configuration
  val partial: ExtendedMarkdownPartials = ExtendedMarkdownPartials
