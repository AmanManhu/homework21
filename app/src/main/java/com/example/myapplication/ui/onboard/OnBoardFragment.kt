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
import androidx.navigation.NavOptions
import com.example.myapplication.data.local.Pref

class OnBoardFragment : Fragment() {
private lateinit var binding: FragmentOnBoardBinding
private lateinit var adapter: OnBoardAdapter
private lateinit var pref: Pref
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentOnBoardBinding.inflate(layoutInflater,container,false)
return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        pref = Pref(requireContext())
        adapter = OnBoardAdapter(getOnBoardList(), ::onStart1,::skip)

        binding.vpNotes.adapter = adapter
    }

    private fun onStart1(){
        pref.saveOnboardingState(true)
        val navOptions = NavOptions.Builder()
            .setPopUpTo(R.id.onBoardFragment, true)
            .build()
        findNavController().navigate(R.id.blankFragment, null, navOptions)
    }

    private fun skip(position: Int){
        binding.vpNotes.currentItem = position+1;
    }

    fun getOnBoardList(): List<OnBoardModel>{
        return listOf(
            OnBoardModel( "Удобство", "Создавайте заметки в два клика! Записывайте мысли, идеи и важные задачи мгновенно.",R.raw.man_with_task_list,),
            OnBoardModel( "Организация", "Организуйте заметки по папкам и тегам. Легко находите нужную информацию в любое время.",R.raw.paper_nones,),
            OnBoardModel( "Синхронизация", "Синхронизация на всех устройствах. Доступ к записям в любое время и в любом месте.",R.raw.sinxronozation,),
        )
    }
}