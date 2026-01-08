package com.example.composebasic.flow_liveData;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0011"}, d2 = {"Lcom/example/composebasic/flow_liveData/UserViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "repository", "Lcom/example/composebasic/flow_liveData/UserRepository;", "getRepository", "()Lcom/example/composebasic/flow_liveData/UserRepository;", "users", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/example/composebasic/flow_liveData/User;", "getUsers", "()Lkotlinx/coroutines/flow/StateFlow;", "usersLiveData", "Landroidx/lifecycle/LiveData;", "getUsersLiveData", "()Landroidx/lifecycle/LiveData;", "app_debug"})
public final class UserViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.example.composebasic.flow_liveData.UserRepository repository = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.composebasic.flow_liveData.User>> users = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<java.util.List<com.example.composebasic.flow_liveData.User>> usersLiveData = null;
    
    public UserViewModel() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.example.composebasic.flow_liveData.UserRepository getRepository() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.example.composebasic.flow_liveData.User>> getUsers() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<java.util.List<com.example.composebasic.flow_liveData.User>> getUsersLiveData() {
        return null;
    }
}