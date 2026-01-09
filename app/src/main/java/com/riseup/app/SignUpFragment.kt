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
import com.riseup.app.databinding.FragmentSignupBinding
import com.riseup.hzn.HorizonMainActivity
import io.github.jan.supabase.gotrue.auth
import io.github.jan.supabase.gotrue.providers.builtin.Email
import kotlinx.coroutines.launch

class SignUpFragment : Fragment() {
    private var _binding: FragmentSignupBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSignupBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Bouton "DÃ©jÃ  un compte ? Se connecter"
        binding.goToLoginButton.setOnClickListener {
            requireActivity().onBackPressed()
        }

        binding.signupButton.setOnClickListener {
            val email = binding.emailInput.text?.toString()?.trim().orEmpty()
            val password = binding.passwordInput.text?.toString()?.trim().orEmpty()
            val confirmPassword = binding.confirmPasswordInput.text?.toString()?.trim().orEmpty()

            if (email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(requireContext(), "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password != confirmPassword) {
                Toast.makeText(requireContext(), "Les mots de passe ne correspondent pas", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password.length < 6) {
                Toast.makeText(requireContext(), "Le mot de passe doit contenir au moins 6 caractÃ¨res", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewLifecycleOwner.lifecycleScope.launch {
                try {
                    val supabase = SClient.supabase
                    // 1) Sign-up
                    supabase.auth.signUpWith(Email) {
                        this.email = email
                        this.password = password
                    }

                    // 2) CrÃ©er un profil par dÃ©faut (role = 'free')
                    val userId = supabase.auth.currentUserOrNull()?.id
                        ?: throw IllegalStateException("User ID manquant")

                    ProfileRepo.createProfile(
                        userId = userId,
                        email = email,
                        role = "free"
                    )

                    Toast.makeText(requireContext(), "Compte crÃ©Ã© avec succÃ¨s ! Bienvenue ðŸŽ‰", Toast.LENGTH_LONG).show()

                    // âœ… CORRECTION: Lancer HorizonMainActivity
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
