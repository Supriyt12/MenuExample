package id.ac.polbeng.supriyanto.menuexample

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import id.ac.polbeng.supriyanto.menuexample.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set Toolbar sebagai ActionBar
        setSupportActionBar(binding.myToolbar)
        supportActionBar?.title = "Menu Example"
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        val message = when (item.itemId) {
            R.id.menuFile -> "File menu"
            R.id.menuEdit -> "Edit menu"
            R.id.menuHelp -> "Help menu"
            R.id.menuExit -> "Exit"
            else -> null
        }
        message?.let {
            Snackbar.make(binding.rootLayout, it, Snackbar.LENGTH_SHORT).show()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
