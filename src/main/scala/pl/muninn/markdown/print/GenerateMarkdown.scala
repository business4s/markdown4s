package pl.muninn.markdown.print

import pl.muninn.markdown.model.common.MarkdownNode

trait GenerateMarkdown:

  def generate[T <: MarkdownNode](markdown: T): Either[Throwable, String]

  def generateUnsafe[T <: MarkdownNode](markdown: T): String =
    generate(markdown) match {
      case Left(value)  => throw value
      case Right(value) => value
    }
