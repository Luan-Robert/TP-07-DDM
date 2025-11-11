package br.unisanta.appfirebase // Use o seu pacote
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import br.unisanta.appfirebase.databinding.ActivityUserHomeBinding // Importe o ViewBinding
import com.firebase.ui.auth.AuthUI
import com.google.firebase.auth.FirebaseAuth

class UserHomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUserHomeBinding
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUserHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()
        val currentUser = auth.currentUser

        // 1. Verificar se o usuário está realmente logado
        if (currentUser == null) {
            // Se não estiver logado, volta para a tela de Login
            goToLogin()
        } else {
            // Se estiver logado, mostra o e-mail
            binding.tvWelcome.text = "Bem-vindo(a), ${currentUser.email}"
        }

        // 2. Lógica do Botão Sair (Finalizar Sessão)
        binding.btnLogout.setOnClickListener {
            AuthUI.getInstance()
                .signOut(this)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        // Sucesso ao deslogar
                        Toast.makeText(this, "Sessão finalizada.", Toast.LENGTH_SHORT).show()
                        goToLogin()
                    } else {
                        // Erro ao deslogar
                        Toast.makeText(
                            this,
                            "Erro ao sair: ${task.exception?.message}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
        }
    }

    private fun goToLogin() {
        val intent = Intent(this, MainActivity::class.java)
        // Limpa o histórico para que o usuário não possa "voltar" para a tela logada
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}