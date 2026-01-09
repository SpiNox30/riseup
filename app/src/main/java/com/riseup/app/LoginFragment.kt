package com.riseup.app

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.riseup.app.databinding.FragmentLoginBinding
import com.riseup.hzn.HorizonMainActivity
import io.github.jan.supabase.gotrue.auth
import io.github.jan.supabase.gotrue.providers.builtin.Email
import kotlinx.coroutines.launch

class LoginFragment : Fragment() {
    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Bouton "Pas de compte ? S'inscrire"
        binding.goToSignupButton.setOnClickListener {
            findNavController().navigate(R.id.action_login_to_signup)
        }

        binding.loginButton.setOnClickListener {
            val email = binding.emailInput.text?.toString()?.trim().orEmpty()
            val password = binding.passwordInput.text?.toString()?.trim().orEmpty()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "Email / mot de passe manquant", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewLifecycleOwner.lifecycleScope.launch {
                try {
                    val supabase = SClient.supabase
                    // 1) Sign-in
                    supabase.auth.signInWith(Email) {
                        this.email = email
                        this.password = password
                    }
                    // 2) Récupérer l'utilisateur courant
                    val userId = supabase.auth.currentUserOrNull()?.id
                        ?: throw IllegalStateException("User ID manquant")

                    val role = ProfileRepo.getProfileRole(userId)

                    if (role != "premium") {
                        Toast.makeText(requireContext(), "Connecté en Free 🔓", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(requireContext(), "Connecté en Premium ✨", Toast.LENGTH_SHORT).show()
                    }

                    // ✅ CORRECTION: Lancer HorizonMainActivity au lieu de naviguer vers Home
                    val intent = Intent(requireContext(), HorizonMainActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    requireActivity().finish()

                } catch (e: Exception) {
                    Toast.makeText(requireContext(), "Erreur: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
