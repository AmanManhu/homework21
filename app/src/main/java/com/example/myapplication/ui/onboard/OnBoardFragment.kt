package com.example.myapplication.ui.onboard

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.myapplication.R
import com.example.myapplication.data.OnBoardModel
import com.example.myapplication.databinding.FragmentOnBoardBinding
import com.example.myapplication.ui.onboard.apadter.OnBoardAdapter
import java.text.FieldPosition

class OnBoardFragment : Fragment() {
private lateinit var binding: FragmentOnBoardBinding
private lateinit var adapter: OnBoardAdapter
private val git = "hello"
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentOnBoardBinding.inflate(layoutInflater,container,false)
return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = OnBoardAdapter(getOnBoardList(), ::onStart1,::skip)

        binding.vpNotes.adapter = adapter
    }

    private fun onStart1(){
        findNavController().navigate(R.id.blankFragment)
    }
    private fun skip(position: Int){
        binding.vpNotes.currentItem  = position + 1;
    }


    fun getOnBoardList(): List<OnBoardModel>{
        return listOf(
            OnBoardModel(title = "Удобство", podrobnee = "Создавайте заметки в два клика! Записывайте мысли, идеи и важные задачи мгновенно."),
        OnBoardModel(title = "Организация", podrobnee = "Организуйте заметки по папкам и тегам. Легко находите нужную информацию в любое время."),
            OnBoardModel(title = "Синхронизация", podrobnee = "Синхронизация на всех устройствах. Доступ к записям в любое время и в любом месте."),

            )
    }
}