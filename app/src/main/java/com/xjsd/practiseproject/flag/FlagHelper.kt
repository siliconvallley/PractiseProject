package com.xjsd.practiseproject.flag

import androidx.annotation.IntDef
import com.xjsd.practiseproject.ext.logI

/**
 * 标志位工具类，用于处理多状态保存.
 * * 每一位表示一个状态，可以表示32个状态
 *
 * * 与运算：a & b，对 a 和 b 的每一位进行“与”运算：1 & 1 = 1，其他为 0
 * * 或运算：a | b，对 a 和 b 的每一位进行“或”运算：1 | 0 = 1，其他为 0
 * * 非运算：~a，对 a 的每一位进行“非”运算：~1 = 0，~0 = 1
 * * 异或运算：a ^ b，对 a 和 b 的每一位进行“异或”运算：1 ^ 0 = 1，0 ^ 1 = 1，其他为 0
 */
object FlagHelper {
    private const val TAG = "FlagHelper"

    /**
     * 空闲状态.
     * * 0000 0000 0000 0000 0000 0000 0000 0001
     */
    const val FLAG_IDLE = 1 shl 0

    /**
     * 加载状态.
     * * 0000 0000 0000 0000 0000 0000 0000 0010
     */
    const val FLAG_LOADING = 1 shl 1

    /**
     * 已开始状态.
     * * 0000 0000 0000 0000 0000 0000 0000 0100
     */
    const val FLAG_STARTED = 1 shl 2

    /**
     * 已完成状态.
     * * 0000 0000 0000 0000 0000 0000 0000 1000
     */
    const val FLAG_COMPLETED = 1 shl 3

    /**
     * 已取消状态.
     * * 0000 0000 0000 0000 0000 0000 0001 0000
     */
    const val FLAG_CANCELLED = 1 shl 4

    /**
     * 已失败状态.
     * * 0000 0000 0000 0000 0000 0000 0010 0000
     */
    const val FLAG_FAILED = 1 shl 5

    @IntDef(FLAG_IDLE, FLAG_LOADING, FLAG_STARTED, FLAG_COMPLETED, FLAG_CANCELLED, FLAG_FAILED)
    @Retention(AnnotationRetention.SOURCE)
    annotation class Flags

    /**
     * 标志位.
     */
    private var mFlags = 0

    /**
     * 设置标志位.
     *
     * @param flag 要设置的标志位
     */
    fun setFlag(@Flags flag: Int) {
        mFlags = mFlags or flag
    }

    /**
     * 清除标志位.
     *
     * @param flag 要清除的标志位
     */
    fun clearFlag(@Flags flag: Int) {
        mFlags = mFlags and flag.inv()
    }

    /**
     * 检查标志位是否包含指定状态.
     *
     * @param flag 要检查的状态
     * @return 如果包含指定状态，返回 true；否则返回 false
     */
    fun hasFlag(@Flags flag: Int): Boolean {
        return (mFlags and flag) == flag
    }

    /**
     * 重置标志位.
     */
    fun reset() {
        mFlags = 0
    }

    /**
     * 获取标志位.
     * * 包含设置的所有的状态
     *
     * @return 标志位
     */
    fun getFlags(): Int {
        return mFlags
    }

    /**
     * 打印标志位.
     */
    fun printFlags() {
        val binaryString = mFlags.toString(2)
        "Flags: $binaryString".logI(TAG)
    }
}