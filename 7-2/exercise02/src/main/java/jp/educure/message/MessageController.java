
package jp.educure.message;

import java.time.LocalDateTime;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class MessageController {

    @GetMapping(value = "/form", produces = "text/html;charset=UTF-8")
    @ResponseBody
    public String showForm() {
        return """
                <!DOCTYPE html>
                <html lang="en">
                <head>
                    <meta charset="UTF-8">
                    <title>Message Form</title>
                </head>
                <body>
                    <form action="/message" method="post">
                        Message: <input type="text" name="message"><br>
                        Color: <input type="text" name="color"><br>
                        <input type="submit" value="Send">
                    </form>
                </body>
                </html>
                """;
    }

    @PostMapping(value = "/message", produces = "text/html;charset=UTF-8")
    @ResponseBody
    public String showMessage(
            @RequestParam(value = "message", required = false) String message,
            @RequestParam(value = "color", required = false) String color) {

        if (message == null || message.isEmpty()) {
            message = "No message provided";
        }

        if (color == null || color.isEmpty()) {
            color = "black";
        }

        String safeMessage = message
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");

        if (!color.matches("[a-zA-Z]{1,30}|#[0-9a-fA-F]{3}|#[0-9a-fA-F]{6}")) {
            color = "black";
        }

        String now = LocalDateTime.now().toString();

        return """
                <!DOCTYPE html>
                <html lang="en">
                <head>
                    <meta charset="UTF-8">
                    <title>Message Board</title>
                </head>
                <body>
                    <h1>Message Board</h1>
                    <div style="color: %s; font-size: 20px; padding: 10px; border: 1px solid black;">
                        %s
                    </div>
                    <p>Posted at: %s</p>
                </body>
                </html>
                """.formatted(color, safeMessage, now);
    }
}
