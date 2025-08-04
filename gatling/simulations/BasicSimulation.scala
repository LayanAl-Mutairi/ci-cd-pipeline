package simulations

import io.gatling.core.Predef._
import io.gatling.http.Predef._
import scala.concurrent.duration._

class BasicSimulation extends Simulation {

  val httpProtocol = http.baseUrl("http://host.docker.internal:5000")

  val scn = scenario("Validate Load Test")
    .exec(
      http("Validate Request")
        .post("/validate")
        .header("Content-Type", "application/json")
        .body(StringBody("""{"email":"validuser@gmail.com","national_id":"1123456789"}""")).asJson
        .check(status.is(200))
    )
    .pause(1)

  setUp(
    scn.inject(
      rampUsers(50) during (30.seconds)
    )
  ).protocols(httpProtocol)
}
