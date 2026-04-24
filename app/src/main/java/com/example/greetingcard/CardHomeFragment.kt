package com.example.greetingcard

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.greetingcard.databinding.FragmentCardHomeBinding
import com.example.greetingcard.ui.home.CardHomeViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class CardHomeFragment : Fragment() {

    private var _binding: FragmentCardHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: CardHomeViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FragmentCardHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        if (savedInstanceState == null) {
            viewLifecycleOwner.lifecycleScope.launch {
                viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                    val draft = viewModel.loadDraftOnce()
                    binding.recipientInput.setText(
                        draft?.recipientName?.takeIf { it.isNotBlank() }
                            ?: getString(R.string.default_user_name),
                    )
                    binding.messageInput.setText(draft?.message.orEmpty())
                }
            }
        }
        binding.previewButton.setOnClickListener {
            val name = binding.recipientInput.text?.toString().orEmpty().trim()
            val message = binding.messageInput.text?.toString().orEmpty().trim()
            viewModel.saveDraft(name, message) { draftRowId ->
                val broadcast = Intent(requireContext(), DraftSavedReceiver::class.java).apply {
                    putExtra(DraftSavedReceiver.EXTRA_DRAFT_ROW_ID, draftRowId)
                }
                Log.w(DraftSavedReceiver.LOG_TAG, "sendBroadcast: draftRowId=$draftRowId")
                // Application context: avoids tying delivery to a short-lived Activity context.
                requireContext().applicationContext.sendBroadcast(broadcast)
                startActivity(CardPreviewActivity.createIntent(requireContext(), name, message))
            }
        }
        binding.openSampleLinkButton.setOnClickListener {
            val uri = Uri.parse(getString(R.string.sample_link_url))
            val intent = Intent(Intent.ACTION_VIEW, uri)
            if (intent.resolveActivity(requireContext().packageManager) != null) {
                startActivity(intent)
            } else {
                Toast.makeText(
                    requireContext(),
                    R.string.open_link_no_app,
                    Toast.LENGTH_SHORT,
                ).show()
            }
        }
        binding.startServiceDemoButton.setOnClickListener {
            requireContext().startService(
                Intent(requireContext(), GreetingCardService::class.java)
                    .setAction(GreetingCardService.ACTION_PROCESS),
            )
        }
    }

    override fun onDestroyView() {
        _binding = null
        super.onDestroyView()
    }
}
