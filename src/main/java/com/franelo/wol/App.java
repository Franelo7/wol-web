package com.franelo.wol;

import io.javalin.Javalin;
import io.javalin.http.Context;
import java.nio.file.Path;

public class App {
    public static void main(String[] args) throws Exception {
        Config config = new Config(Path.of("config.properties"));

        Javalin app = Javalin.create(javalinConfig -> {
            javalinConfig.routes.get("/", ctx -> ctx.redirect("/panel"));

            javalinConfig.routes.get("/login", ctx -> ctx.html(
                    "<h3>Login</h3>"
                            + "<form method='post' action='/login'>"
                            + "<input type='text' name='user' placeholder='Usuario' required><br><br>"
                            + "<input type='password' name='pass' placeholder='Contrasena' required><br><br>"
                            + "<button type='submit'>Entrar</button>"
                            + "</form>"));

            javalinConfig.routes.post("/login", ctx -> {
                String user = ctx.formParam("user");
                String pass = ctx.formParam("pass");

                if (config.user.equals(user) && config.pass.equals(pass)) {
                    ctx.sessionAttribute("logged", true);
                    ctx.redirect("/panel");
                } else {
                    ctx.redirect("/login");
                }
            });

            javalinConfig.routes.get("/panel", ctx -> {
                if (!isLogged(ctx)) {
                    ctx.redirect("/login");
                    return;
                }
                ctx.html(
                        "<h3>Panel WoL</h3>"
                                + "<button onclick='wake()'>Encender PC</button>"
                                + "<p id='msg'></p>"
                                + "<script>"
                                + "async function wake() {"
                                + "  const msg = document.getElementById('msg');"
                                + "  msg.textContent = 'Enviando...';"
                                + "  const res = await fetch('/wake', { method: 'POST' });"
                                + "  msg.textContent = await res.text();"
                                + "}"
                                + "</script>");
            });

            javalinConfig.routes.post("/wake", ctx -> {
                if (!isLogged(ctx)) {
                    ctx.status(401).result("No autorizado");
                    return;
                }
                try {
                    WolSender.send(config.mac, config.broadcast);
                    ctx.status(200).result("Magic packet enviado");
                } catch (Exception e) {
                    ctx.status(500).result("Error: " + e.getMessage());
                }
            });
        });

        app.start(config.port);
    }

    private static boolean isLogged(Context ctx) {
        return Boolean.TRUE.equals(ctx.sessionAttribute("logged"));
    }
}