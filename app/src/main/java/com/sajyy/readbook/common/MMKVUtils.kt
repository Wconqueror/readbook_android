package com.sajyy.readbook.common

import com.tencent.mmkv.MMKV

/**
 * MMKV 工具类
 * 提供便捷的键值对存储操作
 */
object MMKVUtils {
    
    private val mmkv: MMKV by lazy { MMKV.defaultMMKV() }
    
    /**
     * 存储 String 值
     */
    fun putString(key: String, value: String) {
        mmkv.encode(key, value)
    }
    
    /**
     * 获取 String 值
     */
    fun getString(key: String, defaultValue: String = ""): String {
        return mmkv.decodeString(key, defaultValue) ?: defaultValue
    }
    
    /**
     * 存储 Int 值
     */
    fun putInt(key: String, value: Int) {
        mmkv.encode(key, value)
    }
    
    /**
     * 获取 Int 值
     */
    fun getInt(key: String, defaultValue: Int = 0): Int {
        return mmkv.decodeInt(key, defaultValue)
    }
    
    /**
     * 存储 Long 值
     */
    fun putLong(key: String, value: Long) {
        mmkv.encode(key, value)
    }
    
    /**
     * 获取 Long 值
     */
    fun getLong(key: String, defaultValue: Long = 0L): Long {
        return mmkv.decodeLong(key, defaultValue)
    }
    
    /**
     * 存储 Float 值
     */
    fun putFloat(key: String, value: Float) {
        mmkv.encode(key, value)
    }
    
    /**
     * 获取 Float 值
     */
    fun getFloat(key: String, defaultValue: Float = 0f): Float {
        return mmkv.decodeFloat(key, defaultValue)
    }
    
    /**
     * 存储 Double 值
     */
    fun putDouble(key: String, value: Double) {
        mmkv.encode(key, value)
    }
    
    /**
     * 获取 Double 值
     */
    fun getDouble(key: String, defaultValue: Double = 0.0): Double {
        return mmkv.decodeDouble(key, defaultValue)
    }
    
    /**
     * 存储 Boolean 值
     */
    fun putBoolean(key: String, value: Boolean) {
        mmkv.encode(key, value)
    }
    
    /**
     * 获取 Boolean 值
     */
    fun getBoolean(key: String, defaultValue: Boolean = false): Boolean {
        return mmkv.decodeBool(key, defaultValue)
    }
    
    /**
     * 存储 ByteArray
     */
    fun putBytes(key: String, value: ByteArray) {
        mmkv.encode(key, value)
    }
    
    /**
     * 获取 ByteArray
     */
    fun getBytes(key: String): ByteArray? {
        return mmkv.decodeBytes(key)
    }
    
    /**
     * 删除指定 key
     */
    fun remove(key: String) {
        mmkv.removeValueForKey(key)
    }
    
    /**
     * 删除多个 key
     */
    fun remove(keys: Array<String>) {
        mmkv.removeValuesForKeys(keys)
    }
    
    /**
     * 清空所有数据
     */
    fun clear() {
        mmkv.clearAll()
    }
    
    /**
     * 检查是否包含某个 key
     */
    fun contains(key: String): Boolean {
        return mmkv.containsKey(key)
    }
    
    /**
     * 获取所有 key
     */
    fun getAllKeys(): Array<String>? {
        return mmkv.allKeys()
    }
    
    /**
     * 获取数据总数
     */
    fun count(): Long {
        return mmkv.count()
    }
    
    /**
     * 获取总大小（字节）
     */
    fun totalSize(): Long {
        return mmkv.totalSize()
    }
}
