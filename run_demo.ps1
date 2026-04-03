$ErrorActionPreference = "Stop"

$classpath = ".;.\flanagan.jar"
$clientInput = ".\examples\client_inputs.txt"
$serverInput = ".\examples\server_inputs.txt"
$session = "demo_client_payload"

javac -classpath $classpath .\*.java
java -classpath $classpath ClientPhase1 $clientInput $session
java -classpath $classpath Server $serverInput $session
java -classpath $classpath ClientPhase2 $clientInput "$session.out"
