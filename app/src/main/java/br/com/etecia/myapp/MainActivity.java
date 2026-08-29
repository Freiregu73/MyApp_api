package br.com.etecia.myapp;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // --- TESTE SUAS REQUISIÇÕES AQUI ---
        // Descomente apenas a linha do método que você quer testar no momento:

//         cadastrarUsuario();
         listarUsuarios();
//         atualizarUsuario();
//         deletarUsuario();
    }

    // 1. MÉTODO POST - CADASTRAR
    private void cadastrarUsuario() {
        String url = "http://10.0.2.2/api/usuarios.php";
        JSONObject parametros = new JSONObject();
        try {
            parametros.put("nome", "João Silva");
            parametros.put("email", "joao@email.com");
        } catch (JSONException e) {
            e.printStackTrace();
        }

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.POST, url, parametros,
                response -> {
                    try {
                        boolean sucesso = response.getBoolean("sucesso");
                        String mensagem = response.getString("mensagem");
                        Toast.makeText(getApplicationContext(), mensagem, Toast.LENGTH_SHORT).show();
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                },
                error -> Toast.makeText(getApplicationContext(), "Erro POST: " + error.getMessage(), Toast.LENGTH_SHORT).show()
        );
        Volley.newRequestQueue(this).add(request);
    }

    // 2. MÉTODO GET - LISTAR
    private void listarUsuarios() {
        String url = "http://10.0.2.2/api/usuarios.php";

        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, url, null,
                response -> {
                    try {
                        for (int i = 0; i < response.length(); i++) {
                            JSONObject usuario = response.getJSONObject(i);
                            int id = usuario.getInt("id");
                            String nome = usuario.getString("nome");
                            String email = usuario.getString("email");
                            // Trate os dados recebidos aqui
                        }
                        Toast.makeText(getApplicationContext(), "Dados carregados com sucesso!", Toast.LENGTH_SHORT).show();
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                },
                error -> Toast.makeText(getApplicationContext(), "Erro ao buscar dados", Toast.LENGTH_SHORT).show()
        );
        Volley.newRequestQueue(this).add(request);
    }

    // 3. MÉTODO PUT - ATUALIZAR
    private void atualizarUsuario() {
        String url = "http://10.0.2.2/api/usuarios.php";
        JSONObject parametros = new JSONObject();
        try {
            parametros.put("id", 1);
            parametros.put("nome", "João Atualizado");
            parametros.put("email", "joao.novo@email.com");
        } catch (JSONException e) {
            e.printStackTrace();
        }

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.PUT, url, parametros,
                response -> Toast.makeText(getApplicationContext(), "Usuário atualizado!", Toast.LENGTH_SHORT).show(),
                error -> Toast.makeText(getApplicationContext(), "Erro ao atualizar", Toast.LENGTH_SHORT).show()
        );
        Volley.newRequestQueue(this).add(request);
    }

    // 4. MÉTODO DELETE - EXCLUIR (URL Corrigida aqui)
    private void deletarUsuario() {
        String url = "http://10.0.2";

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.DELETE, url, null,
                response -> {
                    try {
                        String mensagem = response.getString("mensagem");
                        Toast.makeText(getApplicationContext(), mensagem, Toast.LENGTH_SHORT).show();
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                },
                error -> Toast.makeText(getApplicationContext(), "Erro ao deletar", Toast.LENGTH_SHORT).show()
        );
        Volley.newRequestQueue(this).add(request);
    }
}
