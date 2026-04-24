package com.example.greetingcard

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.greetingcard.databinding.FragmentCardPreviewBinding
import com.example.greetingcard.ui.preview.CardPreviewViewModel
import com.example.greetingcard.ui.preview.PreviewQuoteUiState
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class CardPreviewFragment : Fragment() {

    private var _binding: FragmentCardPreviewBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CardPreviewViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FragmentCardPreviewBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val recipientName =
            arguments?.getString(ARG_RECIPIENT_NAME)?.takeIf { it.isNotBlank() }
                ?: getString(R.string.default_user_name)
        val message =
            arguments?.getString(ARG_MESSAGE)?.takeIf { it.isNotBlank() }

        binding.greetingText.text = getString(R.string.greeting_message, recipientName)
        binding.messageText.text = message.orEmpty()
        binding.messageText.isVisible = !message.isNullOrBlank()

        binding.shareButton.setOnClickListener {
            val greetingLine = getString(R.string.greeting_message, recipientName)
            val shareText = if (message.isNullOrBlank()) {
                greetingLine
            } else {
                "$greetingLine\n\n$message"
            }
            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, shareText)
                putExtra(Intent.EXTRA_SUBJECT, getString(R.string.share_subject))
            }
            startActivity(
                Intent.createChooser(sendIntent, getString(R.string.share_chooser_title)),
            )
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    when (state) {
                        is PreviewQuoteUiState.Loading -> {
                            binding.quoteLoading.isVisible = true
                            binding.quoteText.isVisible = false
                            binding.quoteError.isVisible = false
                        }
                        is PreviewQuoteUiState.Success -> {
                            binding.quoteLoading.isVisible = false
                            binding.quoteText.text = state.text
                            binding.quoteText.isVisible = true
                            binding.quoteError.isVisible = false
                        }
                        is PreviewQuoteUiState.Error -> {
                            binding.quoteLoading.isVisible = false
                            binding.quoteText.isVisible = false
                            binding.quoteError.text = state.message
                            binding.quoteError.isVisible = true
                        }
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }

    companion object {
        private const val ARG_RECIPIENT_NAME = "recipient_name"
        private const val ARG_MESSAGE = "message"

        fun newInstance(recipientName: String, message: String): CardPreviewFragment =
            CardPreviewFragment().apply {
                arguments = bundleOf(
                    ARG_RECIPIENT_NAME to recipientName,
                    ARG_MESSAGE to message,
                )
            }
    }
}
