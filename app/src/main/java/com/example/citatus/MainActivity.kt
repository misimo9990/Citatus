package com.example.citatus

import android.os.Bundle
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.MenuProvider
import androidx.core.view.isVisible
import androidx.navigation.fragment.NavHostFragment
import com.example.citatus.databinding.ActivityMainBinding
import androidx.appcompat.widget.SearchView
import com.example.citatus.viewmodel.ListCitasViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val toggle = ActionBarDrawerToggle(
            this, binding.drawerLayout, binding.toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )

        setSupportActionBar(binding.toolbar)
        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.loginFragment, R.id.splashFragment, R.id.registerFragment, R.id.recoverPasswordFragment -> {
                    binding.bottomNavigation.isVisible = false
                    binding.appBarLayout.isVisible = false
                }
                else -> {
                    binding.bottomNavigation.isVisible = true
                    binding.appBarLayout.isVisible = true
                }
            }
        }

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.bnm_home -> {
                    navController.navigate(R.id.homeFragment)
                    true
                }
                R.id.bnm_dashboard -> {
                    navController.navigate(R.id.contactFragment)
                    true
                }
                R.id.bnm_list -> {
                    navController.navigate(R.id.preferencesFragment)
                    true
                }
                else -> false
            }
        }

        binding.navigationView.setNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.drawer_home -> {
                    navController.navigate(R.id.homeFragment)
                    binding.drawerLayout.closeDrawers()
                    true
                }
                R.id.drawer_dashboard -> {
                    navController.navigate(R.id.contactFragment)
                    binding.drawerLayout.closeDrawers()
                    true
                }
                R.id.drawer_list -> {
                    navController.navigate(R.id.preferencesFragment)
                    binding.drawerLayout.closeDrawers()
                    true
                }
                R.id.drawer_logout -> {
                    navController.navigate(R.id.loginFragment)
                    binding.drawerLayout.closeDrawers()
                    true
                }
                else -> false
            }
        }

        this.addMenuProvider(object : MenuProvider {
            override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
                menuInflater.inflate(R.menu.toolbar, menu)
                val searchItem = menu.findItem(R.id.action_search)
                val searchView = searchItem.actionView as SearchView
                val viewModel: ListCitasViewModel by viewModels()

                searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
                    override fun onQueryTextSubmit(query: String?): Boolean {
                        return false
                    }

                    override fun onQueryTextChange(newText: String?): Boolean {
                        if (newText != null) {
                            viewModel.filterCitas(newText)
                        }
                        return true
                    }
                })
            }

            override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
                return when (menuItem.itemId) {
                    R.id.action_sort -> {
                        Toast.makeText(this@MainActivity, "Ordenando citas", Toast.LENGTH_SHORT).show()
                        true
                    }
                    R.id.action_exit -> {
                        finish()
                        true
                    }
                    else -> true
                }
            }
        })
    }

    override fun onSupportNavigateUp(): Boolean {
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController
        return navController.navigateUp() || super.onSupportNavigateUp()
    }
}
