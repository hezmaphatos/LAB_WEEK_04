package com.example.lab_week_04

import android.content.Context
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.lifecycle.Lifecycle
import androidx.viewpager2.adapter.FragmentStateAdapter

data class Cafe(val titleRes: Int, val descRes: Int)

val TABS_FIXED = listOf(
    Cafe(R.string.starbucks_title, R.string.starbucks_desc),
    Cafe(R.string.janjijiwa_title, R.string.janjijiwa_desc),
    Cafe(R.string.kopikenangan_title, R.string.kopikenangan_desc)
)

class CafeAdapter(
    fragmentManager: FragmentManager,
    lifecycle: Lifecycle,
    private val context: Context
) : FragmentStateAdapter(fragmentManager, lifecycle) {

    override fun getItemCount(): Int = TABS_FIXED.size

    override fun createFragment(position: Int): Fragment {
        val cafe = TABS_FIXED[position]
        val desc = context.getString(cafe.descRes)
        return CafeDetailFragment.newInstance(desc)
    }
}
