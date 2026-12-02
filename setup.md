## Certificat
1. domain auf die gewünschte IP umstellen
2. mittels `dig @1.1.1.1 domain.com A +short` erfolg überprüfen
3. neue nginx config anlegen `nano /etc/nginx/sites-available/domain.com`
```
server {
    server_name domain.com;
    location / {
        default_type text/plain;
        return 200 "Neue Website erreichbar\n";
    }
}
```
4. neue config als enabled verlinken: `ln -s /etc/nginx/sites-available/domain.com /etc/nginx/sites-enabled/domain.com`
5. config überprüfen und aktivieren `nginx -t && systemctl reload nginx`
6. certificat ausstellen `certbot --nginx --redirect -d domain.com`
7. renew austesten: `certbot renew --dry-run`

## Database
1. `docker` ordner anlegen
2. `.env` datei erstellen und `POSTGRES_PASSWORD` Variable anlegen (`chmod 600 .env`)
3. `compose.yaml` datei anlegen und confg hinzufügen die `.env` Variable als PW nutzt
4. DB starten: `docker compose up -d --wait`
5. Auf DB einloggen und App User anlegen: `docker compose exec postgres psql -U postgres`
6. `00000000000000_SETUP.sql` ausführen

## Backend
1. Java installieren `apt update`, `apt install -y openjdk-21-jdk`
2. jar bauen `./mvnw clean package` -> `./mvnw clean package spring-boot:repackage`
3. user hinzufügen: `useradd --system --user-group --home-dir /opt/landblume --shell /usr/sbin/nologin landblume`, `install -d -o root -g landblume -m 0750 /opt/landblume`
4. kopiere jar zum neuen User: `install -o root -g landblume -m 0640 target/website-0.0.1-SNAPSHOT.jar /opt/landblume/app.jar`
5. und .env: `install -o root -g landblume -m 0640 .env /opt/landblume/.env`
6. `nano /etc/systemd/system/landblume.service`
```
[Unit]
Description=Landblume Spring Boot
Wants=network-online.target
After=network-online.target docker.service
StartLimitIntervalSec=0

[Service]
Type=exec
User=landblume
Group=landblume
WorkingDirectory=/opt/landblume
ExecStart=/usr/bin/java -jar /opt/landblume/app.jar

Restart=always
RestartSec=10
TimeoutStopSec=60

[Install]
WantedBy=multi-user.target
```
7. lade services neu: `systemctl daemon-reload`
8. starte service `systemctl enable --now landblume`

## Neue BE Version starten
1. `systemctl stop landblume`
2. `./mvnw clean package`
3. `install -o root -g landblume -m 0640 target/website-0.0.1-SNAPSHOT.jar /opt/landblume/app.jar`
4. `systemctl start landblume`

## Logs
- Live Logs: `journalctl -u landblume -f``

## Run
- `JAVA_HOME=$(/usr/libexec/java_home -v 21) && mvn -s ~/.m2/settings-private.xml clean install -U`
- `./mvnw spring-boot:run`

## Env
- generate API_KEY: `openssl rand -hex 32`