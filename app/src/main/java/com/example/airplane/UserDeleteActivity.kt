package com.example.airplane

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.airplane.databinding.ActivityUserDeleteBinding

class UserDeleteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUserDeleteBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUserDeleteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val username = intent.getStringExtra("username")

        if (username != null && username.isNotEmpty()) {
            binding.tvUserToDelete.text = "¿Seguro que deseas eliminar a '$username'?"
        } else {
            binding.tvUserToDelete.text = "No se recibió el nombre de usuario."
        }

        binding.btnConfirmDelete.setOnClickListener {
            Thread {
                val userDao = UserApplication.database.userDao()
                val user = userDao.findByUsername(username ?: "")

                runOnUiThread {
                    if (user != null) {
                        Thread {
                            userDao.deleteUser(user)
                            runOnUiThread {
                                Toast.makeText(this, "Usuario eliminado correctamente", Toast.LENGTH_SHORT).show()
                                val intent = Intent(this, LoginActivity::class.java)
                                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                                startActivity(intent)
                            }
                        }.start()
                    } else {
                        Toast.makeText(this, "Usuario no encontrado", Toast.LENGTH_SHORT).show()
                    }
                }
            }.start()
        }

        binding.btnCancel.setOnClickListener {
            finish()
        }
    }

}