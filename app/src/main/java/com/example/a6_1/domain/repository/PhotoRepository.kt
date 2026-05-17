package com.example.a6_1.domain.repository

import com.example.a6_1.domain.entity.Photo

interface PhotoRepository {
    suspend fun getPhotos(): List<Photo>
}