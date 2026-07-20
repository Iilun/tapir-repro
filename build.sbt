import Dependencies._

ThisBuild / version := "0.1.0-SNAPSHOT"
ThisBuild / organization := "com.example"
ThisBuild / organizationName := "example"

lazy val commonSettings = Seq(
  Compile / scalaSource := (ThisBuild / baseDirectory).value / "src" / "main" / "scala",
  Test / scalaSource := (ThisBuild / baseDirectory).value / "src" / "test" / "scala",
  openapiSwaggerFile := (ThisBuild / baseDirectory).value / "api" / "openapi.yaml",
  libraryDependencies ++= Seq(tapirCore, tapirCirce),
)

lazy val scala2 = (project in file(".scala2"))
  .enablePlugins(OpenapiCodegenPlugin)
  .settings(commonSettings)
  .settings(
    name := "tapir-repro-scala2",
    scalaVersion := "2.13.18",
  )

lazy val scala3 = (project in file(".scala3"))
  .enablePlugins(OpenapiCodegenPlugin)
  .settings(commonSettings)
  .settings(
    name := "tapir-repro-scala3",
    scalaVersion := "3.8.4",
    libraryDependencies ++= Seq(
      "io.github.bishabosha" %% "enum-extensions" % "0.1.1",
      "org.latestbit" %% "circe-tagged-adt-codec" % "0.11.0"
    )
  )

// Aggregate so `compile` / `test` run both flavours in one shot.
lazy val root = (project in file("."))
  .aggregate(scala2, scala3)
  .settings(
    name := "tapir-repro",
    // Nothing to build at the root itself.
    publish / skip := true,
  )
