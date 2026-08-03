package com.xjsd.practiseproject.flag

/**
 * 位运算的标志位管理系统.
 *
 * @param valueMap 标志位映射集合
 */
class FlagSet<T : Enum<T>> private constructor(
    private val valueMap: Map<T, Int>
) {
    companion object {
        private const val TAG = "FlagSet"

        /**
         * 安全创建 FlagSet 的工厂方法.
         *
         * @param enumClass 枚举类的 Class 对象
         * @param mapper 从枚举值到位掩码的转换函数
         */
        operator fun <T : Enum<T>> invoke(
            enumClass: Class<T>,
            mapper: (T) -> Int
        ): FlagSet<T> {
            val constants = enumClass.enumConstants
                ?: throw IllegalArgumentException("${enumClass.name} is not an enum")

            return FlagSet(constants.associateWith(mapper))
        }

        /**
         * 使用 reified 类型的简化创建方法.
         */
        inline fun <reified T : Enum<T>> of(
            noinline mapper: (T) -> Int
        ): FlagSet<T> {
            return FlagSet(T::class.java, mapper)
        }
    }

    init {
        // 确保映射完整且值有效
        require(valueMap.isNotEmpty()) { "Flag mappings cannot be empty" }
        valueMap.values.forEach { mask ->
            require(mask != 0) {
                "Flag mask cannot be zero"
            }
            require((mask and (mask - 1)) == 0) {
                "Flag mask must be a single bit: $mask (0x${mask.toString(16)})"
            }
        }
    }

    private var mFlags = 0

    /**
     * 添加标志位
     *
     * @param flag 标志位
     */
    fun add(flag: T) {
        mFlags = mFlags or valueMap.getValue(flag)
    }

    /**
     * 移除标志位
     *
     * @param flag 标志位
     */
    fun remove(flag: T) {
        mFlags = mFlags and valueMap.getValue(flag).inv()
    }

    /**
     * 判断是否存在标志位
     *
     * @param flag 标志位
     * @return true 存在，false 不存在
     */
    fun has(flag: T): Boolean {
        return (mFlags and valueMap.getValue(flag)) != 0
    }

    /**
     * 清除所有标志位
     */
    fun clear() {
        mFlags = 0
    }

    /**
     * 调试状态
     *
     * @return 调试状态字符串
     */
    fun debugStatus(): String {
        return valueMap.entries
            .filter { (_, mask) -> mFlags and mask != 0 }
            .joinToString(", ") { (key, _) -> key.name }
    }
}