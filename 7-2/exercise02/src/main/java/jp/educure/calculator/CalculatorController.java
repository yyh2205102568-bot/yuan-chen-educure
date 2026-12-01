
package jp.educure.calculator;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalculatorController {

    @GetMapping(value = "/calculate", produces = "text/html;charset=UTF-8")
    public String calculate(
            @RequestParam(value = "num1", required = false) String num1Str,
            @RequestParam(value = "num2", required = false) String num2Str) {

        // パラメータが不足している場合
        if (num1Str == null || num2Str == null
                || num1Str.isEmpty() || num2Str.isEmpty()) {

            return "エラー: パラメータが不足しています";
        }

        try {
            // 文字列を整数に変換
            int num1 = Integer.parseInt(num1Str);
            int num2 = Integer.parseInt(num2Str);

            // 足し算
            int result = num1 + num2;

            // 計算結果をHTMLで表示
            return """
                    <!DOCTYPE html>
                    <html lang="ja">
                    <head>
                        <meta charset="UTF-8">
                        <title>計算結果</title>
                        <style>
                            .result {
                                color: blue;
                                font-size: 24px;
                            }
                        </style>
                    </head>
                    <body>
                        <div class="result">
                            %d + %d = %d
                        </div>
                    </body>
                    </html>
                    """.formatted(num1, num2, result);

        } catch (NumberFormatException e) {

            // 数字以外が入力された場合
            return "エラー: 数値として認識できません";
        }
    }
}
