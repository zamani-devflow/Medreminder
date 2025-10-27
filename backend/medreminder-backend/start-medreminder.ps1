# Setze JAVA_HOME auf JDK17
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-17.0.16.8-hotspot"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"

# Zeige aktive Java-Version
Write-Output  "Aktive Java-Version:"
java -version

# Projekt bauen
Write-Output  "`nBaue Projekt..."
.\mvnw.cmd clean package -DskipTests

# Flyway-Migration
Write-Output  "`nStarte Flyway-Migration..."
.\mvnw.cmd flyway:migrate

# Anwendung starten
Write-Output  "`nStarte Spring Boot..."
.\mvnw.cmd spring-boot:run
