package pl.muninn.markdown.model.common

import MarkdownContext.{AnyMarkdownFragment, BasicContextFn, StringConversion, magneticStringToTextConversion}
import MarkdownFragment.{BlockFragment, MarkdownDocument}
import MarkdownNode.{Block, Span}
import pl.muninn.markdown.print.{BasicPrinter, GenerateGraph, GenerateMarkdown}

trait CommonMarkdownContext extends GenerateGraph with GenerateMarkdown:

    export MarkdownStringContext.TextOps
    export Configuration.*

    given Configuration = Configuration.DefaultConfiguration()

    val defaultConfiguration: Configuration = summon[Configuration]

    override def generate[T <: MarkdownNode](markdown: T): Either[Throwable, String] = BasicPrinter.generate(markdown)

    final def md(init: BasicContextFn): MarkdownDocument =
      given fragment: MarkdownDocument = MarkdownDocument()

      given conversion: StringConversion = magneticStringToTextConversion(using fragment)

      init(using fragment)
      fragment

end CommonMarkdownContext

object CommonMarkdownContext:

  def add[T <: Span](node: T)(using md: AnyMarkdownFragment, configuration: Configuration): Unit = md += node

  def add[T <: Span](nodes: T*)(using md: AnyMarkdownFragment, configuration: Configuration): Any = md.addMany(nodes)

  def add[T <: Block](node: T)(using md: BlockFragment, configuration: Configuration): T = md += node

  def add[T <: Block](nodes: T*)(using md: BlockFragment, configuration: Configuration): Unit = md.addMany(nodes)
