package com.example.composebasic.flow_liveData

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

/*Why Flow here?
→ Handles async stream of data and works well with Compose.*/

class UserRepository(val api : ApiRetroInterface) {

    fun fetchUsers() : Flow<List<User>> = flow {
        emit(api.getUsers())
    }
}