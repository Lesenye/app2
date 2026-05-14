package com.example.app2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.app2.ui.theme.App2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        private val itemNames = mutableListOf("T-Shirts and pants", "Toothbrush", "Shoes", "Passport")
        private val categories = mutableListOf("Clothing", "Toiletries", "Clothing", "Documents")
        private val quantities = mutableListOf(5, 1, 2, 1)
        private val comments = mutableListOf("Comfortable for travel", "Essential for hygiene", "Walking and smart casual", "Don't forget this!")

        private lateinit var mainScreen: LinearLayout
        private lateinit var addItemScreen: ScrollView
        private lateinit var viewListScreen: LinearLayout
        private lateinit var tvPackingList: TextView
        private lateinit var etItemName: EditText
        private lateinit var etCategory: EditText
        private lateinit var etQuantity: EditText
        private lateinit var etComments: EditText

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            val root = FrameLayout(this)
            mainScreen = createMain()
            addItemScreen = createAdd()
            viewListScreen = createView()
            root.addView(mainScreen)
            root.addView(addItemScreen)
            root.addView(viewListScreen)
            setContentView(root)
        }

        private fun createMain() = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER
            addView(Button(context).apply { text = "Add Item"; setOnClickListener { show(addItemScreen) } })
            addView(Button(context).apply { text = "View List"; setOnClickListener { show(viewListScreen); display(false) } })
            addView(Button(context).apply { text = "Exit"; setOnClickListener { finish() } })
        }

        private fun createAdd() = ScrollView(this).apply {
            visibility = View.GONE
            val layout = LinearLayout(context).apply { orientation = LinearLayout.VERTICAL }
            etItemName = EditText(context).apply { hint = "Name" }; layout.addView(etItemName)
            etCategory = EditText(context).apply { hint = "Category" }; layout.addView(etCategory)
            etQuantity = EditText(context).apply { hint = "Quantity"; inputType = 2 }; layout.addView(etQuantity)
            etComments = EditText(context).apply { hint = "Comment" }; layout.addView(etComments)
            layout.addView(Button(context).apply { text = "Save"; setOnClickListener { save() } })
            layout.addView(Button(context).apply { text = "Back"; setOnClickListener { show(mainScreen) } })
            addView(layout)
        }

        private fun createView() = LinearLayout(this).apply {
            visibility = View.GONE; orientation = LinearLayout.VERTICAL
            tvPackingList = TextView(context)
            addView(tvPackingList)
            addView(Button(context).apply { text = "Show All"; setOnClickListener { display(false) } })
            addView(Button(context).apply { text = "Qty >= 2"; setOnClickListener { display(true) } })
            addView(Button(context).apply { text = "Back"; setOnClickListener { show(mainScreen) } })
        }

        private fun save() {
            if (etItemName.text.isBlank()) return
            itemNames.add(etItemName.text.toString())
            categories.add(etCategory.text.toString())
            quantities.add(etQuantity.text.toString().toIntOrNull() ?: 1)
            comments.add(etComments.text.toString())
            Toast.makeText(this, "Added!", Toast.LENGTH_SHORT).show()
            show(mainScreen)
        }

        private fun display(filter: Boolean) {
            val sb = StringBuilder()
            for (i in itemNames.indices) {
                if (!filter || quantities[i] >= 2) {
                    sb.append("${itemNames[i]} - Qty: ${quantities[i]}\n")
                }
            }
            tvPackingList.text = sb.toString()
        }

        private fun show(view: View) {
            mainScreen.visibility = if (view == mainScreen) View.VISIBLE else View.GONE
            addItemScreen.visibility = if (view == addItemScreen) View.VISIBLE else View.GONE
            viewListScreen.visibility = if (view == viewListScreen) View.VISIBLE else View.GONE
        }
    }
        }
    }
}
}
}
}
