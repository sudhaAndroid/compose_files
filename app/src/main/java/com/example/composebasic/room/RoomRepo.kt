package com.example.composebasic.room

class RoomRepo(private val userDao: UserDao) {
   val users = userDao.getUsers()

    suspend fun insert(userEntity: UserEntity){
        return userDao.insert(userEntity)
    }

    suspend fun delete(userEntity: UserEntity){
        return userDao.delete(userEntity)
    }

    suspend fun update(userEntity: UserEntity){
        return userDao.update(userEntity)
    }

}