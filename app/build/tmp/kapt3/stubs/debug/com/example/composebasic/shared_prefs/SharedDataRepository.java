package com.example.composebasic.shared_prefs;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000fJ\u0019\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\rH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0015"}, d2 = {"Lcom/example/composebasic/shared_prefs/SharedDataRepository;", "", "prefSource", "Lcom/example/composebasic/shared_prefs/PrefDataSource;", "dataStoreSource", "Lcom/example/composebasic/shared_prefs/DataStoreManager;", "(Lcom/example/composebasic/shared_prefs/PrefDataSource;Lcom/example/composebasic/shared_prefs/DataStoreManager;)V", "getDataStoreSource", "()Lcom/example/composebasic/shared_prefs/DataStoreManager;", "getPrefSource", "()Lcom/example/composebasic/shared_prefs/PrefDataSource;", "dataStoreNameFlow", "Lkotlinx/coroutines/flow/Flow;", "", "prefNameFlow", "Lkotlinx/coroutines/flow/StateFlow;", "saveToDataStore", "", "name", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveToPref", "app_debug"})
public final class SharedDataRepository {
    @org.jetbrains.annotations.NotNull
    private final com.example.composebasic.shared_prefs.PrefDataSource prefSource = null;
    @org.jetbrains.annotations.NotNull
    private final com.example.composebasic.shared_prefs.DataStoreManager dataStoreSource = null;
    
    public SharedDataRepository(@org.jetbrains.annotations.NotNull
    com.example.composebasic.shared_prefs.PrefDataSource prefSource, @org.jetbrains.annotations.NotNull
    com.example.composebasic.shared_prefs.DataStoreManager dataStoreSource) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.example.composebasic.shared_prefs.PrefDataSource getPrefSource() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.example.composebasic.shared_prefs.DataStoreManager getDataStoreSource() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.lang.String> prefNameFlow() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.lang.String> dataStoreNameFlow() {
        return null;
    }
    
    public final void saveToPref(@org.jetbrains.annotations.NotNull
    java.lang.String name) {
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object saveToDataStore(@org.jetbrains.annotations.NotNull
    java.lang.String name, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}