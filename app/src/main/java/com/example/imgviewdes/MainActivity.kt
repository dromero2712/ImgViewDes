package com.example.tuapp

import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.imgviewdes.R

class MainActivity : AppCompatActivity() {

    private lateinit var imageView: ImageView
    private lateinit var nameEditText: EditText
    private lateinit var descriptionEditText: EditText
    private lateinit var savedItemsLayout: LinearLayout

    private var selectedImageUri: Uri? = null
    private val savedItems = mutableListOf<Triple<Uri, String, String>>()

    companion object {
        const val IMAGE_PICK_CODE = 1000
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        imageView = findViewById(R.id.imageView)
        nameEditText = findViewById(R.id.nameEditText)
        descriptionEditText = findViewById(R.id.descriptionEditText)
        savedItemsLayout = findViewById(R.id.savedItemsLayout)

        findViewById<Button>(R.id.selectImageButton).setOnClickListener {
            pickImageFromGallery()
        }

        findViewById<Button>(R.id.saveButton).setOnClickListener {
            saveItem()
        }

        findViewById<Button>(R.id.showButton).setOnClickListener {
            showSavedItems()
        }

        findViewById<Button>(R.id.clearButton).setOnClickListener {
            clearSavedItems()
        }
    }

    private fun pickImageFromGallery() {
        val intent = Intent(Intent.ACTION_PICK)
        intent.type = "image/*"
        startActivityForResult(intent, IMAGE_PICK_CODE)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == IMAGE_PICK_CODE && resultCode == Activity.RESULT_OK) {
            selectedImageUri = data?.data
            imageView.setImageURI(selectedImageUri)
        }
    }

    private fun saveItem() {
        val name = nameEditText.text.toString()
        val description = descriptionEditText.text.toString()

        if (selectedImageUri != null && name.isNotBlank() && description.isNotBlank()) {
            savedItems.add(Triple(selectedImageUri!!, name, description))
            Toast.makeText(this, "Guardado correctamente", Toast.LENGTH_SHORT).show()
            nameEditText.text.clear()
            descriptionEditText.text.clear()
            imageView.setImageResource(0)
            selectedImageUri = null
        } else {
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showSavedItems() {
        savedItemsLayout.removeAllViews()
        for ((uri, name, description) in savedItems) {
            val itemLayout = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(0, 16, 0, 16)
            }

            val img = ImageView(this).apply {
                setImageURI(uri)
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    400
                )
                scaleType = ImageView.ScaleType.CENTER_CROP
            }

            val nameText = TextView(this).apply {
                text = "Nombre: $name"
            }

            val descText = TextView(this).apply {
                text = "Descripción: $description"
            }

            itemLayout.addView(img)
            itemLayout.addView(nameText)
            itemLayout.addView(descText)
            savedItemsLayout.addView(itemLayout)
        }
    }

    private fun clearSavedItems() {
        savedItems.clear()
        savedItemsLayout.removeAllViews()
        Toast.makeText(this, "Todo ha sido limpiado", Toast.LENGTH_SHORT).show()
    }
}