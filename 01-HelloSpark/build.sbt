name := "HelloSpark"
organization := "guru.learningjournal"
version := "0.1"
scalaVersion := "2.13.10"

val sparkVersion = "3.5.0"

val sparkDependencies = Seq(
  "org.apache.spark" %% "spark-core" % sparkVersion,
  "org.apache.spark" %% "spark-sql" % sparkVersion
)

val testDependencies = Seq(
  "org.scalatest" %% "scalatest" % "3.2.17" % Test
)

libraryDependencies ++= sparkDependencies ++ testDependencies

// Set the main class for 'sbt run'
Compile / run / mainClass := Some("guru.learningjournal.spark.examples.HelloSpark")

// Set the main class for 'sbt package'
Compile / packageBin / mainClass := Some("guru.learningjournal.spark.examples.HelloSpark")

// Add Java 17 compatibility flags
javacOptions ++= Seq("-source", "17", "-target", "17")
javaOptions ++= Seq("--add-opens=java.base/sun.nio.ch=ALL-UNNAMED")

// This is needed for Spark 3.5.0 with Java 17
Test / fork := true
run / fork := true
run / javaOptions ++= Seq(
  "--add-opens=java.base/sun.nio.ch=ALL-UNNAMED",
  "--add-opens=java.base/java.lang=ALL-UNNAMED",
  "--add-opens=java.base/java.lang.invoke=ALL-UNNAMED",
  "--add-opens=java.base/java.lang.reflect=ALL-UNNAMED",
  "--add-opens=java.base/java.io=ALL-UNNAMED",
  "--add-opens=java.base/java.net=ALL-UNNAMED",
  "--add-opens=java.base/java.nio=ALL-UNNAMED",
  "--add-opens=java.base/java.util=ALL-UNNAMED",
  "--add-opens=java.base/java.util.concurrent=ALL-UNNAMED",
  "--add-opens=java.base/java.util.concurrent.atomic=ALL-UNNAMED",
  "--add-opens=java.base/sun.nio.ch=ALL-UNNAMED",
  "--add-opens=java.base/sun.nio.cs=ALL-UNNAMED",
  "--add-opens=java.base/sun.security.action=ALL-UNNAMED",
  "--add-opens=java.base/sun.util.calendar=ALL-UNNAMED",
  "--add-opens=java.security.jgss/sun.security.krb5=ALL-UNNAMED",
  "--add-opens=java.base/sun.nio.ch=ALL-UNNAMED",
  "--add-opens=java.base/sun.nio=ALL-UNNAMED"
)

Test / fork := true
