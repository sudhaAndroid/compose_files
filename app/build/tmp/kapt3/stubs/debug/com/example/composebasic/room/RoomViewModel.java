package com.example.composebasic.room;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017J\u000e\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0011J\u000e\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0011R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006\u001c"}, d2 = {"Lcom/example/composebasic/room/RoomViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "appContext", "dao", "Lcom/example/composebasic/room/UserDao;", "getDao", "()Lcom/example/composebasic/room/UserDao;", "repository", "Lcom/example/composebasic/room/RoomRepo;", "getRepository", "()Lcom/example/composebasic/room/RoomRepo;", "users", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/composebasic/room/UserEntity;", "getUsers", "()Lkotlinx/coroutines/flow/Flow;", "addUser", "", "name", "", "email", "deleteUser", "userEntity", "updateUser", "app_debug"})
public final class RoomViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull
    private final android.app.Application appContext = null;
    @org.jetbrains.annotations.NotNull
    private final com.example.composebasic.room.UserDao dao = null;
    @org.jetbrains.annotations.NotNull
    private final com.example.composebasic.room.RoomRepo repository = null;
    @org.jetbrains.annotations.NotNull
    private final kotlinx.coroutines.flow.Flow<java.util.List<com.example.composebasic.room.UserEntity>> users = null;
    
    public RoomViewModel(@org.jetbrains.annotations.NotNull
    android.app.Application application) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.example.composebasic.room.UserDao getDao() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.example.composebasic.room.RoomRepo getRepository() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.example.composebasic.room.UserEntity>> getUsers() {
        return null;
    }
    
    public final void addUser(@org.jetbrains.annotations.NotNull
    java.lang.String name, @org.jetbrains.annotations.NotNull
    java.lang.String email) {
    }
    
    public final void updateUser(@org.jetbrains.annotations.NotNull
    com.example.composebasic.room.UserEntity userEntity) {
    }
    
    public final void deleteUser(@org.jetbrains.annotations.NotNull
    com.example.composebasic.room.UserEntity userEntity) {
    }
}