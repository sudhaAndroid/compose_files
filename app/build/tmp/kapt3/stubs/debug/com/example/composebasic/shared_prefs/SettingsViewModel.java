package com.example.composebasic.shared_prefs;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u000f"}, d2 = {"Lcom/example/composebasic/shared_prefs/SettingsViewModel;", "Landroidx/lifecycle/ViewModel;", "dataStore", "Lcom/example/composebasic/shared_prefs/DataStoreManager;", "(Lcom/example/composebasic/shared_prefs/DataStoreManager;)V", "getDataStore", "()Lcom/example/composebasic/shared_prefs/DataStoreManager;", "userName", "Lkotlinx/coroutines/flow/StateFlow;", "", "getUserName", "()Lkotlinx/coroutines/flow/StateFlow;", "saveName", "", "name", "app_debug"})
public final class SettingsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.example.composebasic.shared_prefs.DataStoreManager dataStore = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.lang.String> userName = null;
    
    public SettingsViewModel(@org.jetbrains.annotations.NotNull
    com.example.composebasic.shared_prefs.DataStoreManager dataStore) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.example.composebasic.shared_prefs.DataStoreManager getDataStore() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> getUserName() {
        return null;
    }
    
    public final void saveName(@org.jetbrains.annotations.NotNull
    java.lang.String name) {
    }
}