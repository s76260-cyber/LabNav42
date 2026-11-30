package com.example.labnav42

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.labnav42.databinding.FragmentPageBinding

class PageFragment : Fragment(), BottomNavHost {
    private var _binding: FragmentPageBinding? = null
    private val binding get() = _binding!!
    override val selectedNavItem: Int
        get() = requireArguments().getInt("NAV_ID")
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,

        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPageBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val title = requireArguments().getString("TITLE") ?: "Untitled"
        binding.tvPage.text = "This is the $title page"
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
    companion object {
        fun newInstance(title: String, navId: Int): PageFragment {
            return PageFragment().apply {
                arguments = Bundle().apply {
                    putString("TITLE", title)
                    putInt("NAV_ID", navId)
                }
            }
        }
    }
}
