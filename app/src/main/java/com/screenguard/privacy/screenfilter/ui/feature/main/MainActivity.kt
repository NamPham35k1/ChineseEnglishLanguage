package com.screenguard.privacy.screenfilter.ui.feature.main

import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.screenguard.privacy.screenfilter.R
import com.screenguard.privacy.screenfilter.base.BaseActivity
import com.screenguard.privacy.screenfilter.databinding.ActivityMainBinding
import com.screenguard.privacy.screenfilter.learning.data.repository.LearningRepository
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : BaseActivity<MainActivityVM, ActivityMainBinding>() {

    @Inject
    lateinit var learningRepository: LearningRepository

    override fun createViewModel(): Class<MainActivityVM> = MainActivityVM::class.java
    override fun getViewDataBinding(): ActivityMainBinding = ActivityMainBinding.inflate(layoutInflater)

    override fun initView() {
        lifecycleScope.launch {
            learningRepository.ensureSeeded()
        }
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.fragment_container) as NavHostFragment
        val navController = navHostFragment.navController
        binding.bottomNavigation.setupWithNavController(navController)
    }

    override fun bindViewModel() {
    }
}
