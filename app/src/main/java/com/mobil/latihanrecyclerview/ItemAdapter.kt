package com.mobil.latihanrecyclerview

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.mobil.latihanrecyclerview.databinding.ItemCardBinding

class ItemAdapter(
    private val examList: List<ItemData>,
    private val onItemClicked: (ItemData) -> Unit,
    private val onSwitchToggled: (ItemData, Boolean) -> Unit,
    private val onButtonClicked: (ItemData) -> Unit
) : RecyclerView.Adapter<ItemAdapter.MyViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val binding = ItemCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MyViewHolder(binding, onItemClicked, onSwitchToggled, onButtonClicked)
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.bind(examList[position])
    }

    override fun getItemCount(): Int = examList.size

    class MyViewHolder(
        private val binding: ItemCardBinding,
        private val onItemClicked: (ItemData) -> Unit,
        private val onSwitchToggled: (ItemData, Boolean) -> Unit,
        private val onButtonClicked: (ItemData) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(examItem: ItemData) {
            binding.tvTitle.text = examItem.title
            binding.tvDesc.text = examItem.description
            binding.btnAction.text = "Aksi"

            binding.swcAction.setOnCheckedChangeListener(null)
            binding.swcAction.isChecked = examItem.isActionEnabled

            binding.swcAction.setOnCheckedChangeListener { _, isChecked ->
                examItem.isActionEnabled = isChecked
                onSwitchToggled(examItem, isChecked)
            }

            binding.btnAction.setOnClickListener {
                onButtonClicked(examItem)
            }

            binding.root.setOnClickListener {
                onItemClicked(examItem)
            }
        }
    }
}