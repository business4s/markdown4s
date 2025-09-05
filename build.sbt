val compilerOptions = Seq(
  "-deprecation",
  "-encoding",
  "UTF-8",
  "-feature",
  "-language:existentials",
  "-language:higherKinds",
  "-language:implicitConversions",
  "-unchecked",
  "-Xfatal-warnings"
)
ThisBuild / scalacOptions := compilerOptions

val tests = Seq(
  "org.scalameta" %% "munit" % "0.7.29" % Test
)

lazy val generateDocumentation = taskKey[Unit]("Generate documentation")

lazy val root = project
  .in(file("."))
  .settings(commonSettings)
  .settings(
    name := "markdown4s",
    libraryDependencies ++= tests
  )

lazy val commonSettings = Seq(
  organization := "org.business4s",
  scalaVersion := "3.1.3",
//  Test / tpolecatExcludeOptions += ScalacOptions.warnNonUnitStatement,
//  libraryDependencies ++= Seq(
//    "org.scalatest" %% "scalatest" % "3.2.19" % "test",
//  ),
//  scalacOptions ++= Seq("-no-indent"),
  homepage := Some(url("https://business4s.github.io/forms4s/")),
  licenses := List(License.MIT),
  developers := List(
    Developer(
      id = "plmuninn",
      name = "Maciej Romanski",
      email = "maciej.romanski@o2.pl",
      url = url(s"http://github.com/plmuninn")
    ),
    Developer(
      id = "Krever",
      name = "Voytek Pituła",
      email = "w.pitula@gmail.com",
      url = url("https://v.pitula.me")
    )
  ),
  versionScheme := Some("semver-spec")
)

lazy val stableVersion = taskKey[String]("stableVersion")
stableVersion := {
  if (isVersionStable.value && !isSnapshot.value) version.value
  else previousStableVersion.value.getOrElse(version.value)
}

ThisBuild / publishTo := {
  val centralSnapshots = "https://central.sonatype.com/repository/maven-snapshots/"
  if (isSnapshot.value) Some("central-snapshots" at centralSnapshots)
  else localStaging.value
}

Global / onChangedBuildSource := ReloadOnSourceChanges
