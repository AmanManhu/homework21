package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.myapplication.databinding.FragmentBlankBinding

class BlankFragment : Fragment() {
    private lateinit var binding: FragmentBlankBinding
    private lateinit var adapter: SerialAdapter

    private var serialList = arrayListOf<Serial>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentBlankBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        loadData()
        adapter = SerialAdapter(serialList, onlclick = { serial ->
            val action = BlankFragmentDirections.actionBlankFragmentToDetailFragment(serial)

            findNavController().navigate(action)
        })

        binding.recyclerViewFilms.adapter = adapter
    }
    private fun loadData() {
        serialList.add(
            Serial(
                name = "Гарфилд",
                image = "https://i.imgur.com/Yg4G5k6.png",
                episode = "S1.E5",
                date = "03.06.2024"
            )
        )
        serialList.add(
            Serial(
                name = "Марио",
                image = "https://i.imgur.com/j4W5f6C.png",
                episode = "Фильм",
                date = "2024"
            )
        )
        serialList.add(
            Serial(
                name = "Симпсоны",
                image = "https://i.imgur.com/p63ySjV.png",
                episode = "S35.E18",
                date = "19.05.2024"
            )
        )
        serialList.add(
            Serial(
                name = "Рик и Морти",
                image = "https://i.imgur.com/4z3iT3e.png",
                episode = "S7.E10",
                date = "17.12.2023"
            )
        )
        serialList.add(
            Serial(
                name = "Гриффины",
                image = "https://i.imgur.com/9nBvO7B.png",
                episode = "S22.E15",
                date = "17.04.2024"
            )
        )
        serialList.add(
            Serial(
                name = "Футурама",
                image = "https://i.imgur.com/UfJ2i4o.png",
                episode = "S11.E10",
                date = "25.09.2023"
            )
        )
        serialList.add(
            Serial(
                name = "Американский папаша!",
                image = "https://i.imgur.com/c6i2sY7.png",
                episode = "S19.E22",
                date = "18.12.2023"
            )
        )
    }
}
