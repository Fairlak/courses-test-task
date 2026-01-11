package com.example.login

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.InputFilter
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import androidx.lifecycle.lifecycleScope
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class LoginActivity : AppCompatActivity() {

    private val viewModel: LoginViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.login_activity)

        val emailInput = findViewById<TextInputEditText>(R.id.input_mail)
        val passwordInput = findViewById<TextInputEditText>(R.id.input_password)
        val entryButton = findViewById<MaterialButton>(R.id.entry_button)

        emailInput.filters = arrayOf(InputFilter { source, _, _, _, _, _ ->
            for (i in source.indices) {
                if (Character.UnicodeBlock.of(source[i]) == Character.UnicodeBlock.CYRILLIC) return@InputFilter ""
            }
            null
        })

        emailInput.addTextChangedListener {
            viewModel.validateInputs(it.toString(), passwordInput.text.toString())
        }
        passwordInput.addTextChangedListener {
            viewModel.validateInputs(emailInput.text.toString(), it.toString())
        }

        lifecycleScope.launch {
            viewModel.isLoginEnabled.collect { isEnabled ->
                entryButton.isEnabled = isEnabled
                entryButton.alpha = if (isEnabled) 1f else 0.5f
            }
        }

        entryButton.setOnClickListener {
            val intent = Intent().setClassName(this, "com.example.home.HomeScreenActivity")
            startActivity(intent)
        }

        findViewById<android.widget.ImageButton>(R.id.open_vk_button).setOnClickListener {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://vk.com")))
        }
        findViewById<android.widget.ImageButton>(R.id.open_odnokl_button).setOnClickListener {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://ok.ru")))
        }
    }
}
