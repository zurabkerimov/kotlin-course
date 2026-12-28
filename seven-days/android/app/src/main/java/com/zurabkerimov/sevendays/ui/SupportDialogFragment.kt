package com.zurabkerimov.sevendays.ui

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.fragment.app.Fragment
import com.zurabkerimov.sevendays.MainActivity
import com.zurabkerimov.sevendays.R
import com.zurabkerimov.sevendays.game.*
import androidx.fragment.app.DialogFragment
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class SupportDialogFragment : DialogFragment() {
    override fun onCreateDialog(savedInstanceState: Bundle?): android.app.Dialog {
        val game = (requireActivity() as MainActivity).game
        val content = android.view.LayoutInflater.from(requireContext()).inflate(R.layout.dialog_support, null)
        val energy = content.findViewById<RadioButton>(R.id.energy)
        energy.isEnabled = game.energyGain > 0
        energy.text = if (energy.isEnabled) "Energy   +${game.energyGain}" else "Energy full"
        return MaterialAlertDialogBuilder(requireContext())
            .setTitle("Allied support")
            .setMessage("Once per mission. You can still act today.")
            .setView(content)
            .setNegativeButton("Cancel", null)
            .setPositiveButton("Request") { _, _ ->
                game.support(energy.isChecked)
                (requireParentFragment() as GameFragment).render()
            }.create()
    }
}
