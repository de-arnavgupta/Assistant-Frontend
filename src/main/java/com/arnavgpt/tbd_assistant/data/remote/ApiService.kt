package com.arnavgpt.tbd_assistant.data.remote

import com.arnavgpt.tbd_assistant.data.model.*
import retrofit2.http.*

interface ApiService {

    // Users
    @POST("/api/v1/users")
    suspend fun createUser(@Body body: CreateUserCommand): UserDto

    @GET("/api/v1/users/{id}")
    suspend fun getUser(@Path("id") id: String): UserDto

    // Friends
    @GET("/api/v1/friends")
    suspend fun listFriends(@Query("userId") userId: String): List<FriendDto>

    @POST("/api/v1/friends")
    suspend fun createFriend(@Body body: CreateFriendCommand): FriendDto

    @PUT("/api/v1/friends/{id}")
    suspend fun updateFriend(@Path("id") id: String, @Body body: UpdateFriendCommand): FriendDto

    @DELETE("/api/v1/friends/{id}")
    suspend fun deleteFriend(@Path("id") id: String)

    // Reminders
    @GET("/api/v1/reminders/today")
    suspend fun birthdaysToday(@Query("userId") userId: String): TodayBirthdaysResponse

    @GET("/api/v1/reminders/upcoming")
    suspend fun upcomingBirthdays(
        @Query("userId") userId: String,
        @Query("days") days: Int = 14
    ): UpcomingBirthdaysResponse
}
