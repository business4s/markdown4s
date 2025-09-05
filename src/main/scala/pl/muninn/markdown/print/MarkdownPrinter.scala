package pl.muninn.markdown.print

import pl.muninn.markdown.model.common.MarkdownNode

trait MarkdownPrinter:
  def generate[T <: MarkdownNode](markdown: T): Either[Throwable, String]
