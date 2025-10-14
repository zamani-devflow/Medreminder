Projekt: MedReminder — Setup und Nachweise

1) Projektstruktur
Pfad: C:\Users\mohammad.zamani\Desktop\Dokumentation_IHK\medreminder\backend  
Screenshots: docs/01_repo_structure.png

id: Eindeutige ID für jedes Medikament (automatisch vergeben)
name: Name des Medikaments (Pflichtfeld)
dosage: Dosierungsangabe (optional)
intake_time: Zeitpunkt der geplanten Einnahme
taken: Status, ob das Medikament bereits eingenommen wurde (Standard: false)
created_at: Zeitpunkt der Erstellung des Eintrags (Standard: jetzt)
updated_at: Zeitpunkt der letzten Änderung

2) Flyway Schema
Datei: backend/src/main/resources/db/migration/V1__init.sql  
Screenshot: docs/02_flyway_script.png

3) Datenbankkonfiguration
Datei: backend/src/main/resources/application.properties  
Inhalt: spring.datasource.url=jdbc:postgresql://localhost:5432/medreminder (u.a.)  
Screenshot: docs/03_application_properties.png

4) PostgreSQL (Docker)
Startbefehl:
docker run --name medreminder-postgres -e POSTGRES_USER=med_user -e POSTGRES_PASSWORD=med_password -e POSTGRES_DB=medreminder -p 5432:5432 -d postgres:15  
Nachweise: docs/04_docker_version.png, docs/05_docker_ps.png, docs/06_docker_logs.png

5) Build und Start
Befehle:
mvn clean install  
mvn spring-boot:run  
Nachweise: docs/07_mvn_build.png, docs/08_flyway_and_start.png, docs/09_spring_started.png

6) API Tests und DB Check
Beispiele: POST /api/medications, GET /api/medications  
DB‑Check: docker exec -it medreminder-postgres psql -U med_user -d medreminder -c "SELECT * FROM medication;"  
Screenshots: docs/10_api_post_response.png, docs/11_api_get_response.png, docs/12_db_select.png

7) API‑Dokumentation und Export
Swagger: http://localhost:8080/swagger-ui/index.html — Screenshot docs/13_swagger_ui.png  
CSV‑Export: docs/14_csv_export.png

8) Tests
mvn test — Screenshot docs/15_tests_result.png

Hinweis: Alle Dateien und Screenshots befinden sich im Ordner docs/.

![alt text](<docs 01_repo_structure1.png>)
![alt text](<docs 01_repo_structure2.png>)