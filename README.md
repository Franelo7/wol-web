# Remote WoL (Javalin 7)

Lightweight Java web server built with **Javalin 7.3.0** to send Wake-on-LAN (*magic packet*) requests from a session-protected web panel.

## Project Structure

* `Config.java`: loads settings from `config.properties`.
* `WolSender.java`: builds the *magic packet* and sends it over UDP broadcast.
* `App.java`: starts the Javalin server, handles session login, serves the panel, and exposes `POST /wake`.
* `config.properties`: local configuration file for the server port, credentials, and WoL target.

## Configuration (`config.properties`)

```properties
port=7070
user=admin
pass=1234
mac=AA:BB:CC:DD:EE:FF
broadcast=192.168.1.255
wolPort=9