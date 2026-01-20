package com.example.video_player

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Color
import android.media.MediaPlayer
import android.os.Bundle
import android.renderscript.Allocation
import android.renderscript.Element
import android.renderscript.RenderScript
import android.renderscript.ScriptIntrinsicBlur
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.SeekBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.video_player.databinding.ActivityMainBinding
import java.util.concurrent.TimeUnit

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var mediaPlayer: MediaPlayer? = null
    private lateinit var seekBar: SeekBar
    private lateinit var playPauseButton: ImageButton
    private lateinit var currentTimeTextView: TextView
    private lateinit var totalTimeTextView: TextView
    private lateinit var albumArtImageView: ImageView
    private lateinit var backgroundImageView: ImageView
    private lateinit var favoriteButton: ImageButton
    private lateinit var shuffleButton: ImageButton
    private lateinit var repeatButton: ImageButton
    private var isPlaying = false
    private var isFavorite = false
    private var isShuffleOn = false
    private var isRepeatOn = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Edge-to-edge
        window.decorView.systemUiVisibility = (
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                )
        window.statusBarColor = Color.TRANSPARENT

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Referencias
        seekBar = binding.seekBar
        playPauseButton = binding.playPauseButton
        currentTimeTextView = binding.currentTimeTextView
        totalTimeTextView = binding.totalTimeTextView
        albumArtImageView = binding.albumArtImageView
        backgroundImageView = binding.backgroundImageView
        favoriteButton = binding.favoriteButton
        shuffleButton = binding.shuffleButton
        repeatButton = binding.repeatButton

        // Obtener datos de la canción si vienen del intent
        val songTitle = intent.getStringExtra("song_title")
        val songArtist = intent.getStringExtra("song_artist")

        if (songTitle != null) {
            binding.titleTextView.text = songTitle
        }
        if (songArtist != null) {
            binding.artistTextView.text = songArtist
        }

        // Aplicar blur al fondo
        setupBlurredBackground()

        // Inicializar MediaPlayer
        mediaPlayer = MediaPlayer.create(this, R.raw.torrijas)

        // Configurar duración
        seekBar.max = mediaPlayer?.duration ?: 0
        totalTimeTextView.text = formatTime(mediaPlayer?.duration ?: 0)

        // Configurar botones
        setupButtons()

        // Configurar SeekBar
        setupSeekBar()

        // Listener de finalización
        mediaPlayer?.setOnCompletionListener {
            onSongComplete()
        }

        // Iniciar reproducción automática
        playAudio()

        // Actualizar SeekBar
        updateSeekBar()

        // Animación de entrada
        animateEntry()
    }

    private fun setupBlurredBackground() {
        // BLUR DESACTIVADO TEMPORALMENTE - causaba lentitud extrema
        // Fondo oscuro simple y rápido
        backgroundImageView.setBackgroundColor(Color.parseColor("#1a1a1a"))
    }

    @Suppress("DEPRECATION")
    private fun blurBitmap(bitmap: Bitmap, radius: Float): Bitmap {
        val outBitmap = Bitmap.createBitmap(bitmap.width, bitmap.height, Bitmap.Config.ARGB_8888)

        val rs = RenderScript.create(this)
        val blurScript = ScriptIntrinsicBlur.create(rs, Element.U8_4(rs))
        val allIn = Allocation.createFromBitmap(rs, bitmap)
        val allOut = Allocation.createFromBitmap(rs, outBitmap)

        blurScript.setRadius(radius)
        blurScript.setInput(allIn)
        blurScript.forEach(allOut)

        allOut.copyTo(outBitmap)

        rs.destroy()
        return outBitmap
    }

    private fun setupButtons() {
        // Play/Pause
        playPauseButton.setOnClickListener {
            if (isPlaying) {
                pauseAudio()
            } else {
                playAudio()
            }
        }

        // Anterior
        binding.previousButton.setOnClickListener {
            mediaPlayer?.seekTo(0)
            seekBar.progress = 0
            animateButton(it)
        }

        // Siguiente
        binding.nextButton.setOnClickListener {
            mediaPlayer?.seekTo(0)
            seekBar.progress = 0
            animateButton(it)
        }

        // Favorito
        favoriteButton.setOnClickListener {
            isFavorite = !isFavorite
            updateFavoriteButton()
            animateButton(it)
        }

        // Shuffle
        shuffleButton.setOnClickListener {
            isShuffleOn = !isShuffleOn
            updateShuffleButton()
            animateButton(it)
        }

        // Repeat
        repeatButton.setOnClickListener {
            isRepeatOn = !isRepeatOn
            updateRepeatButton()
            animateButton(it)
        }

        // Atrás - volver a la pantalla anterior
        binding.backButton.setOnClickListener {
            finish()
        }

        // Botón de más opciones - abrir playlist
        binding.moreButton.setOnClickListener {
            val intent = Intent(this, PlaylistActivity::class.java)
            startActivity(intent)
        }
    }

    private fun setupSeekBar() {
        seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                if (fromUser) {
                    mediaPlayer?.seekTo(progress)
                    currentTimeTextView.text = formatTime(progress)
                }
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })
    }

    private fun playAudio() {
        mediaPlayer?.start()
        isPlaying = true
        playPauseButton.setImageResource(R.drawable.ic_pause)
        animateButton(playPauseButton)
    }

    private fun pauseAudio() {
        mediaPlayer?.pause()
        isPlaying = false
        playPauseButton.setImageResource(R.drawable.ic_play)
        animateButton(playPauseButton)
    }

    private fun onSongComplete() {
        if (isRepeatOn) {
            mediaPlayer?.seekTo(0)
            mediaPlayer?.start()
        } else {
            isPlaying = false
            playPauseButton.setImageResource(R.drawable.ic_play)
            seekBar.progress = 0
            currentTimeTextView.text = formatTime(0)
        }
    }

    private fun updateFavoriteButton() {
        if (isFavorite) {
            favoriteButton.setImageResource(R.drawable.ic_favorite_filled)
            favoriteButton.setColorFilter(Color.parseColor("#FF5500"))
        } else {
            favoriteButton.setImageResource(R.drawable.ic_favorite_border)
            favoriteButton.setColorFilter(Color.parseColor("#CCCCCC"))
        }
    }

    private fun updateShuffleButton() {
        if (isShuffleOn) {
            shuffleButton.setColorFilter(Color.parseColor("#FF5500"))
        } else {
            shuffleButton.setColorFilter(Color.parseColor("#CCCCCC"))
        }
    }

    private fun updateRepeatButton() {
        if (isRepeatOn) {
            repeatButton.setColorFilter(Color.parseColor("#FF5500"))
        } else {
            repeatButton.setColorFilter(Color.parseColor("#CCCCCC"))
        }
    }

    private fun animateButton(view: View) {
        view.animate()
            .scaleX(0.85f)
            .scaleY(0.85f)
            .setDuration(100)
            .withEndAction {
                view.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(100)
                    .start()
            }
            .start()
    }

    private fun updateSeekBar() {
        seekBar.progress = mediaPlayer?.currentPosition ?: 0
        currentTimeTextView.text = formatTime(mediaPlayer?.currentPosition ?: 0)

        if (isPlaying) {
            binding.root.postDelayed({ updateSeekBar() }, 100)
        }
    }

    private fun formatTime(milliseconds: Int): String {
        val minutes = TimeUnit.MILLISECONDS.toMinutes(milliseconds.toLong())
        val seconds = TimeUnit.MILLISECONDS.toSeconds(milliseconds.toLong()) -
                TimeUnit.MINUTES.toSeconds(minutes)
        return String.format("%d:%02d", minutes, seconds)
    }

    private fun animateEntry() {
        // Animar imagen del álbum
        binding.albumArtCard.alpha = 0f
        binding.albumArtCard.scaleX = 0.8f
        binding.albumArtCard.scaleY = 0.8f
        binding.albumArtCard.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(600)
            .start()

        // Animar información
        binding.songInfoLayout.alpha = 0f
        binding.songInfoLayout.animate()
            .alpha(1f)
            .setDuration(600)
            .setStartDelay(200)
            .start()

        // Animar controles
        binding.controlsLayout.alpha = 0f
        binding.controlsLayout.translationY = 50f
        binding.controlsLayout.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(600)
            .setStartDelay(400)
            .start()
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaPlayer?.release()
        mediaPlayer = null
    }

    override fun onPause() {
        super.onPause()
        if (isPlaying) {
            pauseAudio()
        }
    }
}