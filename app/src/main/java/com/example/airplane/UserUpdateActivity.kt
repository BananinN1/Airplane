package com.example.airplane

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.airplane.databinding.ActivityUpdateUserBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class UserUpdateActivity : AppCompatActivity(){

    private lateinit var binding: ActivityUpdateUserBinding
    private lateinit var db: AppDatabase
    private lateinit var userDao: UserDao
    private var userId: Long = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUpdateUserBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = AppDatabase.getInstance(this)
        userDao = db.userDao()

        userId = intent.getLongExtra("user_id", -1)

        if (userId != -1L) {
            GlobalScope.launch(Dispatchers.IO) {
                val user = userDao.findById(userId)
                if (user != null) {
                    withContext(Dispatchers.Main) {
                        binding.etNewUsername.setText(user.username)
                        binding.etNewPassword.setText(user.password)
                    }
                }
            }
        }

        binding.btnUpdateUser.setOnClickListener {
            val newUsername = binding.etNewUsername.text.toString().trim()
            val newPassword = binding.etNewPassword.text.toString().trim()

            if (newUsername.isEmpty() || newPassword.isEmpty()) {
                Toast.makeText(this, "Complete todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            GlobalScope.launch(Dispatchers.IO) {
                val user = userDao.findById(userId)
                if (user != null) {
                    user.username = newUsername
                    user.password = newPassword
                    userDao.updateUser(user)

                    withContext(Dispatchers.Main) {
                        Toast.makeText(this@UserUpdateActivity, "Usuario actualizado", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                } else {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(this@UserUpdateActivity, "Usuario no encontrado", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }

        binding.btnBackToMain.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        binding.btnDeleteUser.setOnClickListener {
            val username = intent.getStringExtra("username")
            val intent = Intent(this, UserDeleteActivity::class.java)
            intent.putExtra("username", username)
            startActivity(intent)
        }

        binding.btnDeleteUser.setOnClickListener {
            val username = binding.etNewUsername.text.toString().trim()
            if (username.isNotEmpty()) {
                val intent = Intent(this, UserDeleteActivity::class.java)
                intent.putExtra("username", username)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Usuario no válido", Toast.LENGTH_SHORT).show()
            }
        }

    }

}