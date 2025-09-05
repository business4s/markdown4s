package pl.muninn.markdown.print

import pl.muninn.markdown.model.common.MarkdownNode

trait GenerateGraph:

  def generateGraph[T <: MarkdownNode](markdown: T): Either[Throwable, String] = GraphPrinter.generate(markdown)

  def generateGraphUnsafe[T <: MarkdownNode](markdown: T): String =
    generateGraph(markdown) match {
      case Left(value)  => throw value
      case Right(value) => value
    }
