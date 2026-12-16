package com.ruben.aplicaciones_clase.CheckersGame

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.ruben.aplicaciones_clase.R
import com.ruben.aplicaciones_clase.databinding.ActivityCheckersBinding

class CheckersActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCheckersBinding
    private lateinit var tiles: List<CardView>

    private var position = 16

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCheckersBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initUI()
    }

    private fun initUI() {
        tiles = listOf(
            binding.cv00,
            binding.cv02,
            binding.cv04,
            binding.cv11,
            binding.cv13,
            binding.cv15,
            binding.cv20,
            binding.cv22,
            binding.cv24,
            binding.cv31,
            binding.cv33,
            binding.cv35,
            binding.cv40,
            binding.cv42,
            binding.cv44,
            binding.cv51,
            binding.cv53,
            binding.cv55
        )

        tiles.forEach { tile ->
            tile.setCardBackgroundColor(getColor(R.color.black))
            tile.isClickable = false
        }

        tiles[position].setCardBackgroundColor(getColor(R.color.purple_200))

        val obs1 = (0..11).random()
        tiles[obs1].setCardBackgroundColor(getColor(R.color.white))

        var obs2 = 0
        do {
            obs2 = (0..11).random()
        } while (obs2 == obs1)
        tiles[obs2].setCardBackgroundColor(getColor(R.color.white))

        tiles.forEachIndexed { index, tile ->
            tile.setOnClickListener { movePiece(index) }
        }
    }

    private fun movePiece(index: Int) {

        when (position) {
            3, 4, 9, 10, 16 -> {
                if (index == position - 2 || index == position - 3) {
                    //checkCrash(index)
                    //checkWin()
                    tiles[position].setCardBackgroundColor(getColor(R.color.black))
                    tiles[index].setCardBackgroundColor(getColor(R.color.purple_200))
                    position = index
                }
            }

            5, 11 -> {
                if (index == position - 3) {
                    //checkWin()
                    tiles[position].setCardBackgroundColor(getColor(R.color.black))
                    tiles[index].setCardBackgroundColor(getColor(R.color.purple_200))
                    position = index
                }
            }

            6, 12 -> {
                if (index == position - 3) {
                    tiles[position].setCardBackgroundColor(getColor(R.color.black))
                    tiles[index].setCardBackgroundColor(getColor(R.color.purple_200))
                    position = index
                }
            }

            else -> {
                if (index == position - 3 || index == position - 4) {
                    tiles[position].setCardBackgroundColor(getColor(R.color.black))
                    tiles[index].setCardBackgroundColor(getColor(R.color.purple_200))
                    position = index
                }

            }
        }


    }
}