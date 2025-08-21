package com.arnavgpt.tbd_assistant.data.model

// ---- Users ----
data class UserDto(
    val id: String,
    val displayName: String,
    val email: String,
    val timezone: String
)

data class CreateUserCommand(
    val displayName: String,
    val email: String?,
    val timezone: String
)

// ---- Friends ----
data class FriendDto(
    val id: String,
    val fullName: String,
    val dobMonth: Int,
    val dobDay: Int,
    val dobYear: Int?,
    val phone: String?,
    val email: String?,
    val notes: String?,
    val userId: String
)

data class CreateFriendCommand(
    val userId: String,
    val fullName: String,
    val dobMonth: Int,
    val dobDay: Int,
    val dobYear: Int?,      // nullable
    val phone: String?,
    val email: String?,
    val notes: String?
)

data class UpdateFriendCommand(
    val fullName: String?,
    val dobMonth: Int?,
    val dobDay: Int?,
    val dobYear: Int?,
    val phone: String?,
    val email: String?,
    val notes: String?
)

// ---- Reminders / Home ----
data class BirthdayItem(
    val friendId: String,
    val fullName: String,
    val occursOn: String,      // e.g., "18 Aug"
    val turningAge: Int?,      // null if dobYear is null
    val email: String?,
    val phone: String?
)

data class TodayBirthdaysResponse(
    val date: String,
    val timezone: String,
    val birthdays: List<BirthdayItem>
)

data class UpcomingBirthdaysResponse(
    val from: String,
    val to: String,
    val timezone: String,
    val birthdays: List<BirthdayItem>
)
