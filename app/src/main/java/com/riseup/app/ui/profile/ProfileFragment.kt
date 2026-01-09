package com.riseup.app.ui.profile

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.riseup.app.MainActivity
import com.riseup.app.R
import com.riseup.app.SClient
import io.github.jan.supabase.gotrue.auth
import kotlinx.coroutines.launch

class ProfileFragment : Fragment() {
    
    private lateinit var tvUserEmail: TextView
    private lateinit var tvUserPlan: TextView
    private lateinit var cardUpgrade: LinearLayout
    private lateinit var btnUpgrade: Button
    private lateinit var btnLogout: Button
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_profile, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        tvUserEmail = view.findViewById(R.id.tvUserEmail)
        tvUserPlan = view.findViewById(R.id.tvUserPlan)
        cardUpgrade = view.findViewById(R.id.cardUpgrade)
        btnUpgrade = view.findViewById(R.id.btnUpgrade)
        btnLogout = view.findViewById(R.id.btnLogout)
        
        loadUserInfo()
        setupClickListeners()
    }
    
    private fun loadUserInfo() {
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val user = SClient.supabase.auth.currentUserOrNull()
                
                if (user != null) {
                    tvUserEmail.text = user.email ?: "Email non disponible"
                    tvUserPlan.text = "Free" // TODO: récupérer le plan réel depuis la BDD
                    cardUpgrade.visibility = View.VISIBLE
                } else {
                    tvUserEmail.text = "Non connecté"
                    tvUserPlan.text = "Mode démo"
                    cardUpgrade.visibility = View.GONE
                }
            } catch (e: Exception) {
                tvUserEmail.text = "Erreur de chargement"
                tvUserPlan.text = "Mode hors ligne"
                cardUpgrade.visibility = View.GONE
            }
        }
    }
    
    private fun setupClickListeners() {
        btnUpgrade.setOnClickListener {
            Toast.makeText(requireContext(), "✨ Fonctionnalité Upgrade à venir", Toast.LENGTH_SHORT).show()
        }
        
        btnLogout.setOnClickListener {
            viewLifecycleOwner.lifecycleScope.launch {
                try {
                    SClient.supabase.auth.signOut()
                    Toast.makeText(requireContext(), "👋 Déconnexion réussie", Toast.LENGTH_SHORT).show()
                    
                    // Retour à MainActivity (écran de connexion)
                    val intent = Intent(requireContext(), MainActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    requireActivity().finish()
                } catch (e: Exception) {
                    Toast.makeText(requireContext(), "❌ Erreur lors de la déconnexion", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
