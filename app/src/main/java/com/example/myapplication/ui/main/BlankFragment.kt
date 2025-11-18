package com.example.myapplication.ui.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.myapplication.R
import com.example.myapplication.data.Serial
import com.example.myapplication.data.local.Pref
import com.example.myapplication.ui.main.adapter.SerialAdapter
import com.example.myapplication.databinding.FragmentBlankBinding

class BlankFragment : Fragment() {
    private lateinit var binding: FragmentBlankBinding
    private lateinit var adapter: SerialAdapter
    private lateinit var pref: Pref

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

        pref = Pref(requireContext())

        if (!pref.isOnboardingShown()) {
            findNavController().navigate(R.id.action_onBoardFragment_to_blankFragment)
            return
        }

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
                image = "https://www.bing.com/images/search?view=detailV2&ccid=wKjctBn6&id=965E73B0E0E298DC3DC3D228948BDD5A43213869&thid=OIP.wKjctBn6vLuUGXYFmGXfJgHaKe&mediaurl=https%3a%2f%2fstatic.wikia.nocookie.net%2finternational-entertainment-project%2fimages%2f2%2f27%2fThe_Garfield_Movie_-_poster_(Russian%252C_Red_Head_Sound).jpg%2frevision%2flatest%2fscale-to-width-down%2f1200%3fcb%3d20240713063403&exph=1697&expw=1200&q=%d0%b3%d0%b0%d1%80%d1%84%d0%b8%d0%bb%d0%b4+%d0%bc%d1%83%d0%bb%d1%8c%d1%82&FORM=IRPRST&ck=BF3882A4D8473DB3145C93FAFFBE8B3D&selectedIndex=17&itb=0",
                episode = "S1.E5",
                date = "03.06.2024"
            )
        )
        serialList.add(
            Serial(
                name = "mult",
                image = "https://www.bing.com/images/search?FORM=IARRTH&q=the+super+mario+bros.+movie&id=OSK.z_cVst8wu6NJx2fT4KLrXY8KBhk9ksnM7CzCgaPQJoU",
                episode = "Фильм",
                date = "2024"
            )
        )
        serialList.add(
            Serial(
                name = "Симпсоны",
image = "https://m.media-amazon.com/images/M/MV5BYjFkMTlkYWUtZWFhNy00M2FmLThiOTYtYTRiYjVlZWYxNmJkXkEyXkFqcGdeQXVyNTAyODkwOQ@@._V1_FMjpg_UX1000_.jpg",                episode = "S35.E18",
                date = "19.05.2024"
            )
        )
        serialList.add(
            Serial(
                name = "Рик и Морти",
                image = "https://kinogo.cc/uploads/posts/2021-06/1624287481_600x900.jpg",
                episode = "S7.E10",
                date = "17.12.2023"
            )
        )
        serialList.add(
            Serial(
name = "mult",                image = "https://i.imgur.com/9nBvO7B.png",
                episode = "S22.E15",
                date = "17.04.2024"
            )
        )
        serialList.add(
            Serial(
                image = "https://www.bing.com/images/search?view=detailV2&ccid=of8hor5I&id=00AA70BCE0E4BCCE8677F9007493DEC115912F70&thid=OIP.of8hor5IkCFZTuBrJM7k2gAAAA&mediaurl=https%3a%2f%2fstatic.hdrezka.ac%2fi%2f2023%2f7%2f4%2fjd71d1581ab24ey58h54e.jpg&exph=472&expw=354&q=%d1%84%d1%83%d1%82%d1%83%d1%80%d0%b0%d0%bc%d0%b0+%d0%bc%d1%83%d0%bb%d1%8c%d1%82&FORM=IRPRST&ck=315098180AD8880753D5FAA201C50C50&selectedIndex=5&itb=0",
                name = "mult",
                episode = "S11.E10",
                date = "25.09.2023"
            )
        )
        serialList.add(
            Serial(
                image = "https://www.bing.com/images/search?view=detailV2&ccid=iLgaKM%2fv&id=244D14940A41A94185D19813E0E47A370920A5F3&thid=OIP.iLgaKM_vOqN-A9hs9HVO_QHaK4&mediaurl=https%3a%2f%2fanimaunt.org%2fuploads%2fposts%2f2023-09%2f1694491590_amerikanskiy-papasha-20-sezon.jpg&exph=2162&expw=1471&q=%d0%b0%d0%bc%d0%b5%d1%80%d0%b8%d0%ba%d0%b0%d0%bd%d1%81%d0%ba%d0%b8%d0%b9+%d0%bf%d0%b0%d0%bf%d0%b0%d1%88%d0%b0+%d0%bc%d1%83%d0%bb%d1%8c%d1%82&FORM=IRPRST&ck=23B2AE6E0E594054A6352E01E4C149F2&selectedIndex=5&itb=0",
                name = "mult",
                episode = "S19.E22",
                date = "18.12.2023"
            )
        )
    }
}
