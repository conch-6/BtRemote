package com.btremote.teny.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.btremote.teny.data.dlna.DlnaController
import com.btremote.teny.domain.entity.dlna.DlnaDevice
import com.btremote.teny.domain.entities.settings.CastDevice
import com.btremote.teny.domain.entities.settings.CastLink
import com.btremote.teny.domain.entities.settings.CastSettings
import com.btremote.teny.domain.repositories.DataStoreRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID

class CastViewModel(
    private val dataStoreRepository: DataStoreRepository,
    private val dlnaController: DlnaController = DlnaController()
) : ViewModel() {

    private val _castSettings = MutableStateFlow(CastSettings())
    val castSettings: StateFlow<CastSettings> = _castSettings.asStateFlow()

    private val _isSearching = MutableStateFlow(false)
    val isSearching: StateFlow<Boolean> = _isSearching.asStateFlow()

    private val _discoveredDevices = MutableStateFlow<List<DlnaDevice>>(emptyList())
    val discoveredDevices: StateFlow<List<DlnaDevice>> = _discoveredDevices.asStateFlow()

    private val _castResult = MutableStateFlow<CastResult?>(null)
    val castResult: StateFlow<CastResult?> = _castResult.asStateFlow()

    init {
        viewModelScope.launch {
            dataStoreRepository.getCastSettings().collect {
                _castSettings.value = it
            }
        }
    }

    fun addLink(url: String) {
        viewModelScope.launch {
            val current = _castSettings.value
            val newLink = CastLink(id = UUID.randomUUID().toString(), url = url.trim())
            val updated = current.copy(
                links = current.links + newLink,
                selectedLinkId = current.selectedLinkId ?: newLink.id
            )
            saveSettings(updated)
        }
    }

    fun deleteLink(linkId: String) {
        viewModelScope.launch {
            val current = _castSettings.value
            val updatedLinks = current.links.filter { it.id != linkId }
            val updated = current.copy(
                links = updatedLinks,
                selectedLinkId = when {
                    updatedLinks.isEmpty() -> null
                    current.selectedLinkId == linkId -> updatedLinks.first().id
                    else -> current.selectedLinkId
                }
            )
            saveSettings(updated)
        }
    }

    fun selectLink(linkId: String) {
        viewModelScope.launch {
            val current = _castSettings.value
            if (current.selectedLinkId != linkId) {
                saveSettings(current.copy(selectedLinkId = linkId))
            }
        }
    }

    private suspend fun saveSettings(settings: CastSettings) {
        try {
            dataStoreRepository.saveCastSettings(settings)
        } catch (e: Exception) {
            _castResult.value = CastResult.Error(CastError.SAVE_SETTINGS_FAILED, e.localizedMessage)
        }
    }

    fun clearCastResult() {
        _castResult.value = null
    }

    fun clearDiscoveredDevices() {
        _discoveredDevices.value = emptyList()
    }

    fun cancelSearchOrCast() {
        _isSearching.value = false
        _discoveredDevices.value = emptyList()
    }

    fun startCast() {
        viewModelScope.launch {
            val settings = _castSettings.value
            val selectedLink = settings.links.find { it.id == settings.selectedLinkId }
                ?: return@launch

            val savedDevice = settings.savedDevice
            if (savedDevice != null) {
                castToDevice(
                    DlnaDevice(name = savedDevice.name, controlUrl = savedDevice.controlUrl),
                    selectedLink.url
                )
            } else {
                discoverAndSelectDevice(selectedLink.url)
            }
        }
    }

    fun selectDeviceAndCast(device: DlnaDevice) {
        viewModelScope.launch {
            val settings = _castSettings.value
            val selectedLink = settings.links.find { it.id == settings.selectedLinkId }
                ?: return@launch

            _discoveredDevices.value = emptyList()
            saveSettings(settings.copy(savedDevice = CastDevice(device.name, device.controlUrl)))
            castToDevice(device, selectedLink.url)
        }
    }

    private suspend fun discoverAndSelectDevice(streamUri: String) {
        _isSearching.value = true
        _discoveredDevices.value = emptyList()
        try {
            val devices = dlnaController.discoverMediaRenderers()
            if (_isSearching.value) {
                _discoveredDevices.value = devices
                if (devices.isEmpty()) {
                    _castResult.value = CastResult.Error(CastError.NO_DEVICE_FOUND)
                }
            }
        } catch (e: Exception) {
            if (_isSearching.value) {
                _castResult.value = CastResult.Error(CastError.DISCOVERY_FAILED, e.localizedMessage)
            }
        } finally {
            _isSearching.value = false
        }
    }

    private suspend fun castToDevice(device: DlnaDevice, streamUri: String) {
        _isSearching.value = true
        try {
            val result = dlnaController.castToDevice(device, streamUri)
            if (_isSearching.value) {
                _castResult.value = if (result.isSuccess) {
                    CastResult.Success
                } else {
                    CastResult.Error(CastError.CAST_FAILED, result.exceptionOrNull()?.localizedMessage)
                }
            }
        } catch (e: Exception) {
            if (_isSearching.value) {
                _castResult.value = CastResult.Error(CastError.CAST_FAILED, e.localizedMessage)
            }
        } finally {
            _isSearching.value = false
        }
    }

    fun forgetSavedDevice() {
        viewModelScope.launch {
            val current = _castSettings.value
            saveSettings(current.copy(savedDevice = null))
        }
    }

    /** Error categories; the localized message is resolved in the UI layer. */
    enum class CastError {
        SAVE_SETTINGS_FAILED,
        NO_DEVICE_FOUND,
        DISCOVERY_FAILED,
        CAST_FAILED
    }

    sealed class CastResult {
        data object Success : CastResult()
        data class Error(val error: CastError, val detail: String? = null) : CastResult()
    }
}
