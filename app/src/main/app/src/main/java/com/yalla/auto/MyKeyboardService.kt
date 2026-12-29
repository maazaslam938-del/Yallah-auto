package com.yalla.auto

import android.inputmethodservice.InputMethodService
import android.view.View
import android.view.inputmethod.InputConnection
import android.widget.Button
import android.widget.LinearLayout

class MyKeyboardService : InputMethodService() {

    override fun onCreateInputView(): View {
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL

        val letters = "QWERTYUIOPASDFGHJKLZXCVBNM"

        for (letter in letters) {
            val button = Button(this)
            button.text = letter.toString()

            button.setOnClickListener {
                currentInputConnection?.commitText(letter.toString(), 1)
            }

            layout.addView(button)
        }

        return layout
    }
}
