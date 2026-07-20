import sbt._

object Dependencies {
  val tapirVersion = "1.13.28"

  lazy val tapirCore  = "com.softwaremill.sttp.tapir" %% "tapir-core"       % tapirVersion
  lazy val tapirCirce = "com.softwaremill.sttp.tapir" %% "tapir-json-circe" % tapirVersion
}
