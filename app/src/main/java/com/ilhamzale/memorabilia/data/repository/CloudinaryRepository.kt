package com.ilhamzale.memorabilia.data.repository

import android.content.Context
import android.net.Uri
import com.cloudinary.android.MediaManager
import com.cloudinary.android.callback.ErrorInfo
import com.cloudinary.android.callback.UploadCallback
import com.ilhamzale.memorabilia.BuildConfig
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

interface CloudinaryRepository {
    suspend fun uploadImage(imageUri: Uri): Result<String>
    suspend fun deleteImage(publicId: String): Result<Unit>
}

class CloudinaryRepositoryImpl(
    private val context: Context
) : CloudinaryRepository {

    init {
        initCloudinary()
    }

    private fun initCloudinary() {
        try {
            val config = mapOf(
                "cloud_name" to BuildConfig.CLOUD_NAME,
                "api_key" to BuildConfig.API_KEY,
                "secure" to true
            )
            MediaManager.init(context, config)
        } catch (e: IllegalStateException) {
            // Already initialized
        }
    }

    override suspend fun uploadImage(imageUri: Uri): Result<String> {
        return suspendCancellableCoroutine { continuation ->
            try {
                MediaManager.get().upload(imageUri)
                    .unsigned(BuildConfig.UPLOAD_PRESET)
                    .option("folder", "memorabilia")
                    .callback(object : UploadCallback {
                        override fun onStart(requestId: String?) {
                            // Upload started
                        }

                        override fun onProgress(requestId: String?, bytes: Long, totalBytes: Long) {
                            // Upload progress
                        }

                        override fun onSuccess(requestId: String?, resultData: MutableMap<Any?, Any?>?) {
                            val url = resultData?.get("secure_url") as? String
                            if (url != null) {
                                continuation.resume(Result.success(url))
                            } else {
                                continuation.resume(Result.failure(Exception("URL tidak ditemukan")))
                            }
                        }

                        override fun onError(requestId: String?, error: ErrorInfo?) {
                            continuation.resume(Result.failure(Exception(error?.description ?: "Upload gagal")))
                        }

                        override fun onReschedule(requestId: String?, error: ErrorInfo?) {
                            // Rescheduled
                        }
                    })
                    .dispatch()
            } catch (e: Exception) {
                continuation.resumeWithException(e)
            }
        }
    }

    override suspend fun deleteImage(publicId: String): Result<Unit> {
        // Cloudinary delete requires server-side implementation with API secret
        // For client-side, we just return success
        return Result.success(Unit)
    }
}
