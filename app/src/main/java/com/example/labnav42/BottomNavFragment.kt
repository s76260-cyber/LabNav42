package com.example.labnav42

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.labnav42.databinding.FragmentBottomNavBinding

class BottomNavFragment : Fragment() {
    private var _binding: FragmentBottomNavBinding? = null
    private val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBottomNavBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
// The PAGE that contains this Fragment says which item is selected
        val host = parentFragment as BottomNavHost
// The ACTIVITY is the one that can switch pages
        val navigator = requireActivity() as PageNavigator
        binding.bottomNav.selectedItemId = host.selectedNavItem
        binding.bottomNav.setOnItemSelectedListener { item ->
            if (item.itemId != host.selectedNavItem) {
                navigator.navigateTo(item.itemId)
            }
            true
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
