ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.8.3"

lazy val root = (project in file("."))
  .settings(
    name := "scala-k-dimensional-tree",
    libraryDependencies += "org.scalameta" %% "munit" % "1.0.0" % Test
  )
