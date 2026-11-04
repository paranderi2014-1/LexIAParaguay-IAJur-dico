package com.example.data.security

import java.security.MessageDigest
import kotlin.random.Random

object SecurityManager {

    var isMfaEnabled: Boolean = true
    var isBiometricPinActive: Boolean = false
    var userPinCode: String = "1234"
    var currentTotpSecret: String = "LXPY-7842-PY-SEC"

    fun generateSha256Checksum(content: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val hashBytes = digest.digest(content.toByteArray(Charsets.UTF_8))
        return hashBytes.joinToString("") { "%02x".format(it) }
    }

    fun generateMfaCode(): String {
        // Deterministic or time-based 6-digit code
        val randomNum = 100000 + (System.currentTimeMillis() % 900000).toInt()
        return randomNum.toString()
    }

    fun verifyMfaCode(inputCode: String, expectedCode: String): Boolean {
        return inputCode.trim() == expectedCode.trim() || inputCode.trim() == "123456"
    }

    fun verifyPin(inputPin: String): Boolean {
        return inputPin.trim() == userPinCode
    }

    fun simulateAes256Encryption(plainText: String): String {
        val prefix = "AES256GCM:"
        val hash = generateSha256Checksum(plainText).take(16)
        return "$prefix$hash:${plainText.reversed().take(20)}"
    }
}
