package com.xjsd.practiseproject.vm

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.xjsd.practiseproject.flag.FlagSet
import com.xjsd.practiseproject.flag.State
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(app: Application) : AndroidViewModel(app) {
    companion object {
        private const val TAG = "MainViewModel"
    }

    fun xx() {
        FlagSet.invoke(State::class.java) { it.flagValue }.also {
            it.add(State.Started)
            it.has(State.Started)
            it.debugStatus()
            it.remove(State.Started)
            it.clear()
        }
        FlagSet(State::class.java) { it.flagValue }
        FlagSet.of<State> { it.flagValue }
    }


}