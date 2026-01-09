package com.riseup.app

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.riseup.app.databinding.FragmentSettingsBinding
import io.github.jan.supabase.gotrue.auth      // <— indispensable pour .auth
import kotlinx.coroutines.launch

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Exemple: bouton "Se déconnecter"
        binding.logoutButton.setOnClickListener {
            viewLifecycleOwner.lifecycleScope.launch {
                try {
                    // Déconnexion Supabase
                    SClient.supabase.auth.signOut()

                    // Nettoyage d’un éventuel flag local
                    requireContext()
                        .getSharedPreferences("riseup_prefs", Context.MODE_PRIVATE)
                        .edit()
                        .putBoolean("logged_in", false)
                        .apply()

                    Toast.makeText(requireContext(), "Déconnecté ✅", Toast.LENGTH_SHORT).show()

                    // Ici, fais ta nav vers l'écran de login si tu veux
                    // findNavController().navigate(R.id.action_settings_to_login)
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
