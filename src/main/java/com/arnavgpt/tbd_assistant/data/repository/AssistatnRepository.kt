package com.arnavgpt.tbd_assistant.data.repository

import com.arnavgpt.tbd_assistant.data.model.*
import com.arnavgpt.tbd_assistant.data.remote.RetrofitProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AssistantRepository {
    private val api = RetrofitProvider.api

    // Reminders
    suspend fun getToday(userId: String) =
        withContext(Dispatchers.IO) { api.birthdaysToday(userId) }

    suspend fun getUpcoming(userId: String, days: Int) =
        withContext(Dispatchers.IO) { api.upcomingBirthdays(userId, days) }

    // Friends
    suspend fun getFriends(userId: String): List<FriendDto> =
        withContext(Dispatchers.IO) { api.listFriends(userId) }

    suspend fun createFriend(body: CreateFriendCommand): FriendDto =
        withContext(Dispatchers.IO) { api.createFriend(body) }

    suspend fun updateFriend(id: String, body: UpdateFriendCommand): FriendDto =
        withContext(Dispatchers.IO) { api.updateFriend(id, body) }

    suspend fun deleteFriend(id: String) =
        withContext(Dispatchers.IO) { api.deleteFriend(id) }

    // Users
    suspend fun createUser(cmd: CreateUserCommand): UserDto =
        withContext(Dispatchers.IO) { api.createUser(cmd) }

    suspend fun getUser(id: String): UserDto =
        withContext(Dispatchers.IO) { api.getUser(id) }
}
