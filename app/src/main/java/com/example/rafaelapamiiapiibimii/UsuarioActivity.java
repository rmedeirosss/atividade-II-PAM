package com.example.rafaelapamiiapiibimii;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import controller.UsuarioController;
import model.Usuario;

public class UsuarioActivity extends AppCompatActivity {

    EditText login;
    EditText senha;

    Button entrar;

    Usuario usuario;
    UsuarioController controller;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_usuario);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main),
                (v, insets) -> {

                    Insets systemBars =
                            insets.getInsets(
                                    WindowInsetsCompat
                                            .Type
                                            .systemBars()
                            );

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                }
        );

        login = findViewById(R.id.editLogin);
        senha = findViewById(R.id.editSenha);

        entrar = findViewById(R.id.btEntrar);

        usuario = new Usuario();

        controller = new UsuarioController(this);

        entrar.setOnClickListener(v -> {

            usuario.setLogin(
                    login.getText().toString()
            );

            usuario.setSenha(
                    senha.getText().toString()
            );

        });
    }
}