package com.riseup.app

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.riseup.app.databinding.FragmentPremiumBinding
import io.github.jan.supabase.gotrue.auth
import kotlinx.coroutines.launch

class PremiumFragment : Fragment() {
    private var _binding: FragmentPremiumBinding? = null
    private val binding get() = _binding!!
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentPremiumBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onResume() {
        super.onResume()
        viewLifecycleOwner.lifecycleScope.launch {
            val user = SClient.supabase.auth.currentUserOrNull()
            if (user == null) { findNavController().navigate(R.id.loginFragment); return@launch }
            val role = ProfileRepo.getProfileRole(user.id)
            if (role != "premium") {
                Toast.makeText(requireContext(), "Premium requis", Toast.LENGTH_SHORT).show()
                findNavController().navigate(R.id.homeFragment)
            }
        }
    }
    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
