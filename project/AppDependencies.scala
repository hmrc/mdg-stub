import sbt._

object AppDependencies {

  val bootstrapVersion = "10.10.0"

  val compile = Seq(
    "uk.gov.hmrc" %% "bootstrap-backend-play-30" % bootstrapVersion
  )

  val test = Seq(
    "uk.gov.hmrc" %% "bootstrap-test-play-30"    % bootstrapVersion   % Test
  )
}
