package com.example.composebasic.shared_prefs

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(val dataStore: DataStoreManager) :ViewModel(){
    // SWITCH HERE (interview-friendly)

            /*Flow (cold)
              ↓ stateIn()
            StateFlow (hot)
                ↓ collectAsState()
            Compose UI*/

/*    Converts a Flow into a StateFlow that
    runs in the ViewModel lifecycle,
    starts collecting only when UI is observing (stops after 5 seconds with no observers),
    and provides an initial default value ("") so the UI always has state to display.*/

  /*  SharingStarted.WhileSubscribed(5000)
    Meaning
    Flow starts only when UI is collecting

    Stops 5 seconds after last collector disappears

    Timeline Example
    scss
    Copy code
    UI starts collecting → Flow starts
    UI stops collecting → wait 5 sec → Flow stops  */
  val userName = dataStore.nameFlow
      .stateIn(
          viewModelScope,
          SharingStarted.WhileSubscribed(5000),
          ""
      )


    fun saveName(name: String) {
        viewModelScope.launch {
            dataStore.saveName(name)
            // repository.saveToPref(name)
        }
    }
}
