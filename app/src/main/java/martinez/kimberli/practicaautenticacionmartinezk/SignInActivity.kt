package martinez.kimberli.practicaautenticacionmartinezk

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.Firebase

class SignInActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)

        auth = Firebase.auth

        val email = findViewById<EditText>(R.id.etrEmail)
        val password = findViewById<EditText>(R.id.etrPassword)
        val confirmPassword = findViewById<EditText>(R.id.etrConfirmPassword)
        val tvError = findViewById<TextView>(R.id.tvrError)

        val button = findViewById<Button>(R.id.btnRegister)

        tvError.visibility = View.INVISIBLE

        button.setOnClickListener ({
            if (email.text.isEmpty() || password.text.isEmpty() || confirmPassword.text.isEmpty()) {
                tvError.visibility = View.VISIBLE
            } else if (!password.text.toString().equals(confirmPassword.text.toString())) {
                tvError.text = "Las contraseñas no coinciden"
                tvError.visibility = View.VISIBLE
            } else {
                tvError.visibility = View.INVISIBLE
                signIn(email.text.toString(), password.text.toString())
            }

        })


    }

    fun signIn(email: String, password: String) {

        Log.d("INFO", "email: ${email}, password: ${password}")
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    Log.d("INFO", "signInWithEmail:success")
                    val user = auth.currentUser
                    val intent = Intent(this, MainActivity::class.java)
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    startActivity(intent)
                } else {
                    Log.w("ERROR", "signInWithEmail:failure", task.exception)
                    Toast.makeText(
                        baseContext,
                        "El registro ha fallado.",
                        Toast.LENGTH_SHORT,
                    ).show()
                }
            }

    }
}