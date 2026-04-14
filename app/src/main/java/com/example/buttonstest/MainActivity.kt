package com.example.buttonstest

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 1. Ховаємо системні панелі
        val windowInsetsController = androidx.core.view.WindowCompat.getInsetsController(window, window.decorView)

        // 2. Встановлюємо поведінку: панелі з'являються при звайпі і самі ховаються через пару секунд
        windowInsetsController.systemBarsBehavior =
            androidx.core.view.WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE

        // 3. Ховаємо і статус-бар, і панель навігації (кнопку Home)
        windowInsetsController.hide(androidx.core.view.WindowInsetsCompat.Type.systemBars())

        setContentView(R.layout.activity_main)

        // 🔗 Підключаємо кнопки
        val btnFight = findViewById<Button>(R.id.btnFight)
        val btnBag = findViewById<Button>(R.id.btnBag)
        val btnChimera = findViewById<Button>(R.id.btnChimera)
        val btnRun = findViewById<Button>(R.id.btnRun)

        // 🧪 ТЕСТ СТАНІВ (як у лабі)
        // Можеш міняти true/false щоб перевірити

        applyButtonState(btnFight, true)     // активна
        applyButtonState(btnBag, true)      // вимкнена
        applyButtonState(btnChimera, true)   // активна
        applyButtonState(btnRun, true)       // активна
    }

    // 🔧 Функція керування станом кнопки (з лаби)
    private fun applyButtonState(button: Button, enabled: Boolean) {
        button.isEnabled = enabled
    }
}