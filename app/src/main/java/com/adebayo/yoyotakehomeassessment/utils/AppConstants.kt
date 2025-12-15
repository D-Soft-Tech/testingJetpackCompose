package com.adebayo.yoyotakehomeassessment.utils

import com.adebayo.yoyotakehomeassessment.domain.model.AddressModel
import com.adebayo.yoyotakehomeassessment.domain.model.UserModel

object AppConstants {
    const val APP_DB_NAME = "Yoyo-db"
    const val TABLE_USER = "UserTable"
    const val TABLE_NAME_USER_REMOTE_KEY = "UserRemoteKeyTable"
    const val ALLOWED_MAX_LENGTH = 8
    const val SAMPLE_IMAGE = "https://media.gettyimages.com/id/200204846-001/photo/boy-smiling-looking-away.jpg?s=612x612&w=gi&k=20&c=cNj9vQnJTOvEDb3sh3LgoqDb5ZabtG6HD9l6e0Bn1t0="
    val SAMPLE_USER = UserModel(
        AddressModel("Ibadan", "No 1, MercyLand Estate, Apatuuku Street"),
        "oloyedeadebayoolawale@gmail.com",
        "1",
        "Ade Oloye",
        SAMPLE_IMAGE,
        "GiftedHands"
    )

    val SAMPLE_USER_LIST = listOf(
        UserModel(
            AddressModel("Ibadan", "No 1, MercyLand Estate, Apatuuku Street"),
            "oloyedeadebayoolawale@gmail.com",
            "1",
            "Ade Oloye",
            SAMPLE_IMAGE,
            "GiftedHands"
        ),
        UserModel(
            AddressModel("Ibadan", "No 1, MercyLand Estate, Apatuuku Street"),
            "oloyedeadebayoolawale@gmail.com",
            "1",
            "Ola Oloye",
            SAMPLE_IMAGE,
            "GiftedHands"
        ),
        UserModel(
            AddressModel("Ibadan", "No 1, MercyLand Estate, Apatuuku Street"),
            "oloyedeadebayoolawale@gmail.com",
            "1",
            "MBJ Oloye",
            SAMPLE_IMAGE,
            "GiftedHands"
        ),
        UserModel(
            AddressModel("Ibadan", "No 1, MercyLand Estate, Apatuuku Street"),
            "oloyedeadebayoolawale@gmail.com",
            "1",
            "TP Oloye",
            SAMPLE_IMAGE,
            "GiftedHands"
        ),
        UserModel(
            AddressModel("Ibadan", "No 1, MercyLand Estate, Apatuuku Street"),
            "oloyedeadebayoolawale@gmail.com",
            "1",
            "Ade Oloye",
            SAMPLE_IMAGE,
            "GiftedHands"
        )
    )
}