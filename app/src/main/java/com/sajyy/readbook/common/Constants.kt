package com.sajyy.readbook.common

import android.os.Build
import com.blankj.utilcode.util.AppUtils

/**
 * 应用常量定义
 * 集中管理应用中使用的各种常量
 */
object Constants {
    
    // ==================== 系统和应用信息 ====================
    object System {
        val SYSTEM_VERSION: String = Build.VERSION.RELEASE // 系统版本
        val SYSTEM_MODEL: String = Build.MODEL // 设备型号
        val DEVICE_BRAND: String = Build.BRAND // 设备品牌
        
        // 应用版本信息（懒加载，避免初始化时调用）
        val VERSION_CODE: String by lazy {
            AppUtils.getAppVersionCode().toString()
        }
        val VERSION_NAME: String by lazy {
            AppUtils.getAppVersionName()
        }
    }
    
    // ==================== 网络相关 ====================
    object Network {
        const val CONNECT_TIMEOUT = 30L // 连接超时时间（秒）
        const val READ_TIMEOUT = 30L // 读取超时时间（秒）
        const val WRITE_TIMEOUT = 30L // 写入超时时间（秒）
        
        const val PAGE_SIZE = 20 // 默认分页大小
        const val INITIAL_PAGE = 1 // 初始页码
    }
    
    // ==================== 缓存相关 ====================
    object Cache {
        const val CACHE_SIZE = 10 * 1024 * 1024L // 缓存大小 10MB
        const val CACHE_MAX_AGE = 60 * 60 * 24 * 7 // 缓存有效期 7天（秒）
        const val CACHE_DIR_NAME = "http_cache" // 缓存目录名
    }
    
    // ==================== SharedPreferences 键名 ====================
    object Prefs {
        const val PREF_NAME = "readbook_prefs" // SharedPreferences 文件名
        
        const val KEY_USER_ID = "user_id"
        const val KEY_USER_NAME = "user_name"
        const val KEY_USER_TOKEN = "user_token"
        const val KEY_IS_LOGIN = "is_login"
        const val KEY_FIRST_LAUNCH = "first_launch"
        const val KEY_NIGHT_MODE = "night_mode"
        const val KEY_LANGUAGE = "language"
    }
    
    // ==================== Intent 传递参数键名 ====================
    object Intent {
        const val EXTRA_USER_ID = "extra_user_id"
        const val EXTRA_BOOK_ID = "extra_book_id"
        const val EXTRA_TITLE = "extra_title"
        const val EXTRA_DATA = "extra_data"
        const val EXTRA_FROM = "extra_from"
    }
    
    // ==================== 数据库相关 ====================
    object Database {
        const val DB_NAME = "readbook.db"
        const val DB_VERSION = 1
        
        // 表名
        const val TABLE_USER = "user"
        const val TABLE_BOOK = "book"
        const val TABLE_READING_HISTORY = "reading_history"
    }
    
    // ==================== 文件路径相关 ====================
    object FilePath {
        const val DIR_DOWNLOAD = "download" // 下载目录
        const val DIR_IMAGE = "image" // 图片目录
        const val DIR_CACHE = "cache" // 缓存目录
        const val DIR_LOG = "log" // 日志目录
    }
    
    // ==================== 时间格式 ====================
    object DateFormat {
        const val PATTERN_FULL = "yyyy-MM-dd HH:mm:ss"
        const val PATTERN_DATE = "yyyy-MM-dd"
        const val PATTERN_TIME = "HH:mm:ss"
        const val PATTERN_MONTH_DAY = "MM-dd"
        const val PATTERN_HOUR_MINUTE = "HH:mm"
        const val PATTERN_CHINESE_FULL = "yyyy年MM月dd日 HH:mm:ss"
        const val PATTERN_CHINESE_DATE = "yyyy年MM月dd日"
    }
    
    // ==================== 正则表达式 ====================
    object Regex {
        const val PHONE = "^1[3-9]\\d{9}$" // 手机号
        const val EMAIL = "^[a-zA-Z0-9_-]+@[a-zA-Z0-9_-]+(\\.[a-zA-Z0-9_-]+)+$" // 邮箱
        const val ID_CARD = "^[1-9]\\d{5}(18|19|20)\\d{2}((0[1-9])|(1[0-2]))(([0-2][1-9])|10|20|30|31)\\d{3}[0-9Xx]$" // 身份证
        const val PASSWORD = "^(?=.*[a-zA-Z])(?=.*\\d)[a-zA-Z\\d]{6,20}$" // 密码（6-20位字母+数字）
    }
    
    // ==================== HTTP 状态码 ====================
    object HttpCode {
        const val SUCCESS = 200 // 成功
        const val UNAUTHORIZED = 401 // 未授权
        const val FORBIDDEN = 403 // 禁止访问
        const val NOT_FOUND = 404 // 未找到
        const val SERVER_ERROR = 500 // 服务器错误
        const val BAD_GATEWAY = 502 // 网关错误
        const val SERVICE_UNAVAILABLE = 503 // 服务不可用
    }
    
    // ==================== 业务状态码 ====================
    object BizCode {
        const val SUCCESS = 0 // 成功
        const val ERROR = -1 // 失败
        const val TOKEN_EXPIRED = 1001 // Token过期
        const val PARAM_ERROR = 1002 // 参数错误
        const val NO_PERMISSION = 1003 // 无权限
    }
    
    // ==================== 请求码 ====================
    object RequestCode {
        const val PERMISSION_CAMERA = 1001
        const val PERMISSION_STORAGE = 1002
        const val PERMISSION_LOCATION = 1003
        const val PICK_IMAGE = 2001
        const val TAKE_PHOTO = 2002
    }
    
    // ==================== 其他常量 ====================
    object Other {
        const val SPLASH_DELAY = 2000L // 启动页延迟时间（毫秒）
        const val CLICK_INTERVAL = 500L // 防重复点击间隔（毫秒）
        const val ANIMATION_DURATION = 300L // 动画时长（毫秒）
    }
}
