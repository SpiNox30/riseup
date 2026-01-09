package com.riseup.app

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.riseup.app.databinding.FragmentHomeBinding
import io.github.jan.supabase.gotrue.auth
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Charger le mode de l'utilisateur (free/premium)
        loadUserMode()

        // Navigation vers Premium
        binding.openPremiumButton.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_premium)
        }

        // Navigation vers Free
        binding.openFreeButton.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_free)
        }

        // Navigation vers Offres
        binding.openOffersButton.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_offers)
        }
    }

    /**
     * Charge le mode de l'utilisateur depuis Supabase et l'affiche
     */
    private fun loadUserMode() {
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val userId = SClient.supabase.auth.currentUserOrNull()?.id
                
                if (userId == null) {
                    binding.userModeText.text = "Non connecté"
                    return@launch
                }

                val role = ProfileRepo.getProfileRole(userId)
                binding.userModeText.text = when (role) {
                    "premium" -> "Compte Premium ⭐"
                    else -> "Compte Free"
                }
            } catch (e: Exception) {
                binding.userModeText.text = "Compte Free"
                Toast.makeText(
                    requireContext(),
                    "Erreur de chargement: ${e.localizedMessage}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
