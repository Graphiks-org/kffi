@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * {@snippet lang=c : typedef SIGNED = Char __int8_t;}
 */
typealias _int8_t = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = Char __uint8_t;}
 */
typealias _uint8_t = Byte

/**
 * {@snippet lang=c : typedef Short __int16_t;}
 */
typealias _int16_t = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short __uint16_t;}
 */
typealias _uint16_t = Short

/**
 * {@snippet lang=c : typedef Int __int32_t;}
 */
typealias _int32_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int __uint32_t;}
 */
typealias _uint32_t = Int

/**
 * {@snippet lang=c : typedef LongLong __int64_t;}
 */
typealias _int64_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong __uint64_t;}
 */
typealias _uint64_t = Long

/**
 * {@snippet lang=c : typedef Long __darwin_intptr_t;}
 */
typealias _darwin_intptr_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int __darwin_natural_t;}
 */
typealias _darwin_natural_t = Int

/**
 * {@snippet lang=c : typedef Int __darwin_ct_rune_t;}
 */
typealias _darwin_ct_rune_t = Int

/**
 * {@snippet lang=c : typedef Long __darwin_ptrdiff_t;}
 */
typealias _darwin_ptrdiff_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long __darwin_size_t;}
 */
typealias _darwin_size_t = Long

/**
 * {@snippet lang=c : typedef Int __darwin_wchar_t;}
 */
typealias _darwin_wchar_t = Int

/**
 * {@snippet lang=c : typedef Int __darwin_rune_t;}
 */
typealias _darwin_rune_t = Int

/**
 * {@snippet lang=c : typedef Int __darwin_wint_t;}
 */
typealias _darwin_wint_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Long __darwin_clock_t;}
 */
typealias _darwin_clock_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int __darwin_socklen_t;}
 */
typealias _darwin_socklen_t = Int

/**
 * {@snippet lang=c : typedef Long __darwin_ssize_t;}
 */
typealias _darwin_ssize_t = Long

/**
 * {@snippet lang=c : typedef Long __darwin_time_t;}
 */
typealias _darwin_time_t = Long

/**
 * {@snippet lang=c : typedef SIGNED = Char int8_t;}
 */
typealias int8_t = Byte

/**
 * {@snippet lang=c : typedef Short int16_t;}
 */
typealias int16_t = Short

/**
 * {@snippet lang=c : typedef Int int32_t;}
 */
typealias int32_t = Int

/**
 * {@snippet lang=c : typedef LongLong int64_t;}
 */
typealias int64_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Char u_int8_t;}
 */
typealias u_int8_t = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = Short u_int16_t;}
 */
typealias u_int16_t = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int u_int32_t;}
 */
typealias u_int32_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong u_int64_t;}
 */
typealias u_int64_t = Long

/**
 * {@snippet lang=c : typedef LongLong register_t;}
 */
typealias register_t = Long

/**
 * {@snippet lang=c : typedef Long intptr_t;}
 */
typealias intptr_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long uintptr_t;}
 */
typealias uintptr_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong user_addr_t;}
 */
typealias user_addr_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong user_size_t;}
 */
typealias user_size_t = Long

/**
 * {@snippet lang=c : typedef LongLong user_ssize_t;}
 */
typealias user_ssize_t = Long

/**
 * {@snippet lang=c : typedef LongLong user_long_t;}
 */
typealias user_long_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong user_ulong_t;}
 */
typealias user_ulong_t = Long

/**
 * {@snippet lang=c : typedef LongLong user_time_t;}
 */
typealias user_time_t = Long

/**
 * {@snippet lang=c : typedef LongLong user_off_t;}
 */
typealias user_off_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong syscall_arg_t;}
 */
typealias syscall_arg_t = Long

/**
 * {@snippet lang=c : typedef LongLong __darwin_blkcnt_t;}
 */
typealias _darwin_blkcnt_t = Long

/**
 * {@snippet lang=c : typedef Int __darwin_blksize_t;}
 */
typealias _darwin_blksize_t = Int

/**
 * {@snippet lang=c : typedef Int __darwin_dev_t;}
 */
typealias _darwin_dev_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int __darwin_fsblkcnt_t;}
 */
typealias _darwin_fsblkcnt_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int __darwin_fsfilcnt_t;}
 */
typealias _darwin_fsfilcnt_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int __darwin_gid_t;}
 */
typealias _darwin_gid_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int __darwin_id_t;}
 */
typealias _darwin_id_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong __darwin_ino64_t;}
 */
typealias _darwin_ino64_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong __darwin_ino_t;}
 */
typealias _darwin_ino_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int __darwin_mach_port_name_t;}
 */
typealias _darwin_mach_port_name_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int __darwin_mach_port_t;}
 */
typealias _darwin_mach_port_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short __darwin_mode_t;}
 */
typealias _darwin_mode_t = Short

/**
 * {@snippet lang=c : typedef LongLong __darwin_off_t;}
 */
typealias _darwin_off_t = Long

/**
 * {@snippet lang=c : typedef Int __darwin_pid_t;}
 */
typealias _darwin_pid_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int __darwin_sigset_t;}
 */
typealias _darwin_sigset_t = Int

/**
 * {@snippet lang=c : typedef Int __darwin_suseconds_t;}
 */
typealias _darwin_suseconds_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int __darwin_uid_t;}
 */
typealias _darwin_uid_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int __darwin_useconds_t;}
 */
typealias _darwin_useconds_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Long __darwin_pthread_key_t;}
 */
typealias _darwin_pthread_key_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Char u_char;}
 */
typealias u_char = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = Short u_short;}
 */
typealias u_short = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int u_int;}
 */
typealias u_int = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Long u_long;}
 */
typealias u_long = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Short ushort;}
 */
typealias ushort = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int uint;}
 */
typealias uint = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong u_quad_t;}
 */
typealias u_quad_t = Long

/**
 * {@snippet lang=c : typedef LongLong quad_t;}
 */
typealias quad_t = Long

/**
 * {@snippet lang=c : typedef Int daddr_t;}
 */
typealias daddr_t = Int

/**
 * {@snippet lang=c : typedef Int dev_t;}
 */
typealias dev_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int fixpt_t;}
 */
typealias fixpt_t = Int

/**
 * {@snippet lang=c : typedef LongLong blkcnt_t;}
 */
typealias blkcnt_t = Long

/**
 * {@snippet lang=c : typedef Int blksize_t;}
 */
typealias blksize_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int gid_t;}
 */
typealias gid_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int in_addr_t;}
 */
typealias in_addr_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short in_port_t;}
 */
typealias in_port_t = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong ino_t;}
 */
typealias ino_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong ino64_t;}
 */
typealias ino64_t = Long

/**
 * {@snippet lang=c : typedef Int key_t;}
 */
typealias key_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short mode_t;}
 */
typealias mode_t = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short nlink_t;}
 */
typealias nlink_t = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int id_t;}
 */
typealias id_t = Int

/**
 * {@snippet lang=c : typedef Int pid_t;}
 */
typealias pid_t = Int

/**
 * {@snippet lang=c : typedef LongLong off_t;}
 */
typealias off_t = Long

/**
 * {@snippet lang=c : typedef Int segsz_t;}
 */
typealias segsz_t = Int

/**
 * {@snippet lang=c : typedef Int swblk_t;}
 */
typealias swblk_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int uid_t;}
 */
typealias uid_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Long clock_t;}
 */
typealias clock_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long size_t;}
 */
typealias size_t = Long

/**
 * {@snippet lang=c : typedef Long ssize_t;}
 */
typealias ssize_t = Long

/**
 * {@snippet lang=c : typedef Long time_t;}
 */
typealias time_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int useconds_t;}
 */
typealias useconds_t = Int

/**
 * {@snippet lang=c : typedef Int suseconds_t;}
 */
typealias suseconds_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Long rsize_t;}
 */
typealias rsize_t = Long

/**
 * {@snippet lang=c : typedef Int errno_t;}
 */
typealias errno_t = Int

/**
 * {@snippet lang=c : typedef Int fd_mask;}
 */
typealias fd_mask = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Long pthread_key_t;}
 */
typealias pthread_key_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int fsblkcnt_t;}
 */
typealias fsblkcnt_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int fsfilcnt_t;}
 */
typealias fsfilcnt_t = Int

/**
 * {@snippet lang=c : typedef (Char)* va_list;}
 */
typealias va_list = MemorySegment

/**
 * {@snippet lang=c : typedef Int __darwin_nl_item;}
 */
typealias _darwin_nl_item = Int

/**
 * {@snippet lang=c : typedef Int __darwin_wctrans_t;}
 */
typealias _darwin_wctrans_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int __darwin_wctype_t;}
 */
typealias _darwin_wctype_t = Int

/**
 * {@snippet lang=c : typedef Int ct_rune_t;}
 */
typealias ct_rune_t = Int

/**
 * {@snippet lang=c : typedef Int rune_t;}
 */
typealias rune_t = Int

/**
 * {@snippet lang=c : typedef Int wchar_t;}
 */
typealias wchar_t = Int

/**
 * {@snippet lang=c : typedef Int wint_t;}
 */
typealias wint_t = Int

/**
 * {@snippet lang=c : typedef Float float_t;}
 */
typealias float_t = Float

/**
 * {@snippet lang=c : typedef Double double_t;}
 */
typealias double_t = Double

/**
 * {@snippet lang=c : typedef Int sig_atomic_t;}
 */
typealias sig_atomic_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int sigset_t;}
 */
typealias sigset_t = Int

/**
 * {@snippet lang=c : typedef Long ptrdiff_t;}
 */
typealias ptrdiff_t = Long

/**
 * {@snippet lang=c : typedef LongLong fpos_t;}
 */
typealias fpos_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Char uint8_t;}
 */
typealias uint8_t = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = Short uint16_t;}
 */
typealias uint16_t = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int uint32_t;}
 */
typealias uint32_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong uint64_t;}
 */
typealias uint64_t = Long

/**
 * {@snippet lang=c : typedef SIGNED = Char int_least8_t;}
 */
typealias int_least8_t = Byte

/**
 * {@snippet lang=c : typedef Short int_least16_t;}
 */
typealias int_least16_t = Short

/**
 * {@snippet lang=c : typedef Int int_least32_t;}
 */
typealias int_least32_t = Int

/**
 * {@snippet lang=c : typedef LongLong int_least64_t;}
 */
typealias int_least64_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Char uint_least8_t;}
 */
typealias uint_least8_t = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = Short uint_least16_t;}
 */
typealias uint_least16_t = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int uint_least32_t;}
 */
typealias uint_least32_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong uint_least64_t;}
 */
typealias uint_least64_t = Long

/**
 * {@snippet lang=c : typedef SIGNED = Char int_fast8_t;}
 */
typealias int_fast8_t = Byte

/**
 * {@snippet lang=c : typedef Short int_fast16_t;}
 */
typealias int_fast16_t = Short

/**
 * {@snippet lang=c : typedef Int int_fast32_t;}
 */
typealias int_fast32_t = Int

/**
 * {@snippet lang=c : typedef LongLong int_fast64_t;}
 */
typealias int_fast64_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Char uint_fast8_t;}
 */
typealias uint_fast8_t = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = Short uint_fast16_t;}
 */
typealias uint_fast16_t = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int uint_fast32_t;}
 */
typealias uint_fast32_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong uint_fast64_t;}
 */
typealias uint_fast64_t = Long

/**
 * {@snippet lang=c : typedef Long intmax_t;}
 */
typealias intmax_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long uintmax_t;}
 */
typealias uintmax_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong rlim_t;}
 */
typealias rlim_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong malloc_type_id_t;}
 */
typealias malloc_type_id_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Char UInt8;}
 */
typealias UInt8 = Byte

/**
 * {@snippet lang=c : typedef SIGNED = Char SInt8;}
 */
typealias SInt8 = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = Short UInt16;}
 */
typealias UInt16 = Short

/**
 * {@snippet lang=c : typedef Short SInt16;}
 */
typealias SInt16 = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int UInt32;}
 */
typealias UInt32 = Int

/**
 * {@snippet lang=c : typedef Int SInt32;}
 */
typealias SInt32 = Int

/**
 * {@snippet lang=c : typedef LongLong SInt64;}
 */
typealias SInt64 = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong UInt64;}
 */
typealias UInt64 = Long

/**
 * {@snippet lang=c : typedef Int Fixed;}
 */
typealias Fixed = Int

/**
 * {@snippet lang=c : typedef Int Fract;}
 */
typealias Fract = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int UnsignedFixed;}
 */
typealias UnsignedFixed = Int

/**
 * {@snippet lang=c : typedef Short ShortFixed;}
 */
typealias ShortFixed = Short

/**
 * {@snippet lang=c : typedef Float Float32;}
 */
typealias Float32 = Float

/**
 * {@snippet lang=c : typedef Double Float64;}
 */
typealias Float64 = Double

/**
 * {@snippet lang=c : typedef Long Size;}
 */
typealias Size = Long

/**
 * {@snippet lang=c : typedef Short OSErr;}
 */
typealias OSErr = Short

/**
 * {@snippet lang=c : typedef Int OSStatus;}
 */
typealias OSStatus = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Long ByteCount;}
 */
typealias ByteCount = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long ByteOffset;}
 */
typealias ByteOffset = Long

/**
 * {@snippet lang=c : typedef Int Duration;}
 */
typealias Duration = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int OptionBits;}
 */
typealias OptionBits = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Long ItemCount;}
 */
typealias ItemCount = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int PBVersion;}
 */
typealias PBVersion = Int

/**
 * {@snippet lang=c : typedef Short ScriptCode;}
 */
typealias ScriptCode = Short

/**
 * {@snippet lang=c : typedef Short LangCode;}
 */
typealias LangCode = Short

/**
 * {@snippet lang=c : typedef Short RegionCode;}
 */
typealias RegionCode = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int FourCharCode;}
 */
typealias FourCharCode = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int OSType;}
 */
typealias OSType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ResType;}
 */
typealias ResType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Char Boolean;}
 */
typealias Boolean_ = Byte

/**
 * {@snippet lang=c : typedef (Void)* SRefCon;}
 */
typealias SRefCon = MemorySegment

/**
 * {@snippet lang=c : typedef UNSIGNED = Int UnicodeScalarValue;}
 */
typealias UnicodeScalarValue = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int UTF32Char;}
 */
typealias UTF32Char = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short UniChar;}
 */
typealias UniChar = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short UTF16Char;}
 */
typealias UTF16Char = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Char UTF8Char;}
 */
typealias UTF8Char = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = Long UniCharCount;}
 */
typealias UniCharCount = Long

/**
 * {@snippet lang=c : STRUCT ProcessSerialNumber
 */
class ProcessSerialNumber {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(2).withName("highLongOfPSN"),
            ValueLayout.JAVA_INT.withByteAlignment(2).withName("lowLongOfPSN")
        ).withByteAlignment(2L).withName("ProcessSerialNumber")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val highLongOfPSN_VH: VarHandle = layout.varHandle(groupElement("highLongOfPSN"))

    @Suppress("UNCHECKED_CAST")
    fun highLongOfPSN(segment: MemorySegment): Int =
        highLongOfPSN_VH.get(segment, 0L) as Int

    fun highLongOfPSN(segment: MemorySegment, value: Int) =
        highLongOfPSN_VH.set(segment, 0L, value)

    val lowLongOfPSN_VH: VarHandle = layout.varHandle(groupElement("lowLongOfPSN"))

    @Suppress("UNCHECKED_CAST")
    fun lowLongOfPSN(segment: MemorySegment): Int =
        lowLongOfPSN_VH.get(segment, 0L) as Int

    fun lowLongOfPSN(segment: MemorySegment, value: Int) =
        lowLongOfPSN_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef Short CharParameter;}
 */
typealias CharParameter = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Char Style;}
 */
typealias Style = Byte

/**
 * {@snippet lang=c : typedef Short StyleParameter;}
 */
typealias StyleParameter = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Char StyleField;}
 */
typealias StyleField = Byte

/**
 * {@snippet lang=c : typedef Int TimeValue;}
 */
typealias TimeValue = Int

/**
 * {@snippet lang=c : typedef Int TimeScale;}
 */
typealias TimeScale = Int

/**
 * {@snippet lang=c : typedef LongLong TimeValue64;}
 */
typealias TimeValue64 = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Char Byte;}
 */
typealias Byte_ = Byte

/**
 * {@snippet lang=c : typedef SIGNED = Char SignedByte;}
 */
typealias SignedByte = Byte

/**
 * {@snippet lang=c : typedef SIGNED = Char VHSelect;}
 */
typealias VHSelect = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong CFAllocatorTypeID;}
 */
typealias CFAllocatorTypeID = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long CFTypeID;}
 */
typealias CFTypeID = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long CFOptionFlags;}
 */
typealias CFOptionFlags = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long CFHashCode;}
 */
typealias CFHashCode = Long

/**
 * {@snippet lang=c : typedef Long CFIndex;}
 */
typealias CFIndex = Long

/**
 * {@snippet lang=c : typedef (Void)* CFTypeRef;}
 */
typealias CFTypeRef = MemorySegment

/**
 * {@snippet lang=c : STRUCT __CFString
 */
class _CFStringPointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef (Declared(__CFString))* CFStringRef;}
 */
typealias CFStringRef = _CFStringPointer

/**
 * {@snippet lang=c : typedef (Declared(__CFString))* CFMutableStringRef;}
 */
typealias CFMutableStringRef = _CFStringPointer

/**
 * {@snippet lang=c : typedef (Void)* CFPropertyListRef;}
 */
typealias CFPropertyListRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(CFComparisonResult)((Void)*,(Void)*,(Void)*))* CFComparatorFunction;}
 */
typealias CFComparatorFunction = MemorySegment

/**
 * {@snippet lang=c : STRUCT CFRange
 */
class CFRange {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("location"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("length")
        ).withByteAlignment(8L).withName("CFRange")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val location_VH: VarHandle = layout.varHandle(groupElement("location"))

    @Suppress("UNCHECKED_CAST")
    fun location(segment: MemorySegment): Long =
        location_VH.get(segment, 0L) as Long

    fun location(segment: MemorySegment, value: Long) =
        location_VH.set(segment, 0L, value)

    val length_VH: VarHandle = layout.varHandle(groupElement("length"))

    @Suppress("UNCHECKED_CAST")
    fun length(segment: MemorySegment): Long =
        length_VH.get(segment, 0L) as Long

    fun length(segment: MemorySegment, value: Long) =
        length_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Declared(__CFNull))* CFNullRef;}
 */
typealias CFNullRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFAllocator))* CFAllocatorRef;}
 */
typealias CFAllocatorRef = MemorySegment

/**
 * {@snippet lang=c : typedef ((Void)*((Void)*))* CFAllocatorRetainCallBack;}
 */
typealias CFAllocatorRetainCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Void)*))* CFAllocatorReleaseCallBack;}
 */
typealias CFAllocatorReleaseCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef ((Declared(__CFString))*((Void)*))* CFAllocatorCopyDescriptionCallBack;}
 */
typealias CFAllocatorCopyDescriptionCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef ((Void)*(Long,UNSIGNED = Long,(Void)*))* CFAllocatorAllocateCallBack;}
 */
typealias CFAllocatorAllocateCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef ((Void)*((Void)*,Long,UNSIGNED = Long,(Void)*))* CFAllocatorReallocateCallBack;}
 */
typealias CFAllocatorReallocateCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Void)*,(Void)*))* CFAllocatorDeallocateCallBack;}
 */
typealias CFAllocatorDeallocateCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (Long(Long,UNSIGNED = Long,(Void)*))* CFAllocatorPreferredSizeCallBack;}
 */
typealias CFAllocatorPreferredSizeCallBack = MemorySegment

/**
 * {@snippet lang=c : STRUCT CFAllocatorContext
 */
class CFAllocatorContext {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("version"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("info"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("retain"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("release"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("copyDescription"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("allocate"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("reallocate"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("deallocate"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("preferredSize")
        ).withByteAlignment(8L).withName("CFAllocatorContext")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Long =
        version_VH.get(segment, 0L) as Long

    fun version(segment: MemorySegment, value: Long) =
        version_VH.set(segment, 0L, value)

    val info_VH: VarHandle = layout.varHandle(groupElement("info"))

    @Suppress("UNCHECKED_CAST")
    fun info(segment: MemorySegment): MemorySegment =
        info_VH.get(segment, 0L) as MemorySegment

    fun info(segment: MemorySegment, value: MemorySegment) =
        info_VH.set(segment, 0L, value)

    val retain_VH: VarHandle = layout.varHandle(groupElement("retain"))

    @Suppress("UNCHECKED_CAST")
    fun retain(segment: MemorySegment): MemorySegment =
        retain_VH.get(segment, 0L) as MemorySegment

    fun retain(segment: MemorySegment, value: MemorySegment) =
        retain_VH.set(segment, 0L, value)

    val release_VH: VarHandle = layout.varHandle(groupElement("release"))

    @Suppress("UNCHECKED_CAST")
    fun release(segment: MemorySegment): MemorySegment =
        release_VH.get(segment, 0L) as MemorySegment

    fun release(segment: MemorySegment, value: MemorySegment) =
        release_VH.set(segment, 0L, value)

    val copyDescription_VH: VarHandle = layout.varHandle(groupElement("copyDescription"))

    @Suppress("UNCHECKED_CAST")
    fun copyDescription(segment: MemorySegment): MemorySegment =
        copyDescription_VH.get(segment, 0L) as MemorySegment

    fun copyDescription(segment: MemorySegment, value: MemorySegment) =
        copyDescription_VH.set(segment, 0L, value)

    val allocate_VH: VarHandle = layout.varHandle(groupElement("allocate"))

    @Suppress("UNCHECKED_CAST")
    fun allocate(segment: MemorySegment): MemorySegment =
        allocate_VH.get(segment, 0L) as MemorySegment

    fun allocate(segment: MemorySegment, value: MemorySegment) =
        allocate_VH.set(segment, 0L, value)

    val reallocate_VH: VarHandle = layout.varHandle(groupElement("reallocate"))

    @Suppress("UNCHECKED_CAST")
    fun reallocate(segment: MemorySegment): MemorySegment =
        reallocate_VH.get(segment, 0L) as MemorySegment

    fun reallocate(segment: MemorySegment, value: MemorySegment) =
        reallocate_VH.set(segment, 0L, value)

    val deallocate_VH: VarHandle = layout.varHandle(groupElement("deallocate"))

    @Suppress("UNCHECKED_CAST")
    fun deallocate(segment: MemorySegment): MemorySegment =
        deallocate_VH.get(segment, 0L) as MemorySegment

    fun deallocate(segment: MemorySegment, value: MemorySegment) =
        deallocate_VH.set(segment, 0L, value)

    val preferredSize_VH: VarHandle = layout.varHandle(groupElement("preferredSize"))

    @Suppress("UNCHECKED_CAST")
    fun preferredSize(segment: MemorySegment): MemorySegment =
        preferredSize_VH.get(segment, 0L) as MemorySegment

    fun preferredSize(segment: MemorySegment, value: MemorySegment) =
        preferredSize_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef UNSIGNED = Long ptrauth_extra_data_t;}
 */
typealias ptrauth_extra_data_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long ptrauth_generic_signature_t;}
 */
typealias ptrauth_generic_signature_t = Long

/**
 * {@snippet lang=c : typedef ((Void)*((Declared(__CFAllocator))*,(Void)*))* CFArrayRetainCallBack;}
 */
typealias CFArrayRetainCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Declared(__CFAllocator))*,(Void)*))* CFArrayReleaseCallBack;}
 */
typealias CFArrayReleaseCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef ((Declared(__CFString))*((Void)*))* CFArrayCopyDescriptionCallBack;}
 */
typealias CFArrayCopyDescriptionCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (UNSIGNED = Char((Void)*,(Void)*))* CFArrayEqualCallBack;}
 */
typealias CFArrayEqualCallBack = MemorySegment

/**
 * {@snippet lang=c : STRUCT CFArrayCallBacks
 */
class CFArrayCallBacks {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("version"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("retain"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("release"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("copyDescription"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("equal")
        ).withByteAlignment(8L).withName("CFArrayCallBacks")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Long =
        version_VH.get(segment, 0L) as Long

    fun version(segment: MemorySegment, value: Long) =
        version_VH.set(segment, 0L, value)

    val retain_VH: VarHandle = layout.varHandle(groupElement("retain"))

    @Suppress("UNCHECKED_CAST")
    fun retain(segment: MemorySegment): MemorySegment =
        retain_VH.get(segment, 0L) as MemorySegment

    fun retain(segment: MemorySegment, value: MemorySegment) =
        retain_VH.set(segment, 0L, value)

    val release_VH: VarHandle = layout.varHandle(groupElement("release"))

    @Suppress("UNCHECKED_CAST")
    fun release(segment: MemorySegment): MemorySegment =
        release_VH.get(segment, 0L) as MemorySegment

    fun release(segment: MemorySegment, value: MemorySegment) =
        release_VH.set(segment, 0L, value)

    val copyDescription_VH: VarHandle = layout.varHandle(groupElement("copyDescription"))

    @Suppress("UNCHECKED_CAST")
    fun copyDescription(segment: MemorySegment): MemorySegment =
        copyDescription_VH.get(segment, 0L) as MemorySegment

    fun copyDescription(segment: MemorySegment, value: MemorySegment) =
        copyDescription_VH.set(segment, 0L, value)

    val equal_VH: VarHandle = layout.varHandle(groupElement("equal"))

    @Suppress("UNCHECKED_CAST")
    fun equal(segment: MemorySegment): MemorySegment =
        equal_VH.get(segment, 0L) as MemorySegment

    fun equal(segment: MemorySegment, value: MemorySegment) =
        equal_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Void((Void)*,(Void)*))* CFArrayApplierFunction;}
 */
typealias CFArrayApplierFunction = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFArray))* CFArrayRef;}
 */
typealias CFArrayRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFArray))* CFMutableArrayRef;}
 */
typealias CFMutableArrayRef = MemorySegment

/**
 * {@snippet lang=c : typedef ((Void)*((Declared(__CFAllocator))*,(Void)*))* CFBagRetainCallBack;}
 */
typealias CFBagRetainCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Declared(__CFAllocator))*,(Void)*))* CFBagReleaseCallBack;}
 */
typealias CFBagReleaseCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef ((Declared(__CFString))*((Void)*))* CFBagCopyDescriptionCallBack;}
 */
typealias CFBagCopyDescriptionCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (UNSIGNED = Char((Void)*,(Void)*))* CFBagEqualCallBack;}
 */
typealias CFBagEqualCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (UNSIGNED = Long((Void)*))* CFBagHashCallBack;}
 */
typealias CFBagHashCallBack = MemorySegment

/**
 * {@snippet lang=c : STRUCT CFBagCallBacks
 */
class CFBagCallBacks {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("version"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("retain"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("release"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("copyDescription"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("equal"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("hash")
        ).withByteAlignment(8L).withName("CFBagCallBacks")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Long =
        version_VH.get(segment, 0L) as Long

    fun version(segment: MemorySegment, value: Long) =
        version_VH.set(segment, 0L, value)

    val retain_VH: VarHandle = layout.varHandle(groupElement("retain"))

    @Suppress("UNCHECKED_CAST")
    fun retain(segment: MemorySegment): MemorySegment =
        retain_VH.get(segment, 0L) as MemorySegment

    fun retain(segment: MemorySegment, value: MemorySegment) =
        retain_VH.set(segment, 0L, value)

    val release_VH: VarHandle = layout.varHandle(groupElement("release"))

    @Suppress("UNCHECKED_CAST")
    fun release(segment: MemorySegment): MemorySegment =
        release_VH.get(segment, 0L) as MemorySegment

    fun release(segment: MemorySegment, value: MemorySegment) =
        release_VH.set(segment, 0L, value)

    val copyDescription_VH: VarHandle = layout.varHandle(groupElement("copyDescription"))

    @Suppress("UNCHECKED_CAST")
    fun copyDescription(segment: MemorySegment): MemorySegment =
        copyDescription_VH.get(segment, 0L) as MemorySegment

    fun copyDescription(segment: MemorySegment, value: MemorySegment) =
        copyDescription_VH.set(segment, 0L, value)

    val equal_VH: VarHandle = layout.varHandle(groupElement("equal"))

    @Suppress("UNCHECKED_CAST")
    fun equal(segment: MemorySegment): MemorySegment =
        equal_VH.get(segment, 0L) as MemorySegment

    fun equal(segment: MemorySegment, value: MemorySegment) =
        equal_VH.set(segment, 0L, value)

    val hash_VH: VarHandle = layout.varHandle(groupElement("hash"))

    @Suppress("UNCHECKED_CAST")
    fun hash(segment: MemorySegment): MemorySegment =
        hash_VH.get(segment, 0L) as MemorySegment

    fun hash(segment: MemorySegment, value: MemorySegment) =
        hash_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Void((Void)*,(Void)*))* CFBagApplierFunction;}
 */
typealias CFBagApplierFunction = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFBag))* CFBagRef;}
 */
typealias CFBagRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFBag))* CFMutableBagRef;}
 */
typealias CFMutableBagRef = MemorySegment

/**
 * {@snippet lang=c : STRUCT CFBinaryHeapCompareContext
 */
class CFBinaryHeapCompareContext {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("version"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("info"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("retain"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("release"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("copyDescription")
        ).withByteAlignment(8L).withName("CFBinaryHeapCompareContext")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Long =
        version_VH.get(segment, 0L) as Long

    fun version(segment: MemorySegment, value: Long) =
        version_VH.set(segment, 0L, value)

    val info_VH: VarHandle = layout.varHandle(groupElement("info"))

    @Suppress("UNCHECKED_CAST")
    fun info(segment: MemorySegment): MemorySegment =
        info_VH.get(segment, 0L) as MemorySegment

    fun info(segment: MemorySegment, value: MemorySegment) =
        info_VH.set(segment, 0L, value)

    val retain_VH: VarHandle = layout.varHandle(groupElement("retain"))

    @Suppress("UNCHECKED_CAST")
    fun retain(segment: MemorySegment): MemorySegment =
        retain_VH.get(segment, 0L) as MemorySegment

    fun retain(segment: MemorySegment, value: MemorySegment) =
        retain_VH.set(segment, 0L, value)

    val release_VH: VarHandle = layout.varHandle(groupElement("release"))

    @Suppress("UNCHECKED_CAST")
    fun release(segment: MemorySegment): MemorySegment =
        release_VH.get(segment, 0L) as MemorySegment

    fun release(segment: MemorySegment, value: MemorySegment) =
        release_VH.set(segment, 0L, value)

    val copyDescription_VH: VarHandle = layout.varHandle(groupElement("copyDescription"))

    @Suppress("UNCHECKED_CAST")
    fun copyDescription(segment: MemorySegment): MemorySegment =
        copyDescription_VH.get(segment, 0L) as MemorySegment

    fun copyDescription(segment: MemorySegment, value: MemorySegment) =
        copyDescription_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT CFBinaryHeapCallBacks
 */
class CFBinaryHeapCallBacks {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("version"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("retain"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("release"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("copyDescription"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("compare")
        ).withByteAlignment(8L).withName("CFBinaryHeapCallBacks")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Long =
        version_VH.get(segment, 0L) as Long

    fun version(segment: MemorySegment, value: Long) =
        version_VH.set(segment, 0L, value)

    val retain_VH: VarHandle = layout.varHandle(groupElement("retain"))

    @Suppress("UNCHECKED_CAST")
    fun retain(segment: MemorySegment): MemorySegment =
        retain_VH.get(segment, 0L) as MemorySegment

    fun retain(segment: MemorySegment, value: MemorySegment) =
        retain_VH.set(segment, 0L, value)

    val release_VH: VarHandle = layout.varHandle(groupElement("release"))

    @Suppress("UNCHECKED_CAST")
    fun release(segment: MemorySegment): MemorySegment =
        release_VH.get(segment, 0L) as MemorySegment

    fun release(segment: MemorySegment, value: MemorySegment) =
        release_VH.set(segment, 0L, value)

    val copyDescription_VH: VarHandle = layout.varHandle(groupElement("copyDescription"))

    @Suppress("UNCHECKED_CAST")
    fun copyDescription(segment: MemorySegment): MemorySegment =
        copyDescription_VH.get(segment, 0L) as MemorySegment

    fun copyDescription(segment: MemorySegment, value: MemorySegment) =
        copyDescription_VH.set(segment, 0L, value)

    val compare_VH: VarHandle = layout.varHandle(groupElement("compare"))

    @Suppress("UNCHECKED_CAST")
    fun compare(segment: MemorySegment): MemorySegment =
        compare_VH.get(segment, 0L) as MemorySegment

    fun compare(segment: MemorySegment, value: MemorySegment) =
        compare_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Void((Void)*,(Void)*))* CFBinaryHeapApplierFunction;}
 */
typealias CFBinaryHeapApplierFunction = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFBinaryHeap))* CFBinaryHeapRef;}
 */
typealias CFBinaryHeapRef = MemorySegment

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CFBit;}
 */
typealias CFBit = Int

/**
 * {@snippet lang=c : typedef (Declared(__CFBitVector))* CFBitVectorRef;}
 */
typealias CFBitVectorRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFBitVector))* CFMutableBitVectorRef;}
 */
typealias CFMutableBitVectorRef = MemorySegment

/**
 * {@snippet lang=c : typedef Long CFByteOrder;}
 */
typealias CFByteOrder = Long

/**
 * {@snippet lang=c : STRUCT CFSwappedFloat32
 */
class CFSwappedFloat32 {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("v")
        ).withByteAlignment(4L).withName("CFSwappedFloat32")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val v_VH: VarHandle = layout.varHandle(groupElement("v"))

    @Suppress("UNCHECKED_CAST")
    fun v(segment: MemorySegment): Int =
        v_VH.get(segment, 0L) as Int

    fun v(segment: MemorySegment, value: Int) =
        v_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT CFSwappedFloat64
 */
class CFSwappedFloat64 {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("v")
        ).withByteAlignment(8L).withName("CFSwappedFloat64")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val v_VH: VarHandle = layout.varHandle(groupElement("v"))

    @Suppress("UNCHECKED_CAST")
    fun v(segment: MemorySegment): Long =
        v_VH.get(segment, 0L) as Long

    fun v(segment: MemorySegment, value: Long) =
        v_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef ((Void)*((Declared(__CFAllocator))*,(Void)*))* CFDictionaryRetainCallBack;}
 */
typealias CFDictionaryRetainCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Declared(__CFAllocator))*,(Void)*))* CFDictionaryReleaseCallBack;}
 */
typealias CFDictionaryReleaseCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef ((Declared(__CFString))*((Void)*))* CFDictionaryCopyDescriptionCallBack;}
 */
typealias CFDictionaryCopyDescriptionCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (UNSIGNED = Char((Void)*,(Void)*))* CFDictionaryEqualCallBack;}
 */
typealias CFDictionaryEqualCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (UNSIGNED = Long((Void)*))* CFDictionaryHashCallBack;}
 */
typealias CFDictionaryHashCallBack = MemorySegment

/**
 * {@snippet lang=c : STRUCT CFDictionaryKeyCallBacks
 */
class CFDictionaryKeyCallBacks {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("version"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("retain"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("release"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("copyDescription"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("equal"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("hash")
        ).withByteAlignment(8L).withName("CFDictionaryKeyCallBacks")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Long =
        version_VH.get(segment, 0L) as Long

    fun version(segment: MemorySegment, value: Long) =
        version_VH.set(segment, 0L, value)

    val retain_VH: VarHandle = layout.varHandle(groupElement("retain"))

    @Suppress("UNCHECKED_CAST")
    fun retain(segment: MemorySegment): MemorySegment =
        retain_VH.get(segment, 0L) as MemorySegment

    fun retain(segment: MemorySegment, value: MemorySegment) =
        retain_VH.set(segment, 0L, value)

    val release_VH: VarHandle = layout.varHandle(groupElement("release"))

    @Suppress("UNCHECKED_CAST")
    fun release(segment: MemorySegment): MemorySegment =
        release_VH.get(segment, 0L) as MemorySegment

    fun release(segment: MemorySegment, value: MemorySegment) =
        release_VH.set(segment, 0L, value)

    val copyDescription_VH: VarHandle = layout.varHandle(groupElement("copyDescription"))

    @Suppress("UNCHECKED_CAST")
    fun copyDescription(segment: MemorySegment): MemorySegment =
        copyDescription_VH.get(segment, 0L) as MemorySegment

    fun copyDescription(segment: MemorySegment, value: MemorySegment) =
        copyDescription_VH.set(segment, 0L, value)

    val equal_VH: VarHandle = layout.varHandle(groupElement("equal"))

    @Suppress("UNCHECKED_CAST")
    fun equal(segment: MemorySegment): MemorySegment =
        equal_VH.get(segment, 0L) as MemorySegment

    fun equal(segment: MemorySegment, value: MemorySegment) =
        equal_VH.set(segment, 0L, value)

    val hash_VH: VarHandle = layout.varHandle(groupElement("hash"))

    @Suppress("UNCHECKED_CAST")
    fun hash(segment: MemorySegment): MemorySegment =
        hash_VH.get(segment, 0L) as MemorySegment

    fun hash(segment: MemorySegment, value: MemorySegment) =
        hash_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT CFDictionaryValueCallBacks
 */
class CFDictionaryValueCallBacks {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("version"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("retain"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("release"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("copyDescription"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("equal")
        ).withByteAlignment(8L).withName("CFDictionaryValueCallBacks")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Long =
        version_VH.get(segment, 0L) as Long

    fun version(segment: MemorySegment, value: Long) =
        version_VH.set(segment, 0L, value)

    val retain_VH: VarHandle = layout.varHandle(groupElement("retain"))

    @Suppress("UNCHECKED_CAST")
    fun retain(segment: MemorySegment): MemorySegment =
        retain_VH.get(segment, 0L) as MemorySegment

    fun retain(segment: MemorySegment, value: MemorySegment) =
        retain_VH.set(segment, 0L, value)

    val release_VH: VarHandle = layout.varHandle(groupElement("release"))

    @Suppress("UNCHECKED_CAST")
    fun release(segment: MemorySegment): MemorySegment =
        release_VH.get(segment, 0L) as MemorySegment

    fun release(segment: MemorySegment, value: MemorySegment) =
        release_VH.set(segment, 0L, value)

    val copyDescription_VH: VarHandle = layout.varHandle(groupElement("copyDescription"))

    @Suppress("UNCHECKED_CAST")
    fun copyDescription(segment: MemorySegment): MemorySegment =
        copyDescription_VH.get(segment, 0L) as MemorySegment

    fun copyDescription(segment: MemorySegment, value: MemorySegment) =
        copyDescription_VH.set(segment, 0L, value)

    val equal_VH: VarHandle = layout.varHandle(groupElement("equal"))

    @Suppress("UNCHECKED_CAST")
    fun equal(segment: MemorySegment): MemorySegment =
        equal_VH.get(segment, 0L) as MemorySegment

    fun equal(segment: MemorySegment, value: MemorySegment) =
        equal_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Void((Void)*,(Void)*,(Void)*))* CFDictionaryApplierFunction;}
 */
typealias CFDictionaryApplierFunction = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFDictionary))* CFDictionaryRef;}
 */
typealias CFDictionaryRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFDictionary))* CFMutableDictionaryRef;}
 */
typealias CFMutableDictionaryRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFString))* CFNotificationName;}
 */
typealias CFNotificationName = _CFStringPointer

/**
 * {@snippet lang=c : typedef (Declared(__CFNotificationCenter))* CFNotificationCenterRef;}
 */
typealias CFNotificationCenterRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Declared(__CFNotificationCenter))*,(Void)*,(Declared(__CFString))*,(Void)*,(Declared(__CFDictionary))*))* CFNotificationCallback;}
 */
typealias CFNotificationCallback = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFString))* CFLocaleIdentifier;}
 */
typealias CFLocaleIdentifier = _CFStringPointer

/**
 * {@snippet lang=c : typedef (Declared(__CFString))* CFLocaleKey;}
 */
typealias CFLocaleKey = _CFStringPointer

/**
 * {@snippet lang=c : typedef (Declared(__CFLocale))* CFLocaleRef;}
 */
typealias CFLocaleRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFString))* CFCalendarIdentifier;}
 */
typealias CFCalendarIdentifier = _CFStringPointer

/**
 * {@snippet lang=c : typedef Double CFTimeInterval;}
 */
typealias CFTimeInterval = Double

/**
 * {@snippet lang=c : typedef Double CFAbsoluteTime;}
 */
typealias CFAbsoluteTime = Double

/**
 * {@snippet lang=c : typedef (Declared(__CFDate))* CFDateRef;}
 */
typealias CFDateRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFTimeZone))* CFTimeZoneRef;}
 */
typealias CFTimeZoneRef = MemorySegment

/**
 * {@snippet lang=c : STRUCT CFGregorianDate
 */
class CFGregorianDate {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("year"),
            ValueLayout.JAVA_BYTE.withByteAlignment(1).withName("month"),
            ValueLayout.JAVA_BYTE.withByteAlignment(1).withName("day"),
            ValueLayout.JAVA_BYTE.withByteAlignment(1).withName("hour"),
            ValueLayout.JAVA_BYTE.withByteAlignment(1).withName("minute"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8).withName("second")
        ).withByteAlignment(8L).withName("CFGregorianDate")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val year_VH: VarHandle = layout.varHandle(groupElement("year"))

    @Suppress("UNCHECKED_CAST")
    fun year(segment: MemorySegment): Int =
        year_VH.get(segment, 0L) as Int

    fun year(segment: MemorySegment, value: Int) =
        year_VH.set(segment, 0L, value)

    val month_VH: VarHandle = layout.varHandle(groupElement("month"))

    @Suppress("UNCHECKED_CAST")
    fun month(segment: MemorySegment): Byte =
        month_VH.get(segment, 0L) as Byte

    fun month(segment: MemorySegment, value: Byte) =
        month_VH.set(segment, 0L, value)

    val day_VH: VarHandle = layout.varHandle(groupElement("day"))

    @Suppress("UNCHECKED_CAST")
    fun day(segment: MemorySegment): Byte =
        day_VH.get(segment, 0L) as Byte

    fun day(segment: MemorySegment, value: Byte) =
        day_VH.set(segment, 0L, value)

    val hour_VH: VarHandle = layout.varHandle(groupElement("hour"))

    @Suppress("UNCHECKED_CAST")
    fun hour(segment: MemorySegment): Byte =
        hour_VH.get(segment, 0L) as Byte

    fun hour(segment: MemorySegment, value: Byte) =
        hour_VH.set(segment, 0L, value)

    val minute_VH: VarHandle = layout.varHandle(groupElement("minute"))

    @Suppress("UNCHECKED_CAST")
    fun minute(segment: MemorySegment): Byte =
        minute_VH.get(segment, 0L) as Byte

    fun minute(segment: MemorySegment, value: Byte) =
        minute_VH.set(segment, 0L, value)

    val second_VH: VarHandle = layout.varHandle(groupElement("second"))

    @Suppress("UNCHECKED_CAST")
    fun second(segment: MemorySegment): Double =
        second_VH.get(segment, 0L) as Double

    fun second(segment: MemorySegment, value: Double) =
        second_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT CFGregorianUnits
 */
class CFGregorianUnits {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("years"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("months"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("days"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("hours"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("minutes"),
            MemoryLayout.paddingLayout(4L),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8).withName("seconds")
        ).withByteAlignment(8L).withName("CFGregorianUnits")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val years_VH: VarHandle = layout.varHandle(groupElement("years"))

    @Suppress("UNCHECKED_CAST")
    fun years(segment: MemorySegment): Int =
        years_VH.get(segment, 0L) as Int

    fun years(segment: MemorySegment, value: Int) =
        years_VH.set(segment, 0L, value)

    val months_VH: VarHandle = layout.varHandle(groupElement("months"))

    @Suppress("UNCHECKED_CAST")
    fun months(segment: MemorySegment): Int =
        months_VH.get(segment, 0L) as Int

    fun months(segment: MemorySegment, value: Int) =
        months_VH.set(segment, 0L, value)

    val days_VH: VarHandle = layout.varHandle(groupElement("days"))

    @Suppress("UNCHECKED_CAST")
    fun days(segment: MemorySegment): Int =
        days_VH.get(segment, 0L) as Int

    fun days(segment: MemorySegment, value: Int) =
        days_VH.set(segment, 0L, value)

    val hours_VH: VarHandle = layout.varHandle(groupElement("hours"))

    @Suppress("UNCHECKED_CAST")
    fun hours(segment: MemorySegment): Int =
        hours_VH.get(segment, 0L) as Int

    fun hours(segment: MemorySegment, value: Int) =
        hours_VH.set(segment, 0L, value)

    val minutes_VH: VarHandle = layout.varHandle(groupElement("minutes"))

    @Suppress("UNCHECKED_CAST")
    fun minutes(segment: MemorySegment): Int =
        minutes_VH.get(segment, 0L) as Int

    fun minutes(segment: MemorySegment, value: Int) =
        minutes_VH.set(segment, 0L, value)

    val seconds_VH: VarHandle = layout.varHandle(groupElement("seconds"))

    @Suppress("UNCHECKED_CAST")
    fun seconds(segment: MemorySegment): Double =
        seconds_VH.get(segment, 0L) as Double

    fun seconds(segment: MemorySegment, value: Double) =
        seconds_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Declared(__CFData))* CFDataRef;}
 */
typealias CFDataRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFData))* CFMutableDataRef;}
 */
typealias CFMutableDataRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFCharacterSet))* CFCharacterSetRef;}
 */
typealias CFCharacterSetRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFCharacterSet))* CFMutableCharacterSetRef;}
 */
typealias CFMutableCharacterSetRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFString))* CFErrorDomain;}
 */
typealias CFErrorDomain = _CFStringPointer

/**
 * {@snippet lang=c : typedef (Declared(__CFError))* CFErrorRef;}
 */
typealias CFErrorRef = MemorySegment

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CFStringEncoding;}
 */
typealias CFStringEncoding = Int

/**
 * {@snippet lang=c : STRUCT CFStringInlineBuffer
 */
class CFStringInlineBuffer {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            MemoryLayout.sequenceLayout(64, ValueLayout.JAVA_SHORT.withByteAlignment(2)).withByteAlignment(2).withName("buffer"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("theString"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("directUniCharBuffer"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("directCStringBuffer"),
            CFRange.layout.withByteAlignment(8).withName("rangeToBuffer"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("bufferedRangeStart"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("bufferedRangeEnd")
        ).withByteAlignment(8L).withName("CFStringInlineBuffer")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    fun buffer(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("buffer")), layout.select(groupElement("buffer")).byteSize())

    val theString_VH: VarHandle = layout.varHandle(groupElement("theString"))

    @Suppress("UNCHECKED_CAST")
    fun theString(segment: MemorySegment): MemorySegment =
        theString_VH.get(segment, 0L) as MemorySegment

    fun theString(segment: MemorySegment, value: MemorySegment) =
        theString_VH.set(segment, 0L, value)

    val directUniCharBuffer_VH: VarHandle = layout.varHandle(groupElement("directUniCharBuffer"))

    @Suppress("UNCHECKED_CAST")
    fun directUniCharBuffer(segment: MemorySegment): MemorySegment =
        directUniCharBuffer_VH.get(segment, 0L) as MemorySegment

    fun directUniCharBuffer(segment: MemorySegment, value: MemorySegment) =
        directUniCharBuffer_VH.set(segment, 0L, value)

    val directCStringBuffer_VH: VarHandle = layout.varHandle(groupElement("directCStringBuffer"))

    @Suppress("UNCHECKED_CAST")
    fun directCStringBuffer(segment: MemorySegment): MemorySegment =
        directCStringBuffer_VH.get(segment, 0L) as MemorySegment

    fun directCStringBuffer(segment: MemorySegment, value: MemorySegment) =
        directCStringBuffer_VH.set(segment, 0L, value)

    fun rangeToBuffer(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("rangeToBuffer")), layout.select(groupElement("rangeToBuffer")).byteSize())

    val bufferedRangeStart_VH: VarHandle = layout.varHandle(groupElement("bufferedRangeStart"))

    @Suppress("UNCHECKED_CAST")
    fun bufferedRangeStart(segment: MemorySegment): Long =
        bufferedRangeStart_VH.get(segment, 0L) as Long

    fun bufferedRangeStart(segment: MemorySegment, value: Long) =
        bufferedRangeStart_VH.set(segment, 0L, value)

    val bufferedRangeEnd_VH: VarHandle = layout.varHandle(groupElement("bufferedRangeEnd"))

    @Suppress("UNCHECKED_CAST")
    fun bufferedRangeEnd(segment: MemorySegment): Long =
        bufferedRangeEnd_VH.get(segment, 0L) as Long

    fun bufferedRangeEnd(segment: MemorySegment, value: Long) =
        bufferedRangeEnd_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Declared(__CFCalendar))* CFCalendarRef;}
 */
typealias CFCalendarRef = MemorySegment

/**
 * {@snippet lang=c : typedef Double CGFloat;}
 */
typealias CGFloat = Double

/**
 * {@snippet lang=c : STRUCT CGPoint
 */
class CGPoint internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("x"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("y")
        ).withByteAlignment(8L).withName("CGPoint")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): CGPoint =
            CGPoint(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): CGPointPointer =
            CGPointPointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): CGPoint =
            CGPoint(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): CGPoint =
            CGPoint(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): CGPointPointer =
            CGPointPointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(x: Double, y: Double) : this(Arena.ofAuto().allocate(layout)) {
        x(x)
        y(y)
    }

    private val x_VH: VarHandle = layout.varHandle(groupElement("x"))

    fun x(): Double = x_VH.get(segment, 0L) as Double

    fun x(value: Double) =
        x_VH.set(segment, 0L, value)

    var x: Double
        get() = x()
        set(value) = x(value)

    private val y_VH: VarHandle = layout.varHandle(groupElement("y"))

    fun y(): Double = y_VH.get(segment, 0L) as Double

    fun y(value: Double) =
        y_VH.set(segment, 0L, value)

    var y: Double
        get() = y()
        set(value) = y(value)
} // End class

class CGPointPointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): CGPoint {
        val offset = CGPoint.byteSize * index
        val bytes = CGPoint.byteSize * (index + 1L)
        return CGPoint(segment.reinterpret(bytes).asSlice(offset, CGPoint.byteSize))
    }
}

/**
 * {@snippet lang=c : STRUCT CGSize
 */
class CGSize internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("width"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("height")
        ).withByteAlignment(8L).withName("CGSize")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): CGSize =
            CGSize(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): CGSizePointer =
            CGSizePointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): CGSize =
            CGSize(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): CGSize =
            CGSize(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): CGSizePointer =
            CGSizePointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(width: Double, height: Double) : this(Arena.ofAuto().allocate(layout)) {
        width(width)
        height(height)
    }

    private val width_VH: VarHandle = layout.varHandle(groupElement("width"))

    fun width(): Double = width_VH.get(segment, 0L) as Double

    fun width(value: Double) =
        width_VH.set(segment, 0L, value)

    var width: Double
        get() = width()
        set(value) = width(value)

    private val height_VH: VarHandle = layout.varHandle(groupElement("height"))

    fun height(): Double = height_VH.get(segment, 0L) as Double

    fun height(value: Double) =
        height_VH.set(segment, 0L, value)

    var height: Double
        get() = height()
        set(value) = height(value)
} // End class

class CGSizePointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): CGSize {
        val offset = CGSize.byteSize * index
        val bytes = CGSize.byteSize * (index + 1L)
        return CGSize(segment.reinterpret(bytes).asSlice(offset, CGSize.byteSize))
    }
}

/**
 * {@snippet lang=c : STRUCT CGVector
 */
class CGVector {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8).withName("dx"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8).withName("dy")
        ).withByteAlignment(8L).withName("CGVector")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val dx_VH: VarHandle = layout.varHandle(groupElement("dx"))

    @Suppress("UNCHECKED_CAST")
    fun dx(segment: MemorySegment): Double =
        dx_VH.get(segment, 0L) as Double

    fun dx(segment: MemorySegment, value: Double) =
        dx_VH.set(segment, 0L, value)

    val dy_VH: VarHandle = layout.varHandle(groupElement("dy"))

    @Suppress("UNCHECKED_CAST")
    fun dy(segment: MemorySegment): Double =
        dy_VH.get(segment, 0L) as Double

    fun dy(segment: MemorySegment, value: Double) =
        dy_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT CGRect
 */
class CGRect internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            CGPoint.layout.withByteAlignment(8L).withName("origin"),
            CGSize.layout.withByteAlignment(8L).withName("size")
        ).withByteAlignment(8L).withName("CGRect")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): CGRect =
            CGRect(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): CGRectPointer =
            CGRectPointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): CGRect =
            CGRect(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): CGRect =
            CGRect(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): CGRectPointer =
            CGRectPointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(origin: CGPoint, size: CGSize) : this(Arena.ofAuto().allocate(layout)) {
        origin(origin)
        size(size)
    }

    fun origin(): CGPoint =
        CGPoint(segment.asSlice(layout.byteOffset(groupElement("origin")), CGPoint.byteSize))

    fun origin(value: CGPoint) =
        MemorySegment.copy(value.segment, 0L, segment, layout.byteOffset(groupElement("origin")), CGPoint.byteSize)

    var origin: CGPoint
        get() = origin()
        set(value) = origin(value)

    fun size(): CGSize =
        CGSize(segment.asSlice(layout.byteOffset(groupElement("size")), CGSize.byteSize))

    fun size(value: CGSize) =
        MemorySegment.copy(value.segment, 0L, segment, layout.byteOffset(groupElement("size")), CGSize.byteSize)

    var size: CGSize
        get() = size()
        set(value) = size(value)
} // End class

class CGRectPointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): CGRect {
        val offset = CGRect.byteSize * index
        val bytes = CGRect.byteSize * (index + 1L)
        return CGRect(segment.reinterpret(bytes).asSlice(offset, CGRect.byteSize))
    }
}

/**
 * {@snippet lang=c : STRUCT CGAffineTransform
 */
class CGAffineTransform internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("a"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("b"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("c"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("d"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("tx"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("ty")
        ).withByteAlignment(8L).withName("CGAffineTransform")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): CGAffineTransform =
            CGAffineTransform(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): CGAffineTransformPointer =
            CGAffineTransformPointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): CGAffineTransform =
            CGAffineTransform(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): CGAffineTransform =
            CGAffineTransform(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): CGAffineTransformPointer =
            CGAffineTransformPointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(a: Double, b: Double, c: Double, d: Double, tx: Double, ty: Double) : this(Arena.ofAuto().allocate(layout)) {
        a(a)
        b(b)
        c(c)
        d(d)
        tx(tx)
        ty(ty)
    }

    private val a_VH: VarHandle = layout.varHandle(groupElement("a"))

    fun a(): Double = a_VH.get(segment, 0L) as Double

    fun a(value: Double) =
        a_VH.set(segment, 0L, value)

    var a: Double
        get() = a()
        set(value) = a(value)

    private val b_VH: VarHandle = layout.varHandle(groupElement("b"))

    fun b(): Double = b_VH.get(segment, 0L) as Double

    fun b(value: Double) =
        b_VH.set(segment, 0L, value)

    var b: Double
        get() = b()
        set(value) = b(value)

    private val c_VH: VarHandle = layout.varHandle(groupElement("c"))

    fun c(): Double = c_VH.get(segment, 0L) as Double

    fun c(value: Double) =
        c_VH.set(segment, 0L, value)

    var c: Double
        get() = c()
        set(value) = c(value)

    private val d_VH: VarHandle = layout.varHandle(groupElement("d"))

    fun d(): Double = d_VH.get(segment, 0L) as Double

    fun d(value: Double) =
        d_VH.set(segment, 0L, value)

    var d: Double
        get() = d()
        set(value) = d(value)

    private val tx_VH: VarHandle = layout.varHandle(groupElement("tx"))

    fun tx(): Double = tx_VH.get(segment, 0L) as Double

    fun tx(value: Double) =
        tx_VH.set(segment, 0L, value)

    var tx: Double
        get() = tx()
        set(value) = tx(value)

    private val ty_VH: VarHandle = layout.varHandle(groupElement("ty"))

    fun ty(): Double = ty_VH.get(segment, 0L) as Double

    fun ty(value: Double) =
        ty_VH.set(segment, 0L, value)

    var ty: Double
        get() = ty()
        set(value) = ty(value)
} // End class

class CGAffineTransformPointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): CGAffineTransform {
        val offset = CGAffineTransform.byteSize * index
        val bytes = CGAffineTransform.byteSize * (index + 1L)
        return CGAffineTransform(segment.reinterpret(bytes).asSlice(offset, CGAffineTransform.byteSize))
    }
}

/**
 * {@snippet lang=c : STRUCT CGAffineTransformComponents
 */
class CGAffineTransformComponents {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            CGSize.layout.withByteAlignment(8).withName("scale"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8).withName("horizontalShear"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8).withName("rotation"),
            CGVector.layout.withByteAlignment(8).withName("translation")
        ).withByteAlignment(8L).withName("CGAffineTransformComponents")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    fun scale(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("scale")), layout.select(groupElement("scale")).byteSize())

    val horizontalShear_VH: VarHandle = layout.varHandle(groupElement("horizontalShear"))

    @Suppress("UNCHECKED_CAST")
    fun horizontalShear(segment: MemorySegment): Double =
        horizontalShear_VH.get(segment, 0L) as Double

    fun horizontalShear(segment: MemorySegment, value: Double) =
        horizontalShear_VH.set(segment, 0L, value)

    val rotation_VH: VarHandle = layout.varHandle(groupElement("rotation"))

    @Suppress("UNCHECKED_CAST")
    fun rotation(segment: MemorySegment): Double =
        rotation_VH.get(segment, 0L) as Double

    fun rotation(segment: MemorySegment, value: Double) =
        rotation_VH.set(segment, 0L, value)

    fun translation(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("translation")), layout.select(groupElement("translation")).byteSize())
} // End class

/**
 * {@snippet lang=c : typedef (Declared(__CFString))* CFDateFormatterKey;}
 */
typealias CFDateFormatterKey = _CFStringPointer

/**
 * {@snippet lang=c : typedef (Declared(__CFDateFormatter))* CFDateFormatterRef;}
 */
typealias CFDateFormatterRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFBoolean))* CFBooleanRef;}
 */
typealias CFBooleanRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFNumber))* CFNumberRef;}
 */
typealias CFNumberRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFString))* CFNumberFormatterKey;}
 */
typealias CFNumberFormatterKey = _CFStringPointer

/**
 * {@snippet lang=c : typedef (Declared(__CFNumberFormatter))* CFNumberFormatterRef;}
 */
typealias CFNumberFormatterRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFURL))* CFURLRef;}
 */
typealias CFURLRef = MemorySegment

/**
 * {@snippet lang=c : typedef UNSIGNED = Long CFURLBookmarkFileCreationOptions;}
 */
typealias CFURLBookmarkFileCreationOptions = Long

/**
 * {@snippet lang=c : typedef Int boolean_t;}
 */
typealias boolean_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int natural_t;}
 */
typealias natural_t = Int

/**
 * {@snippet lang=c : typedef Int integer_t;}
 */
typealias integer_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Long vm_offset_t;}
 */
typealias vm_offset_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long vm_size_t;}
 */
typealias vm_size_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong mach_vm_address_t;}
 */
typealias mach_vm_address_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong mach_vm_offset_t;}
 */
typealias mach_vm_offset_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong mach_vm_size_t;}
 */
typealias mach_vm_size_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong vm_map_offset_t;}
 */
typealias vm_map_offset_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong vm_map_address_t;}
 */
typealias vm_map_address_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong vm_map_size_t;}
 */
typealias vm_map_size_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int vm32_offset_t;}
 */
typealias vm32_offset_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int vm32_address_t;}
 */
typealias vm32_address_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int vm32_size_t;}
 */
typealias vm32_size_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Long mach_port_context_t;}
 */
typealias mach_port_context_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_port_name_t;}
 */
typealias mach_port_name_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_port_t;}
 */
typealias mach_port_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_port_right_t;}
 */
typealias mach_port_right_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_port_type_t;}
 */
typealias mach_port_type_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_port_urefs_t;}
 */
typealias mach_port_urefs_t = Int

/**
 * {@snippet lang=c : typedef Int mach_port_delta_t;}
 */
typealias mach_port_delta_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_port_seqno_t;}
 */
typealias mach_port_seqno_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_port_mscount_t;}
 */
typealias mach_port_mscount_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_port_msgcount_t;}
 */
typealias mach_port_msgcount_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_port_rights_t;}
 */
typealias mach_port_rights_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_port_srights_t;}
 */
typealias mach_port_srights_t = Int

/**
 * {@snippet lang=c : typedef Int mach_port_flavor_t;}
 */
typealias mach_port_flavor_t = Int

/**
 * {@snippet lang=c : typedef (Declared(__CFString))* CFRunLoopMode;}
 */
typealias CFRunLoopMode = _CFStringPointer

/**
 * {@snippet lang=c : STRUCT __CFRunLoop
 */
class _CFRunLoopPointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef (Declared(__CFRunLoop))* CFRunLoopRef;}
 */
typealias CFRunLoopRef = _CFRunLoopPointer

/**
 * {@snippet lang=c : typedef (Declared(__CFRunLoopSource))* CFRunLoopSourceRef;}
 */
typealias CFRunLoopSourceRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFRunLoopObserver))* CFRunLoopObserverRef;}
 */
typealias CFRunLoopObserverRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFRunLoopTimer))* CFRunLoopTimerRef;}
 */
typealias CFRunLoopTimerRef = MemorySegment

/**
 * {@snippet lang=c : STRUCT CFRunLoopSourceContext
 */
class CFRunLoopSourceContext {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("version"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("info"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("retain"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("release"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("copyDescription"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("equal"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("hash"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("schedule"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("cancel"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("perform")
        ).withByteAlignment(8L).withName("CFRunLoopSourceContext")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Long =
        version_VH.get(segment, 0L) as Long

    fun version(segment: MemorySegment, value: Long) =
        version_VH.set(segment, 0L, value)

    val info_VH: VarHandle = layout.varHandle(groupElement("info"))

    @Suppress("UNCHECKED_CAST")
    fun info(segment: MemorySegment): MemorySegment =
        info_VH.get(segment, 0L) as MemorySegment

    fun info(segment: MemorySegment, value: MemorySegment) =
        info_VH.set(segment, 0L, value)

    val retain_VH: VarHandle = layout.varHandle(groupElement("retain"))

    @Suppress("UNCHECKED_CAST")
    fun retain(segment: MemorySegment): MemorySegment =
        retain_VH.get(segment, 0L) as MemorySegment

    fun retain(segment: MemorySegment, value: MemorySegment) =
        retain_VH.set(segment, 0L, value)

    val release_VH: VarHandle = layout.varHandle(groupElement("release"))

    @Suppress("UNCHECKED_CAST")
    fun release(segment: MemorySegment): MemorySegment =
        release_VH.get(segment, 0L) as MemorySegment

    fun release(segment: MemorySegment, value: MemorySegment) =
        release_VH.set(segment, 0L, value)

    val copyDescription_VH: VarHandle = layout.varHandle(groupElement("copyDescription"))

    @Suppress("UNCHECKED_CAST")
    fun copyDescription(segment: MemorySegment): MemorySegment =
        copyDescription_VH.get(segment, 0L) as MemorySegment

    fun copyDescription(segment: MemorySegment, value: MemorySegment) =
        copyDescription_VH.set(segment, 0L, value)

    val equal_VH: VarHandle = layout.varHandle(groupElement("equal"))

    @Suppress("UNCHECKED_CAST")
    fun equal(segment: MemorySegment): MemorySegment =
        equal_VH.get(segment, 0L) as MemorySegment

    fun equal(segment: MemorySegment, value: MemorySegment) =
        equal_VH.set(segment, 0L, value)

    val hash_VH: VarHandle = layout.varHandle(groupElement("hash"))

    @Suppress("UNCHECKED_CAST")
    fun hash(segment: MemorySegment): MemorySegment =
        hash_VH.get(segment, 0L) as MemorySegment

    fun hash(segment: MemorySegment, value: MemorySegment) =
        hash_VH.set(segment, 0L, value)

    val schedule_VH: VarHandle = layout.varHandle(groupElement("schedule"))

    @Suppress("UNCHECKED_CAST")
    fun schedule(segment: MemorySegment): MemorySegment =
        schedule_VH.get(segment, 0L) as MemorySegment

    fun schedule(segment: MemorySegment, value: MemorySegment) =
        schedule_VH.set(segment, 0L, value)

    val cancel_VH: VarHandle = layout.varHandle(groupElement("cancel"))

    @Suppress("UNCHECKED_CAST")
    fun cancel(segment: MemorySegment): MemorySegment =
        cancel_VH.get(segment, 0L) as MemorySegment

    fun cancel(segment: MemorySegment, value: MemorySegment) =
        cancel_VH.set(segment, 0L, value)

    val perform_VH: VarHandle = layout.varHandle(groupElement("perform"))

    @Suppress("UNCHECKED_CAST")
    fun perform(segment: MemorySegment): MemorySegment =
        perform_VH.get(segment, 0L) as MemorySegment

    fun perform(segment: MemorySegment, value: MemorySegment) =
        perform_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT CFRunLoopSourceContext1
 */
class CFRunLoopSourceContext1 {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("version"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("info"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("retain"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("release"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("copyDescription"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("equal"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("hash"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("getPort"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("perform")
        ).withByteAlignment(8L).withName("CFRunLoopSourceContext1")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Long =
        version_VH.get(segment, 0L) as Long

    fun version(segment: MemorySegment, value: Long) =
        version_VH.set(segment, 0L, value)

    val info_VH: VarHandle = layout.varHandle(groupElement("info"))

    @Suppress("UNCHECKED_CAST")
    fun info(segment: MemorySegment): MemorySegment =
        info_VH.get(segment, 0L) as MemorySegment

    fun info(segment: MemorySegment, value: MemorySegment) =
        info_VH.set(segment, 0L, value)

    val retain_VH: VarHandle = layout.varHandle(groupElement("retain"))

    @Suppress("UNCHECKED_CAST")
    fun retain(segment: MemorySegment): MemorySegment =
        retain_VH.get(segment, 0L) as MemorySegment

    fun retain(segment: MemorySegment, value: MemorySegment) =
        retain_VH.set(segment, 0L, value)

    val release_VH: VarHandle = layout.varHandle(groupElement("release"))

    @Suppress("UNCHECKED_CAST")
    fun release(segment: MemorySegment): MemorySegment =
        release_VH.get(segment, 0L) as MemorySegment

    fun release(segment: MemorySegment, value: MemorySegment) =
        release_VH.set(segment, 0L, value)

    val copyDescription_VH: VarHandle = layout.varHandle(groupElement("copyDescription"))

    @Suppress("UNCHECKED_CAST")
    fun copyDescription(segment: MemorySegment): MemorySegment =
        copyDescription_VH.get(segment, 0L) as MemorySegment

    fun copyDescription(segment: MemorySegment, value: MemorySegment) =
        copyDescription_VH.set(segment, 0L, value)

    val equal_VH: VarHandle = layout.varHandle(groupElement("equal"))

    @Suppress("UNCHECKED_CAST")
    fun equal(segment: MemorySegment): MemorySegment =
        equal_VH.get(segment, 0L) as MemorySegment

    fun equal(segment: MemorySegment, value: MemorySegment) =
        equal_VH.set(segment, 0L, value)

    val hash_VH: VarHandle = layout.varHandle(groupElement("hash"))

    @Suppress("UNCHECKED_CAST")
    fun hash(segment: MemorySegment): MemorySegment =
        hash_VH.get(segment, 0L) as MemorySegment

    fun hash(segment: MemorySegment, value: MemorySegment) =
        hash_VH.set(segment, 0L, value)

    val getPort_VH: VarHandle = layout.varHandle(groupElement("getPort"))

    @Suppress("UNCHECKED_CAST")
    fun getPort(segment: MemorySegment): MemorySegment =
        getPort_VH.get(segment, 0L) as MemorySegment

    fun getPort(segment: MemorySegment, value: MemorySegment) =
        getPort_VH.set(segment, 0L, value)

    val perform_VH: VarHandle = layout.varHandle(groupElement("perform"))

    @Suppress("UNCHECKED_CAST")
    fun perform(segment: MemorySegment): MemorySegment =
        perform_VH.get(segment, 0L) as MemorySegment

    fun perform(segment: MemorySegment, value: MemorySegment) =
        perform_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT CFRunLoopObserverContext
 */
class CFRunLoopObserverContext {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("version"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("info"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("retain"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("release"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("copyDescription")
        ).withByteAlignment(8L).withName("CFRunLoopObserverContext")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Long =
        version_VH.get(segment, 0L) as Long

    fun version(segment: MemorySegment, value: Long) =
        version_VH.set(segment, 0L, value)

    val info_VH: VarHandle = layout.varHandle(groupElement("info"))

    @Suppress("UNCHECKED_CAST")
    fun info(segment: MemorySegment): MemorySegment =
        info_VH.get(segment, 0L) as MemorySegment

    fun info(segment: MemorySegment, value: MemorySegment) =
        info_VH.set(segment, 0L, value)

    val retain_VH: VarHandle = layout.varHandle(groupElement("retain"))

    @Suppress("UNCHECKED_CAST")
    fun retain(segment: MemorySegment): MemorySegment =
        retain_VH.get(segment, 0L) as MemorySegment

    fun retain(segment: MemorySegment, value: MemorySegment) =
        retain_VH.set(segment, 0L, value)

    val release_VH: VarHandle = layout.varHandle(groupElement("release"))

    @Suppress("UNCHECKED_CAST")
    fun release(segment: MemorySegment): MemorySegment =
        release_VH.get(segment, 0L) as MemorySegment

    fun release(segment: MemorySegment, value: MemorySegment) =
        release_VH.set(segment, 0L, value)

    val copyDescription_VH: VarHandle = layout.varHandle(groupElement("copyDescription"))

    @Suppress("UNCHECKED_CAST")
    fun copyDescription(segment: MemorySegment): MemorySegment =
        copyDescription_VH.get(segment, 0L) as MemorySegment

    fun copyDescription(segment: MemorySegment, value: MemorySegment) =
        copyDescription_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Void((Declared(__CFRunLoopObserver))*,Declared(CFRunLoopActivity),(Void)*))* CFRunLoopObserverCallBack;}
 */
typealias CFRunLoopObserverCallBack = MemorySegment

/**
 * {@snippet lang=c : STRUCT CFRunLoopTimerContext
 */
class CFRunLoopTimerContext {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("version"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("info"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("retain"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("release"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("copyDescription")
        ).withByteAlignment(8L).withName("CFRunLoopTimerContext")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Long =
        version_VH.get(segment, 0L) as Long

    fun version(segment: MemorySegment, value: Long) =
        version_VH.set(segment, 0L, value)

    val info_VH: VarHandle = layout.varHandle(groupElement("info"))

    @Suppress("UNCHECKED_CAST")
    fun info(segment: MemorySegment): MemorySegment =
        info_VH.get(segment, 0L) as MemorySegment

    fun info(segment: MemorySegment, value: MemorySegment) =
        info_VH.set(segment, 0L, value)

    val retain_VH: VarHandle = layout.varHandle(groupElement("retain"))

    @Suppress("UNCHECKED_CAST")
    fun retain(segment: MemorySegment): MemorySegment =
        retain_VH.get(segment, 0L) as MemorySegment

    fun retain(segment: MemorySegment, value: MemorySegment) =
        retain_VH.set(segment, 0L, value)

    val release_VH: VarHandle = layout.varHandle(groupElement("release"))

    @Suppress("UNCHECKED_CAST")
    fun release(segment: MemorySegment): MemorySegment =
        release_VH.get(segment, 0L) as MemorySegment

    fun release(segment: MemorySegment, value: MemorySegment) =
        release_VH.set(segment, 0L, value)

    val copyDescription_VH: VarHandle = layout.varHandle(groupElement("copyDescription"))

    @Suppress("UNCHECKED_CAST")
    fun copyDescription(segment: MemorySegment): MemorySegment =
        copyDescription_VH.get(segment, 0L) as MemorySegment

    fun copyDescription(segment: MemorySegment, value: MemorySegment) =
        copyDescription_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Void((Declared(__CFRunLoopTimer))*,(Void)*))* CFRunLoopTimerCallBack;}
 */
typealias CFRunLoopTimerCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFSocket))* CFSocketRef;}
 */
typealias CFSocketRef = MemorySegment

/**
 * {@snippet lang=c : STRUCT CFSocketSignature
 */
class CFSocketSignature {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("protocolFamily"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("socketType"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("protocol"),
            MemoryLayout.paddingLayout(4L),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("address")
        ).withByteAlignment(8L).withName("CFSocketSignature")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val protocolFamily_VH: VarHandle = layout.varHandle(groupElement("protocolFamily"))

    @Suppress("UNCHECKED_CAST")
    fun protocolFamily(segment: MemorySegment): Int =
        protocolFamily_VH.get(segment, 0L) as Int

    fun protocolFamily(segment: MemorySegment, value: Int) =
        protocolFamily_VH.set(segment, 0L, value)

    val socketType_VH: VarHandle = layout.varHandle(groupElement("socketType"))

    @Suppress("UNCHECKED_CAST")
    fun socketType(segment: MemorySegment): Int =
        socketType_VH.get(segment, 0L) as Int

    fun socketType(segment: MemorySegment, value: Int) =
        socketType_VH.set(segment, 0L, value)

    val protocol_VH: VarHandle = layout.varHandle(groupElement("protocol"))

    @Suppress("UNCHECKED_CAST")
    fun protocol(segment: MemorySegment): Int =
        protocol_VH.get(segment, 0L) as Int

    fun protocol(segment: MemorySegment, value: Int) =
        protocol_VH.set(segment, 0L, value)

    val address_VH: VarHandle = layout.varHandle(groupElement("address"))

    @Suppress("UNCHECKED_CAST")
    fun address(segment: MemorySegment): MemorySegment =
        address_VH.get(segment, 0L) as MemorySegment

    fun address(segment: MemorySegment, value: MemorySegment) =
        address_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Void((Declared(__CFSocket))*,Declared(CFSocketCallBackType),(Declared(__CFData))*,(Void)*,(Void)*))* CFSocketCallBack;}
 */
typealias CFSocketCallBack = MemorySegment

/**
 * {@snippet lang=c : STRUCT CFSocketContext
 */
class CFSocketContext {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("version"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("info"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("retain"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("release"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("copyDescription")
        ).withByteAlignment(8L).withName("CFSocketContext")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Long =
        version_VH.get(segment, 0L) as Long

    fun version(segment: MemorySegment, value: Long) =
        version_VH.set(segment, 0L, value)

    val info_VH: VarHandle = layout.varHandle(groupElement("info"))

    @Suppress("UNCHECKED_CAST")
    fun info(segment: MemorySegment): MemorySegment =
        info_VH.get(segment, 0L) as MemorySegment

    fun info(segment: MemorySegment, value: MemorySegment) =
        info_VH.set(segment, 0L, value)

    val retain_VH: VarHandle = layout.varHandle(groupElement("retain"))

    @Suppress("UNCHECKED_CAST")
    fun retain(segment: MemorySegment): MemorySegment =
        retain_VH.get(segment, 0L) as MemorySegment

    fun retain(segment: MemorySegment, value: MemorySegment) =
        retain_VH.set(segment, 0L, value)

    val release_VH: VarHandle = layout.varHandle(groupElement("release"))

    @Suppress("UNCHECKED_CAST")
    fun release(segment: MemorySegment): MemorySegment =
        release_VH.get(segment, 0L) as MemorySegment

    fun release(segment: MemorySegment, value: MemorySegment) =
        release_VH.set(segment, 0L, value)

    val copyDescription_VH: VarHandle = layout.varHandle(groupElement("copyDescription"))

    @Suppress("UNCHECKED_CAST")
    fun copyDescription(segment: MemorySegment): MemorySegment =
        copyDescription_VH.get(segment, 0L) as MemorySegment

    fun copyDescription(segment: MemorySegment, value: MemorySegment) =
        copyDescription_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef Int CFSocketNativeHandle;}
 */
typealias CFSocketNativeHandle = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Char[16] uuid_t;}
 */
typealias uuid_t = MemorySegment

/**
 * {@snippet lang=c : typedef typedef Class = (Void)* Class;}
 */
typealias Class = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* id;}
 */
typealias id = MemorySegment

/**
 * {@snippet lang=c : typedef ((Void)*)* SEL;}
 */
typealias SEL = MemorySegment

/**
 * {@snippet lang=c : typedef (Void())* IMP;}
 */
typealias IMP = MemorySegment

/**
 * {@snippet lang=c : typedef Bool BOOL;}
 */
typealias BOOL = Boolean

/**
 * {@snippet lang=c : typedef Long NSInteger;}
 */
typealias NSInteger = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long NSUInteger;}
 */
typealias NSUInteger = Long

/**
 * {@snippet lang=c : STRUCT _NSZone
 */
class _NSZonePointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef UNSIGNED = Int os_workgroup_index;}
 */
typealias os_workgroup_index = Int

/**
 * {@snippet lang=c : typedef Int alarm_type_t;}
 */
typealias alarm_type_t = Int

/**
 * {@snippet lang=c : typedef Int sleep_type_t;}
 */
typealias sleep_type_t = Int

/**
 * {@snippet lang=c : typedef Int clock_id_t;}
 */
typealias clock_id_t = Int

/**
 * {@snippet lang=c : typedef Int clock_flavor_t;}
 */
typealias clock_flavor_t = Int

/**
 * {@snippet lang=c : typedef Int clock_res_t;}
 */
typealias clock_res_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong dispatch_time_t;}
 */
typealias dispatch_time_t = Long

/**
 * {@snippet lang=c : typedef (Void)* dispatch_queue_t;}
 */
typealias dispatch_queue_t = MemorySegment

/**
 * {@snippet lang=c : typedef Long dispatch_queue_priority_t;}
 */
@PlatformAvailability(platform = "swift", unavailable = true, message = "Use DispatchQueue.GlobalQueuePriority")
typealias dispatch_queue_priority_t = Long

/**
 * {@snippet lang=c : typedef Int kern_return_t;}
 */
typealias kern_return_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_msg_timeout_t;}
 */
typealias mach_msg_timeout_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_msg_bits_t;}
 */
typealias mach_msg_bits_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_msg_size_t;}
 */
typealias mach_msg_size_t = Int

/**
 * {@snippet lang=c : typedef Int mach_msg_id_t;}
 */
typealias mach_msg_id_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_msg_priority_t;}
 */
typealias mach_msg_priority_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_msg_type_name_t;}
 */
typealias mach_msg_type_name_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_msg_copy_options_t;}
 */
typealias mach_msg_copy_options_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_msg_guard_flags_t;}
 */
typealias mach_msg_guard_flags_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_msg_descriptor_type_t;}
 */
typealias mach_msg_descriptor_type_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_msg_trailer_type_t;}
 */
typealias mach_msg_trailer_type_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_msg_trailer_size_t;}
 */
typealias mach_msg_trailer_size_t = Int

/**
 * {@snippet lang=c : typedef Int mach_msg_filter_id;}
 */
typealias mach_msg_filter_id = Int

/**
 * {@snippet lang=c : typedef Int mach_msg_options_t;}
 */
typealias mach_msg_options_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_msg_type_size_t;}
 */
typealias mach_msg_type_size_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_msg_type_number_t;}
 */
typealias mach_msg_type_number_t = Int

/**
 * {@snippet lang=c : typedef Int mach_msg_option_t;}
 */
typealias mach_msg_option_t = Int

/**
 * {@snippet lang=c : typedef Int mach_msg_return_t;}
 */
typealias mach_msg_return_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Long dispatch_source_mach_send_flags_t;}
 */
@PlatformAvailability(platform = "swift", unavailable = true, message = "Use DispatchSource.MachSendEvent")
typealias dispatch_source_mach_send_flags_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long dispatch_source_mach_recv_flags_t;}
 */
typealias dispatch_source_mach_recv_flags_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long dispatch_source_memorypressure_flags_t;}
 */
@PlatformAvailability(platform = "swift", unavailable = true, message = "Use DispatchSource.MemoryPressureEvent")
typealias dispatch_source_memorypressure_flags_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long dispatch_source_proc_flags_t;}
 */
@PlatformAvailability(platform = "swift", unavailable = true, message = "Use DispatchSource.ProcessEvent")
typealias dispatch_source_proc_flags_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long dispatch_source_vnode_flags_t;}
 */
@PlatformAvailability(platform = "swift", unavailable = true, message = "Use DispatchSource.FileSystemEvent")
typealias dispatch_source_vnode_flags_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long dispatch_source_timer_flags_t;}
 */
@PlatformAvailability(platform = "swift", unavailable = true, message = "Use DispatchSource.TimerFlags")
typealias dispatch_source_timer_flags_t = Long

/**
 * {@snippet lang=c : typedef Long dispatch_once_t;}
 */
typealias dispatch_once_t = Long

/**
 * {@snippet lang=c : typedef (Void)* dispatch_data_t;}
 */
typealias dispatch_data_t = MemorySegment

/**
 * {@snippet lang=c : typedef Int dispatch_fd_t;}
 */
@PlatformAvailability(platform = "swift", unavailable = true, message = "Unavailable in Swift")
typealias dispatch_fd_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Long dispatch_io_type_t;}
 */
@PlatformAvailability(platform = "swift", unavailable = true, message = "Use DispatchIO.StreamType")
typealias dispatch_io_type_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long dispatch_io_close_flags_t;}
 */
@PlatformAvailability(platform = "swift", unavailable = true, message = "Use DispatchIO.CloseFlags")
typealias dispatch_io_close_flags_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long dispatch_io_interval_flags_t;}
 */
@PlatformAvailability(platform = "swift", unavailable = true, message = "Use DispatchIO.IntervalFlags")
typealias dispatch_io_interval_flags_t = Long

/**
 * {@snippet lang=c : STRUCT CFStreamError
 */
class CFStreamError {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("domain"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("error"),
            MemoryLayout.paddingLayout(4L)
        ).withByteAlignment(8L).withName("CFStreamError")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val domain_VH: VarHandle = layout.varHandle(groupElement("domain"))

    @Suppress("UNCHECKED_CAST")
    fun domain(segment: MemorySegment): Long =
        domain_VH.get(segment, 0L) as Long

    fun domain(segment: MemorySegment, value: Long) =
        domain_VH.set(segment, 0L, value)

    val error_VH: VarHandle = layout.varHandle(groupElement("error"))

    @Suppress("UNCHECKED_CAST")
    fun error(segment: MemorySegment): Int =
        error_VH.get(segment, 0L) as Int

    fun error(segment: MemorySegment, value: Int) =
        error_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Declared(__CFString))* CFStreamPropertyKey;}
 */
typealias CFStreamPropertyKey = _CFStringPointer

/**
 * {@snippet lang=c : STRUCT CFStreamClientContext
 */
class CFStreamClientContext {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("version"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("info"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("retain"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("release"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("copyDescription")
        ).withByteAlignment(8L).withName("CFStreamClientContext")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Long =
        version_VH.get(segment, 0L) as Long

    fun version(segment: MemorySegment, value: Long) =
        version_VH.set(segment, 0L, value)

    val info_VH: VarHandle = layout.varHandle(groupElement("info"))

    @Suppress("UNCHECKED_CAST")
    fun info(segment: MemorySegment): MemorySegment =
        info_VH.get(segment, 0L) as MemorySegment

    fun info(segment: MemorySegment, value: MemorySegment) =
        info_VH.set(segment, 0L, value)

    val retain_VH: VarHandle = layout.varHandle(groupElement("retain"))

    @Suppress("UNCHECKED_CAST")
    fun retain(segment: MemorySegment): MemorySegment =
        retain_VH.get(segment, 0L) as MemorySegment

    fun retain(segment: MemorySegment, value: MemorySegment) =
        retain_VH.set(segment, 0L, value)

    val release_VH: VarHandle = layout.varHandle(groupElement("release"))

    @Suppress("UNCHECKED_CAST")
    fun release(segment: MemorySegment): MemorySegment =
        release_VH.get(segment, 0L) as MemorySegment

    fun release(segment: MemorySegment, value: MemorySegment) =
        release_VH.set(segment, 0L, value)

    val copyDescription_VH: VarHandle = layout.varHandle(groupElement("copyDescription"))

    @Suppress("UNCHECKED_CAST")
    fun copyDescription(segment: MemorySegment): MemorySegment =
        copyDescription_VH.get(segment, 0L) as MemorySegment

    fun copyDescription(segment: MemorySegment, value: MemorySegment) =
        copyDescription_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Declared(__CFReadStream))* CFReadStreamRef;}
 */
typealias CFReadStreamRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFWriteStream))* CFWriteStreamRef;}
 */
typealias CFWriteStreamRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Declared(__CFReadStream))*,Declared(CFStreamEventType),(Void)*))* CFReadStreamClientCallBack;}
 */
typealias CFReadStreamClientCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Declared(__CFWriteStream))*,Declared(CFStreamEventType),(Void)*))* CFWriteStreamClientCallBack;}
 */
typealias CFWriteStreamClientCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef ((Void)*((Declared(__CFAllocator))*,(Void)*))* CFSetRetainCallBack;}
 */
typealias CFSetRetainCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Declared(__CFAllocator))*,(Void)*))* CFSetReleaseCallBack;}
 */
typealias CFSetReleaseCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef ((Declared(__CFString))*((Void)*))* CFSetCopyDescriptionCallBack;}
 */
typealias CFSetCopyDescriptionCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (UNSIGNED = Char((Void)*,(Void)*))* CFSetEqualCallBack;}
 */
typealias CFSetEqualCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (UNSIGNED = Long((Void)*))* CFSetHashCallBack;}
 */
typealias CFSetHashCallBack = MemorySegment

/**
 * {@snippet lang=c : STRUCT CFSetCallBacks
 */
class CFSetCallBacks {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("version"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("retain"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("release"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("copyDescription"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("equal"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("hash")
        ).withByteAlignment(8L).withName("CFSetCallBacks")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Long =
        version_VH.get(segment, 0L) as Long

    fun version(segment: MemorySegment, value: Long) =
        version_VH.set(segment, 0L, value)

    val retain_VH: VarHandle = layout.varHandle(groupElement("retain"))

    @Suppress("UNCHECKED_CAST")
    fun retain(segment: MemorySegment): MemorySegment =
        retain_VH.get(segment, 0L) as MemorySegment

    fun retain(segment: MemorySegment, value: MemorySegment) =
        retain_VH.set(segment, 0L, value)

    val release_VH: VarHandle = layout.varHandle(groupElement("release"))

    @Suppress("UNCHECKED_CAST")
    fun release(segment: MemorySegment): MemorySegment =
        release_VH.get(segment, 0L) as MemorySegment

    fun release(segment: MemorySegment, value: MemorySegment) =
        release_VH.set(segment, 0L, value)

    val copyDescription_VH: VarHandle = layout.varHandle(groupElement("copyDescription"))

    @Suppress("UNCHECKED_CAST")
    fun copyDescription(segment: MemorySegment): MemorySegment =
        copyDescription_VH.get(segment, 0L) as MemorySegment

    fun copyDescription(segment: MemorySegment, value: MemorySegment) =
        copyDescription_VH.set(segment, 0L, value)

    val equal_VH: VarHandle = layout.varHandle(groupElement("equal"))

    @Suppress("UNCHECKED_CAST")
    fun equal(segment: MemorySegment): MemorySegment =
        equal_VH.get(segment, 0L) as MemorySegment

    fun equal(segment: MemorySegment, value: MemorySegment) =
        equal_VH.set(segment, 0L, value)

    val hash_VH: VarHandle = layout.varHandle(groupElement("hash"))

    @Suppress("UNCHECKED_CAST")
    fun hash(segment: MemorySegment): MemorySegment =
        hash_VH.get(segment, 0L) as MemorySegment

    fun hash(segment: MemorySegment, value: MemorySegment) =
        hash_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Void((Void)*,(Void)*))* CFSetApplierFunction;}
 */
typealias CFSetApplierFunction = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFSet))* CFSetRef;}
 */
typealias CFSetRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFSet))* CFMutableSetRef;}
 */
typealias CFMutableSetRef = MemorySegment

/**
 * {@snippet lang=c : typedef ((Void)*((Void)*))* CFTreeRetainCallBack;}
 */
typealias CFTreeRetainCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Void)*))* CFTreeReleaseCallBack;}
 */
typealias CFTreeReleaseCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef ((Declared(__CFString))*((Void)*))* CFTreeCopyDescriptionCallBack;}
 */
typealias CFTreeCopyDescriptionCallBack = MemorySegment

/**
 * {@snippet lang=c : STRUCT CFTreeContext
 */
class CFTreeContext {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("version"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("info"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("retain"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("release"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("copyDescription")
        ).withByteAlignment(8L).withName("CFTreeContext")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Long =
        version_VH.get(segment, 0L) as Long

    fun version(segment: MemorySegment, value: Long) =
        version_VH.set(segment, 0L, value)

    val info_VH: VarHandle = layout.varHandle(groupElement("info"))

    @Suppress("UNCHECKED_CAST")
    fun info(segment: MemorySegment): MemorySegment =
        info_VH.get(segment, 0L) as MemorySegment

    fun info(segment: MemorySegment, value: MemorySegment) =
        info_VH.set(segment, 0L, value)

    val retain_VH: VarHandle = layout.varHandle(groupElement("retain"))

    @Suppress("UNCHECKED_CAST")
    fun retain(segment: MemorySegment): MemorySegment =
        retain_VH.get(segment, 0L) as MemorySegment

    fun retain(segment: MemorySegment, value: MemorySegment) =
        retain_VH.set(segment, 0L, value)

    val release_VH: VarHandle = layout.varHandle(groupElement("release"))

    @Suppress("UNCHECKED_CAST")
    fun release(segment: MemorySegment): MemorySegment =
        release_VH.get(segment, 0L) as MemorySegment

    fun release(segment: MemorySegment, value: MemorySegment) =
        release_VH.set(segment, 0L, value)

    val copyDescription_VH: VarHandle = layout.varHandle(groupElement("copyDescription"))

    @Suppress("UNCHECKED_CAST")
    fun copyDescription(segment: MemorySegment): MemorySegment =
        copyDescription_VH.get(segment, 0L) as MemorySegment

    fun copyDescription(segment: MemorySegment, value: MemorySegment) =
        copyDescription_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Void((Void)*,(Void)*))* CFTreeApplierFunction;}
 */
typealias CFTreeApplierFunction = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFTree))* CFTreeRef;}
 */
typealias CFTreeRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFUUID))* CFUUIDRef;}
 */
typealias CFUUIDRef = MemorySegment

/**
 * {@snippet lang=c : STRUCT CFUUIDBytes
 */
class CFUUIDBytes {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_BYTE.withByteAlignment(1).withName("byte0"),
            ValueLayout.JAVA_BYTE.withByteAlignment(1).withName("byte1"),
            ValueLayout.JAVA_BYTE.withByteAlignment(1).withName("byte2"),
            ValueLayout.JAVA_BYTE.withByteAlignment(1).withName("byte3"),
            ValueLayout.JAVA_BYTE.withByteAlignment(1).withName("byte4"),
            ValueLayout.JAVA_BYTE.withByteAlignment(1).withName("byte5"),
            ValueLayout.JAVA_BYTE.withByteAlignment(1).withName("byte6"),
            ValueLayout.JAVA_BYTE.withByteAlignment(1).withName("byte7"),
            ValueLayout.JAVA_BYTE.withByteAlignment(1).withName("byte8"),
            ValueLayout.JAVA_BYTE.withByteAlignment(1).withName("byte9"),
            ValueLayout.JAVA_BYTE.withByteAlignment(1).withName("byte10"),
            ValueLayout.JAVA_BYTE.withByteAlignment(1).withName("byte11"),
            ValueLayout.JAVA_BYTE.withByteAlignment(1).withName("byte12"),
            ValueLayout.JAVA_BYTE.withByteAlignment(1).withName("byte13"),
            ValueLayout.JAVA_BYTE.withByteAlignment(1).withName("byte14"),
            ValueLayout.JAVA_BYTE.withByteAlignment(1).withName("byte15")
        ).withByteAlignment(1L).withName("CFUUIDBytes")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val byte0_VH: VarHandle = layout.varHandle(groupElement("byte0"))

    @Suppress("UNCHECKED_CAST")
    fun byte0(segment: MemorySegment): Byte =
        byte0_VH.get(segment, 0L) as Byte

    fun byte0(segment: MemorySegment, value: Byte) =
        byte0_VH.set(segment, 0L, value)

    val byte1_VH: VarHandle = layout.varHandle(groupElement("byte1"))

    @Suppress("UNCHECKED_CAST")
    fun byte1(segment: MemorySegment): Byte =
        byte1_VH.get(segment, 0L) as Byte

    fun byte1(segment: MemorySegment, value: Byte) =
        byte1_VH.set(segment, 0L, value)

    val byte2_VH: VarHandle = layout.varHandle(groupElement("byte2"))

    @Suppress("UNCHECKED_CAST")
    fun byte2(segment: MemorySegment): Byte =
        byte2_VH.get(segment, 0L) as Byte

    fun byte2(segment: MemorySegment, value: Byte) =
        byte2_VH.set(segment, 0L, value)

    val byte3_VH: VarHandle = layout.varHandle(groupElement("byte3"))

    @Suppress("UNCHECKED_CAST")
    fun byte3(segment: MemorySegment): Byte =
        byte3_VH.get(segment, 0L) as Byte

    fun byte3(segment: MemorySegment, value: Byte) =
        byte3_VH.set(segment, 0L, value)

    val byte4_VH: VarHandle = layout.varHandle(groupElement("byte4"))

    @Suppress("UNCHECKED_CAST")
    fun byte4(segment: MemorySegment): Byte =
        byte4_VH.get(segment, 0L) as Byte

    fun byte4(segment: MemorySegment, value: Byte) =
        byte4_VH.set(segment, 0L, value)

    val byte5_VH: VarHandle = layout.varHandle(groupElement("byte5"))

    @Suppress("UNCHECKED_CAST")
    fun byte5(segment: MemorySegment): Byte =
        byte5_VH.get(segment, 0L) as Byte

    fun byte5(segment: MemorySegment, value: Byte) =
        byte5_VH.set(segment, 0L, value)

    val byte6_VH: VarHandle = layout.varHandle(groupElement("byte6"))

    @Suppress("UNCHECKED_CAST")
    fun byte6(segment: MemorySegment): Byte =
        byte6_VH.get(segment, 0L) as Byte

    fun byte6(segment: MemorySegment, value: Byte) =
        byte6_VH.set(segment, 0L, value)

    val byte7_VH: VarHandle = layout.varHandle(groupElement("byte7"))

    @Suppress("UNCHECKED_CAST")
    fun byte7(segment: MemorySegment): Byte =
        byte7_VH.get(segment, 0L) as Byte

    fun byte7(segment: MemorySegment, value: Byte) =
        byte7_VH.set(segment, 0L, value)

    val byte8_VH: VarHandle = layout.varHandle(groupElement("byte8"))

    @Suppress("UNCHECKED_CAST")
    fun byte8(segment: MemorySegment): Byte =
        byte8_VH.get(segment, 0L) as Byte

    fun byte8(segment: MemorySegment, value: Byte) =
        byte8_VH.set(segment, 0L, value)

    val byte9_VH: VarHandle = layout.varHandle(groupElement("byte9"))

    @Suppress("UNCHECKED_CAST")
    fun byte9(segment: MemorySegment): Byte =
        byte9_VH.get(segment, 0L) as Byte

    fun byte9(segment: MemorySegment, value: Byte) =
        byte9_VH.set(segment, 0L, value)

    val byte10_VH: VarHandle = layout.varHandle(groupElement("byte10"))

    @Suppress("UNCHECKED_CAST")
    fun byte10(segment: MemorySegment): Byte =
        byte10_VH.get(segment, 0L) as Byte

    fun byte10(segment: MemorySegment, value: Byte) =
        byte10_VH.set(segment, 0L, value)

    val byte11_VH: VarHandle = layout.varHandle(groupElement("byte11"))

    @Suppress("UNCHECKED_CAST")
    fun byte11(segment: MemorySegment): Byte =
        byte11_VH.get(segment, 0L) as Byte

    fun byte11(segment: MemorySegment, value: Byte) =
        byte11_VH.set(segment, 0L, value)

    val byte12_VH: VarHandle = layout.varHandle(groupElement("byte12"))

    @Suppress("UNCHECKED_CAST")
    fun byte12(segment: MemorySegment): Byte =
        byte12_VH.get(segment, 0L) as Byte

    fun byte12(segment: MemorySegment, value: Byte) =
        byte12_VH.set(segment, 0L, value)

    val byte13_VH: VarHandle = layout.varHandle(groupElement("byte13"))

    @Suppress("UNCHECKED_CAST")
    fun byte13(segment: MemorySegment): Byte =
        byte13_VH.get(segment, 0L) as Byte

    fun byte13(segment: MemorySegment, value: Byte) =
        byte13_VH.set(segment, 0L, value)

    val byte14_VH: VarHandle = layout.varHandle(groupElement("byte14"))

    @Suppress("UNCHECKED_CAST")
    fun byte14(segment: MemorySegment): Byte =
        byte14_VH.get(segment, 0L) as Byte

    fun byte14(segment: MemorySegment, value: Byte) =
        byte14_VH.set(segment, 0L, value)

    val byte15_VH: VarHandle = layout.varHandle(groupElement("byte15"))

    @Suppress("UNCHECKED_CAST")
    fun byte15(segment: MemorySegment): Byte =
        byte15_VH.get(segment, 0L) as Byte

    fun byte15(segment: MemorySegment, value: Byte) =
        byte15_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef Int cpu_type_t;}
 */
typealias cpu_type_t = Int

/**
 * {@snippet lang=c : typedef Int cpu_subtype_t;}
 */
typealias cpu_subtype_t = Int

/**
 * {@snippet lang=c : typedef Int cpu_threadtype_t;}
 */
typealias cpu_threadtype_t = Int

/**
 * {@snippet lang=c : typedef (Declared(__CFBundle))* CFBundleRef;}
 */
typealias CFBundleRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFBundle))* CFPlugInRef;}
 */
typealias CFPlugInRef = MemorySegment

/**
 * {@snippet lang=c : typedef Int CFBundleRefNum;}
 */
typealias CFBundleRefNum = Int

/**
 * {@snippet lang=c : typedef (Declared(__CFMessagePort))* CFMessagePortRef;}
 */
typealias CFMessagePortRef = MemorySegment

/**
 * {@snippet lang=c : STRUCT CFMessagePortContext
 */
class CFMessagePortContext {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("version"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("info"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("retain"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("release"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("copyDescription")
        ).withByteAlignment(8L).withName("CFMessagePortContext")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Long =
        version_VH.get(segment, 0L) as Long

    fun version(segment: MemorySegment, value: Long) =
        version_VH.set(segment, 0L, value)

    val info_VH: VarHandle = layout.varHandle(groupElement("info"))

    @Suppress("UNCHECKED_CAST")
    fun info(segment: MemorySegment): MemorySegment =
        info_VH.get(segment, 0L) as MemorySegment

    fun info(segment: MemorySegment, value: MemorySegment) =
        info_VH.set(segment, 0L, value)

    val retain_VH: VarHandle = layout.varHandle(groupElement("retain"))

    @Suppress("UNCHECKED_CAST")
    fun retain(segment: MemorySegment): MemorySegment =
        retain_VH.get(segment, 0L) as MemorySegment

    fun retain(segment: MemorySegment, value: MemorySegment) =
        retain_VH.set(segment, 0L, value)

    val release_VH: VarHandle = layout.varHandle(groupElement("release"))

    @Suppress("UNCHECKED_CAST")
    fun release(segment: MemorySegment): MemorySegment =
        release_VH.get(segment, 0L) as MemorySegment

    fun release(segment: MemorySegment, value: MemorySegment) =
        release_VH.set(segment, 0L, value)

    val copyDescription_VH: VarHandle = layout.varHandle(groupElement("copyDescription"))

    @Suppress("UNCHECKED_CAST")
    fun copyDescription(segment: MemorySegment): MemorySegment =
        copyDescription_VH.get(segment, 0L) as MemorySegment

    fun copyDescription(segment: MemorySegment, value: MemorySegment) =
        copyDescription_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef ((Declared(__CFData))*((Declared(__CFMessagePort))*,Int,(Declared(__CFData))*,(Void)*))* CFMessagePortCallBack;}
 */
typealias CFMessagePortCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Declared(__CFMessagePort))*,(Void)*))* CFMessagePortInvalidationCallBack;}
 */
typealias CFMessagePortInvalidationCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Declared(__CFBundle))*))* CFPlugInDynamicRegisterFunction;}
 */
typealias CFPlugInDynamicRegisterFunction = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Declared(__CFBundle))*))* CFPlugInUnloadFunction;}
 */
typealias CFPlugInUnloadFunction = MemorySegment

/**
 * {@snippet lang=c : typedef ((Void)*((Declared(__CFAllocator))*,(Declared(__CFUUID))*))* CFPlugInFactoryFunction;}
 */
typealias CFPlugInFactoryFunction = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFPlugInInstance))* CFPlugInInstanceRef;}
 */
typealias CFPlugInInstanceRef = MemorySegment

/**
 * {@snippet lang=c : typedef (UNSIGNED = Char((Declared(__CFPlugInInstance))*,(Declared(__CFString))*,((Void)*)*))* CFPlugInInstanceGetInterfaceFunction;}
 */
typealias CFPlugInInstanceGetInterfaceFunction = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Void)*))* CFPlugInInstanceDeallocateInstanceDataFunction;}
 */
typealias CFPlugInInstanceDeallocateInstanceDataFunction = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFMachPort))* CFMachPortRef;}
 */
typealias CFMachPortRef = MemorySegment

/**
 * {@snippet lang=c : STRUCT CFMachPortContext
 */
class CFMachPortContext {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("version"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("info"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("retain"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("release"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("copyDescription")
        ).withByteAlignment(8L).withName("CFMachPortContext")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Long =
        version_VH.get(segment, 0L) as Long

    fun version(segment: MemorySegment, value: Long) =
        version_VH.set(segment, 0L, value)

    val info_VH: VarHandle = layout.varHandle(groupElement("info"))

    @Suppress("UNCHECKED_CAST")
    fun info(segment: MemorySegment): MemorySegment =
        info_VH.get(segment, 0L) as MemorySegment

    fun info(segment: MemorySegment, value: MemorySegment) =
        info_VH.set(segment, 0L, value)

    val retain_VH: VarHandle = layout.varHandle(groupElement("retain"))

    @Suppress("UNCHECKED_CAST")
    fun retain(segment: MemorySegment): MemorySegment =
        retain_VH.get(segment, 0L) as MemorySegment

    fun retain(segment: MemorySegment, value: MemorySegment) =
        retain_VH.set(segment, 0L, value)

    val release_VH: VarHandle = layout.varHandle(groupElement("release"))

    @Suppress("UNCHECKED_CAST")
    fun release(segment: MemorySegment): MemorySegment =
        release_VH.get(segment, 0L) as MemorySegment

    fun release(segment: MemorySegment, value: MemorySegment) =
        release_VH.set(segment, 0L, value)

    val copyDescription_VH: VarHandle = layout.varHandle(groupElement("copyDescription"))

    @Suppress("UNCHECKED_CAST")
    fun copyDescription(segment: MemorySegment): MemorySegment =
        copyDescription_VH.get(segment, 0L) as MemorySegment

    fun copyDescription(segment: MemorySegment, value: MemorySegment) =
        copyDescription_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Void((Declared(__CFMachPort))*,(Void)*,Long,(Void)*))* CFMachPortCallBack;}
 */
typealias CFMachPortCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Declared(__CFMachPort))*,(Void)*))* CFMachPortInvalidationCallBack;}
 */
typealias CFMachPortInvalidationCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFAttributedString))* CFAttributedStringRef;}
 */
typealias CFAttributedStringRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFAttributedString))* CFMutableAttributedStringRef;}
 */
typealias CFMutableAttributedStringRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFURLEnumerator))* CFURLEnumeratorRef;}
 */
typealias CFURLEnumeratorRef = MemorySegment

/**
 * {@snippet lang=c : typedef UNSIGNED = Int kauth_ace_rights_t;}
 */
typealias kauth_ace_rights_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong acl_permset_mask_t;}
 */
typealias acl_permset_mask_t = Long

/**
 * {@snippet lang=c : typedef (Declared(__CFFileSecurity))* CFFileSecurityRef;}
 */
typealias CFFileSecurityRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFStringTokenizer))* CFStringTokenizerRef;}
 */
typealias CFStringTokenizerRef = MemorySegment

/**
 * {@snippet lang=c : typedef Int CFFileDescriptorNativeDescriptor;}
 */
typealias CFFileDescriptorNativeDescriptor = Int

/**
 * {@snippet lang=c : typedef (Declared(__CFFileDescriptor))* CFFileDescriptorRef;}
 */
typealias CFFileDescriptorRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Declared(__CFFileDescriptor))*,UNSIGNED = Long,(Void)*))* CFFileDescriptorCallBack;}
 */
typealias CFFileDescriptorCallBack = MemorySegment

/**
 * {@snippet lang=c : STRUCT CFFileDescriptorContext
 */
class CFFileDescriptorContext {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("version"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("info"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("retain"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("release"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("copyDescription")
        ).withByteAlignment(8L).withName("CFFileDescriptorContext")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Long =
        version_VH.get(segment, 0L) as Long

    fun version(segment: MemorySegment, value: Long) =
        version_VH.set(segment, 0L, value)

    val info_VH: VarHandle = layout.varHandle(groupElement("info"))

    @Suppress("UNCHECKED_CAST")
    fun info(segment: MemorySegment): MemorySegment =
        info_VH.get(segment, 0L) as MemorySegment

    fun info(segment: MemorySegment, value: MemorySegment) =
        info_VH.set(segment, 0L, value)

    val retain_VH: VarHandle = layout.varHandle(groupElement("retain"))

    @Suppress("UNCHECKED_CAST")
    fun retain(segment: MemorySegment): MemorySegment =
        retain_VH.get(segment, 0L) as MemorySegment

    fun retain(segment: MemorySegment, value: MemorySegment) =
        retain_VH.set(segment, 0L, value)

    val release_VH: VarHandle = layout.varHandle(groupElement("release"))

    @Suppress("UNCHECKED_CAST")
    fun release(segment: MemorySegment): MemorySegment =
        release_VH.get(segment, 0L) as MemorySegment

    fun release(segment: MemorySegment, value: MemorySegment) =
        release_VH.set(segment, 0L, value)

    val copyDescription_VH: VarHandle = layout.varHandle(groupElement("copyDescription"))

    @Suppress("UNCHECKED_CAST")
    fun copyDescription(segment: MemorySegment): MemorySegment =
        copyDescription_VH.get(segment, 0L) as MemorySegment

    fun copyDescription(segment: MemorySegment, value: MemorySegment) =
        copyDescription_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Declared(__CFUserNotification))* CFUserNotificationRef;}
 */
typealias CFUserNotificationRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Declared(__CFUserNotification))*,UNSIGNED = Long))* CFUserNotificationCallBack;}
 */
typealias CFUserNotificationCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFXMLNode))* CFXMLNodeRef;}
 */
typealias CFXMLNodeRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFTree))* CFXMLTreeRef;}
 */
typealias CFXMLTreeRef = MemorySegment

/**
 * {@snippet lang=c : STRUCT CFXMLElementInfo
 */
class CFXMLElementInfo {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.ADDRESS.withByteAlignment(8).withName("attributes"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("attributeOrder"),
            ValueLayout.JAVA_BYTE.withByteAlignment(1).withName("isEmpty"),
            MemoryLayout.sequenceLayout(3, ValueLayout.JAVA_BYTE.withByteAlignment(1)).withByteAlignment(1).withName("_reserved"),
            MemoryLayout.paddingLayout(4L)
        ).withByteAlignment(8L).withName("CFXMLElementInfo")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val attributes_VH: VarHandle = layout.varHandle(groupElement("attributes"))

    @Suppress("UNCHECKED_CAST")
    fun attributes(segment: MemorySegment): MemorySegment =
        attributes_VH.get(segment, 0L) as MemorySegment

    fun attributes(segment: MemorySegment, value: MemorySegment) =
        attributes_VH.set(segment, 0L, value)

    val attributeOrder_VH: VarHandle = layout.varHandle(groupElement("attributeOrder"))

    @Suppress("UNCHECKED_CAST")
    fun attributeOrder(segment: MemorySegment): MemorySegment =
        attributeOrder_VH.get(segment, 0L) as MemorySegment

    fun attributeOrder(segment: MemorySegment, value: MemorySegment) =
        attributeOrder_VH.set(segment, 0L, value)

    val isEmpty_VH: VarHandle = layout.varHandle(groupElement("isEmpty"))

    @Suppress("UNCHECKED_CAST")
    fun isEmpty(segment: MemorySegment): Byte =
        isEmpty_VH.get(segment, 0L) as Byte

    fun isEmpty(segment: MemorySegment, value: Byte) =
        isEmpty_VH.set(segment, 0L, value)

    fun _reserved(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("_reserved")), layout.select(groupElement("_reserved")).byteSize())
} // End class

/**
 * {@snippet lang=c : STRUCT CFXMLProcessingInstructionInfo
 */
class CFXMLProcessingInstructionInfo {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.ADDRESS.withByteAlignment(8).withName("dataString")
        ).withByteAlignment(8L).withName("CFXMLProcessingInstructionInfo")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val dataString_VH: VarHandle = layout.varHandle(groupElement("dataString"))

    @Suppress("UNCHECKED_CAST")
    fun dataString(segment: MemorySegment): MemorySegment =
        dataString_VH.get(segment, 0L) as MemorySegment

    fun dataString(segment: MemorySegment, value: MemorySegment) =
        dataString_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT CFXMLDocumentInfo
 */
class CFXMLDocumentInfo {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.ADDRESS.withByteAlignment(8).withName("sourceURL"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("encoding"),
            MemoryLayout.paddingLayout(4L)
        ).withByteAlignment(8L).withName("CFXMLDocumentInfo")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val sourceURL_VH: VarHandle = layout.varHandle(groupElement("sourceURL"))

    @Suppress("UNCHECKED_CAST")
    fun sourceURL(segment: MemorySegment): MemorySegment =
        sourceURL_VH.get(segment, 0L) as MemorySegment

    fun sourceURL(segment: MemorySegment, value: MemorySegment) =
        sourceURL_VH.set(segment, 0L, value)

    val encoding_VH: VarHandle = layout.varHandle(groupElement("encoding"))

    @Suppress("UNCHECKED_CAST")
    fun encoding(segment: MemorySegment): Int =
        encoding_VH.get(segment, 0L) as Int

    fun encoding(segment: MemorySegment, value: Int) =
        encoding_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT CFXMLExternalID
 */
class CFXMLExternalID {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.ADDRESS.withByteAlignment(8).withName("systemID"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("publicID")
        ).withByteAlignment(8L).withName("CFXMLExternalID")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val systemID_VH: VarHandle = layout.varHandle(groupElement("systemID"))

    @Suppress("UNCHECKED_CAST")
    fun systemID(segment: MemorySegment): MemorySegment =
        systemID_VH.get(segment, 0L) as MemorySegment

    fun systemID(segment: MemorySegment, value: MemorySegment) =
        systemID_VH.set(segment, 0L, value)

    val publicID_VH: VarHandle = layout.varHandle(groupElement("publicID"))

    @Suppress("UNCHECKED_CAST")
    fun publicID(segment: MemorySegment): MemorySegment =
        publicID_VH.get(segment, 0L) as MemorySegment

    fun publicID(segment: MemorySegment, value: MemorySegment) =
        publicID_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT CFXMLDocumentTypeInfo
 */
class CFXMLDocumentTypeInfo {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            CFXMLExternalID.layout.withByteAlignment(8).withName("externalID")
        ).withByteAlignment(8L).withName("CFXMLDocumentTypeInfo")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    fun externalID(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("externalID")), layout.select(groupElement("externalID")).byteSize())
} // End class

/**
 * {@snippet lang=c : STRUCT CFXMLNotationInfo
 */
class CFXMLNotationInfo {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            CFXMLExternalID.layout.withByteAlignment(8).withName("externalID")
        ).withByteAlignment(8L).withName("CFXMLNotationInfo")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    fun externalID(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("externalID")), layout.select(groupElement("externalID")).byteSize())
} // End class

/**
 * {@snippet lang=c : STRUCT CFXMLElementTypeDeclarationInfo
 */
class CFXMLElementTypeDeclarationInfo {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.ADDRESS.withByteAlignment(8).withName("contentDescription")
        ).withByteAlignment(8L).withName("CFXMLElementTypeDeclarationInfo")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val contentDescription_VH: VarHandle = layout.varHandle(groupElement("contentDescription"))

    @Suppress("UNCHECKED_CAST")
    fun contentDescription(segment: MemorySegment): MemorySegment =
        contentDescription_VH.get(segment, 0L) as MemorySegment

    fun contentDescription(segment: MemorySegment, value: MemorySegment) =
        contentDescription_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT CFXMLAttributeDeclarationInfo
 */
class CFXMLAttributeDeclarationInfo {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.ADDRESS.withByteAlignment(8).withName("attributeName"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("typeString"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("defaultString")
        ).withByteAlignment(8L).withName("CFXMLAttributeDeclarationInfo")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val attributeName_VH: VarHandle = layout.varHandle(groupElement("attributeName"))

    @Suppress("UNCHECKED_CAST")
    fun attributeName(segment: MemorySegment): MemorySegment =
        attributeName_VH.get(segment, 0L) as MemorySegment

    fun attributeName(segment: MemorySegment, value: MemorySegment) =
        attributeName_VH.set(segment, 0L, value)

    val typeString_VH: VarHandle = layout.varHandle(groupElement("typeString"))

    @Suppress("UNCHECKED_CAST")
    fun typeString(segment: MemorySegment): MemorySegment =
        typeString_VH.get(segment, 0L) as MemorySegment

    fun typeString(segment: MemorySegment, value: MemorySegment) =
        typeString_VH.set(segment, 0L, value)

    val defaultString_VH: VarHandle = layout.varHandle(groupElement("defaultString"))

    @Suppress("UNCHECKED_CAST")
    fun defaultString(segment: MemorySegment): MemorySegment =
        defaultString_VH.get(segment, 0L) as MemorySegment

    fun defaultString(segment: MemorySegment, value: MemorySegment) =
        defaultString_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT CFXMLAttributeListDeclarationInfo
 */
class CFXMLAttributeListDeclarationInfo {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("numberOfAttributes"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("attributes")
        ).withByteAlignment(8L).withName("CFXMLAttributeListDeclarationInfo")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val numberOfAttributes_VH: VarHandle = layout.varHandle(groupElement("numberOfAttributes"))

    @Suppress("UNCHECKED_CAST")
    fun numberOfAttributes(segment: MemorySegment): Long =
        numberOfAttributes_VH.get(segment, 0L) as Long

    fun numberOfAttributes(segment: MemorySegment, value: Long) =
        numberOfAttributes_VH.set(segment, 0L, value)

    val attributes_VH: VarHandle = layout.varHandle(groupElement("attributes"))

    @Suppress("UNCHECKED_CAST")
    fun attributes(segment: MemorySegment): MemorySegment =
        attributes_VH.get(segment, 0L) as MemorySegment

    fun attributes(segment: MemorySegment, value: MemorySegment) =
        attributes_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT CFXMLEntityInfo
 */
class CFXMLEntityInfo {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("entityType"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("replacementText"),
            CFXMLExternalID.layout.withByteAlignment(8).withName("entityID"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("notationName")
        ).withByteAlignment(8L).withName("CFXMLEntityInfo")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val entityType_VH: VarHandle = layout.varHandle(groupElement("entityType"))

    @Suppress("UNCHECKED_CAST")
    fun entityType(segment: MemorySegment): CFXMLEntityTypeCode =
        entityType_VH.get(segment, 0L) as CFXMLEntityTypeCode

    fun entityType(segment: MemorySegment, value: CFXMLEntityTypeCode) =
        entityType_VH.set(segment, 0L, value)

    val replacementText_VH: VarHandle = layout.varHandle(groupElement("replacementText"))

    @Suppress("UNCHECKED_CAST")
    fun replacementText(segment: MemorySegment): MemorySegment =
        replacementText_VH.get(segment, 0L) as MemorySegment

    fun replacementText(segment: MemorySegment, value: MemorySegment) =
        replacementText_VH.set(segment, 0L, value)

    fun entityID(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("entityID")), layout.select(groupElement("entityID")).byteSize())

    val notationName_VH: VarHandle = layout.varHandle(groupElement("notationName"))

    @Suppress("UNCHECKED_CAST")
    fun notationName(segment: MemorySegment): MemorySegment =
        notationName_VH.get(segment, 0L) as MemorySegment

    fun notationName(segment: MemorySegment, value: MemorySegment) =
        notationName_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT CFXMLEntityReferenceInfo
 */
class CFXMLEntityReferenceInfo {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("entityType")
        ).withByteAlignment(8L).withName("CFXMLEntityReferenceInfo")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val entityType_VH: VarHandle = layout.varHandle(groupElement("entityType"))

    @Suppress("UNCHECKED_CAST")
    fun entityType(segment: MemorySegment): CFXMLEntityTypeCode =
        entityType_VH.get(segment, 0L) as CFXMLEntityTypeCode

    fun entityType(segment: MemorySegment, value: CFXMLEntityTypeCode) =
        entityType_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Declared(__CFXMLParser))* CFXMLParserRef;}
 */
typealias CFXMLParserRef = MemorySegment

/**
 * {@snippet lang=c : typedef ((Void)*((Declared(__CFXMLParser))*,(Declared(__CFXMLNode))*,(Void)*))* CFXMLParserCreateXMLStructureCallBack;}
 */
typealias CFXMLParserCreateXMLStructureCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Declared(__CFXMLParser))*,(Void)*,(Void)*,(Void)*))* CFXMLParserAddChildCallBack;}
 */
typealias CFXMLParserAddChildCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Declared(__CFXMLParser))*,(Void)*,(Void)*))* CFXMLParserEndXMLStructureCallBack;}
 */
typealias CFXMLParserEndXMLStructureCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef ((Declared(__CFData))*((Declared(__CFXMLParser))*,(Declared(CFXMLExternalID))*,(Void)*))* CFXMLParserResolveExternalEntityCallBack;}
 */
typealias CFXMLParserResolveExternalEntityCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (UNSIGNED = Char((Declared(__CFXMLParser))*,Declared(CFXMLParserStatusCode),(Void)*))* CFXMLParserHandleErrorCallBack;}
 */
typealias CFXMLParserHandleErrorCallBack = MemorySegment

/**
 * {@snippet lang=c : STRUCT CFXMLParserCallBacks
 */
class CFXMLParserCallBacks {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("version"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("createXMLStructure"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("addChild"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("endXMLStructure"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("resolveExternalEntity"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("handleError")
        ).withByteAlignment(8L).withName("CFXMLParserCallBacks")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Long =
        version_VH.get(segment, 0L) as Long

    fun version(segment: MemorySegment, value: Long) =
        version_VH.set(segment, 0L, value)

    val createXMLStructure_VH: VarHandle = layout.varHandle(groupElement("createXMLStructure"))

    @Suppress("UNCHECKED_CAST")
    fun createXMLStructure(segment: MemorySegment): MemorySegment =
        createXMLStructure_VH.get(segment, 0L) as MemorySegment

    fun createXMLStructure(segment: MemorySegment, value: MemorySegment) =
        createXMLStructure_VH.set(segment, 0L, value)

    val addChild_VH: VarHandle = layout.varHandle(groupElement("addChild"))

    @Suppress("UNCHECKED_CAST")
    fun addChild(segment: MemorySegment): MemorySegment =
        addChild_VH.get(segment, 0L) as MemorySegment

    fun addChild(segment: MemorySegment, value: MemorySegment) =
        addChild_VH.set(segment, 0L, value)

    val endXMLStructure_VH: VarHandle = layout.varHandle(groupElement("endXMLStructure"))

    @Suppress("UNCHECKED_CAST")
    fun endXMLStructure(segment: MemorySegment): MemorySegment =
        endXMLStructure_VH.get(segment, 0L) as MemorySegment

    fun endXMLStructure(segment: MemorySegment, value: MemorySegment) =
        endXMLStructure_VH.set(segment, 0L, value)

    val resolveExternalEntity_VH: VarHandle = layout.varHandle(groupElement("resolveExternalEntity"))

    @Suppress("UNCHECKED_CAST")
    fun resolveExternalEntity(segment: MemorySegment): MemorySegment =
        resolveExternalEntity_VH.get(segment, 0L) as MemorySegment

    fun resolveExternalEntity(segment: MemorySegment, value: MemorySegment) =
        resolveExternalEntity_VH.set(segment, 0L, value)

    val handleError_VH: VarHandle = layout.varHandle(groupElement("handleError"))

    @Suppress("UNCHECKED_CAST")
    fun handleError(segment: MemorySegment): MemorySegment =
        handleError_VH.get(segment, 0L) as MemorySegment

    fun handleError(segment: MemorySegment, value: MemorySegment) =
        handleError_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef ((Void)*((Void)*))* CFXMLParserRetainCallBack;}
 */
typealias CFXMLParserRetainCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Void)*))* CFXMLParserReleaseCallBack;}
 */
typealias CFXMLParserReleaseCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef ((Declared(__CFString))*((Void)*))* CFXMLParserCopyDescriptionCallBack;}
 */
typealias CFXMLParserCopyDescriptionCallBack = MemorySegment

/**
 * {@snippet lang=c : STRUCT CFXMLParserContext
 */
class CFXMLParserContext {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("version"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("info"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("retain"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("release"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("copyDescription")
        ).withByteAlignment(8L).withName("CFXMLParserContext")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Long =
        version_VH.get(segment, 0L) as Long

    fun version(segment: MemorySegment, value: Long) =
        version_VH.set(segment, 0L, value)

    val info_VH: VarHandle = layout.varHandle(groupElement("info"))

    @Suppress("UNCHECKED_CAST")
    fun info(segment: MemorySegment): MemorySegment =
        info_VH.get(segment, 0L) as MemorySegment

    fun info(segment: MemorySegment, value: MemorySegment) =
        info_VH.set(segment, 0L, value)

    val retain_VH: VarHandle = layout.varHandle(groupElement("retain"))

    @Suppress("UNCHECKED_CAST")
    fun retain(segment: MemorySegment): MemorySegment =
        retain_VH.get(segment, 0L) as MemorySegment

    fun retain(segment: MemorySegment, value: MemorySegment) =
        retain_VH.set(segment, 0L, value)

    val release_VH: VarHandle = layout.varHandle(groupElement("release"))

    @Suppress("UNCHECKED_CAST")
    fun release(segment: MemorySegment): MemorySegment =
        release_VH.get(segment, 0L) as MemorySegment

    fun release(segment: MemorySegment, value: MemorySegment) =
        release_VH.set(segment, 0L, value)

    val copyDescription_VH: VarHandle = layout.varHandle(groupElement("copyDescription"))

    @Suppress("UNCHECKED_CAST")
    fun copyDescription(segment: MemorySegment): MemorySegment =
        copyDescription_VH.get(segment, 0L) as MemorySegment

    fun copyDescription(segment: MemorySegment, value: MemorySegment) =
        copyDescription_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSExceptionName;}
 */
typealias NSExceptionName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSRunLoopMode;}
 */
typealias NSRunLoopMode = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* NSComparator;}
 */
typealias NSComparator = MemorySegment

typealias NSZonePointer = _NSZonePointer

/**
 * {@snippet lang=c : typedef Declared(_NSZone) NSZone;}
 */
typealias NSZone = MemorySegment

/**
 * {@snippet lang=c : STRUCT NSFastEnumerationState
 */
class NSFastEnumerationStatePointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : STRUCT _NSRange
 */
class _NSRange internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8L).withName("location"),
            ValueLayout.JAVA_LONG.withByteAlignment(8L).withName("length")
        ).withByteAlignment(8L).withName("_NSRange")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): _NSRange =
            _NSRange(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): _NSRangePointer =
            _NSRangePointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): _NSRange =
            _NSRange(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): _NSRange =
            _NSRange(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): _NSRangePointer =
            _NSRangePointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(location: Long, length: Long) : this(Arena.ofAuto().allocate(layout)) {
        location(location)
        length(length)
    }

    private val location_VH: VarHandle = layout.varHandle(groupElement("location"))

    fun location(): Long = location_VH.get(segment, 0L) as Long

    fun location(value: Long) =
        location_VH.set(segment, 0L, value)

    var location: Long
        get() = location()
        set(value) = location(value)

    private val length_VH: VarHandle = layout.varHandle(groupElement("length"))

    fun length(): Long = length_VH.get(segment, 0L) as Long

    fun length(value: Long) =
        length_VH.set(segment, 0L, value)

    var length: Long
        get() = length()
        set(value) = length(value)
} // End class

class _NSRangePointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): _NSRange {
        val offset = _NSRange.byteSize * index
        val bytes = _NSRange.byteSize * (index + 1L)
        return _NSRange(segment.reinterpret(bytes).asSlice(offset, _NSRange.byteSize))
    }
}

/**
 * {@snippet lang=c : typedef Declared(_NSRange) NSRange;}
 */
typealias NSRange = _NSRange

/**
 * {@snippet lang=c : typedef (Declared(_NSRange))* NSRangePointer;}
 */
typealias NSRangePointer = _NSRangePointer

/**
 * {@snippet lang=c : typedef UNSIGNED = Short unichar;}
 */
typealias unichar = Short

/**
 * {@snippet lang=c : typedef (Void)* NSItemProviderCompletionHandler;}
 */
typealias NSItemProviderCompletionHandler = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* NSItemProviderLoadHandler;}
 */
typealias NSItemProviderLoadHandler = MemorySegment

/**
 * {@snippet lang=c : typedef UNSIGNED = Long NSStringEncoding;}
 */
typealias NSStringEncoding = Long

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSStringTransform;}
 */
typealias NSStringTransform = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSStringEncodingDetectionOptionsKey;}
 */
typealias NSStringEncodingDetectionOptionsKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSProgressKind;}
 */
typealias NSProgressKind = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSProgressUserInfoKey;}
 */
typealias NSProgressUserInfoKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSProgressFileOperationKind;}
 */
typealias NSProgressFileOperationKind = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* NSProgressUnpublishingHandler;}
 */
typealias NSProgressUnpublishingHandler = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* NSProgressPublishingHandler;}
 */
typealias NSProgressPublishingHandler = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSNotificationName;}
 */
typealias NSNotificationName = MemorySegment

/**
 * {@snippet lang=c : STRUCT NSSwappedFloat
 */
class NSSwappedFloat {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("v")
        ).withByteAlignment(4L).withName("NSSwappedFloat")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val v_VH: VarHandle = layout.varHandle(groupElement("v"))

    @Suppress("UNCHECKED_CAST")
    fun v(segment: MemorySegment): Int =
        v_VH.get(segment, 0L) as Int

    fun v(segment: MemorySegment, value: Int) =
        v_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT NSSwappedDouble
 */
class NSSwappedDouble {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("v")
        ).withByteAlignment(8L).withName("NSSwappedDouble")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val v_VH: VarHandle = layout.varHandle(groupElement("v"))

    @Suppress("UNCHECKED_CAST")
    fun v(segment: MemorySegment): Long =
        v_VH.get(segment, 0L) as Long

    fun v(segment: MemorySegment, value: Long) =
        v_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef Double NSTimeInterval;}
 */
typealias NSTimeInterval = Double

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSCalendarIdentifier;}
 */
typealias NSCalendarIdentifier = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSAttributedStringKey;}
 */
typealias NSAttributedStringKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSAttributedStringFormattingContextKey;}
 */
typealias NSAttributedStringFormattingContextKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSLocaleKey;}
 */
typealias NSLocaleKey = MemorySegment

/**
 * {@snippet lang=c : STRUCT NSDecimal
 */
class NSDecimal internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            MemoryLayout.paddingLayout(4L),
            MemoryLayout.sequenceLayout(8, ValueLayout.JAVA_SHORT).withByteAlignment(2L).withName("_mantissa")
        ).withByteAlignment(4L).withName("NSDecimal")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): NSDecimal =
            NSDecimal(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): NSDecimalPointer =
            NSDecimalPointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): NSDecimal =
            NSDecimal(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): NSDecimal =
            NSDecimal(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): NSDecimalPointer =
            NSDecimalPointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    fun _mantissa(): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("_mantissa")), layout.select(groupElement("_mantissa")).byteSize())

    fun _mantissa(value: MemorySegment) =
        MemorySegment.copy(value, 0L, segment, layout.byteOffset(groupElement("_mantissa")), layout.select(groupElement("_mantissa")).byteSize())

    var _mantissa: MemorySegment
        get() = _mantissa()
        set(value) = _mantissa(value)
} // End class

class NSDecimalPointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): NSDecimal {
        val offset = NSDecimal.byteSize * index
        val bytes = NSDecimal.byteSize * (index + 1L)
        return NSDecimal(segment.reinterpret(bytes).asSlice(offset, NSDecimal.byteSize))
    }
}

/**
 * {@snippet lang=c : typedef Void(typedef NSException = (Void)*) NSUncaughtExceptionHandler;}
 */
typealias NSUncaughtExceptionHandler = Unit

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSErrorDomain;}
 */
typealias NSErrorDomain = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSErrorUserInfoKey;}
 */
typealias NSErrorUserInfoKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSURLResourceKey;}
 */
typealias NSURLResourceKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSURLFileResourceType;}
 */
typealias NSURLFileResourceType = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSURLThumbnailDictionaryItem;}
 */
typealias NSURLThumbnailDictionaryItem = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSURLFileProtectionType;}
 */
typealias NSURLFileProtectionType = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSURLUbiquitousItemDownloadingStatus;}
 */
typealias NSURLUbiquitousItemDownloadingStatus = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSURLUbiquitousSharedItemRole;}
 */
typealias NSURLUbiquitousSharedItemRole = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSURLUbiquitousSharedItemPermissions;}
 */
typealias NSURLUbiquitousSharedItemPermissions = MemorySegment

/**
 * {@snippet lang=c : typedef UNSIGNED = Long NSURLBookmarkFileCreationOptions;}
 */
typealias NSURLBookmarkFileCreationOptions = Long

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSFileAttributeKey;}
 */
typealias NSFileAttributeKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSFileAttributeType;}
 */
typealias NSFileAttributeType = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSFileProtectionType;}
 */
typealias NSFileProtectionType = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSFileProviderServiceName;}
 */
typealias NSFileProviderServiceName = MemorySegment

/**
 * {@snippet lang=c : typedef UNSIGNED = Long NSHashTableOptions;}
 */
typealias NSHashTableOptions = Long

/**
 * {@snippet lang=c : STRUCT NSHashEnumerator
 */
class NSHashEnumerator {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("_pi"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("_si"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("_bs")
        ).withByteAlignment(8L).withName("NSHashEnumerator")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val _pi_VH: VarHandle = layout.varHandle(groupElement("_pi"))

    @Suppress("UNCHECKED_CAST")
    fun _pi(segment: MemorySegment): Long =
        _pi_VH.get(segment, 0L) as Long

    fun _pi(segment: MemorySegment, value: Long) =
        _pi_VH.set(segment, 0L, value)

    val _si_VH: VarHandle = layout.varHandle(groupElement("_si"))

    @Suppress("UNCHECKED_CAST")
    fun _si(segment: MemorySegment): Long =
        _si_VH.get(segment, 0L) as Long

    fun _si(segment: MemorySegment, value: Long) =
        _si_VH.set(segment, 0L, value)

    val _bs_VH: VarHandle = layout.varHandle(groupElement("_bs"))

    @Suppress("UNCHECKED_CAST")
    fun _bs(segment: MemorySegment): MemorySegment =
        _bs_VH.get(segment, 0L) as MemorySegment

    fun _bs(segment: MemorySegment, value: MemorySegment) =
        _bs_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT NSHashTableCallBacks
 */
class NSHashTableCallBacks {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.ADDRESS.withByteAlignment(8).withName("hash"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("isEqual"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("retain"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("release"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("describe")
        ).withByteAlignment(8L).withName("NSHashTableCallBacks")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val hash_VH: VarHandle = layout.varHandle(groupElement("hash"))

    @Suppress("UNCHECKED_CAST")
    fun hash(segment: MemorySegment): MemorySegment =
        hash_VH.get(segment, 0L) as MemorySegment

    fun hash(segment: MemorySegment, value: MemorySegment) =
        hash_VH.set(segment, 0L, value)

    val isEqual_VH: VarHandle = layout.varHandle(groupElement("isEqual"))

    @Suppress("UNCHECKED_CAST")
    fun isEqual(segment: MemorySegment): MemorySegment =
        isEqual_VH.get(segment, 0L) as MemorySegment

    fun isEqual(segment: MemorySegment, value: MemorySegment) =
        isEqual_VH.set(segment, 0L, value)

    val retain_VH: VarHandle = layout.varHandle(groupElement("retain"))

    @Suppress("UNCHECKED_CAST")
    fun retain(segment: MemorySegment): MemorySegment =
        retain_VH.get(segment, 0L) as MemorySegment

    fun retain(segment: MemorySegment, value: MemorySegment) =
        retain_VH.set(segment, 0L, value)

    val release_VH: VarHandle = layout.varHandle(groupElement("release"))

    @Suppress("UNCHECKED_CAST")
    fun release(segment: MemorySegment): MemorySegment =
        release_VH.get(segment, 0L) as MemorySegment

    fun release(segment: MemorySegment, value: MemorySegment) =
        release_VH.set(segment, 0L, value)

    val describe_VH: VarHandle = layout.varHandle(groupElement("describe"))

    @Suppress("UNCHECKED_CAST")
    fun describe(segment: MemorySegment): MemorySegment =
        describe_VH.get(segment, 0L) as MemorySegment

    fun describe(segment: MemorySegment, value: MemorySegment) =
        describe_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSHTTPCookiePropertyKey;}
 */
typealias NSHTTPCookiePropertyKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSHTTPCookieStringPolicy;}
 */
typealias NSHTTPCookieStringPolicy = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSKeyValueOperator;}
 */
typealias NSKeyValueOperator = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSKeyValueChangeKey;}
 */
typealias NSKeyValueChangeKey = MemorySegment

/**
 * {@snippet lang=c : typedef Declared(NSPropertyListMutabilityOptions) NSPropertyListReadOptions;}
 */
typealias NSPropertyListReadOptions = NSPropertyListMutabilityOptions

/**
 * {@snippet lang=c : typedef UNSIGNED = Long NSPropertyListWriteOptions;}
 */
typealias NSPropertyListWriteOptions = Long

/**
 * {@snippet lang=c : STRUCT __IOSurface
 */
class _IOSurfacePointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef (Declared(__IOSurface))* IOSurfaceRef;}
 */
typealias IOSurfaceRef = _IOSurfacePointer

/**
 * {@snippet lang=c : typedef Declared(CGPoint) NSPoint;}
 */
typealias NSPoint = CGPoint

/**
 * {@snippet lang=c : typedef (Declared(CGPoint))* NSPointPointer;}
 */
typealias NSPointPointer = CGPointPointer

/**
 * {@snippet lang=c : typedef (Declared(CGPoint))* NSPointArray;}
 */
typealias NSPointArray = CGPointPointer

/**
 * {@snippet lang=c : typedef Declared(CGSize) NSSize;}
 */
typealias NSSize = CGSize

/**
 * {@snippet lang=c : typedef (Declared(CGSize))* NSSizePointer;}
 */
typealias NSSizePointer = CGSizePointer

/**
 * {@snippet lang=c : typedef (Declared(CGSize))* NSSizeArray;}
 */
typealias NSSizeArray = CGSizePointer

/**
 * {@snippet lang=c : typedef Declared(CGRect) NSRect;}
 */
typealias NSRect = CGRect

/**
 * {@snippet lang=c : typedef (Declared(CGRect))* NSRectPointer;}
 */
typealias NSRectPointer = CGRectPointer

/**
 * {@snippet lang=c : typedef (Declared(CGRect))* NSRectArray;}
 */
typealias NSRectArray = CGRectPointer

/**
 * {@snippet lang=c : STRUCT NSEdgeInsets
 */
class NSEdgeInsets internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("top"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("left"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("bottom"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("right")
        ).withByteAlignment(8L).withName("NSEdgeInsets")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): NSEdgeInsets =
            NSEdgeInsets(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): NSEdgeInsetsPointer =
            NSEdgeInsetsPointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): NSEdgeInsets =
            NSEdgeInsets(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): NSEdgeInsets =
            NSEdgeInsets(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): NSEdgeInsetsPointer =
            NSEdgeInsetsPointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(top: Double, left: Double, bottom: Double, right: Double) : this(Arena.ofAuto().allocate(layout)) {
        top(top)
        left(left)
        bottom(bottom)
        right(right)
    }

    private val top_VH: VarHandle = layout.varHandle(groupElement("top"))

    fun top(): Double = top_VH.get(segment, 0L) as Double

    fun top(value: Double) =
        top_VH.set(segment, 0L, value)

    var top: Double
        get() = top()
        set(value) = top(value)

    private val left_VH: VarHandle = layout.varHandle(groupElement("left"))

    fun left(): Double = left_VH.get(segment, 0L) as Double

    fun left(value: Double) =
        left_VH.set(segment, 0L, value)

    var left: Double
        get() = left()
        set(value) = left(value)

    private val bottom_VH: VarHandle = layout.varHandle(groupElement("bottom"))

    fun bottom(): Double = bottom_VH.get(segment, 0L) as Double

    fun bottom(value: Double) =
        bottom_VH.set(segment, 0L, value)

    var bottom: Double
        get() = bottom()
        set(value) = bottom(value)

    private val right_VH: VarHandle = layout.varHandle(groupElement("right"))

    fun right(): Double = right_VH.get(segment, 0L) as Double

    fun right(value: Double) =
        right_VH.set(segment, 0L, value)

    var right: Double
        get() = right()
        set(value) = right(value)
} // End class

class NSEdgeInsetsPointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): NSEdgeInsets {
        val offset = NSEdgeInsets.byteSize * index
        val bytes = NSEdgeInsets.byteSize * (index + 1L)
        return NSEdgeInsets(segment.reinterpret(bytes).asSlice(offset, NSEdgeInsets.byteSize))
    }
}

/**
 * {@snippet lang=c : typedef UNSIGNED = Long NSMapTableOptions;}
 */
typealias NSMapTableOptions = Long

/**
 * {@snippet lang=c : STRUCT NSMapEnumerator
 */
class NSMapEnumerator {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("_pi"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("_si"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("_bs")
        ).withByteAlignment(8L).withName("NSMapEnumerator")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val _pi_VH: VarHandle = layout.varHandle(groupElement("_pi"))

    @Suppress("UNCHECKED_CAST")
    fun _pi(segment: MemorySegment): Long =
        _pi_VH.get(segment, 0L) as Long

    fun _pi(segment: MemorySegment, value: Long) =
        _pi_VH.set(segment, 0L, value)

    val _si_VH: VarHandle = layout.varHandle(groupElement("_si"))

    @Suppress("UNCHECKED_CAST")
    fun _si(segment: MemorySegment): Long =
        _si_VH.get(segment, 0L) as Long

    fun _si(segment: MemorySegment, value: Long) =
        _si_VH.set(segment, 0L, value)

    val _bs_VH: VarHandle = layout.varHandle(groupElement("_bs"))

    @Suppress("UNCHECKED_CAST")
    fun _bs(segment: MemorySegment): MemorySegment =
        _bs_VH.get(segment, 0L) as MemorySegment

    fun _bs(segment: MemorySegment, value: MemorySegment) =
        _bs_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT NSMapTableKeyCallBacks
 */
class NSMapTableKeyCallBacks {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.ADDRESS.withByteAlignment(8).withName("hash"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("isEqual"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("retain"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("release"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("describe"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("notAKeyMarker")
        ).withByteAlignment(8L).withName("NSMapTableKeyCallBacks")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val hash_VH: VarHandle = layout.varHandle(groupElement("hash"))

    @Suppress("UNCHECKED_CAST")
    fun hash(segment: MemorySegment): MemorySegment =
        hash_VH.get(segment, 0L) as MemorySegment

    fun hash(segment: MemorySegment, value: MemorySegment) =
        hash_VH.set(segment, 0L, value)

    val isEqual_VH: VarHandle = layout.varHandle(groupElement("isEqual"))

    @Suppress("UNCHECKED_CAST")
    fun isEqual(segment: MemorySegment): MemorySegment =
        isEqual_VH.get(segment, 0L) as MemorySegment

    fun isEqual(segment: MemorySegment, value: MemorySegment) =
        isEqual_VH.set(segment, 0L, value)

    val retain_VH: VarHandle = layout.varHandle(groupElement("retain"))

    @Suppress("UNCHECKED_CAST")
    fun retain(segment: MemorySegment): MemorySegment =
        retain_VH.get(segment, 0L) as MemorySegment

    fun retain(segment: MemorySegment, value: MemorySegment) =
        retain_VH.set(segment, 0L, value)

    val release_VH: VarHandle = layout.varHandle(groupElement("release"))

    @Suppress("UNCHECKED_CAST")
    fun release(segment: MemorySegment): MemorySegment =
        release_VH.get(segment, 0L) as MemorySegment

    fun release(segment: MemorySegment, value: MemorySegment) =
        release_VH.set(segment, 0L, value)

    val describe_VH: VarHandle = layout.varHandle(groupElement("describe"))

    @Suppress("UNCHECKED_CAST")
    fun describe(segment: MemorySegment): MemorySegment =
        describe_VH.get(segment, 0L) as MemorySegment

    fun describe(segment: MemorySegment, value: MemorySegment) =
        describe_VH.set(segment, 0L, value)

    val notAKeyMarker_VH: VarHandle = layout.varHandle(groupElement("notAKeyMarker"))

    @Suppress("UNCHECKED_CAST")
    fun notAKeyMarker(segment: MemorySegment): MemorySegment =
        notAKeyMarker_VH.get(segment, 0L) as MemorySegment

    fun notAKeyMarker(segment: MemorySegment, value: MemorySegment) =
        notAKeyMarker_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT NSMapTableValueCallBacks
 */
class NSMapTableValueCallBacks {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.ADDRESS.withByteAlignment(8).withName("retain"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("release"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("describe")
        ).withByteAlignment(8L).withName("NSMapTableValueCallBacks")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val retain_VH: VarHandle = layout.varHandle(groupElement("retain"))

    @Suppress("UNCHECKED_CAST")
    fun retain(segment: MemorySegment): MemorySegment =
        retain_VH.get(segment, 0L) as MemorySegment

    fun retain(segment: MemorySegment, value: MemorySegment) =
        retain_VH.set(segment, 0L, value)

    val release_VH: VarHandle = layout.varHandle(groupElement("release"))

    @Suppress("UNCHECKED_CAST")
    fun release(segment: MemorySegment): MemorySegment =
        release_VH.get(segment, 0L) as MemorySegment

    fun release(segment: MemorySegment, value: MemorySegment) =
        release_VH.set(segment, 0L, value)

    val describe_VH: VarHandle = layout.varHandle(groupElement("describe"))

    @Suppress("UNCHECKED_CAST")
    fun describe(segment: MemorySegment): MemorySegment =
        describe_VH.get(segment, 0L) as MemorySegment

    fun describe(segment: MemorySegment, value: MemorySegment) =
        describe_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef Int NSSocketNativeHandle;}
 */
typealias NSSocketNativeHandle = Int

/**
 * {@snippet lang=c : STRUCT NSOperatingSystemVersion
 */
class NSOperatingSystemVersion internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8L).withName("majorVersion"),
            ValueLayout.JAVA_LONG.withByteAlignment(8L).withName("minorVersion"),
            ValueLayout.JAVA_LONG.withByteAlignment(8L).withName("patchVersion")
        ).withByteAlignment(8L).withName("NSOperatingSystemVersion")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): NSOperatingSystemVersion =
            NSOperatingSystemVersion(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): NSOperatingSystemVersionPointer =
            NSOperatingSystemVersionPointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): NSOperatingSystemVersion =
            NSOperatingSystemVersion(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): NSOperatingSystemVersion =
            NSOperatingSystemVersion(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): NSOperatingSystemVersionPointer =
            NSOperatingSystemVersionPointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(majorVersion: Long, minorVersion: Long, patchVersion: Long) : this(Arena.ofAuto().allocate(layout)) {
        majorVersion(majorVersion)
        minorVersion(minorVersion)
        patchVersion(patchVersion)
    }

    private val majorVersion_VH: VarHandle = layout.varHandle(groupElement("majorVersion"))

    fun majorVersion(): Long = majorVersion_VH.get(segment, 0L) as Long

    fun majorVersion(value: Long) =
        majorVersion_VH.set(segment, 0L, value)

    var majorVersion: Long
        get() = majorVersion()
        set(value) = majorVersion(value)

    private val minorVersion_VH: VarHandle = layout.varHandle(groupElement("minorVersion"))

    fun minorVersion(): Long = minorVersion_VH.get(segment, 0L) as Long

    fun minorVersion(value: Long) =
        minorVersion_VH.set(segment, 0L, value)

    var minorVersion: Long
        get() = minorVersion()
        set(value) = minorVersion(value)

    private val patchVersion_VH: VarHandle = layout.varHandle(groupElement("patchVersion"))

    fun patchVersion(): Long = patchVersion_VH.get(segment, 0L) as Long

    fun patchVersion(value: Long) =
        patchVersion_VH.set(segment, 0L, value)

    var patchVersion: Long
        get() = patchVersion()
        set(value) = patchVersion(value)
} // End class

class NSOperatingSystemVersionPointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): NSOperatingSystemVersion {
        val offset = NSOperatingSystemVersion.byteSize * index
        val bytes = NSOperatingSystemVersion.byteSize * (index + 1L)
        return NSOperatingSystemVersion(segment.reinterpret(bytes).asSlice(offset, NSOperatingSystemVersion.byteSize))
    }
}

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong NSTextCheckingTypes;}
 */
typealias NSTextCheckingTypes = Long

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSTextCheckingKey;}
 */
typealias NSTextCheckingKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSStreamPropertyKey;}
 */
typealias NSStreamPropertyKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSStreamSocketSecurityLevel;}
 */
typealias NSStreamSocketSecurityLevel = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSStreamSOCKSProxyConfiguration;}
 */
typealias NSStreamSOCKSProxyConfiguration = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSStreamSOCKSProxyVersion;}
 */
typealias NSStreamSOCKSProxyVersion = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSStreamNetworkServiceTypeValue;}
 */
typealias NSStreamNetworkServiceTypeValue = MemorySegment

/**
 * {@snippet lang=c : STRUCT __SecIdentity
 */
class _SecIdentityPointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef (Declared(__SecIdentity))* SecIdentityRef;}
 */
typealias SecIdentityRef = _SecIdentityPointer

/**
 * {@snippet lang=c : typedef UNSIGNED = Int SecKeychainAttrType;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "maccatalyst", unavailable = true)
@PlatformAvailability(platform = "tvos", unavailable = true)
@PlatformAvailability(platform = "watchos", unavailable = true)
typealias SecKeychainAttrType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int SecKeychainStatus;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "maccatalyst", unavailable = true)
@PlatformAvailability(platform = "tvos", unavailable = true)
@PlatformAvailability(platform = "watchos", unavailable = true)
typealias SecKeychainStatus = Int

/**
 * {@snippet lang=c : typedef LongLong sint64;}
 */
typealias sint64 = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong uint64;}
 */
typealias uint64 = Long

/**
 * {@snippet lang=c : typedef Int sint32;}
 */
typealias sint32 = Int

/**
 * {@snippet lang=c : typedef Short sint16;}
 */
typealias sint16 = Short

/**
 * {@snippet lang=c : typedef SIGNED = Char sint8;}
 */
typealias sint8 = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = Int uint32;}
 */
typealias uint32 = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short uint16;}
 */
typealias uint16 = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Char uint8;}
 */
typealias uint8 = Byte

/**
 * {@snippet lang=c : typedef Long CSSM_INTPTR;}
 */
typealias CSSM_INTPTR = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long CSSM_SIZE;}
 */
typealias CSSM_SIZE = Long

/**
 * {@snippet lang=c : typedef Long CSSM_HANDLE;}
 */
typealias CSSM_HANDLE = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong CSSM_LONG_HANDLE;}
 */
typealias CSSM_LONG_HANDLE = Long

/**
 * {@snippet lang=c : typedef Long CSSM_MODULE_HANDLE;}
 */
typealias CSSM_MODULE_HANDLE = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong CSSM_CC_HANDLE;}
 */
typealias CSSM_CC_HANDLE = Long

/**
 * {@snippet lang=c : typedef Long CSSM_CSP_HANDLE;}
 */
typealias CSSM_CSP_HANDLE = Long

/**
 * {@snippet lang=c : typedef Long CSSM_TP_HANDLE;}
 */
typealias CSSM_TP_HANDLE = Long

/**
 * {@snippet lang=c : typedef Long CSSM_AC_HANDLE;}
 */
typealias CSSM_AC_HANDLE = Long

/**
 * {@snippet lang=c : typedef Long CSSM_CL_HANDLE;}
 */
typealias CSSM_CL_HANDLE = Long

/**
 * {@snippet lang=c : typedef Long CSSM_DL_HANDLE;}
 */
typealias CSSM_DL_HANDLE = Long

/**
 * {@snippet lang=c : typedef Long CSSM_DB_HANDLE;}
 */
typealias CSSM_DB_HANDLE = Long

/**
 * {@snippet lang=c : typedef Int CSSM_BOOL;}
 */
typealias CSSM_BOOL = Int

/**
 * {@snippet lang=c : typedef Int CSSM_RETURN;}
 */
typealias CSSM_RETURN = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_BITMASK;}
 */
typealias CSSM_BITMASK = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_KEY_HIERARCHY;}
 */
typealias CSSM_KEY_HIERARCHY = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_PVC_MODE;}
 */
typealias CSSM_PVC_MODE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_PRIVILEGE_SCOPE;}
 */
typealias CSSM_PRIVILEGE_SCOPE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_SERVICE_MASK;}
 */
typealias CSSM_SERVICE_MASK = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_SERVICE_TYPE;}
 */
typealias CSSM_SERVICE_TYPE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_MODULE_EVENT;}
 */
typealias CSSM_MODULE_EVENT = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_ATTACH_FLAGS;}
 */
typealias CSSM_ATTACH_FLAGS = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong CSSM_PRIVILEGE;}
 */
typealias CSSM_PRIVILEGE = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong CSSM_USEE_TAG;}
 */
typealias CSSM_USEE_TAG = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_NET_ADDRESS_TYPE;}
 */
typealias CSSM_NET_ADDRESS_TYPE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_NET_PROTOCOL;}
 */
typealias CSSM_NET_PROTOCOL = Int

/**
 * {@snippet lang=c : typedef Int CSSM_WORDID_TYPE;}
 */
typealias CSSM_WORDID_TYPE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_LIST_ELEMENT_TYPE;}
 */
typealias CSSM_LIST_ELEMENT_TYPE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_LIST_TYPE;}
 */
typealias CSSM_LIST_TYPE = Int

/**
 * {@snippet lang=c : typedef Int CSSM_SAMPLE_TYPE;}
 */
typealias CSSM_SAMPLE_TYPE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_CERT_TYPE;}
 */
typealias CSSM_CERT_TYPE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_CERT_ENCODING;}
 */
typealias CSSM_CERT_ENCODING = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_CERT_PARSE_FORMAT;}
 */
typealias CSSM_CERT_PARSE_FORMAT = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_CERTGROUP_TYPE;}
 */
typealias CSSM_CERTGROUP_TYPE = Int

/**
 * {@snippet lang=c : typedef Int CSSM_ACL_SUBJECT_TYPE;}
 */
typealias CSSM_ACL_SUBJECT_TYPE = Int

/**
 * {@snippet lang=c : typedef Int CSSM_ACL_AUTHORIZATION_TAG;}
 */
typealias CSSM_ACL_AUTHORIZATION_TAG = Int

/**
 * {@snippet lang=c : typedef Long CSSM_ACL_HANDLE;}
 */
typealias CSSM_ACL_HANDLE = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_ACL_EDIT_MODE;}
 */
typealias CSSM_ACL_EDIT_MODE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_HEADERVERSION;}
 */
typealias CSSM_HEADERVERSION = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_KEYBLOB_TYPE;}
 */
typealias CSSM_KEYBLOB_TYPE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_KEYBLOB_FORMAT;}
 */
typealias CSSM_KEYBLOB_FORMAT = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_KEYCLASS;}
 */
typealias CSSM_KEYCLASS = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_KEYATTR_FLAGS;}
 */
typealias CSSM_KEYATTR_FLAGS = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_KEYUSE;}
 */
typealias CSSM_KEYUSE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_ALGORITHMS;}
 */
typealias CSSM_ALGORITHMS = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_ENCRYPT_MODE;}
 */
typealias CSSM_ENCRYPT_MODE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_CSPTYPE;}
 */
typealias CSSM_CSPTYPE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_CONTEXT_TYPE;}
 */
typealias CSSM_CONTEXT_TYPE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_ATTRIBUTE_TYPE;}
 */
typealias CSSM_ATTRIBUTE_TYPE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_PADDING;}
 */
typealias CSSM_PADDING = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_KEY_TYPE;}
 */
typealias CSSM_KEY_TYPE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_SC_FLAGS;}
 */
typealias CSSM_SC_FLAGS = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_CSP_READER_FLAGS;}
 */
typealias CSSM_CSP_READER_FLAGS = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_CSP_FLAGS;}
 */
typealias CSSM_CSP_FLAGS = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_PKCS_OAEP_MGF;}
 */
typealias CSSM_PKCS_OAEP_MGF = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_PKCS_OAEP_PSOURCE;}
 */
typealias CSSM_PKCS_OAEP_PSOURCE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_PKCS5_PBKDF2_PRF;}
 */
typealias CSSM_PKCS5_PBKDF2_PRF = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_TP_AUTHORITY_REQUEST_TYPE;}
 */
typealias CSSM_TP_AUTHORITY_REQUEST_TYPE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_TP_SERVICES;}
 */
typealias CSSM_TP_SERVICES = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_TP_ACTION;}
 */
typealias CSSM_TP_ACTION = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_TP_STOP_ON;}
 */
typealias CSSM_TP_STOP_ON = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_CRL_PARSE_FORMAT;}
 */
typealias CSSM_CRL_PARSE_FORMAT = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_CRL_TYPE;}
 */
typealias CSSM_CRL_TYPE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_CRL_ENCODING;}
 */
typealias CSSM_CRL_ENCODING = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_CRLGROUP_TYPE;}
 */
typealias CSSM_CRLGROUP_TYPE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_EVIDENCE_FORM;}
 */
typealias CSSM_EVIDENCE_FORM = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_TP_CONFIRM_STATUS;}
 */
typealias CSSM_TP_CONFIRM_STATUS = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_TP_CERTISSUE_STATUS;}
 */
typealias CSSM_TP_CERTISSUE_STATUS = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_TP_CERTCHANGE_ACTION;}
 */
typealias CSSM_TP_CERTCHANGE_ACTION = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_TP_CERTCHANGE_REASON;}
 */
typealias CSSM_TP_CERTCHANGE_REASON = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_TP_CERTCHANGE_STATUS;}
 */
typealias CSSM_TP_CERTCHANGE_STATUS = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_TP_CERTVERIFY_STATUS;}
 */
typealias CSSM_TP_CERTVERIFY_STATUS = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_TP_CERTNOTARIZE_STATUS;}
 */
typealias CSSM_TP_CERTNOTARIZE_STATUS = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_TP_CERTRECLAIM_STATUS;}
 */
typealias CSSM_TP_CERTRECLAIM_STATUS = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_TP_CRLISSUE_STATUS;}
 */
typealias CSSM_TP_CRLISSUE_STATUS = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_TP_FORM_TYPE;}
 */
typealias CSSM_TP_FORM_TYPE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_CL_TEMPLATE_TYPE;}
 */
typealias CSSM_CL_TEMPLATE_TYPE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_CERT_BUNDLE_TYPE;}
 */
typealias CSSM_CERT_BUNDLE_TYPE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_CERT_BUNDLE_ENCODING;}
 */
typealias CSSM_CERT_BUNDLE_ENCODING = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_DB_ATTRIBUTE_NAME_FORMAT;}
 */
typealias CSSM_DB_ATTRIBUTE_NAME_FORMAT = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_DB_ATTRIBUTE_FORMAT;}
 */
typealias CSSM_DB_ATTRIBUTE_FORMAT = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_DB_RECORDTYPE;}
 */
typealias CSSM_DB_RECORDTYPE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_DB_INDEX_TYPE;}
 */
typealias CSSM_DB_INDEX_TYPE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_DB_INDEXED_DATA_LOCATION;}
 */
typealias CSSM_DB_INDEXED_DATA_LOCATION = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_DB_ACCESS_TYPE;}
 */
typealias CSSM_DB_ACCESS_TYPE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_DB_MODIFY_MODE;}
 */
typealias CSSM_DB_MODIFY_MODE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_DB_OPERATOR;}
 */
typealias CSSM_DB_OPERATOR = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_DB_CONJUNCTIVE;}
 */
typealias CSSM_DB_CONJUNCTIVE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_QUERY_FLAGS;}
 */
typealias CSSM_QUERY_FLAGS = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_DLTYPE;}
 */
typealias CSSM_DLTYPE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_DB_RETRIEVAL_MODES;}
 */
typealias CSSM_DB_RETRIEVAL_MODES = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Char CSSM_BER_TAG;}
 */
typealias CSSM_BER_TAG = Byte

/**
 * {@snippet lang=c : typedef Int CSSM_X509_OPTION;}
 */
typealias CSSM_X509_OPTION = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int SecAccessOwnerType;}
 */
typealias SecAccessOwnerType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short CE_KeyUsage;}
 */
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 10, deprecatedMinor = 7, deprecatedSubminor = -1)
typealias CE_KeyUsage = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CE_CrlReason;}
 */
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 10, deprecatedMinor = 7, deprecatedSubminor = -1)
typealias CE_CrlReason = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short CE_NetscapeCertType;}
 */
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 10, deprecatedMinor = 7, deprecatedSubminor = -1)
typealias CE_NetscapeCertType = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Char CE_CrlDistReasonFlags;}
 */
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 10, deprecatedMinor = 7, deprecatedSubminor = -1)
typealias CE_CrlDistReasonFlags = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CE_CrlNumber;}
 */
typealias CE_CrlNumber = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CE_DeltaCrl;}
 */
typealias CE_DeltaCrl = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CE_InhibitAnyPolicy;}
 */
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 10, deprecatedMinor = 7, deprecatedSubminor = -1)
typealias CE_InhibitAnyPolicy = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_ACL_PREAUTH_TRACKING_STATE;}
 */
typealias CSSM_ACL_PREAUTH_TRACKING_STATE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_APPLE_TP_CRL_OPT_FLAGS;}
 */
typealias CSSM_APPLE_TP_CRL_OPT_FLAGS = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_APPLE_TP_ACTION_FLAGS;}
 */
typealias CSSM_APPLE_TP_ACTION_FLAGS = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_TP_APPLE_CERT_STATUS;}
 */
typealias CSSM_TP_APPLE_CERT_STATUS = Int

/**
 * {@snippet lang=c : STRUCT __SecTrust
 */
class _SecTrustPointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef (Declared(__SecTrust))* SecTrustRef;}
 */
typealias SecTrustRef = _SecTrustPointer

/**
 * {@snippet lang=c : typedef UNSIGNED = Short SSLCipherSuite;}
 */
typealias SSLCipherSuite = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int SecuritySessionId;}
 */
typealias SecuritySessionId = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_MANAGER_EVENT_TYPES;}
 */
typealias CSSM_MANAGER_EVENT_TYPES = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_CONTEXT_EVENT;}
 */
typealias CSSM_CONTEXT_EVENT = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_KRSP_HANDLE;}
 */
typealias CSSM_KRSP_HANDLE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_KR_POLICY_TYPE;}
 */
typealias CSSM_KR_POLICY_TYPE = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSSM_KR_POLICY_FLAGS;}
 */
typealias CSSM_KR_POLICY_FLAGS = Int

/**
 * {@snippet lang=c : typedef Long MDS_HANDLE;}
 */
typealias MDS_HANDLE = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int SecGuestRef;}
 */
typealias SecGuestRef = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int au_id_t;}
 */
typealias au_id_t = Int

/**
 * {@snippet lang=c : typedef Int au_asid_t;}
 */
typealias au_asid_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short au_event_t;}
 */
typealias au_event_t = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short au_emod_t;}
 */
typealias au_emod_t = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int au_class_t;}
 */
typealias au_class_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong au_asflgs_t;}
 */
typealias au_asflgs_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Char au_ctlmode_t;}
 */
typealias au_ctlmode_t = Byte

/**
 * {@snippet lang=c : STRUCT _xpc_type_s
 */
class _xpc_type_sPointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef (Declared(_xpc_type_s))* xpc_type_t;}
 */
typealias xpc_type_t = _xpc_type_sPointer

/**
 * {@snippet lang=c : typedef (Void)* xpc_object_t;}
 */
typealias xpc_object_t = MemorySegment

/**
 * {@snippet lang=c : typedef Long xpc_activity_state_t;}
 */
typealias xpc_activity_state_t = Long

/**
 * {@snippet lang=c : typedef Int mach_error_t;}
 */
typealias mach_error_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Long pointer_t;}
 */
typealias pointer_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long vm_address_t;}
 */
typealias vm_address_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong addr64_t;}
 */
typealias addr64_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int reg64_t;}
 */
typealias reg64_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ppnum_t;}
 */
typealias ppnum_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int vm_map_t;}
 */
typealias vm_map_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int vm_map_read_t;}
 */
typealias vm_map_read_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int vm_map_inspect_t;}
 */
typealias vm_map_inspect_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int upl_t;}
 */
typealias upl_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int vm_named_entry_t;}
 */
typealias vm_named_entry_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong vm_object_offset_t;}
 */
typealias vm_object_offset_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong vm_object_size_t;}
 */
typealias vm_object_size_t = Long

/**
 * {@snippet lang=c : typedef Int vm_page_disposition_t;}
 */
typealias vm_page_disposition_t = Int

/**
 * {@snippet lang=c : typedef Int host_flavor_t;}
 */
typealias host_flavor_t = Int

/**
 * {@snippet lang=c : typedef Int vm_prot_t;}
 */
typealias vm_prot_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int vm_sync_t;}
 */
typealias vm_sync_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong memory_object_offset_t;}
 */
typealias memory_object_offset_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong memory_object_size_t;}
 */
typealias memory_object_size_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int memory_object_cluster_size_t;}
 */
typealias memory_object_cluster_size_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong vm_object_id_t;}
 */
typealias vm_object_id_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int memory_object_t;}
 */
typealias memory_object_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int memory_object_control_t;}
 */
typealias memory_object_control_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int memory_object_name_t;}
 */
typealias memory_object_name_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int memory_object_default_t;}
 */
typealias memory_object_default_t = Int

/**
 * {@snippet lang=c : typedef Int memory_object_copy_strategy_t;}
 */
typealias memory_object_copy_strategy_t = Int

/**
 * {@snippet lang=c : typedef Int memory_object_return_t;}
 */
typealias memory_object_return_t = Int

/**
 * {@snippet lang=c : typedef Int memory_object_flavor_t;}
 */
typealias memory_object_flavor_t = Int

/**
 * {@snippet lang=c : typedef Int thread_state_flavor_t;}
 */
typealias thread_state_flavor_t = Int

/**
 * {@snippet lang=c : typedef Int exception_type_t;}
 */
typealias exception_type_t = Int

/**
 * {@snippet lang=c : typedef Int exception_data_type_t;}
 */
typealias exception_data_type_t = Int

/**
 * {@snippet lang=c : typedef LongLong mach_exception_data_type_t;}
 */
typealias mach_exception_data_type_t = Long

/**
 * {@snippet lang=c : typedef Int exception_behavior_t;}
 */
typealias exception_behavior_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int exception_mask_t;}
 */
typealias exception_mask_t = Int

/**
 * {@snippet lang=c : typedef LongLong mach_exception_code_t;}
 */
typealias mach_exception_code_t = Long

/**
 * {@snippet lang=c : typedef LongLong mach_exception_subcode_t;}
 */
typealias mach_exception_subcode_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_voucher_t;}
 */
typealias mach_voucher_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_voucher_name_t;}
 */
typealias mach_voucher_name_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ipc_voucher_t;}
 */
typealias ipc_voucher_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_voucher_selector_t;}
 */
typealias mach_voucher_selector_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_voucher_attr_key_t;}
 */
typealias mach_voucher_attr_key_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_voucher_attr_content_size_t;}
 */
typealias mach_voucher_attr_content_size_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_voucher_attr_command_t;}
 */
typealias mach_voucher_attr_command_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_voucher_attr_recipe_command_t;}
 */
typealias mach_voucher_attr_recipe_command_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_voucher_attr_recipe_size_t;}
 */
typealias mach_voucher_attr_recipe_size_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_voucher_attr_raw_recipe_size_t;}
 */
typealias mach_voucher_attr_raw_recipe_size_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_voucher_attr_raw_recipe_array_size_t;}
 */
typealias mach_voucher_attr_raw_recipe_array_size_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_voucher_attr_manager_t;}
 */
typealias mach_voucher_attr_manager_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_voucher_attr_control_t;}
 */
typealias mach_voucher_attr_control_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ipc_voucher_attr_manager_t;}
 */
typealias ipc_voucher_attr_manager_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ipc_voucher_attr_control_t;}
 */
typealias ipc_voucher_attr_control_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong mach_voucher_attr_value_handle_t;}
 */
typealias mach_voucher_attr_value_handle_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_voucher_attr_value_handle_array_size_t;}
 */
typealias mach_voucher_attr_value_handle_array_size_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_voucher_attr_value_reference_t;}
 */
typealias mach_voucher_attr_value_reference_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_voucher_attr_value_flags_t;}
 */
typealias mach_voucher_attr_value_flags_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_voucher_attr_control_flags_t;}
 */
typealias mach_voucher_attr_control_flags_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_voucher_attr_importance_refs;}
 */
typealias mach_voucher_attr_importance_refs = Int

/**
 * {@snippet lang=c : typedef Int processor_flavor_t;}
 */
typealias processor_flavor_t = Int

/**
 * {@snippet lang=c : typedef Int processor_set_flavor_t;}
 */
typealias processor_set_flavor_t = Int

/**
 * {@snippet lang=c : typedef Int policy_t;}
 */
typealias policy_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int task_flavor_t;}
 */
typealias task_flavor_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int task_exc_guard_behavior_t;}
 */
typealias task_exc_guard_behavior_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int task_corpse_forking_behavior_t;}
 */
typealias task_corpse_forking_behavior_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int task_inspect_flavor_t;}
 */
typealias task_inspect_flavor_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int task_policy_flavor_t;}
 */
typealias task_policy_flavor_t = Int

/**
 * {@snippet lang=c : typedef Int task_latency_qos_t;}
 */
typealias task_latency_qos_t = Int

/**
 * {@snippet lang=c : typedef Int task_throughput_qos_t;}
 */
typealias task_throughput_qos_t = Int

/**
 * {@snippet lang=c : typedef Int task_special_port_t;}
 */
typealias task_special_port_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int thread_flavor_t;}
 */
typealias thread_flavor_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int thread_policy_flavor_t;}
 */
typealias thread_policy_flavor_t = Int

/**
 * {@snippet lang=c : typedef Int thread_latency_qos_t;}
 */
typealias thread_latency_qos_t = Int

/**
 * {@snippet lang=c : typedef Int thread_throughput_qos_t;}
 */
typealias thread_throughput_qos_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int vm_machine_attribute_t;}
 */
typealias vm_machine_attribute_t = Int

/**
 * {@snippet lang=c : typedef Int vm_machine_attribute_val_t;}
 */
typealias vm_machine_attribute_val_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int vm_inherit_t;}
 */
typealias vm_inherit_t = Int

/**
 * {@snippet lang=c : typedef Int vm_purgable_t;}
 */
typealias vm_purgable_t = Int

/**
 * {@snippet lang=c : typedef Int vm_behavior_t;}
 */
typealias vm_behavior_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int vm32_object_id_t;}
 */
typealias vm32_object_id_t = Int

/**
 * {@snippet lang=c : typedef Int vm_region_flavor_t;}
 */
typealias vm_region_flavor_t = Int

/**
 * {@snippet lang=c : typedef Int vm_page_info_flavor_t;}
 */
typealias vm_page_info_flavor_t = Int

/**
 * {@snippet lang=c : typedef Int kmod_t;}
 */
typealias kmod_t = Int

/**
 * {@snippet lang=c : typedef Int kmod_control_flavor_t;}
 */
typealias kmod_control_flavor_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int task_t;}
 */
typealias task_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int task_name_t;}
 */
typealias task_name_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int task_policy_set_t;}
 */
typealias task_policy_set_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int task_policy_get_t;}
 */
typealias task_policy_get_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int task_inspect_t;}
 */
typealias task_inspect_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int task_read_t;}
 */
typealias task_read_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int task_suspension_token_t;}
 */
typealias task_suspension_token_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int thread_t;}
 */
typealias thread_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int thread_act_t;}
 */
typealias thread_act_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int thread_inspect_t;}
 */
typealias thread_inspect_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int thread_read_t;}
 */
typealias thread_read_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int thread_suspension_token_t;}
 */
typealias thread_suspension_token_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ipc_space_t;}
 */
typealias ipc_space_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ipc_space_read_t;}
 */
typealias ipc_space_read_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ipc_space_inspect_t;}
 */
typealias ipc_space_inspect_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int coalition_t;}
 */
typealias coalition_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int host_t;}
 */
typealias host_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int host_priv_t;}
 */
typealias host_priv_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int host_security_t;}
 */
typealias host_security_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int processor_t;}
 */
typealias processor_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int processor_set_t;}
 */
typealias processor_set_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int processor_set_control_t;}
 */
typealias processor_set_control_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int semaphore_t;}
 */
typealias semaphore_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int lock_set_t;}
 */
typealias lock_set_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ledger_t;}
 */
typealias ledger_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int alarm_t;}
 */
typealias alarm_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int clock_serv_t;}
 */
typealias clock_serv_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int clock_ctrl_t;}
 */
typealias clock_ctrl_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int arcade_register_t;}
 */
typealias arcade_register_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ipc_eventlink_t;}
 */
typealias ipc_eventlink_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int task_id_token_t;}
 */
typealias task_id_token_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int kcdata_object_t;}
 */
typealias kcdata_object_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int processor_set_name_t;}
 */
typealias processor_set_name_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int clock_reply_t;}
 */
typealias clock_reply_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int bootstrap_t;}
 */
typealias bootstrap_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mem_entry_name_port_t;}
 */
typealias mem_entry_name_port_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int exception_handler_t;}
 */
typealias exception_handler_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int vm_task_entry_t;}
 */
typealias vm_task_entry_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int io_main_t;}
 */
typealias io_main_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int UNDServerRef;}
 */
typealias UNDServerRef = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_eventlink_t;}
 */
typealias mach_eventlink_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int task_port_t;}
 */
typealias task_port_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int thread_port_t;}
 */
typealias thread_port_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ipc_space_port_t;}
 */
typealias ipc_space_port_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int host_name_t;}
 */
typealias host_name_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int host_name_port_t;}
 */
typealias host_name_port_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int processor_set_port_t;}
 */
typealias processor_set_port_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int processor_set_name_port_t;}
 */
typealias processor_set_name_port_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int processor_set_control_port_t;}
 */
typealias processor_set_control_port_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int processor_port_t;}
 */
typealias processor_port_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int thread_act_port_t;}
 */
typealias thread_act_port_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int semaphore_port_t;}
 */
typealias semaphore_port_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int lock_set_port_t;}
 */
typealias lock_set_port_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ledger_port_t;}
 */
typealias ledger_port_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int alarm_port_t;}
 */
typealias alarm_port_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int clock_serv_port_t;}
 */
typealias clock_serv_port_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int clock_ctrl_port_t;}
 */
typealias clock_ctrl_port_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int exception_port_t;}
 */
typealias exception_port_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_task_flavor_t;}
 */
typealias mach_task_flavor_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int mach_thread_flavor_t;}
 */
typealias mach_thread_flavor_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ledger_item_t;}
 */
typealias ledger_item_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ledger_entry_id_t;}
 */
typealias ledger_entry_id_t = Int

/**
 * {@snippet lang=c : typedef LongLong ledger_amount_t;}
 */
typealias ledger_amount_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int notify_port_t;}
 */
typealias notify_port_t = Int

/**
 * {@snippet lang=c : typedef Int sync_policy_t;}
 */
typealias sync_policy_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int routine_arg_type;}
 */
typealias routine_arg_type = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int routine_arg_offset;}
 */
typealias routine_arg_offset = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int routine_arg_size;}
 */
typealias routine_arg_size = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Char DERByte;}
 */
typealias DERByte = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = Short DERShort;}
 */
typealias DERShort = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int DERInt;}
 */
typealias DERInt = Int

/**
 * {@snippet lang=c : typedef Int DERSignedInt;}
 */
typealias DERSignedInt = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong DERLong;}
 */
typealias DERLong = Long

/**
 * {@snippet lang=c : typedef LongLong DERSignedLong;}
 */
typealias DERSignedLong = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long DERSize;}
 */
typealias DERSize = Long

/**
 * {@snippet lang=c : typedef Bool DERBool;}
 */
typealias DERBool = Boolean

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong DERTag;}
 */
typealias DERTag = Long

/**
 * {@snippet lang=c : typedef SIGNED = Char DateOrders;}
 */
typealias DateOrders = Byte

/**
 * {@snippet lang=c : typedef SIGNED = Char TokenResults;}
 */
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 13, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Deprecated")
typealias TokenResults = Byte

/**
 * {@snippet lang=c : typedef Short ScriptTokenType;}
 */
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 13, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Deprecated")
typealias ScriptTokenType = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int TextEncodingBase;}
 */
typealias TextEncodingBase = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int TextEncodingVariant;}
 */
typealias TextEncodingVariant = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int TextEncodingFormat;}
 */
typealias TextEncodingFormat = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int TextEncoding;}
 */
typealias TextEncoding = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int TextEncodingNameSelector;}
 */
typealias TextEncodingNameSelector = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Long UniCharArrayOffset;}
 */
typealias UniCharArrayOffset = Long

/**
 * {@snippet lang=c : typedef Int UCCharPropertyType;}
 */
typealias UCCharPropertyType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int UCCharPropertyValue;}
 */
typealias UCCharPropertyValue = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short CallingConventionType;}
 */
typealias CallingConventionType = Short

/**
 * {@snippet lang=c : typedef SIGNED = Char ISAType;}
 */
typealias ISAType = Byte

/**
 * {@snippet lang=c : typedef SIGNED = Char RTAType;}
 */
typealias RTAType = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = Short registerSelectorType;}
 */
typealias registerSelectorType = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Long ProcInfoType;}
 */
typealias ProcInfoType = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Short RoutineFlagsType;}
 */
typealias RoutineFlagsType = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Char RDFlagsType;}
 */
typealias RDFlagsType = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CollectionTag;}
 */
typealias CollectionTag = Int

/**
 * {@snippet lang=c : typedef Int CSDiskSpaceRecoveryOptions;}
 */
typealias CSDiskSpaceRecoveryOptions = Int

/**
 * {@snippet lang=c : typedef Short ToggleResults;}
 */
typealias ToggleResults = Short

/**
 * {@snippet lang=c : typedef SIGNED = Char LongDateField;}
 */
typealias LongDateField = Byte

/**
 * {@snippet lang=c : typedef SIGNED = Char DateForm;}
 */
typealias DateForm = Byte

/**
 * {@snippet lang=c : typedef Short StringToDateStatus;}
 */
typealias StringToDateStatus = Short

/**
 * {@snippet lang=c : typedef Short String2DateStatus;}
 */
typealias String2DateStatus = Short

/**
 * {@snippet lang=c : typedef LongLong LongDateTime;}
 */
typealias LongDateTime = Long

/**
 * {@snippet lang=c : typedef SIGNED = Char DateDelta;}
 */
typealias DateDelta = Byte

/**
 * {@snippet lang=c : typedef SIGNED = Char QTypes;}
 */
typealias QTypes = Byte

/**
 * {@snippet lang=c : typedef Int IOReturn;}
 */
typealias IOReturn = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int UInt;}
 */
typealias UInt_ = Int

/**
 * {@snippet lang=c : typedef Int SInt;}
 */
typealias SInt = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IOOptionBits;}
 */
typealias IOOptionBits = Int

/**
 * {@snippet lang=c : typedef Int IOFixed;}
 */
typealias IOFixed = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IOVersion;}
 */
typealias IOVersion = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IOItemCount;}
 */
typealias IOItemCount = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IOCacheMode;}
 */
typealias IOCacheMode = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IOByteCount32;}
 */
typealias IOByteCount32 = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong IOByteCount64;}
 */
typealias IOByteCount64 = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IOPhysicalAddress32;}
 */
typealias IOPhysicalAddress32 = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong IOPhysicalAddress64;}
 */
typealias IOPhysicalAddress64 = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IOPhysicalLength32;}
 */
typealias IOPhysicalLength32 = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong IOPhysicalLength64;}
 */
typealias IOPhysicalLength64 = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong IOVirtualAddress;}
 */
typealias IOVirtualAddress = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong IOByteCount;}
 */
typealias IOByteCount = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong IOLogicalAddress;}
 */
typealias IOLogicalAddress = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong IOPhysicalAddress;}
 */
typealias IOPhysicalAddress = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong IOPhysicalLength;}
 */
typealias IOPhysicalLength = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IOAlignment;}
 */
typealias IOAlignment = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int io_object_t;}
 */
typealias io_object_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong io_user_scalar_t;}
 */
typealias io_user_scalar_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong io_user_reference_t;}
 */
typealias io_user_reference_t = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int io_connect_t;}
 */
typealias io_connect_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int io_enumerator_t;}
 */
typealias io_enumerator_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int io_ident_t;}
 */
typealias io_ident_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int io_iterator_t;}
 */
typealias io_iterator_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int io_registry_entry_t;}
 */
typealias io_registry_entry_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int io_service_t;}
 */
typealias io_service_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int uext_object_t;}
 */
typealias uext_object_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IODeviceNumber;}
 */
typealias IODeviceNumber = Int

/**
 * {@snippet lang=c : typedef Short FSVolumeRefNum;}
 */
typealias FSVolumeRefNum = Short

/**
 * {@snippet lang=c : typedef Int FSIORefNum;}
 */
typealias FSIORefNum = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int FSCatalogInfoBitmap;}
 */
typealias FSCatalogInfoBitmap = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int FSIteratorFlags;}
 */
typealias FSIteratorFlags = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short FSAllocationFlags;}
 */
typealias FSAllocationFlags = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Char FSForkInfoFlags;}
 */
typealias FSForkInfoFlags = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = Int FSVolumeInfoBitmap;}
 */
typealias FSVolumeInfoBitmap = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int VolumeType;}
 */
typealias VolumeType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int FNMessage;}
 */
typealias FNMessage = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int FSMountStatus;}
 */
typealias FSMountStatus = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int FSEjectStatus;}
 */
typealias FSEjectStatus = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int FSUnmountStatus;}
 */
typealias FSUnmountStatus = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int FSFileOperationStage;}
 */
typealias FSFileOperationStage = Int

/**
 * {@snippet lang=c : typedef Short ResID;}
 */
typealias ResID = Short

/**
 * {@snippet lang=c : typedef Short ResAttributes;}
 */
typealias ResAttributes = Short

/**
 * {@snippet lang=c : typedef Short ResFileAttributes;}
 */
typealias ResFileAttributes = Short

/**
 * {@snippet lang=c : typedef Short ResourceCount;}
 */
typealias ResourceCount = Short

/**
 * {@snippet lang=c : typedef Short ResourceIndex;}
 */
typealias ResourceIndex = Short

/**
 * {@snippet lang=c : typedef Int ResFileRefNum;}
 */
typealias ResFileRefNum = Int

/**
 * {@snippet lang=c : typedef Short RsrcChainLocation;}
 */
typealias RsrcChainLocation = Short

/**
 * {@snippet lang=c : typedef Int ComponentResult;}
 */
typealias ComponentResult = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CSComponentsThreadMode;}
 */
typealias CSComponentsThreadMode = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int MPOpaqueIDClass;}
 */
typealias MPOpaqueIDClass = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int MPTaskOptions;}
 */
typealias MPTaskOptions = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Long TaskStorageIndex;}
 */
typealias TaskStorageIndex = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long MPSemaphoreCount;}
 */
typealias MPSemaphoreCount = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int MPTaskWeight;}
 */
typealias MPTaskWeight = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int MPEventFlags;}
 */
typealias MPEventFlags = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int MPExceptionKind;}
 */
typealias MPExceptionKind = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int MPTaskStateKind;}
 */
typealias MPTaskStateKind = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int MPPageSizeClass;}
 */
typealias MPPageSizeClass = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int MPDebuggerLevel;}
 */
typealias MPDebuggerLevel = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Char MPRemoteContext;}
 */
typealias MPRemoteContext = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = Int FSAliasInfoBitmap;}
 */
typealias FSAliasInfoBitmap = Int

/**
 * {@snippet lang=c : typedef Short AliasInfoType;}
 */
typealias AliasInfoType = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int LocalePartMask;}
 */
typealias LocalePartMask = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int LocaleOperationClass;}
 */
typealias LocaleOperationClass = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int LocaleOperationVariant;}
 */
typealias LocaleOperationVariant = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int LocaleNameMask;}
 */
typealias LocaleNameMask = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Long MemoryReferenceKind;}
 */
typealias MemoryReferenceKind = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long ExceptionKind;}
 */
typealias ExceptionKind = Long

/**
 * {@snippet lang=c : typedef Short FormatStatus;}
 */
typealias FormatStatus = Short

/**
 * {@snippet lang=c : typedef SIGNED = Char FormatClass;}
 */
typealias FormatClass = Byte

/**
 * {@snippet lang=c : typedef SIGNED = Char FormatResultType;}
 */
typealias FormatResultType = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = Short UCKeyOutput;}
 */
typealias UCKeyOutput = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short UCKeyCharSeq;}
 */
typealias UCKeyCharSeq = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int UCCollateOptions;}
 */
typealias UCCollateOptions = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int UCCollationValue;}
 */
typealias UCCollationValue = Int

/**
 * {@snippet lang=c : typedef Int UCTypeSelectCompareResult;}
 */
typealias UCTypeSelectCompareResult = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short UCTSWalkDirection;}
 */
typealias UCTSWalkDirection = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short UCTypeSelectOptions;}
 */
typealias UCTypeSelectOptions = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int UCTextBreakType;}
 */
typealias UCTextBreakType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int UCTextBreakOptions;}
 */
typealias UCTextBreakOptions = Int

/**
 * {@snippet lang=c : typedef Short relop;}
 */
typealias relop = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short fexcept_t;}
 */
typealias fexcept_t = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int TECPluginSignature;}
 */
typealias TECPluginSignature = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int TECPluginVersion;}
 */
typealias TECPluginVersion = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int TECPluginSig;}
 */
typealias TECPluginSig = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int TECInternetNameUsageMask;}
 */
typealias TECInternetNameUsageMask = Int

/**
 * {@snippet lang=c : typedef Int UnicodeMapVersion;}
 */
typealias UnicodeMapVersion = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short ThreadState;}
 */
typealias ThreadState = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ThreadStyle;}
 */
typealias ThreadStyle = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Long ThreadID;}
 */
typealias ThreadID = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ThreadOptions;}
 */
typealias ThreadOptions = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int FolderDescFlags;}
 */
typealias FolderDescFlags = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int FolderClass;}
 */
typealias FolderClass = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int FolderType;}
 */
typealias FolderType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int FolderLocation;}
 */
typealias FolderLocation = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int RoutingFlags;}
 */
typealias RoutingFlags = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short PEFRelocChunk;}
 */
typealias PEFRelocChunk = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int HFSCatalogNodeID;}
 */
typealias HFSCatalogNodeID = Int

/**
 * {@snippet lang=c : typedef Short MarkerIdType;}
 */
typealias MarkerIdType = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int DescType;}
 */
typealias DescType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int AEKeyword;}
 */
typealias AEKeyword = Int

/**
 * {@snippet lang=c : typedef ((Declared(OpaqueAEDataStorageType))*)* AEDataStorage;}
 */
typealias AEDataStorage = MemorySegment

/**
 * {@snippet lang=c : STRUCT AEDesc
 */
class AEDescPointer internal constructor(internal val segment: MemorySegment)

typealias AppleEventPointer = AEDescPointer

/**
 * {@snippet lang=c : typedef Declared(AEDesc) AppleEvent;}
 */
typealias AppleEvent = MemorySegment

/**
 * {@snippet lang=c : typedef Short AEReturnID;}
 */
typealias AEReturnID = Short

/**
 * {@snippet lang=c : typedef Int AETransactionID;}
 */
typealias AETransactionID = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int AEEventClass;}
 */
typealias AEEventClass = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int AEEventID;}
 */
typealias AEEventID = Int

/**
 * {@snippet lang=c : typedef SIGNED = Char AEArrayType;}
 */
typealias AEArrayType = Byte

/**
 * {@snippet lang=c : typedef Short AESendPriority;}
 */
typealias AESendPriority = Short

/**
 * {@snippet lang=c : typedef Int AESendMode;}
 */
typealias AESendMode = Int

/**
 * {@snippet lang=c : typedef SIGNED = Char AEEventSource;}
 */
typealias AEEventSource = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = Int AEBuildErrorCode;}
 */
typealias AEBuildErrorCode = Int

/**
 * {@snippet lang=c : typedef Long CFNetDiagnosticStatus;}
 */
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 4, introducedSubminor = -1, deprecated = true, deprecatedMajor = 10, deprecatedMinor = 13, deprecatedSubminor = -1)
typealias CFNetDiagnosticStatus = Long

/**
 * {@snippet lang=c : typedef Long CSIdentityClass;}
 */
typealias CSIdentityClass = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long CSIdentityFlags;}
 */
typealias CSIdentityFlags = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long CSIdentityQueryFlags;}
 */
typealias CSIdentityQueryFlags = Long

/**
 * {@snippet lang=c : typedef Long CSIdentityQueryStringComparisonMethod;}
 */
typealias CSIdentityQueryStringComparisonMethod = Long

/**
 * {@snippet lang=c : typedef Long CSIdentityQueryEvent;}
 */
typealias CSIdentityQueryEvent = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int KCAttrType;}
 */
typealias KCAttrType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int KCStatus;}
 */
typealias KCStatus = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short KCEvent;}
 */
typealias KCEvent = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short KCEventMask;}
 */
typealias KCEventMask = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int KCItemClass;}
 */
typealias KCItemClass = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int KCItemAttr;}
 */
typealias KCItemAttr = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int KCAuthType;}
 */
typealias KCAuthType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int KCProtocolType;}
 */
typealias KCProtocolType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int KCCertAddOptions;}
 */
typealias KCCertAddOptions = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short KCVerifyStopOn;}
 */
typealias KCVerifyStopOn = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int KCCertSearchOptions;}
 */
typealias KCCertSearchOptions = Int

/**
 * {@snippet lang=c : STRUCT OpaqueIconRef
 */
class OpaqueIconRefPointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef (Declared(OpaqueIconRef))* IconRef;}
 */
typealias IconRef = OpaqueIconRefPointer

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IconServicesUsageFlags;}
 */
typealias IconServicesUsageFlags = Int

/**
 * {@snippet lang=c : typedef Long SKDocumentID;}
 */
typealias SKDocumentID = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int SKSearchOptions;}
 */
typealias SKSearchOptions = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int FSEventStreamCreateFlags;}
 */
typealias FSEventStreamCreateFlags = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int FSEventStreamEventFlags;}
 */
typealias FSEventStreamEventFlags = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong FSEventStreamEventId;}
 */
typealias FSEventStreamEventId = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int LSSharedFileListResolutionFlags;}
 */
typealias LSSharedFileListResolutionFlags = Int

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSValueTransformerName;}
 */
typealias NSValueTransformerName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSLinguisticTagScheme;}
 */
typealias NSLinguisticTagScheme = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSLinguisticTag;}
 */
typealias NSLinguisticTag = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSUndoManagerUserInfoKey;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
typealias NSUndoManagerUserInfoKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSUserActivityPersistentIdentifier;}
 */
typealias NSUserActivityPersistentIdentifier = MemorySegment

/**
 * {@snippet lang=c : STRUCT NSAffineTransformStruct
 */
class NSAffineTransformStruct internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("m11"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("m12"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("m21"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("m22"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("tX"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("tY")
        ).withByteAlignment(8L).withName("NSAffineTransformStruct")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): NSAffineTransformStruct =
            NSAffineTransformStruct(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): NSAffineTransformStructPointer =
            NSAffineTransformStructPointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): NSAffineTransformStruct =
            NSAffineTransformStruct(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): NSAffineTransformStruct =
            NSAffineTransformStruct(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): NSAffineTransformStructPointer =
            NSAffineTransformStructPointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(m11: Double, m12: Double, m21: Double, m22: Double, tX: Double, tY: Double) : this(Arena.ofAuto().allocate(layout)) {
        m11(m11)
        m12(m12)
        m21(m21)
        m22(m22)
        tX(tX)
        tY(tY)
    }

    private val m11_VH: VarHandle = layout.varHandle(groupElement("m11"))

    fun m11(): Double = m11_VH.get(segment, 0L) as Double

    fun m11(value: Double) =
        m11_VH.set(segment, 0L, value)

    var m11: Double
        get() = m11()
        set(value) = m11(value)

    private val m12_VH: VarHandle = layout.varHandle(groupElement("m12"))

    fun m12(): Double = m12_VH.get(segment, 0L) as Double

    fun m12(value: Double) =
        m12_VH.set(segment, 0L, value)

    var m12: Double
        get() = m12()
        set(value) = m12(value)

    private val m21_VH: VarHandle = layout.varHandle(groupElement("m21"))

    fun m21(): Double = m21_VH.get(segment, 0L) as Double

    fun m21(value: Double) =
        m21_VH.set(segment, 0L, value)

    var m21: Double
        get() = m21()
        set(value) = m21(value)

    private val m22_VH: VarHandle = layout.varHandle(groupElement("m22"))

    fun m22(): Double = m22_VH.get(segment, 0L) as Double

    fun m22(value: Double) =
        m22_VH.set(segment, 0L, value)

    var m22: Double
        get() = m22()
        set(value) = m22(value)

    private val tX_VH: VarHandle = layout.varHandle(groupElement("tX"))

    fun tX(): Double = tX_VH.get(segment, 0L) as Double

    fun tX(value: Double) =
        tX_VH.set(segment, 0L, value)

    var tX: Double
        get() = tX()
        set(value) = tX(value)

    private val tY_VH: VarHandle = layout.varHandle(groupElement("tY"))

    fun tY(): Double = tY_VH.get(segment, 0L) as Double

    fun tY(value: Double) =
        tY_VH.set(segment, 0L, value)

    var tY: Double
        get() = tY()
        set(value) = tY(value)
} // End class

class NSAffineTransformStructPointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): NSAffineTransformStruct {
        val offset = NSAffineTransformStruct.byteSize * index
        val bytes = NSAffineTransformStruct.byteSize * (index + 1L)
        return NSAffineTransformStruct(segment.reinterpret(bytes).asSlice(offset, NSAffineTransformStruct.byteSize))
    }
}

/**
 * {@snippet lang=c : typedef (Void)* NSBackgroundActivityCompletionHandler;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 10, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", unavailable = true)
@PlatformAvailability(platform = "watchos", unavailable = true)
typealias NSBackgroundActivityCompletionHandler = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSDistributedNotificationCenterType;}
 */
typealias NSDistributedNotificationCenterType = MemorySegment

/**
 * {@snippet lang=c : STRUCT __NSAppleEventManagerSuspension
 */
class _NSAppleEventManagerSuspensionPointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef (Declared(__NSAppleEventManagerSuspension))* NSAppleEventManagerSuspensionID;}
 */
typealias NSAppleEventManagerSuspensionID = _NSAppleEventManagerSuspensionPointer

/**
 * {@snippet lang=c : typedef (Void)* NSUserScriptTaskCompletionHandler;}
 */
typealias NSUserScriptTaskCompletionHandler = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* NSUserUnixTaskCompletionHandler;}
 */
typealias NSUserUnixTaskCompletionHandler = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* NSUserAppleScriptTaskCompletionHandler;}
 */
typealias NSUserAppleScriptTaskCompletionHandler = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* NSUserAutomatorTaskCompletionHandler;}
 */
typealias NSUserAutomatorTaskCompletionHandler = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSColorSpaceName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSColorSpaceName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSDeviceDescriptionKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSDeviceDescriptionKey = MemorySegment

/**
 * {@snippet lang=c : STRUCT CGContext
 */
class CGContextPointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef (Declared(CGContext))* CGContextRef;}
 */
typealias CGContextRef = CGContextPointer

/**
 * {@snippet lang=c : STRUCT CGColor
 */
class CGColorPointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef (Declared(CGColor))* CGColorRef;}
 */
typealias CGColorRef = CGColorPointer

/**
 * {@snippet lang=c : STRUCT CGColorSpace
 */
class CGColorSpacePointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef (Declared(CGColorSpace))* CGColorSpaceRef;}
 */
typealias CGColorSpaceRef = CGColorSpacePointer

/**
 * {@snippet lang=c : typedef (Declared(CGDataProvider))* CGDataProviderRef;}
 */
typealias CGDataProviderRef = MemorySegment

/**
 * {@snippet lang=c : typedef (UNSIGNED = Long((Void)*,(Void)*,UNSIGNED = Long))* CGDataProviderGetBytesCallback;}
 */
typealias CGDataProviderGetBytesCallback = MemorySegment

/**
 * {@snippet lang=c : typedef (LongLong((Void)*,LongLong))* CGDataProviderSkipForwardCallback;}
 */
typealias CGDataProviderSkipForwardCallback = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Void)*))* CGDataProviderRewindCallback;}
 */
typealias CGDataProviderRewindCallback = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Void)*))* CGDataProviderReleaseInfoCallback;}
 */
typealias CGDataProviderReleaseInfoCallback = MemorySegment

/**
 * {@snippet lang=c : STRUCT CGDataProviderSequentialCallbacks
 */
class CGDataProviderSequentialCallbacks {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("version"),
            MemoryLayout.paddingLayout(4L),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("getBytes"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("skipForward"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("rewind"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("releaseInfo")
        ).withByteAlignment(8L).withName("CGDataProviderSequentialCallbacks")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Int =
        version_VH.get(segment, 0L) as Int

    fun version(segment: MemorySegment, value: Int) =
        version_VH.set(segment, 0L, value)

    val getBytes_VH: VarHandle = layout.varHandle(groupElement("getBytes"))

    @Suppress("UNCHECKED_CAST")
    fun getBytes(segment: MemorySegment): MemorySegment =
        getBytes_VH.get(segment, 0L) as MemorySegment

    fun getBytes(segment: MemorySegment, value: MemorySegment) =
        getBytes_VH.set(segment, 0L, value)

    val skipForward_VH: VarHandle = layout.varHandle(groupElement("skipForward"))

    @Suppress("UNCHECKED_CAST")
    fun skipForward(segment: MemorySegment): MemorySegment =
        skipForward_VH.get(segment, 0L) as MemorySegment

    fun skipForward(segment: MemorySegment, value: MemorySegment) =
        skipForward_VH.set(segment, 0L, value)

    val rewind_VH: VarHandle = layout.varHandle(groupElement("rewind"))

    @Suppress("UNCHECKED_CAST")
    fun rewind(segment: MemorySegment): MemorySegment =
        rewind_VH.get(segment, 0L) as MemorySegment

    fun rewind(segment: MemorySegment, value: MemorySegment) =
        rewind_VH.set(segment, 0L, value)

    val releaseInfo_VH: VarHandle = layout.varHandle(groupElement("releaseInfo"))

    @Suppress("UNCHECKED_CAST")
    fun releaseInfo(segment: MemorySegment): MemorySegment =
        releaseInfo_VH.get(segment, 0L) as MemorySegment

    fun releaseInfo(segment: MemorySegment, value: MemorySegment) =
        releaseInfo_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef ((Void)*((Void)*))* CGDataProviderGetBytePointerCallback;}
 */
typealias CGDataProviderGetBytePointerCallback = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Void)*,(Void)*))* CGDataProviderReleaseBytePointerCallback;}
 */
typealias CGDataProviderReleaseBytePointerCallback = MemorySegment

/**
 * {@snippet lang=c : typedef (UNSIGNED = Long((Void)*,(Void)*,LongLong,UNSIGNED = Long))* CGDataProviderGetBytesAtPositionCallback;}
 */
typealias CGDataProviderGetBytesAtPositionCallback = MemorySegment

/**
 * {@snippet lang=c : STRUCT CGDataProviderDirectCallbacks
 */
class CGDataProviderDirectCallbacks {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("version"),
            MemoryLayout.paddingLayout(4L),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("getBytePointer"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("releaseBytePointer"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("getBytesAtPosition"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("releaseInfo")
        ).withByteAlignment(8L).withName("CGDataProviderDirectCallbacks")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Int =
        version_VH.get(segment, 0L) as Int

    fun version(segment: MemorySegment, value: Int) =
        version_VH.set(segment, 0L, value)

    val getBytePointer_VH: VarHandle = layout.varHandle(groupElement("getBytePointer"))

    @Suppress("UNCHECKED_CAST")
    fun getBytePointer(segment: MemorySegment): MemorySegment =
        getBytePointer_VH.get(segment, 0L) as MemorySegment

    fun getBytePointer(segment: MemorySegment, value: MemorySegment) =
        getBytePointer_VH.set(segment, 0L, value)

    val releaseBytePointer_VH: VarHandle = layout.varHandle(groupElement("releaseBytePointer"))

    @Suppress("UNCHECKED_CAST")
    fun releaseBytePointer(segment: MemorySegment): MemorySegment =
        releaseBytePointer_VH.get(segment, 0L) as MemorySegment

    fun releaseBytePointer(segment: MemorySegment, value: MemorySegment) =
        releaseBytePointer_VH.set(segment, 0L, value)

    val getBytesAtPosition_VH: VarHandle = layout.varHandle(groupElement("getBytesAtPosition"))

    @Suppress("UNCHECKED_CAST")
    fun getBytesAtPosition(segment: MemorySegment): MemorySegment =
        getBytesAtPosition_VH.get(segment, 0L) as MemorySegment

    fun getBytesAtPosition(segment: MemorySegment, value: MemorySegment) =
        getBytesAtPosition_VH.set(segment, 0L, value)

    val releaseInfo_VH: VarHandle = layout.varHandle(groupElement("releaseInfo"))

    @Suppress("UNCHECKED_CAST")
    fun releaseInfo(segment: MemorySegment): MemorySegment =
        releaseInfo_VH.get(segment, 0L) as MemorySegment

    fun releaseInfo(segment: MemorySegment, value: MemorySegment) =
        releaseInfo_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Void((Void)*,(Void)*,UNSIGNED = Long))* CGDataProviderReleaseDataCallback;}
 */
typealias CGDataProviderReleaseDataCallback = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(ColorSyncProfile))* ColorSyncProfileRef;}
 */
typealias ColorSyncProfileRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(CGPattern))* CGPatternRef;}
 */
typealias CGPatternRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Void)*,(Declared(CGContext))*))* CGPatternDrawPatternCallback;}
 */
typealias CGPatternDrawPatternCallback = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Void)*))* CGPatternReleaseInfoCallback;}
 */
typealias CGPatternReleaseInfoCallback = MemorySegment

/**
 * {@snippet lang=c : STRUCT CGPatternCallbacks
 */
class CGPatternCallbacks {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("version"),
            MemoryLayout.paddingLayout(4L),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("drawPattern"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("releaseInfo")
        ).withByteAlignment(8L).withName("CGPatternCallbacks")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Int =
        version_VH.get(segment, 0L) as Int

    fun version(segment: MemorySegment, value: Int) =
        version_VH.set(segment, 0L, value)

    val drawPattern_VH: VarHandle = layout.varHandle(groupElement("drawPattern"))

    @Suppress("UNCHECKED_CAST")
    fun drawPattern(segment: MemorySegment): MemorySegment =
        drawPattern_VH.get(segment, 0L) as MemorySegment

    fun drawPattern(segment: MemorySegment, value: MemorySegment) =
        drawPattern_VH.set(segment, 0L, value)

    val releaseInfo_VH: VarHandle = layout.varHandle(groupElement("releaseInfo"))

    @Suppress("UNCHECKED_CAST")
    fun releaseInfo(segment: MemorySegment): MemorySegment =
        releaseInfo_VH.get(segment, 0L) as MemorySegment

    fun releaseInfo(segment: MemorySegment, value: MemorySegment) =
        releaseInfo_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Declared(CGFont))* CGFontRef;}
 */
typealias CGFontRef = MemorySegment

/**
 * {@snippet lang=c : typedef UNSIGNED = Short CGFontIndex;}
 */
typealias CGFontIndex = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short CGGlyph;}
 */
typealias CGGlyph = Short

/**
 * {@snippet lang=c : typedef (Declared(CGGradient))* CGGradientRef;}
 */
typealias CGGradientRef = MemorySegment

/**
 * {@snippet lang=c : STRUCT CGImage
 */
class CGImagePointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef (Declared(CGImage))* CGImageRef;}
 */
typealias CGImageRef = CGImagePointer

/**
 * {@snippet lang=c : STRUCT CGPath
 */
class CGPathPointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef (Declared(CGPath))* CGMutablePathRef;}
 */
typealias CGMutablePathRef = CGPathPointer

/**
 * {@snippet lang=c : typedef (Declared(CGPath))* CGPathRef;}
 */
typealias CGPathRef = CGPathPointer

/**
 * {@snippet lang=c : STRUCT CGPathElement
 */
class CGPathElement {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("type"),
            MemoryLayout.paddingLayout(4L),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("points")
        ).withByteAlignment(8L).withName("CGPathElement")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val type_VH: VarHandle = layout.varHandle(groupElement("type"))

    @Suppress("UNCHECKED_CAST")
    fun type(segment: MemorySegment): CGPathElementType =
        type_VH.get(segment, 0L) as CGPathElementType

    fun type(segment: MemorySegment, value: CGPathElementType) =
        type_VH.set(segment, 0L, value)

    val points_VH: VarHandle = layout.varHandle(groupElement("points"))

    @Suppress("UNCHECKED_CAST")
    fun points(segment: MemorySegment): MemorySegment =
        points_VH.get(segment, 0L) as MemorySegment

    fun points(segment: MemorySegment, value: MemorySegment) =
        points_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Void((Void)*,(Declared(CGPathElement))*))* CGPathApplierFunction;}
 */
typealias CGPathApplierFunction = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* CGPathApplyBlock;}
 */
typealias CGPathApplyBlock = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(CGPDFDocument))* CGPDFDocumentRef;}
 */
typealias CGPDFDocumentRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(CGPDFPage))* CGPDFPageRef;}
 */
typealias CGPDFPageRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(CGPDFDictionary))* CGPDFDictionaryRef;}
 */
typealias CGPDFDictionaryRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(CGPDFArray))* CGPDFArrayRef;}
 */
typealias CGPDFArrayRef = MemorySegment

/**
 * {@snippet lang=c : typedef UNSIGNED = Char CGPDFBoolean;}
 */
typealias CGPDFBoolean = Byte

/**
 * {@snippet lang=c : typedef Long CGPDFInteger;}
 */
typealias CGPDFInteger = Long

/**
 * {@snippet lang=c : typedef Double CGPDFReal;}
 */
typealias CGPDFReal = Double

/**
 * {@snippet lang=c : typedef (Declared(CGPDFObject))* CGPDFObjectRef;}
 */
typealias CGPDFObjectRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(CGPDFStream))* CGPDFStreamRef;}
 */
typealias CGPDFStreamRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(CGPDFString))* CGPDFStringRef;}
 */
typealias CGPDFStringRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* CGPDFArrayApplierBlock;}
 */
typealias CGPDFArrayApplierBlock = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Char)*,(Declared(CGPDFObject))*,(Void)*))* CGPDFDictionaryApplierFunction;}
 */
typealias CGPDFDictionaryApplierFunction = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* CGPDFDictionaryApplierBlock;}
 */
typealias CGPDFDictionaryApplierBlock = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(CGShading))* CGShadingRef;}
 */
typealias CGShadingRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(CGFunction))* CGFunctionRef;}
 */
typealias CGFunctionRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Void)*,(Double)*,(Double)*))* CGFunctionEvaluateCallback;}
 */
typealias CGFunctionEvaluateCallback = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Void)*))* CGFunctionReleaseInfoCallback;}
 */
typealias CGFunctionReleaseInfoCallback = MemorySegment

/**
 * {@snippet lang=c : STRUCT CGFunctionCallbacks
 */
class CGFunctionCallbacks {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("version"),
            MemoryLayout.paddingLayout(4L),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("evaluate"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("releaseInfo")
        ).withByteAlignment(8L).withName("CGFunctionCallbacks")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Int =
        version_VH.get(segment, 0L) as Int

    fun version(segment: MemorySegment, value: Int) =
        version_VH.set(segment, 0L, value)

    val evaluate_VH: VarHandle = layout.varHandle(groupElement("evaluate"))

    @Suppress("UNCHECKED_CAST")
    fun evaluate(segment: MemorySegment): MemorySegment =
        evaluate_VH.get(segment, 0L) as MemorySegment

    fun evaluate(segment: MemorySegment, value: MemorySegment) =
        evaluate_VH.set(segment, 0L, value)

    val releaseInfo_VH: VarHandle = layout.varHandle(groupElement("releaseInfo"))

    @Suppress("UNCHECKED_CAST")
    fun releaseInfo(segment: MemorySegment): MemorySegment =
        releaseInfo_VH.get(segment, 0L) as MemorySegment

    fun releaseInfo(segment: MemorySegment, value: MemorySegment) =
        releaseInfo_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT CGContentToneMappingInfo
 */
class CGContentToneMappingInfo {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("method"),
            MemoryLayout.paddingLayout(4L),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("options")
        ).withByteAlignment(8L).withName("CGContentToneMappingInfo")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val method_VH: VarHandle = layout.varHandle(groupElement("method"))

    @Suppress("UNCHECKED_CAST")
    fun method(segment: MemorySegment): CGToneMapping =
        method_VH.get(segment, 0L) as CGToneMapping

    fun method(segment: MemorySegment, value: CGToneMapping) =
        method_VH.set(segment, 0L, value)

    val options_VH: VarHandle = layout.varHandle(groupElement("options"))

    @Suppress("UNCHECKED_CAST")
    fun options(segment: MemorySegment): MemorySegment =
        options_VH.get(segment, 0L) as MemorySegment

    fun options(segment: MemorySegment, value: MemorySegment) =
        options_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSGraphicsContextAttributeKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSGraphicsContextAttributeKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSGraphicsContextRepresentationFormatName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSGraphicsContextRepresentationFormatName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSAccessibilityAttributeName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSAccessibilityAttributeName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSAccessibilityParameterizedAttributeName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSAccessibilityParameterizedAttributeName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSAccessibilityAnnotationAttributeKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSAccessibilityAnnotationAttributeKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSAccessibilityFontAttributeKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSAccessibilityFontAttributeKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSAccessibilityOrientationValue;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSAccessibilityOrientationValue = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSAccessibilitySortDirectionValue;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSAccessibilitySortDirectionValue = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSAccessibilityRulerMarkerTypeValue;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSAccessibilityRulerMarkerTypeValue = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSAccessibilityRulerUnitValue;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSAccessibilityRulerUnitValue = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSAccessibilityActionName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSAccessibilityActionName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSAccessibilityNotificationName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSAccessibilityNotificationName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSAccessibilityRole;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSAccessibilityRole = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSAccessibilitySubrole;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSAccessibilitySubrole = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSAccessibilityNotificationUserInfoKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSAccessibilityNotificationUserInfoKey = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* NSAccessibilityLoadingToken;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSAccessibilityLoadingToken = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSAccessibilitySearchKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSAccessibilitySearchKey = MemorySegment

/**
 * {@snippet lang=c : typedef UNSIGNED = Long NSAccessibilityDateTimeComponentsFlags;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSAccessibilityDateTimeComponentsFlags = Long

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSWorkspaceDesktopImageOptionKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSWorkspaceDesktopImageOptionKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSWorkspaceFileOperationName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 10, deprecatedMinor = 11, deprecatedSubminor = -1)
typealias NSWorkspaceFileOperationName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSWorkspaceLaunchConfigurationKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 6, introducedSubminor = -1, deprecated = true, deprecatedMajor = 11, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use NSWorkspaceOpenConfiguration instead.")
typealias NSWorkspaceLaunchConfigurationKey = MemorySegment

/**
 * {@snippet lang=c : typedef UNSIGNED = Short SFNTLookupTableFormat;}
 */
typealias SFNTLookupTableFormat = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short SFNTLookupValue;}
 */
typealias SFNTLookupValue = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short SFNTLookupOffset;}
 */
typealias SFNTLookupOffset = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int SFNTLookupKind;}
 */
typealias SFNTLookupKind = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Char STClass;}
 */
typealias STClass = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = Char STEntryIndex;}
 */
typealias STEntryIndex = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = Short STXClass;}
 */
typealias STXClass = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short STXStateIndex;}
 */
typealias STXStateIndex = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short STXEntryIndex;}
 */
typealias STXEntryIndex = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short JustPCActionType;}
 */
typealias JustPCActionType = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short JustificationFlags;}
 */
typealias JustificationFlags = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short JustPCUnconditionalAddAction;}
 */
typealias JustPCUnconditionalAddAction = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short OpbdTableFormat;}
 */
typealias OpbdTableFormat = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int MortSubtableMaskFlags;}
 */
typealias MortSubtableMaskFlags = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int MortLigatureActionEntry;}
 */
typealias MortLigatureActionEntry = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short PropCharProperties;}
 */
typealias PropCharProperties = Short

/**
 * {@snippet lang=c : typedef Short TrakValue;}
 */
typealias TrakValue = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Char KernTableFormat;}
 */
typealias KernTableFormat = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = Short KernSubtableInfo;}
 */
typealias KernSubtableInfo = Short

/**
 * {@snippet lang=c : typedef Short KernKerningValue;}
 */
typealias KernKerningValue = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short KernArrayOffset;}
 */
typealias KernArrayOffset = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int KerxSubtableCoverage;}
 */
typealias KerxSubtableCoverage = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int KerxArrayOffset;}
 */
typealias KerxArrayOffset = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int BslnBaselineClass;}
 */
typealias BslnBaselineClass = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short BslnTableFormat;}
 */
typealias BslnTableFormat = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int FMGeneration;}
 */
typealias FMGeneration = Int

/**
 * {@snippet lang=c : typedef Short FMFontFamily;}
 */
typealias FMFontFamily = Short

/**
 * {@snippet lang=c : typedef Short FMFontStyle;}
 */
typealias FMFontStyle = Short

/**
 * {@snippet lang=c : typedef Short FMFontSize;}
 */
typealias FMFontSize = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int FMFont;}
 */
typealias FMFont = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int FMFilterSelector;}
 */
typealias FMFilterSelector = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ATSOptionFlags;}
 */
typealias ATSOptionFlags = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ATSGeneration;}
 */
typealias ATSGeneration = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ATSFontContainerRef;}
 */
typealias ATSFontContainerRef = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ATSFontFamilyRef;}
 */
typealias ATSFontFamilyRef = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ATSFontRef;}
 */
typealias ATSFontRef = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short ATSGlyphRef;}
 */
typealias ATSGlyphRef = Short

/**
 * {@snippet lang=c : typedef Double ATSFontSize;}
 */
typealias ATSFontSize = Double

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ATSFontFormat;}
 */
typealias ATSFontFormat = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short ATSCurveType;}
 */
typealias ATSCurveType = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short GlyphID;}
 */
typealias GlyphID = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ATSULayoutOperationSelector;}
 */
typealias ATSULayoutOperationSelector = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ATSULayoutOperationCallbackStatus;}
 */
typealias ATSULayoutOperationCallbackStatus = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ATSLineLayoutOptions;}
 */
typealias ATSLineLayoutOptions = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ATSStyleRenderingOptions;}
 */
typealias ATSStyleRenderingOptions = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ATSGlyphInfoFlags;}
 */
typealias ATSGlyphInfoFlags = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int FontNameCode;}
 */
typealias FontNameCode = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int FontPlatformCode;}
 */
typealias FontPlatformCode = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int FontScriptCode;}
 */
typealias FontScriptCode = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int FontLanguageCode;}
 */
typealias FontLanguageCode = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ATSFontContext;}
 */
typealias ATSFontContext = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ATSFontAutoActivationSetting;}
 */
typealias ATSFontAutoActivationSetting = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ColorSyncDataLayout;}
 */
typealias ColorSyncDataLayout = Int

/**
 * {@snippet lang=c : typedef (Declared(CGRenderingBufferProvider))* CGRenderingBufferProviderRef;}
 */
typealias CGRenderingBufferProviderRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Void)*,(Void)*))* CGBitmapContextReleaseDataCallback;}
 */
typealias CGBitmapContextReleaseDataCallback = MemorySegment

/**
 * {@snippet lang=c : STRUCT CGContentInfo
 */
class CGContentInfo {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("deepestImageComponent"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("contentColorModels"),
            ValueLayout.JAVA_BOOLEAN.withByteAlignment(1).withName("hasWideGamut"),
            ValueLayout.JAVA_BOOLEAN.withByteAlignment(1).withName("hasTransparency"),
            MemoryLayout.paddingLayout(2L),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("largestContentHeadroom")
        ).withByteAlignment(4L).withName("CGContentInfo")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val deepestImageComponent_VH: VarHandle = layout.varHandle(groupElement("deepestImageComponent"))

    @Suppress("UNCHECKED_CAST")
    fun deepestImageComponent(segment: MemorySegment): CGComponent =
        deepestImageComponent_VH.get(segment, 0L) as CGComponent

    fun deepestImageComponent(segment: MemorySegment, value: CGComponent) =
        deepestImageComponent_VH.set(segment, 0L, value)

    val contentColorModels_VH: VarHandle = layout.varHandle(groupElement("contentColorModels"))

    @Suppress("UNCHECKED_CAST")
    fun contentColorModels(segment: MemorySegment): CGColorModel =
        contentColorModels_VH.get(segment, 0L) as CGColorModel

    fun contentColorModels(segment: MemorySegment, value: CGColorModel) =
        contentColorModels_VH.set(segment, 0L, value)

    val hasWideGamut_VH: VarHandle = layout.varHandle(groupElement("hasWideGamut"))

    @Suppress("UNCHECKED_CAST")
    fun hasWideGamut(segment: MemorySegment): Boolean =
        hasWideGamut_VH.get(segment, 0L) as Boolean

    fun hasWideGamut(segment: MemorySegment, value: Boolean) =
        hasWideGamut_VH.set(segment, 0L, value)

    val hasTransparency_VH: VarHandle = layout.varHandle(groupElement("hasTransparency"))

    @Suppress("UNCHECKED_CAST")
    fun hasTransparency(segment: MemorySegment): Boolean =
        hasTransparency_VH.get(segment, 0L) as Boolean

    fun hasTransparency(segment: MemorySegment, value: Boolean) =
        hasTransparency_VH.set(segment, 0L, value)

    val largestContentHeadroom_VH: VarHandle = layout.varHandle(groupElement("largestContentHeadroom"))

    @Suppress("UNCHECKED_CAST")
    fun largestContentHeadroom(segment: MemorySegment): Float =
        largestContentHeadroom_VH.get(segment, 0L) as Float

    fun largestContentHeadroom(segment: MemorySegment, value: Float) =
        largestContentHeadroom_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT CGBitmapParameters
 */
class CGBitmapParameters {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("width"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("height"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("bytesPerPixel"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("alignedBytesPerRow"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("component"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("layout"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("format"),
            MemoryLayout.paddingLayout(4L),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("colorSpace"),
            ValueLayout.JAVA_BOOLEAN.withByteAlignment(1).withName("hasPremultipliedAlpha"),
            MemoryLayout.paddingLayout(7L),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("byteOrder"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("edrTargetHeadroom"),
            MemoryLayout.paddingLayout(4L)
        ).withByteAlignment(8L).withName("CGBitmapParameters")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val width_VH: VarHandle = layout.varHandle(groupElement("width"))

    @Suppress("UNCHECKED_CAST")
    fun width(segment: MemorySegment): Long =
        width_VH.get(segment, 0L) as Long

    fun width(segment: MemorySegment, value: Long) =
        width_VH.set(segment, 0L, value)

    val height_VH: VarHandle = layout.varHandle(groupElement("height"))

    @Suppress("UNCHECKED_CAST")
    fun height(segment: MemorySegment): Long =
        height_VH.get(segment, 0L) as Long

    fun height(segment: MemorySegment, value: Long) =
        height_VH.set(segment, 0L, value)

    val bytesPerPixel_VH: VarHandle = layout.varHandle(groupElement("bytesPerPixel"))

    @Suppress("UNCHECKED_CAST")
    fun bytesPerPixel(segment: MemorySegment): Long =
        bytesPerPixel_VH.get(segment, 0L) as Long

    fun bytesPerPixel(segment: MemorySegment, value: Long) =
        bytesPerPixel_VH.set(segment, 0L, value)

    val alignedBytesPerRow_VH: VarHandle = layout.varHandle(groupElement("alignedBytesPerRow"))

    @Suppress("UNCHECKED_CAST")
    fun alignedBytesPerRow(segment: MemorySegment): Long =
        alignedBytesPerRow_VH.get(segment, 0L) as Long

    fun alignedBytesPerRow(segment: MemorySegment, value: Long) =
        alignedBytesPerRow_VH.set(segment, 0L, value)

    val component_VH: VarHandle = layout.varHandle(groupElement("component"))

    @Suppress("UNCHECKED_CAST")
    fun component(segment: MemorySegment): CGComponent =
        component_VH.get(segment, 0L) as CGComponent

    fun component(segment: MemorySegment, value: CGComponent) =
        component_VH.set(segment, 0L, value)

    val layout_VH: VarHandle = layout.varHandle(groupElement("layout"))

    @Suppress("UNCHECKED_CAST")
    fun layout(segment: MemorySegment): CGBitmapLayout =
        layout_VH.get(segment, 0L) as CGBitmapLayout

    fun layout(segment: MemorySegment, value: CGBitmapLayout) =
        layout_VH.set(segment, 0L, value)

    val format_VH: VarHandle = layout.varHandle(groupElement("format"))

    @Suppress("UNCHECKED_CAST")
    fun format(segment: MemorySegment): CGImagePixelFormatInfo =
        format_VH.get(segment, 0L) as CGImagePixelFormatInfo

    fun format(segment: MemorySegment, value: CGImagePixelFormatInfo) =
        format_VH.set(segment, 0L, value)

    val colorSpace_VH: VarHandle = layout.varHandle(groupElement("colorSpace"))

    @Suppress("UNCHECKED_CAST")
    fun colorSpace(segment: MemorySegment): MemorySegment =
        colorSpace_VH.get(segment, 0L) as MemorySegment

    fun colorSpace(segment: MemorySegment, value: MemorySegment) =
        colorSpace_VH.set(segment, 0L, value)

    val hasPremultipliedAlpha_VH: VarHandle = layout.varHandle(groupElement("hasPremultipliedAlpha"))

    @Suppress("UNCHECKED_CAST")
    fun hasPremultipliedAlpha(segment: MemorySegment): Boolean =
        hasPremultipliedAlpha_VH.get(segment, 0L) as Boolean

    fun hasPremultipliedAlpha(segment: MemorySegment, value: Boolean) =
        hasPremultipliedAlpha_VH.set(segment, 0L, value)

    val byteOrder_VH: VarHandle = layout.varHandle(groupElement("byteOrder"))

    @Suppress("UNCHECKED_CAST")
    fun byteOrder(segment: MemorySegment): Long =
        byteOrder_VH.get(segment, 0L) as Long

    fun byteOrder(segment: MemorySegment, value: Long) =
        byteOrder_VH.set(segment, 0L, value)

    val edrTargetHeadroom_VH: VarHandle = layout.varHandle(groupElement("edrTargetHeadroom"))

    @Suppress("UNCHECKED_CAST")
    fun edrTargetHeadroom(segment: MemorySegment): Float =
        edrTargetHeadroom_VH.get(segment, 0L) as Float

    fun edrTargetHeadroom(segment: MemorySegment, value: Float) =
        edrTargetHeadroom_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Declared(CGColorConversionInfo))* CGColorConversionInfoRef;}
 */
typealias CGColorConversionInfoRef = MemorySegment

/**
 * {@snippet lang=c : STRUCT CGColorBufferFormat
 */
class CGColorBufferFormat {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("version"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("bitmapInfo"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("bitsPerComponent"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("bitsPerPixel"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("bytesPerRow")
        ).withByteAlignment(8L).withName("CGColorBufferFormat")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Int =
        version_VH.get(segment, 0L) as Int

    fun version(segment: MemorySegment, value: Int) =
        version_VH.set(segment, 0L, value)

    val bitmapInfo_VH: VarHandle = layout.varHandle(groupElement("bitmapInfo"))

    @Suppress("UNCHECKED_CAST")
    fun bitmapInfo(segment: MemorySegment): CGBitmapInfo =
        bitmapInfo_VH.get(segment, 0L) as CGBitmapInfo

    fun bitmapInfo(segment: MemorySegment, value: CGBitmapInfo) =
        bitmapInfo_VH.set(segment, 0L, value)

    val bitsPerComponent_VH: VarHandle = layout.varHandle(groupElement("bitsPerComponent"))

    @Suppress("UNCHECKED_CAST")
    fun bitsPerComponent(segment: MemorySegment): Long =
        bitsPerComponent_VH.get(segment, 0L) as Long

    fun bitsPerComponent(segment: MemorySegment, value: Long) =
        bitsPerComponent_VH.set(segment, 0L, value)

    val bitsPerPixel_VH: VarHandle = layout.varHandle(groupElement("bitsPerPixel"))

    @Suppress("UNCHECKED_CAST")
    fun bitsPerPixel(segment: MemorySegment): Long =
        bitsPerPixel_VH.get(segment, 0L) as Long

    fun bitsPerPixel(segment: MemorySegment, value: Long) =
        bitsPerPixel_VH.set(segment, 0L, value)

    val bytesPerRow_VH: VarHandle = layout.varHandle(groupElement("bytesPerRow"))

    @Suppress("UNCHECKED_CAST")
    fun bytesPerRow(segment: MemorySegment): Long =
        bytesPerRow_VH.get(segment, 0L) as Long

    fun bytesPerRow(segment: MemorySegment, value: Long) =
        bytesPerRow_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT CGColorDataFormat
 */
class CGColorDataFormat {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("version"),
            MemoryLayout.paddingLayout(4L),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("colorspace_info"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("bitmap_info"),
            MemoryLayout.paddingLayout(4L),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("bits_per_component"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("bytes_per_row"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("intent"),
            MemoryLayout.paddingLayout(4L),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("decode")
        ).withByteAlignment(8L).withName("CGColorDataFormat")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Int =
        version_VH.get(segment, 0L) as Int

    fun version(segment: MemorySegment, value: Int) =
        version_VH.set(segment, 0L, value)

    val colorspace_info_VH: VarHandle = layout.varHandle(groupElement("colorspace_info"))

    @Suppress("UNCHECKED_CAST")
    fun colorspace_info(segment: MemorySegment): MemorySegment =
        colorspace_info_VH.get(segment, 0L) as MemorySegment

    fun colorspace_info(segment: MemorySegment, value: MemorySegment) =
        colorspace_info_VH.set(segment, 0L, value)

    val bitmap_info_VH: VarHandle = layout.varHandle(groupElement("bitmap_info"))

    @Suppress("UNCHECKED_CAST")
    fun bitmap_info(segment: MemorySegment): CGBitmapInfo =
        bitmap_info_VH.get(segment, 0L) as CGBitmapInfo

    fun bitmap_info(segment: MemorySegment, value: CGBitmapInfo) =
        bitmap_info_VH.set(segment, 0L, value)

    val bits_per_component_VH: VarHandle = layout.varHandle(groupElement("bits_per_component"))

    @Suppress("UNCHECKED_CAST")
    fun bits_per_component(segment: MemorySegment): Long =
        bits_per_component_VH.get(segment, 0L) as Long

    fun bits_per_component(segment: MemorySegment, value: Long) =
        bits_per_component_VH.set(segment, 0L, value)

    val bytes_per_row_VH: VarHandle = layout.varHandle(groupElement("bytes_per_row"))

    @Suppress("UNCHECKED_CAST")
    fun bytes_per_row(segment: MemorySegment): Long =
        bytes_per_row_VH.get(segment, 0L) as Long

    fun bytes_per_row(segment: MemorySegment, value: Long) =
        bytes_per_row_VH.set(segment, 0L, value)

    val intent_VH: VarHandle = layout.varHandle(groupElement("intent"))

    @Suppress("UNCHECKED_CAST")
    fun intent(segment: MemorySegment): CGColorRenderingIntent =
        intent_VH.get(segment, 0L) as CGColorRenderingIntent

    fun intent(segment: MemorySegment, value: CGColorRenderingIntent) =
        intent_VH.set(segment, 0L, value)

    val decode_VH: VarHandle = layout.varHandle(groupElement("decode"))

    @Suppress("UNCHECKED_CAST")
    fun decode(segment: MemorySegment): MemorySegment =
        decode_VH.get(segment, 0L) as MemorySegment

    fun decode(segment: MemorySegment, value: MemorySegment) =
        decode_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Declared(CGDataConsumer))* CGDataConsumerRef;}
 */
typealias CGDataConsumerRef = MemorySegment

/**
 * {@snippet lang=c : typedef (UNSIGNED = Long((Void)*,(Void)*,UNSIGNED = Long))* CGDataConsumerPutBytesCallback;}
 */
typealias CGDataConsumerPutBytesCallback = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Void)*))* CGDataConsumerReleaseInfoCallback;}
 */
typealias CGDataConsumerReleaseInfoCallback = MemorySegment

/**
 * {@snippet lang=c : STRUCT CGDataConsumerCallbacks
 */
class CGDataConsumerCallbacks {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.ADDRESS.withByteAlignment(8).withName("putBytes"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("releaseConsumer")
        ).withByteAlignment(8L).withName("CGDataConsumerCallbacks")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val putBytes_VH: VarHandle = layout.varHandle(groupElement("putBytes"))

    @Suppress("UNCHECKED_CAST")
    fun putBytes(segment: MemorySegment): MemorySegment =
        putBytes_VH.get(segment, 0L) as MemorySegment

    fun putBytes(segment: MemorySegment, value: MemorySegment) =
        putBytes_VH.set(segment, 0L, value)

    val releaseConsumer_VH: VarHandle = layout.varHandle(groupElement("releaseConsumer"))

    @Suppress("UNCHECKED_CAST")
    fun releaseConsumer(segment: MemorySegment): MemorySegment =
        releaseConsumer_VH.get(segment, 0L) as MemorySegment

    fun releaseConsumer(segment: MemorySegment, value: MemorySegment) =
        releaseConsumer_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Void())* CGErrorCallback;}
 */
typealias CGErrorCallback = MemorySegment

/**
 * {@snippet lang=c : STRUCT CGLayer
 */
class CGLayerPointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef (Declared(CGLayer))* CGLayerRef;}
 */
typealias CGLayerRef = CGLayerPointer

/**
 * {@snippet lang=c : typedef (Declared(CGPDFContentStream))* CGPDFContentStreamRef;}
 */
typealias CGPDFContentStreamRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(CGPDFMarkedContentItem))* CGPDFMarkedContentItemRef;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", unavailable = true)
@PlatformAvailability(platform = "watchos", unavailable = true)
@PlatformAvailability(platform = "xros", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
typealias CGPDFMarkedContentItemRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(CGPDFStructureElement))* CGPDFStructureElementRef;}
 */
typealias CGPDFStructureElementRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CFString))* CGPDFTagProperty;}
 */
typealias CGPDFTagProperty = _CFStringPointer

/**
 * {@snippet lang=c : typedef (Declared(CGPDFOperatorTable))* CGPDFOperatorTableRef;}
 */
typealias CGPDFOperatorTableRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(CGPDFScanner))* CGPDFScannerRef;}
 */
typealias CGPDFScannerRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Declared(CGPDFScanner))*,(Void)*))* CGPDFOperatorCallback;}
 */
typealias CGPDFOperatorCallback = MemorySegment

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CGWindowID;}
 */
typealias CGWindowID = Int

/**
 * {@snippet lang=c : typedef Int CGWindowLevel;}
 */
typealias CGWindowLevel = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CGDirectDisplayID;}
 */
typealias CGDirectDisplayID = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CGOpenGLDisplayMask;}
 */
typealias CGOpenGLDisplayMask = Int

/**
 * {@snippet lang=c : typedef Double CGRefreshRate;}
 */
typealias CGRefreshRate = Double

/**
 * {@snippet lang=c : typedef (Declared(CGDisplayMode))* CGDisplayModeRef;}
 */
typealias CGDisplayModeRef = MemorySegment

/**
 * {@snippet lang=c : typedef Float CGGammaValue;}
 */
typealias CGGammaValue = Float

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CGDisplayCount;}
 */
typealias CGDisplayCount = Int

/**
 * {@snippet lang=c : typedef Declared(CGError) CGDisplayErr;}
 */
typealias CGDisplayErr = CGError

/**
 * {@snippet lang=c : STRUCT CGDeviceColor
 */
class CGDeviceColor {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("red"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("green"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("blue")
        ).withByteAlignment(4L).withName("CGDeviceColor")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val red_VH: VarHandle = layout.varHandle(groupElement("red"))

    @Suppress("UNCHECKED_CAST")
    fun red(segment: MemorySegment): Float =
        red_VH.get(segment, 0L) as Float

    fun red(segment: MemorySegment, value: Float) =
        red_VH.set(segment, 0L, value)

    val green_VH: VarHandle = layout.varHandle(groupElement("green"))

    @Suppress("UNCHECKED_CAST")
    fun green(segment: MemorySegment): Float =
        green_VH.get(segment, 0L) as Float

    fun green(segment: MemorySegment, value: Float) =
        green_VH.set(segment, 0L, value)

    val blue_VH: VarHandle = layout.varHandle(groupElement("blue"))

    @Suppress("UNCHECKED_CAST")
    fun blue(segment: MemorySegment): Float =
        blue_VH.get(segment, 0L) as Float

    fun blue(segment: MemorySegment, value: Float) =
        blue_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Declared(_CGDisplayConfigRef))* CGDisplayConfigRef;}
 */
typealias CGDisplayConfigRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Void(UNSIGNED = Int,Declared(CGDisplayChangeSummaryFlags),(Void)*))* CGDisplayReconfigurationCallBack;}
 */
typealias CGDisplayReconfigurationCallBack = MemorySegment

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CGDisplayFadeReservationToken;}
 */
typealias CGDisplayFadeReservationToken = Int

/**
 * {@snippet lang=c : typedef Float CGDisplayBlendFraction;}
 */
typealias CGDisplayBlendFraction = Float

/**
 * {@snippet lang=c : typedef Float CGDisplayFadeInterval;}
 */
typealias CGDisplayFadeInterval = Float

/**
 * {@snippet lang=c : typedef Float CGDisplayReservationInterval;}
 */
typealias CGDisplayReservationInterval = Float

/**
 * {@snippet lang=c : typedef (Declared(CGDisplayStream))* CGDisplayStreamRef;}
 */
typealias CGDisplayStreamRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(CGDisplayStreamUpdate))* CGDisplayStreamUpdateRef;}
 */
typealias CGDisplayStreamUpdateRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* CGDisplayStreamFrameAvailableHandler;}
 */
typealias CGDisplayStreamFrameAvailableHandler = MemorySegment

/**
 * {@snippet lang=c : typedef Declared(CGError) CGEventErr;}
 */
typealias CGEventErr = CGError

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CGButtonCount;}
 */
typealias CGButtonCount = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CGWheelCount;}
 */
typealias CGWheelCount = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short CGCharCode;}
 */
typealias CGCharCode = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short CGKeyCode;}
 */
typealias CGKeyCode = Short

/**
 * {@snippet lang=c : typedef (Void(UNSIGNED = Int,(Declared(CGRect))*,(Void)*))* CGScreenRefreshCallback;}
 */
typealias CGScreenRefreshCallback = MemorySegment

/**
 * {@snippet lang=c : STRUCT CGScreenUpdateMoveDelta
 */
class CGScreenUpdateMoveDelta {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("dX"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("dY")
        ).withByteAlignment(4L).withName("CGScreenUpdateMoveDelta")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val dX_VH: VarHandle = layout.varHandle(groupElement("dX"))

    @Suppress("UNCHECKED_CAST")
    fun dX(segment: MemorySegment): Int =
        dX_VH.get(segment, 0L) as Int

    fun dX(segment: MemorySegment, value: Int) =
        dX_VH.set(segment, 0L, value)

    val dY_VH: VarHandle = layout.varHandle(groupElement("dY"))

    @Suppress("UNCHECKED_CAST")
    fun dY(segment: MemorySegment): Int =
        dY_VH.get(segment, 0L) as Int

    fun dY(segment: MemorySegment, value: Int) =
        dY_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Void(Declared(CGScreenUpdateMoveDelta),UNSIGNED = Long,(Declared(CGRect))*,(Void)*))* CGScreenUpdateMoveCallback;}
 */
typealias CGScreenUpdateMoveCallback = MemorySegment

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CGRectCount;}
 */
typealias CGRectCount = Int

/**
 * {@snippet lang=c : typedef LongLong OSAtomic_int64_aligned64_t;}
 */
typealias OSAtomic_int64_aligned64_t = Long

/**
 * {@snippet lang=c : typedef Int OSSpinLock;}
 */
@PlatformAvailability(platform = "ios", deprecated = true, deprecatedMajor = 10, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use os_unfair_lock() from <os/lock.h> instead")
@PlatformAvailability(platform = "macos", deprecated = true, deprecatedMajor = 10, deprecatedMinor = 12, deprecatedSubminor = -1, message = "Use os_unfair_lock() from <os/lock.h> instead")
@PlatformAvailability(platform = "tvos", deprecated = true, deprecatedMajor = 10, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use os_unfair_lock() from <os/lock.h> instead")
@PlatformAvailability(platform = "watchos", deprecated = true, deprecatedMajor = 3, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use os_unfair_lock() from <os/lock.h> instead")
typealias OSSpinLock = Int

/**
 * {@snippet lang=c : typedef Int IOIndex;}
 */
typealias IOIndex = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IOSelect;}
 */
typealias IOSelect = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IOFixed1616;}
 */
typealias IOFixed1616 = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IODisplayVendorID;}
 */
typealias IODisplayVendorID = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IODisplayProductID;}
 */
typealias IODisplayProductID = Int

/**
 * {@snippet lang=c : typedef Int IODisplayModeID;}
 */
typealias IODisplayModeID = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IOAppleTimingID;}
 */
typealias IOAppleTimingID = Int

/**
 * {@snippet lang=c : typedef Int IOPixelAperture;}
 */
typealias IOPixelAperture = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short IOColorComponent;}
 */
typealias IOColorComponent = Short

/**
 * {@snippet lang=c : typedef Float NXCoord;}
 */
typealias NXCoord = Float

/**
 * {@snippet lang=c : STRUCT __CGEvent
 */
class _CGEventPointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef (Declared(__CGEvent))* CGEventRef;}
 */
typealias CGEventRef = _CGEventPointer

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong CGEventTimestamp;}
 */
typealias CGEventTimestamp = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong CGEventMask;}
 */
typealias CGEventMask = Long

/**
 * {@snippet lang=c : typedef (Declared(__CGEventTapProxy))* CGEventTapProxy;}
 */
typealias CGEventTapProxy = MemorySegment

/**
 * {@snippet lang=c : typedef ((Declared(__CGEvent))*((Declared(__CGEventTapProxy))*,Declared(CGEventType),(Declared(__CGEvent))*,(Void)*))* CGEventTapCallBack;}
 */
typealias CGEventTapCallBack = MemorySegment

/**
 * {@snippet lang=c : STRUCT __CGEventTapInformation
 */
class _CGEventTapInformation {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("eventTapID"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("tapPoint"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("options"),
            MemoryLayout.paddingLayout(4L),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("eventsOfInterest"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("tappingProcess"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("processBeingTapped"),
            ValueLayout.JAVA_BOOLEAN.withByteAlignment(1).withName("enabled"),
            MemoryLayout.paddingLayout(3L),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("minUsecLatency"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("avgUsecLatency"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("maxUsecLatency")
        ).withByteAlignment(8L).withName("__CGEventTapInformation")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val eventTapID_VH: VarHandle = layout.varHandle(groupElement("eventTapID"))

    @Suppress("UNCHECKED_CAST")
    fun eventTapID(segment: MemorySegment): Int =
        eventTapID_VH.get(segment, 0L) as Int

    fun eventTapID(segment: MemorySegment, value: Int) =
        eventTapID_VH.set(segment, 0L, value)

    val tapPoint_VH: VarHandle = layout.varHandle(groupElement("tapPoint"))

    @Suppress("UNCHECKED_CAST")
    fun tapPoint(segment: MemorySegment): CGEventTapLocation =
        tapPoint_VH.get(segment, 0L) as CGEventTapLocation

    fun tapPoint(segment: MemorySegment, value: CGEventTapLocation) =
        tapPoint_VH.set(segment, 0L, value)

    val options_VH: VarHandle = layout.varHandle(groupElement("options"))

    @Suppress("UNCHECKED_CAST")
    fun options(segment: MemorySegment): CGEventTapOptions =
        options_VH.get(segment, 0L) as CGEventTapOptions

    fun options(segment: MemorySegment, value: CGEventTapOptions) =
        options_VH.set(segment, 0L, value)

    val eventsOfInterest_VH: VarHandle = layout.varHandle(groupElement("eventsOfInterest"))

    @Suppress("UNCHECKED_CAST")
    fun eventsOfInterest(segment: MemorySegment): Long =
        eventsOfInterest_VH.get(segment, 0L) as Long

    fun eventsOfInterest(segment: MemorySegment, value: Long) =
        eventsOfInterest_VH.set(segment, 0L, value)

    val tappingProcess_VH: VarHandle = layout.varHandle(groupElement("tappingProcess"))

    @Suppress("UNCHECKED_CAST")
    fun tappingProcess(segment: MemorySegment): Int =
        tappingProcess_VH.get(segment, 0L) as Int

    fun tappingProcess(segment: MemorySegment, value: Int) =
        tappingProcess_VH.set(segment, 0L, value)

    val processBeingTapped_VH: VarHandle = layout.varHandle(groupElement("processBeingTapped"))

    @Suppress("UNCHECKED_CAST")
    fun processBeingTapped(segment: MemorySegment): Int =
        processBeingTapped_VH.get(segment, 0L) as Int

    fun processBeingTapped(segment: MemorySegment, value: Int) =
        processBeingTapped_VH.set(segment, 0L, value)

    val enabled_VH: VarHandle = layout.varHandle(groupElement("enabled"))

    @Suppress("UNCHECKED_CAST")
    fun enabled(segment: MemorySegment): Boolean =
        enabled_VH.get(segment, 0L) as Boolean

    fun enabled(segment: MemorySegment, value: Boolean) =
        enabled_VH.set(segment, 0L, value)

    val minUsecLatency_VH: VarHandle = layout.varHandle(groupElement("minUsecLatency"))

    @Suppress("UNCHECKED_CAST")
    fun minUsecLatency(segment: MemorySegment): Float =
        minUsecLatency_VH.get(segment, 0L) as Float

    fun minUsecLatency(segment: MemorySegment, value: Float) =
        minUsecLatency_VH.set(segment, 0L, value)

    val avgUsecLatency_VH: VarHandle = layout.varHandle(groupElement("avgUsecLatency"))

    @Suppress("UNCHECKED_CAST")
    fun avgUsecLatency(segment: MemorySegment): Float =
        avgUsecLatency_VH.get(segment, 0L) as Float

    fun avgUsecLatency(segment: MemorySegment, value: Float) =
        avgUsecLatency_VH.set(segment, 0L, value)

    val maxUsecLatency_VH: VarHandle = layout.varHandle(groupElement("maxUsecLatency"))

    @Suppress("UNCHECKED_CAST")
    fun maxUsecLatency(segment: MemorySegment): Float =
        maxUsecLatency_VH.get(segment, 0L) as Float

    fun maxUsecLatency(segment: MemorySegment, value: Float) =
        maxUsecLatency_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef Declared(__CGEventTapInformation) CGEventTapInformation;}
 */
typealias CGEventTapInformation = MemorySegment

/**
 * {@snippet lang=c : typedef (Declared(__CGEventSource))* CGEventSourceRef;}
 */
typealias CGEventSourceRef = MemorySegment

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CGEventSourceKeyboardType;}
 */
typealias CGEventSourceKeyboardType = Int

/**
 * {@snippet lang=c : typedef (Declared(CGPSConverter))* CGPSConverterRef;}
 */
typealias CGPSConverterRef = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Void)*))* CGPSConverterBeginDocumentCallback;}
 */
typealias CGPSConverterBeginDocumentCallback = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Void)*,Bool))* CGPSConverterEndDocumentCallback;}
 */
typealias CGPSConverterEndDocumentCallback = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Void)*,UNSIGNED = Long,(Declared(__CFDictionary))*))* CGPSConverterBeginPageCallback;}
 */
typealias CGPSConverterBeginPageCallback = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Void)*,UNSIGNED = Long,(Declared(__CFDictionary))*))* CGPSConverterEndPageCallback;}
 */
typealias CGPSConverterEndPageCallback = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Void)*))* CGPSConverterProgressCallback;}
 */
typealias CGPSConverterProgressCallback = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Void)*,(Declared(__CFString))*))* CGPSConverterMessageCallback;}
 */
typealias CGPSConverterMessageCallback = MemorySegment

/**
 * {@snippet lang=c : typedef (Void((Void)*))* CGPSConverterReleaseInfoCallback;}
 */
typealias CGPSConverterReleaseInfoCallback = MemorySegment

/**
 * {@snippet lang=c : STRUCT CGPSConverterCallbacks
 */
class CGPSConverterCallbacks {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("version"),
            MemoryLayout.paddingLayout(4L),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("beginDocument"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("endDocument"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("beginPage"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("endPage"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("noteProgress"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("noteMessage"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("releaseInfo")
        ).withByteAlignment(8L).withName("CGPSConverterCallbacks")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Int =
        version_VH.get(segment, 0L) as Int

    fun version(segment: MemorySegment, value: Int) =
        version_VH.set(segment, 0L, value)

    val beginDocument_VH: VarHandle = layout.varHandle(groupElement("beginDocument"))

    @Suppress("UNCHECKED_CAST")
    fun beginDocument(segment: MemorySegment): MemorySegment =
        beginDocument_VH.get(segment, 0L) as MemorySegment

    fun beginDocument(segment: MemorySegment, value: MemorySegment) =
        beginDocument_VH.set(segment, 0L, value)

    val endDocument_VH: VarHandle = layout.varHandle(groupElement("endDocument"))

    @Suppress("UNCHECKED_CAST")
    fun endDocument(segment: MemorySegment): MemorySegment =
        endDocument_VH.get(segment, 0L) as MemorySegment

    fun endDocument(segment: MemorySegment, value: MemorySegment) =
        endDocument_VH.set(segment, 0L, value)

    val beginPage_VH: VarHandle = layout.varHandle(groupElement("beginPage"))

    @Suppress("UNCHECKED_CAST")
    fun beginPage(segment: MemorySegment): MemorySegment =
        beginPage_VH.get(segment, 0L) as MemorySegment

    fun beginPage(segment: MemorySegment, value: MemorySegment) =
        beginPage_VH.set(segment, 0L, value)

    val endPage_VH: VarHandle = layout.varHandle(groupElement("endPage"))

    @Suppress("UNCHECKED_CAST")
    fun endPage(segment: MemorySegment): MemorySegment =
        endPage_VH.get(segment, 0L) as MemorySegment

    fun endPage(segment: MemorySegment, value: MemorySegment) =
        endPage_VH.set(segment, 0L, value)

    val noteProgress_VH: VarHandle = layout.varHandle(groupElement("noteProgress"))

    @Suppress("UNCHECKED_CAST")
    fun noteProgress(segment: MemorySegment): MemorySegment =
        noteProgress_VH.get(segment, 0L) as MemorySegment

    fun noteProgress(segment: MemorySegment, value: MemorySegment) =
        noteProgress_VH.set(segment, 0L, value)

    val noteMessage_VH: VarHandle = layout.varHandle(groupElement("noteMessage"))

    @Suppress("UNCHECKED_CAST")
    fun noteMessage(segment: MemorySegment): MemorySegment =
        noteMessage_VH.get(segment, 0L) as MemorySegment

    fun noteMessage(segment: MemorySegment, value: MemorySegment) =
        noteMessage_VH.set(segment, 0L, value)

    val releaseInfo_VH: VarHandle = layout.varHandle(groupElement("releaseInfo"))

    @Suppress("UNCHECKED_CAST")
    fun releaseInfo(segment: MemorySegment): MemorySegment =
        releaseInfo_VH.get(segment, 0L) as MemorySegment

    fun releaseInfo(segment: MemorySegment, value: MemorySegment) =
        releaseInfo_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CTFontPriority;}
 */
typealias CTFontPriority = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CTFontTableTag;}
 */
typealias CTFontTableTag = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short CMXYZComponent;}
 */
typealias CMXYZComponent = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CMDisplayIDType;}
 */
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 10, deprecatedMinor = 6, deprecatedSubminor = -1)
typealias CMDisplayIDType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CMChromaticAdaptation;}
 */
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 10, deprecatedMinor = 6, deprecatedSubminor = -1)
typealias CMChromaticAdaptation = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CMBitmapColorSpace;}
 */
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 10, deprecatedMinor = 6, deprecatedSubminor = -1)
typealias CMBitmapColorSpace = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CMDeviceState;}
 */
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 10, deprecatedMinor = 6, deprecatedSubminor = -1)
typealias CMDeviceState = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CMDeviceID;}
 */
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 10, deprecatedMinor = 6, deprecatedSubminor = -1)
typealias CMDeviceID = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CMDeviceProfileID;}
 */
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 10, deprecatedMinor = 6, deprecatedSubminor = -1)
typealias CMDeviceProfileID = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CMDeviceClass;}
 */
typealias CMDeviceClass = Int

/**
 * {@snippet lang=c : typedef Short QDErr;}
 */
typealias QDErr = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Long GWorldFlags;}
 */
typealias GWorldFlags = Long

/**
 * {@snippet lang=c : typedef Int QDRegionParseDirection;}
 */
typealias QDRegionParseDirection = Int

/**
 * {@snippet lang=c : typedef Short TruncCode;}
 */
typealias TruncCode = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short DragConstraint;}
 */
typealias DragConstraint = Short

/**
 * {@snippet lang=c : typedef SIGNED = Char GrafVerb;}
 */
typealias GrafVerb = Byte

/**
 * {@snippet lang=c : typedef Int PrinterStatusOpcode;}
 */
typealias PrinterStatusOpcode = Int

/**
 * {@snippet lang=c : typedef Short IconAlignmentType;}
 */
typealias IconAlignmentType = Short

/**
 * {@snippet lang=c : typedef Short IconTransformType;}
 */
typealias IconTransformType = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IconSelectorValue;}
 */
typealias IconSelectorValue = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int PlotIconRefFlags;}
 */
typealias PlotIconRefFlags = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ICAttr;}
 */
typealias ICAttr = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Char ICPerm;}
 */
typealias ICPerm = Byte

/**
 * {@snippet lang=c : typedef Int ICProfileID;}
 */
typealias ICProfileID = Int

/**
 * {@snippet lang=c : typedef Int ICMapEntryFlags;}
 */
typealias ICMapEntryFlags = Int

/**
 * {@snippet lang=c : typedef Short ICFixedLength;}
 */
typealias ICFixedLength = Short

/**
 * {@snippet lang=c : typedef Short ICServiceEntryFlags;}
 */
typealias ICServiceEntryFlags = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short LaunchFlags;}
 */
typealias LaunchFlags = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ProcessApplicationTransformState;}
 */
typealias ProcessApplicationTransformState = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int TranslationFlags;}
 */
typealias TranslationFlags = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int UAZoomChangeFocusType;}
 */
typealias UAZoomChangeFocusType = Int

/**
 * {@snippet lang=c : STRUCT CGImageSource
 */
class CGImageSourcePointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef (Declared(CGImageSource))* CGImageSourceRef;}
 */
typealias CGImageSourceRef = CGImageSourcePointer

/**
 * {@snippet lang=c : typedef UNSIGNED = Short PMDestinationType;}
 */
typealias PMDestinationType = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short PMOrientation;}
 */
typealias PMOrientation = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short PMPrinterState;}
 */
typealias PMPrinterState = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int PMColorSpaceModel;}
 */
typealias PMColorSpaceModel = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int PMQualityMode;}
 */
typealias PMQualityMode = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int PMPaperType;}
 */
typealias PMPaperType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short PMScalingAlignment;}
 */
typealias PMScalingAlignment = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int PMDuplexMode;}
 */
typealias PMDuplexMode = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short PMLayoutDirection;}
 */
typealias PMLayoutDirection = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short PMBorderType;}
 */
typealias PMBorderType = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int PMPrintDialogOptionFlags;}
 */
typealias PMPrintDialogOptionFlags = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short PMPPDDomain;}
 */
typealias PMPPDDomain = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Char sa_family_t;}
 */
typealias sa_family_t = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = Int socklen_t;}
 */
typealias socklen_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int sae_associd_t;}
 */
typealias sae_associd_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int sae_connid_t;}
 */
typealias sae_connid_t = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short n_short;}
 */
typealias n_short = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int n_long;}
 */
typealias n_long = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int n_time;}
 */
typealias n_time = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int tcp_seq;}
 */
typealias tcp_seq = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int tcp_cc;}
 */
typealias tcp_cc = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Char ipp_uchar_t;}
 */
typealias ipp_uchar_t = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = Int cups_ptype_t;}
 */
typealias cups_ptype_t = Int

/**
 * {@snippet lang=c : typedef Int ATSUTextMeasurement;}
 */
typealias ATSUTextMeasurement = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ATSUFontID;}
 */
typealias ATSUFontID = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short ATSUFontFeatureType;}
 */
typealias ATSUFontFeatureType = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short ATSUFontFeatureSelector;}
 */
typealias ATSUFontFeatureSelector = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ATSUFontVariationAxis;}
 */
typealias ATSUFontVariationAxis = Int

/**
 * {@snippet lang=c : typedef Int ATSUFontVariationValue;}
 */
typealias ATSUFontVariationValue = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ATSUAttributeTag;}
 */
typealias ATSUAttributeTag = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short ATSUCursorMovementType;}
 */
typealias ATSUCursorMovementType = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ATSULineTruncation;}
 */
typealias ATSULineTruncation = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short ATSUStyleLineCountType;}
 */
typealias ATSUStyleLineCountType = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short ATSUVerticalCharacterType;}
 */
typealias ATSUVerticalCharacterType = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short ATSUStyleComparison;}
 */
typealias ATSUStyleComparison = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short ATSUFontFallbackMethod;}
 */
typealias ATSUFontFallbackMethod = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short ATSUTabType;}
 */
typealias ATSUTabType = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short GlyphCollection;}
 */
typealias GlyphCollection = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ATSUHighlightMethod;}
 */
typealias ATSUHighlightMethod = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ATSUBackgroundDataType;}
 */
typealias ATSUBackgroundDataType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ATSUFlattenedDataStreamFormat;}
 */
typealias ATSUFlattenedDataStreamFormat = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ATSUFlattenStyleRunOptions;}
 */
typealias ATSUFlattenStyleRunOptions = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ATSUUnFlattenStyleRunOptions;}
 */
typealias ATSUUnFlattenStyleRunOptions = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ATSFlatDataFontSpeciferType;}
 */
typealias ATSFlatDataFontSpeciferType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ATSUDirectDataSelector;}
 */
typealias ATSUDirectDataSelector = Int

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSPasteboardType;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSPasteboardType = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSPasteboardName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSPasteboardName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSPasteboardDetectionPattern;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 4, introducedSubminor = -1)
typealias NSPasteboardDetectionPattern = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSPasteboardMetadataType;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 4, introducedSubminor = -1)
typealias NSPasteboardMetadataType = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSPasteboardReadingOptionKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSPasteboardReadingOptionKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSNibName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSNibName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSUserInterfaceItemIdentifier;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSUserInterfaceItemIdentifier = MemorySegment

/**
 * {@snippet lang=c : typedef Float NSAnimationProgress;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSAnimationProgress = Float

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSViewAnimationKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSViewAnimationKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSViewAnimationEffectName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSViewAnimationEffectName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSAnimatablePropertyKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSAnimatablePropertyKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSAppearanceName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSAppearanceName = MemorySegment

/**
 * {@snippet lang=c : typedef Long NSTrackingRectTag;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSTrackingRectTag = Long

/**
 * {@snippet lang=c : typedef Long NSToolTipTag;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSToolTipTag = Long

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSViewFullScreenModeOptionKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSViewFullScreenModeOptionKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSDefinitionOptionKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSDefinitionOptionKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSDefinitionPresentationType;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSDefinitionPresentationType = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSTextTabOptionKey;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 7, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias NSTextTabOptionKey = MemorySegment

/**
 * {@snippet lang=c : typedef Long NSControlStateValue;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSControlStateValue = Long

/**
 * {@snippet lang=c : typedef Long NSCellStateValue;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 10, deprecatedMinor = 14, deprecatedSubminor = -1)
typealias NSCellStateValue = Long

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSPrinterTypeName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSPrinterTypeName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSPrinterPaperName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSPrinterPaperName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSPrintInfoAttributeKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSPrintInfoAttributeKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSPrintJobDispositionValue;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSPrintJobDispositionValue = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSPrintInfoSettingKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSPrintInfoSettingKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSBindingName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSBindingName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSBindingOption;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSBindingOption = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSBindingInfoKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSBindingInfoKey = MemorySegment

/**
 * {@snippet lang=c : typedef Double NSAppKitVersion;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSAppKitVersion = Double

/**
 * {@snippet lang=c : typedef Long NSModalResponse;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSModalResponse = Long

/**
 * {@snippet lang=c : STRUCT _NSModalSession
 */
@PlatformAvailability(platform = "ios", unavailable = true)
class _NSModalSessionPointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef (Declared(_NSModalSession))* NSModalSession;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSModalSession = _NSModalSessionPointer

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSAboutPanelOptionKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSAboutPanelOptionKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSServiceProviderName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSServiceProviderName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSColorListName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSColorListName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSColorName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSColorName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSHelpBookName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSHelpBookName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSHelpAnchorName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSHelpAnchorName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSHelpManagerContextHelpKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSHelpManagerContextHelpKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSTouchBarItemIdentifier;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
typealias NSTouchBarItemIdentifier = MemorySegment

/**
 * {@snippet lang=c : typedef Float NSTouchBarItemPriority;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = 2)
typealias NSTouchBarItemPriority = Float

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSTouchBarCustomizationIdentifier;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
typealias NSTouchBarCustomizationIdentifier = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSPopoverCloseReasonValue;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSPopoverCloseReasonValue = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSStoryboardName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSStoryboardName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSStoryboardSceneIdentifier;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSStoryboardSceneIdentifier = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* NSStoryboardControllerCreator;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSStoryboardControllerCreator = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSStoryboardSegueIdentifier;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSStoryboardSegueIdentifier = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSCollectionViewSupplementaryElementKind;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSCollectionViewSupplementaryElementKind = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSCollectionViewDecorationElementKind;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSCollectionViewDecorationElementKind = MemorySegment

/**
 * {@snippet lang=c : STRUCT NSDirectionalEdgeInsets
 */
@PlatformAvailability(platform = "ios", unavailable = true)
class NSDirectionalEdgeInsets internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("top"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("leading"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("bottom"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("trailing")
        ).withByteAlignment(8L).withName("NSDirectionalEdgeInsets")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): NSDirectionalEdgeInsets =
            NSDirectionalEdgeInsets(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): NSDirectionalEdgeInsetsPointer =
            NSDirectionalEdgeInsetsPointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): NSDirectionalEdgeInsets =
            NSDirectionalEdgeInsets(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): NSDirectionalEdgeInsets =
            NSDirectionalEdgeInsets(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): NSDirectionalEdgeInsetsPointer =
            NSDirectionalEdgeInsetsPointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(top: Double, leading: Double, bottom: Double, trailing: Double) : this(Arena.ofAuto().allocate(layout)) {
        top(top)
        leading(leading)
        bottom(bottom)
        trailing(trailing)
    }

    private val top_VH: VarHandle = layout.varHandle(groupElement("top"))

    @PlatformAvailability(platform = "ios", unavailable = true)
    fun top(): Double = top_VH.get(segment, 0L) as Double

    @PlatformAvailability(platform = "ios", unavailable = true)
    fun top(value: Double) =
        top_VH.set(segment, 0L, value)

    @PlatformAvailability(platform = "ios", unavailable = true)
    var top: Double
        get() = top()
        set(value) = top(value)

    private val leading_VH: VarHandle = layout.varHandle(groupElement("leading"))

    @PlatformAvailability(platform = "ios", unavailable = true)
    fun leading(): Double = leading_VH.get(segment, 0L) as Double

    @PlatformAvailability(platform = "ios", unavailable = true)
    fun leading(value: Double) =
        leading_VH.set(segment, 0L, value)

    @PlatformAvailability(platform = "ios", unavailable = true)
    var leading: Double
        get() = leading()
        set(value) = leading(value)

    private val bottom_VH: VarHandle = layout.varHandle(groupElement("bottom"))

    @PlatformAvailability(platform = "ios", unavailable = true)
    fun bottom(): Double = bottom_VH.get(segment, 0L) as Double

    @PlatformAvailability(platform = "ios", unavailable = true)
    fun bottom(value: Double) =
        bottom_VH.set(segment, 0L, value)

    @PlatformAvailability(platform = "ios", unavailable = true)
    var bottom: Double
        get() = bottom()
        set(value) = bottom(value)

    private val trailing_VH: VarHandle = layout.varHandle(groupElement("trailing"))

    @PlatformAvailability(platform = "ios", unavailable = true)
    fun trailing(): Double = trailing_VH.get(segment, 0L) as Double

    @PlatformAvailability(platform = "ios", unavailable = true)
    fun trailing(value: Double) =
        trailing_VH.set(segment, 0L, value)

    @PlatformAvailability(platform = "ios", unavailable = true)
    var trailing: Double
        get() = trailing()
        set(value) = trailing(value)
} // End class

@PlatformAvailability(platform = "ios", unavailable = true)
class NSDirectionalEdgeInsetsPointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): NSDirectionalEdgeInsets {
        val offset = NSDirectionalEdgeInsets.byteSize * index
        val bytes = NSDirectionalEdgeInsets.byteSize * (index + 1L)
        return NSDirectionalEdgeInsets(segment.reinterpret(bytes).asSlice(offset, NSDirectionalEdgeInsets.byteSize))
    }
}

/**
 * {@snippet lang=c : typedef (Void)* NSCollectionViewCompositionalLayoutSectionProvider;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSCollectionViewCompositionalLayoutSectionProvider = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* NSCollectionLayoutSectionVisibleItemsInvalidationHandler;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSCollectionLayoutSectionVisibleItemsInvalidationHandler = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* NSCollectionLayoutGroupCustomItemProvider;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSCollectionLayoutGroupCustomItemProvider = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSCollectionViewTransitionLayoutAnimatedKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSCollectionViewTransitionLayoutAnimatedKey = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* NSCollectionViewDiffableDataSourceItemProvider;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSCollectionViewDiffableDataSourceItemProvider = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* NSCollectionViewDiffableDataSourceSupplementaryViewProvider;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSCollectionViewDiffableDataSourceSupplementaryViewProvider = MemorySegment

/**
 * {@snippet lang=c : typedef UNSIGNED = Int NSFontSymbolicTraits;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSFontSymbolicTraits = Int

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSFontDescriptorAttributeName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSFontDescriptorAttributeName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSFontDescriptorTraitKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSFontDescriptorTraitKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSFontDescriptorVariationKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSFontDescriptorVariationKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSFontDescriptorFeatureKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSFontDescriptorFeatureKey = MemorySegment

/**
 * {@snippet lang=c : typedef Double NSFontWeight;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSFontWeight = Double

/**
 * {@snippet lang=c : typedef Double NSFontWidth;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSFontWidth = Double

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSFontDescriptorSystemDesign;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSFontDescriptorSystemDesign = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSFontTextStyle;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
typealias NSFontTextStyle = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSFontTextStyleOptionKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
typealias NSFontTextStyleOptionKey = MemorySegment

/**
 * {@snippet lang=c : typedef UNSIGNED = Int NSFontFamilyClass;}
 */
typealias NSFontFamilyClass = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int NSGlyph;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSGlyph = Int

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSFontCollectionMatchingOptionKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSFontCollectionMatchingOptionKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSFontCollectionName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSFontCollectionName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSFontCollectionUserInfoKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSFontCollectionUserInfoKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSFontCollectionActionTypeKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSFontCollectionActionTypeKey = MemorySegment

/**
 * {@snippet lang=c : typedef Long NSWindowLevel;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSWindowLevel = Long

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSWindowFrameAutosaveName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSWindowFrameAutosaveName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSWindowPersistableFrameDescriptor;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSWindowPersistableFrameDescriptor = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSWindowTabbingIdentifier;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSWindowTabbingIdentifier = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSImageHintKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSImageHintKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSBitmapImageRepPropertyKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSBitmapImageRepPropertyKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSBrowserColumnsAutosaveName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSBrowserColumnsAutosaveName = MemorySegment

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong CVOptionFlags;}
 */
typealias CVOptionFlags = Long

/**
 * {@snippet lang=c : STRUCT CVSMPTETime
 */
class CVSMPTETime {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_SHORT.withByteAlignment(2).withName("subframes"),
            ValueLayout.JAVA_SHORT.withByteAlignment(2).withName("subframeDivisor"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("counter"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("type"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("flags"),
            ValueLayout.JAVA_SHORT.withByteAlignment(2).withName("hours"),
            ValueLayout.JAVA_SHORT.withByteAlignment(2).withName("minutes"),
            ValueLayout.JAVA_SHORT.withByteAlignment(2).withName("seconds"),
            ValueLayout.JAVA_SHORT.withByteAlignment(2).withName("frames")
        ).withByteAlignment(4L).withName("CVSMPTETime")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val subframes_VH: VarHandle = layout.varHandle(groupElement("subframes"))

    @Suppress("UNCHECKED_CAST")
    fun subframes(segment: MemorySegment): Short =
        subframes_VH.get(segment, 0L) as Short

    fun subframes(segment: MemorySegment, value: Short) =
        subframes_VH.set(segment, 0L, value)

    val subframeDivisor_VH: VarHandle = layout.varHandle(groupElement("subframeDivisor"))

    @Suppress("UNCHECKED_CAST")
    fun subframeDivisor(segment: MemorySegment): Short =
        subframeDivisor_VH.get(segment, 0L) as Short

    fun subframeDivisor(segment: MemorySegment, value: Short) =
        subframeDivisor_VH.set(segment, 0L, value)

    val counter_VH: VarHandle = layout.varHandle(groupElement("counter"))

    @Suppress("UNCHECKED_CAST")
    fun counter(segment: MemorySegment): Int =
        counter_VH.get(segment, 0L) as Int

    fun counter(segment: MemorySegment, value: Int) =
        counter_VH.set(segment, 0L, value)

    val type_VH: VarHandle = layout.varHandle(groupElement("type"))

    @Suppress("UNCHECKED_CAST")
    fun type(segment: MemorySegment): Int =
        type_VH.get(segment, 0L) as Int

    fun type(segment: MemorySegment, value: Int) =
        type_VH.set(segment, 0L, value)

    val flags_VH: VarHandle = layout.varHandle(groupElement("flags"))

    @Suppress("UNCHECKED_CAST")
    fun flags(segment: MemorySegment): Int =
        flags_VH.get(segment, 0L) as Int

    fun flags(segment: MemorySegment, value: Int) =
        flags_VH.set(segment, 0L, value)

    val hours_VH: VarHandle = layout.varHandle(groupElement("hours"))

    @Suppress("UNCHECKED_CAST")
    fun hours(segment: MemorySegment): Short =
        hours_VH.get(segment, 0L) as Short

    fun hours(segment: MemorySegment, value: Short) =
        hours_VH.set(segment, 0L, value)

    val minutes_VH: VarHandle = layout.varHandle(groupElement("minutes"))

    @Suppress("UNCHECKED_CAST")
    fun minutes(segment: MemorySegment): Short =
        minutes_VH.get(segment, 0L) as Short

    fun minutes(segment: MemorySegment, value: Short) =
        minutes_VH.set(segment, 0L, value)

    val seconds_VH: VarHandle = layout.varHandle(groupElement("seconds"))

    @Suppress("UNCHECKED_CAST")
    fun seconds(segment: MemorySegment): Short =
        seconds_VH.get(segment, 0L) as Short

    fun seconds(segment: MemorySegment, value: Short) =
        seconds_VH.set(segment, 0L, value)

    val frames_VH: VarHandle = layout.varHandle(groupElement("frames"))

    @Suppress("UNCHECKED_CAST")
    fun frames(segment: MemorySegment): Short =
        frames_VH.get(segment, 0L) as Short

    fun frames(segment: MemorySegment, value: Short) =
        frames_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT CVTimeStamp
 */
class CVTimeStampPointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef Int CVReturn;}
 */
typealias CVReturn = Int

/**
 * {@snippet lang=c : STRUCT _CGLContextObject
 */
class _CGLContextObjectPointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef (Declared(_CGLContextObject))* CGLContextObj;}
 */
typealias CGLContextObj = _CGLContextObjectPointer

/**
 * {@snippet lang=c : STRUCT _CGLPixelFormatObject
 */
class _CGLPixelFormatObjectPointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef (Declared(_CGLPixelFormatObject))* CGLPixelFormatObj;}
 */
typealias CGLPixelFormatObj = _CGLPixelFormatObjectPointer

/**
 * {@snippet lang=c : STRUCT _CGLPBufferObject
 */
class _CGLPBufferObjectPointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef (Declared(_CGLPBufferObject))* CGLPBufferObj;}
 */
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 3, introducedSubminor = -1, deprecated = true, deprecatedMajor = 10, deprecatedMinor = 7, deprecatedSubminor = -1, message = "OpenGL API deprecated. (Define GL_SILENCE_DEPRECATION to silence these warnings)")
typealias CGLPBufferObj = _CGLPBufferObjectPointer

/**
 * {@snippet lang=c : typedef UNSIGNED = Int GLbitfield;}
 */
typealias GLbitfield = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Char GLboolean;}
 */
typealias GLboolean = Byte

/**
 * {@snippet lang=c : typedef SIGNED = Char GLbyte;}
 */
typealias GLbyte = Byte

/**
 * {@snippet lang=c : typedef Float GLclampf;}
 */
typealias GLclampf = Float

/**
 * {@snippet lang=c : typedef UNSIGNED = Int GLenum;}
 */
typealias GLenum = Int

/**
 * {@snippet lang=c : typedef Float GLfloat;}
 */
typealias GLfloat = Float

/**
 * {@snippet lang=c : typedef Int GLint;}
 */
typealias GLint = Int

/**
 * {@snippet lang=c : typedef Short GLshort;}
 */
typealias GLshort = Short

/**
 * {@snippet lang=c : typedef Int GLsizei;}
 */
typealias GLsizei = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Char GLubyte;}
 */
typealias GLubyte = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = Int GLuint;}
 */
typealias GLuint = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short GLushort;}
 */
typealias GLushort = Short

/**
 * {@snippet lang=c : typedef Char GLchar;}
 */
typealias GLchar = Byte

/**
 * {@snippet lang=c : typedef Char GLcharARB;}
 */
typealias GLcharARB = Byte

/**
 * {@snippet lang=c : typedef Double GLdouble;}
 */
typealias GLdouble = Double

/**
 * {@snippet lang=c : typedef Double GLclampd;}
 */
typealias GLclampd = Double

/**
 * {@snippet lang=c : typedef Int GLfixed;}
 */
typealias GLfixed = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Short GLhalf;}
 */
typealias GLhalf = Short

/**
 * {@snippet lang=c : typedef UNSIGNED = Short GLhalfARB;}
 */
typealias GLhalfARB = Short

/**
 * {@snippet lang=c : typedef LongLong GLint64;}
 */
typealias GLint64 = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong GLuint64;}
 */
typealias GLuint64 = Long

/**
 * {@snippet lang=c : typedef LongLong GLint64EXT;}
 */
typealias GLint64EXT = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong GLuint64EXT;}
 */
typealias GLuint64EXT = Long

/**
 * {@snippet lang=c : typedef Long GLintptr;}
 */
typealias GLintptr = Long

/**
 * {@snippet lang=c : typedef Long GLsizeiptr;}
 */
typealias GLsizeiptr = Long

/**
 * {@snippet lang=c : typedef Long GLintptrARB;}
 */
typealias GLintptrARB = Long

/**
 * {@snippet lang=c : typedef Long GLsizeiptrARB;}
 */
typealias GLsizeiptrARB = Long

/**
 * {@snippet lang=c : STRUCT __CVBuffer
 */
class _CVBufferPointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef (Declared(__CVBuffer))* CVImageBufferRef;}
 */
typealias CVImageBufferRef = _CVBufferPointer

/**
 * {@snippet lang=c : typedef (Declared(__CVBuffer))* CVPixelBufferRef;}
 */
typealias CVPixelBufferRef = _CVBufferPointer

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IOSurfaceID;}
 */
typealias IOSurfaceID = Int

/**
 * {@snippet lang=c : typedef Int CIFormat;}
 */
typealias CIFormat = Int

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* CIImageOption;}
 */
typealias CIImageOption = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* CIImageAutoAdjustmentOption;}
 */
typealias CIImageAutoAdjustmentOption = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSDraggingImageComponentKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSDraggingImageComponentKey = MemorySegment

/**
 * {@snippet lang=c : typedef Float NSLayoutPriority;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 7, introducedSubminor = -1)
typealias NSLayoutPriority = Float

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSImageName;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
typealias NSImageName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSSharingServiceName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSSharingServiceName = MemorySegment

/**
 * {@snippet lang=c : typedef Double NSSliderAccessoryWidth;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = 2)
typealias NSSliderAccessoryWidth = Double

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSSpeechSynthesizerVoiceName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 3, introducedSubminor = -1, deprecated = true, deprecatedMajor = 14, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use AVSpeechSynthesizer in AVFoundation instead")
typealias NSSpeechSynthesizerVoiceName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSVoiceAttributeKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 3, introducedSubminor = -1, deprecated = true, deprecatedMajor = 14, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use AVSpeechSynthesizer in AVFoundation instead")
typealias NSVoiceAttributeKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSSpeechDictionaryKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 3, introducedSubminor = -1, deprecated = true, deprecatedMajor = 14, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use AVSpeechSynthesizer in AVFoundation instead")
typealias NSSpeechDictionaryKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSVoiceGenderName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 3, introducedSubminor = -1, deprecated = true, deprecatedMajor = 14, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use AVSpeechSynthesizer in AVFoundation instead")
typealias NSVoiceGenderName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSSpeechPropertyKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 3, introducedSubminor = -1, deprecated = true, deprecatedMajor = 14, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use AVSpeechSynthesizer in AVFoundation instead")
typealias NSSpeechPropertyKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSSpeechMode;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 3, introducedSubminor = -1, deprecated = true, deprecatedMajor = 14, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use AVSpeechSynthesizer in AVFoundation instead")
typealias NSSpeechMode = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSSpeechStatusKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 3, introducedSubminor = -1, deprecated = true, deprecatedMajor = 14, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use AVSpeechSynthesizer in AVFoundation instead")
typealias NSSpeechStatusKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSSpeechErrorKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 3, introducedSubminor = -1, deprecated = true, deprecatedMajor = 14, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use AVSpeechSynthesizer in AVFoundation instead")
typealias NSSpeechErrorKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSSpeechSynthesizerInfoKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 3, introducedSubminor = -1, deprecated = true, deprecatedMajor = 14, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use AVSpeechSynthesizer in AVFoundation instead")
typealias NSSpeechSynthesizerInfoKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSSpeechPhonemeInfoKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 3, introducedSubminor = -1, deprecated = true, deprecatedMajor = 14, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use AVSpeechSynthesizer in AVFoundation instead")
typealias NSSpeechPhonemeInfoKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSSpeechCommandDelimiterKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 3, introducedSubminor = -1, deprecated = true, deprecatedMajor = 14, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use AVSpeechSynthesizer in AVFoundation instead")
typealias NSSpeechCommandDelimiterKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSTextCheckingOptionKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSTextCheckingOptionKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSSplitViewAutosaveName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSSplitViewAutosaveName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSPrintPanelJobStyleHint;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSPrintPanelJobStyleHint = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSPrintPanelAccessorySummaryKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSPrintPanelAccessorySummaryKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSPasteboardTypeTextFinderOptionKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSPasteboardTypeTextFinderOptionKey = MemorySegment

/**
 * {@snippet lang=c : typedef Float NSStackViewVisibilityPriority;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 9, introducedSubminor = -1)
typealias NSStackViewVisibilityPriority = Float

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSTextContentType;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSTextContentType = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSTextEffectStyle;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 7, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 10, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias NSTextEffectStyle = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSTextHighlightStyle;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1)
typealias NSTextHighlightStyle = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSTextHighlightColorScheme;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1)
typealias NSTextHighlightColorScheme = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSAttributedStringDocumentType;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 7, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias NSAttributedStringDocumentType = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSTextLayoutSectionKey;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 6, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 7, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias NSTextLayoutSectionKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSAttributedStringDocumentAttributeKey;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 7, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias NSAttributedStringDocumentAttributeKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSAttributedStringDocumentReadingOptionKey;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 6, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias NSAttributedStringDocumentReadingOptionKey = MemorySegment

/**
 * {@snippet lang=c : typedef UNSIGNED = Long NSTextStorageEditedOptions;}
 */
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 100000, deprecatedMinor = -1, deprecatedSubminor = -1)
typealias NSTextStorageEditedOptions = Long

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSToolbarIdentifier;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
typealias NSToolbarIdentifier = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSToolbarItemIdentifier;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
typealias NSToolbarItemIdentifier = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSToolbarUserInfoKey;}
 */
typealias NSToolbarUserInfoKey = MemorySegment

/**
 * {@snippet lang=c : typedef Long NSToolbarItemVisibilityPriority;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
typealias NSToolbarItemVisibilityPriority = Long

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSPasteboardTypeFindPanelSearchOptionKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSPasteboardTypeFindPanelSearchOptionKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSTableViewAutosaveName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSTableViewAutosaveName = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* NSTableViewDiffableDataSourceCellProvider;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSTableViewDiffableDataSourceCellProvider = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* NSTableViewDiffableDataSourceRowProvider;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSTableViewDiffableDataSourceRowProvider = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* NSTableViewDiffableDataSourceSectionHeaderViewProvider;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSTableViewDiffableDataSourceSectionHeaderViewProvider = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSRulerViewUnitName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSRulerViewUnitName = MemorySegment

/**
 * {@snippet lang=c : typedef UNSIGNED = Long NSInterfaceStyle;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 10, deprecatedMinor = 8, deprecatedSubminor = -1)
typealias NSInterfaceStyle = Long

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSStatusItemAutosaveName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSStatusItemAutosaveName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSSoundName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSSoundName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSSoundPlaybackDeviceIdentifier;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSSoundPlaybackDeviceIdentifier = MemorySegment

/**
 * {@snippet lang=c : typedef UNSIGNED = Int NSOpenGLPixelFormatAttribute;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 10, deprecatedMinor = 14, deprecatedSubminor = -1, message = "OpenGL API deprecated; please use Metal and MetalKit.  (Define GL_SILENCE_DEPRECATION to silence these warnings.)")
typealias NSOpenGLPixelFormatAttribute = Int

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* CAMediaTimingFillMode;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 5, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", unavailable = true)
typealias CAMediaTimingFillMode = MemorySegment

/**
 * {@snippet lang=c : STRUCT CATransform3D
 */
@PlatformAvailability(platform = "ios", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 5, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", unavailable = true)
class CATransform3D internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("m11"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("m12"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("m13"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("m14"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("m21"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("m22"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("m23"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("m24"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("m31"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("m32"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("m33"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("m34"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("m41"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("m42"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("m43"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("m44")
        ).withByteAlignment(8L).withName("CATransform3D")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): CATransform3D =
            CATransform3D(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): CATransform3DPointer =
            CATransform3DPointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): CATransform3D =
            CATransform3D(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): CATransform3D =
            CATransform3D(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): CATransform3DPointer =
            CATransform3DPointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(m11: Double, m12: Double, m13: Double, m14: Double, m21: Double, m22: Double, m23: Double, m24: Double, m31: Double, m32: Double, m33: Double, m34: Double, m41: Double, m42: Double, m43: Double, m44: Double) : this(Arena.ofAuto().allocate(layout)) {
        m11(m11)
        m12(m12)
        m13(m13)
        m14(m14)
        m21(m21)
        m22(m22)
        m23(m23)
        m24(m24)
        m31(m31)
        m32(m32)
        m33(m33)
        m34(m34)
        m41(m41)
        m42(m42)
        m43(m43)
        m44(m44)
    }

    private val m11_VH: VarHandle = layout.varHandle(groupElement("m11"))

    fun m11(): Double = m11_VH.get(segment, 0L) as Double

    fun m11(value: Double) =
        m11_VH.set(segment, 0L, value)

    var m11: Double
        get() = m11()
        set(value) = m11(value)

    private val m12_VH: VarHandle = layout.varHandle(groupElement("m12"))

    fun m12(): Double = m12_VH.get(segment, 0L) as Double

    fun m12(value: Double) =
        m12_VH.set(segment, 0L, value)

    var m12: Double
        get() = m12()
        set(value) = m12(value)

    private val m13_VH: VarHandle = layout.varHandle(groupElement("m13"))

    fun m13(): Double = m13_VH.get(segment, 0L) as Double

    fun m13(value: Double) =
        m13_VH.set(segment, 0L, value)

    var m13: Double
        get() = m13()
        set(value) = m13(value)

    private val m14_VH: VarHandle = layout.varHandle(groupElement("m14"))

    fun m14(): Double = m14_VH.get(segment, 0L) as Double

    fun m14(value: Double) =
        m14_VH.set(segment, 0L, value)

    var m14: Double
        get() = m14()
        set(value) = m14(value)

    private val m21_VH: VarHandle = layout.varHandle(groupElement("m21"))

    fun m21(): Double = m21_VH.get(segment, 0L) as Double

    fun m21(value: Double) =
        m21_VH.set(segment, 0L, value)

    var m21: Double
        get() = m21()
        set(value) = m21(value)

    private val m22_VH: VarHandle = layout.varHandle(groupElement("m22"))

    fun m22(): Double = m22_VH.get(segment, 0L) as Double

    fun m22(value: Double) =
        m22_VH.set(segment, 0L, value)

    var m22: Double
        get() = m22()
        set(value) = m22(value)

    private val m23_VH: VarHandle = layout.varHandle(groupElement("m23"))

    fun m23(): Double = m23_VH.get(segment, 0L) as Double

    fun m23(value: Double) =
        m23_VH.set(segment, 0L, value)

    var m23: Double
        get() = m23()
        set(value) = m23(value)

    private val m24_VH: VarHandle = layout.varHandle(groupElement("m24"))

    fun m24(): Double = m24_VH.get(segment, 0L) as Double

    fun m24(value: Double) =
        m24_VH.set(segment, 0L, value)

    var m24: Double
        get() = m24()
        set(value) = m24(value)

    private val m31_VH: VarHandle = layout.varHandle(groupElement("m31"))

    fun m31(): Double = m31_VH.get(segment, 0L) as Double

    fun m31(value: Double) =
        m31_VH.set(segment, 0L, value)

    var m31: Double
        get() = m31()
        set(value) = m31(value)

    private val m32_VH: VarHandle = layout.varHandle(groupElement("m32"))

    fun m32(): Double = m32_VH.get(segment, 0L) as Double

    fun m32(value: Double) =
        m32_VH.set(segment, 0L, value)

    var m32: Double
        get() = m32()
        set(value) = m32(value)

    private val m33_VH: VarHandle = layout.varHandle(groupElement("m33"))

    fun m33(): Double = m33_VH.get(segment, 0L) as Double

    fun m33(value: Double) =
        m33_VH.set(segment, 0L, value)

    var m33: Double
        get() = m33()
        set(value) = m33(value)

    private val m34_VH: VarHandle = layout.varHandle(groupElement("m34"))

    fun m34(): Double = m34_VH.get(segment, 0L) as Double

    fun m34(value: Double) =
        m34_VH.set(segment, 0L, value)

    var m34: Double
        get() = m34()
        set(value) = m34(value)

    private val m41_VH: VarHandle = layout.varHandle(groupElement("m41"))

    fun m41(): Double = m41_VH.get(segment, 0L) as Double

    fun m41(value: Double) =
        m41_VH.set(segment, 0L, value)

    var m41: Double
        get() = m41()
        set(value) = m41(value)

    private val m42_VH: VarHandle = layout.varHandle(groupElement("m42"))

    fun m42(): Double = m42_VH.get(segment, 0L) as Double

    fun m42(value: Double) =
        m42_VH.set(segment, 0L, value)

    var m42: Double
        get() = m42()
        set(value) = m42(value)

    private val m43_VH: VarHandle = layout.varHandle(groupElement("m43"))

    fun m43(): Double = m43_VH.get(segment, 0L) as Double

    fun m43(value: Double) =
        m43_VH.set(segment, 0L, value)

    var m43: Double
        get() = m43()
        set(value) = m43(value)

    private val m44_VH: VarHandle = layout.varHandle(groupElement("m44"))

    fun m44(): Double = m44_VH.get(segment, 0L) as Double

    fun m44(value: Double) =
        m44_VH.set(segment, 0L, value)

    var m44: Double
        get() = m44()
        set(value) = m44(value)
} // End class

@PlatformAvailability(platform = "ios", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 5, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", unavailable = true)
class CATransform3DPointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): CATransform3D {
        val offset = CATransform3D.byteSize * index
        val bytes = CATransform3D.byteSize * (index + 1L)
        return CATransform3D(segment.reinterpret(bytes).asSlice(offset, CATransform3D.byteSize))
    }
}

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* CALayerContentsGravity;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 5, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", unavailable = true)
typealias CALayerContentsGravity = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* CALayerContentsFormat;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", unavailable = true)
typealias CALayerContentsFormat = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* CALayerContentsFilter;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 5, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", unavailable = true)
typealias CALayerContentsFilter = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* CALayerCornerCurve;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", unavailable = true)
typealias CALayerCornerCurve = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* CAToneMapMode;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", unavailable = true)
@PlatformAvailability(platform = "xros", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1)
typealias CAToneMapMode = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* CADynamicRange;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", unavailable = true)
@PlatformAvailability(platform = "xros", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
typealias CADynamicRange = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSSearchFieldRecentsAutosaveName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSSearchFieldRecentsAutosaveName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSTextListMarkerFormat;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 7, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias NSTextListMarkerFormat = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSRuleEditorPredicatePartKey;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSRuleEditorPredicatePartKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSPageControllerObjectIdentifier;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSPageControllerObjectIdentifier = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSTextInputSourceIdentifier;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
typealias NSTextInputSourceIdentifier = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* NSDataAssetName;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1)
typealias NSDataAssetName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* CHHapticEventParameterID;}
 */
typealias CHHapticEventParameterID = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* CHHapticDynamicParameterID;}
 */
typealias CHHapticDynamicParameterID = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* CHHapticEventType;}
 */
typealias CHHapticEventType = MemorySegment

/**
 * {@snippet lang=c : typedef UNSIGNED = Long CHHapticAudioResourceID;}
 */
typealias CHHapticAudioResourceID = Long

/**
 * {@snippet lang=c : typedef (Void)* CHHapticAdvancedPatternPlayerCompletionHandler;}
 */
typealias CHHapticAdvancedPatternPlayerCompletionHandler = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* CHHapticCompletionHandler;}
 */
typealias CHHapticCompletionHandler = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* CHHapticEngineFinishedHandler;}
 */
typealias CHHapticEngineFinishedHandler = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* CHHapticEngineStoppedHandler;}
 */
typealias CHHapticEngineStoppedHandler = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* CHHapticEngineResetHandler;}
 */
typealias CHHapticEngineResetHandler = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* CHHapticAudioResourceKey;}
 */
typealias CHHapticAudioResourceKey = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* CHHapticPatternKey;}
 */
typealias CHHapticPatternKey = MemorySegment

/**
 * {@snippet lang=c : STRUCT GCPoint2
 */
@PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 4, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 3, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 17, introducedMinor = 4, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 1, introducedSubminor = -1)
class GCPoint2 internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_FLOAT.withByteAlignment(4L).withName("x"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4L).withName("y")
        ).withByteAlignment(4L).withName("GCPoint2")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): GCPoint2 =
            GCPoint2(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): GCPoint2Pointer =
            GCPoint2Pointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): GCPoint2 =
            GCPoint2(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): GCPoint2 =
            GCPoint2(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): GCPoint2Pointer =
            GCPoint2Pointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(x: Float, y: Float) : this(Arena.ofAuto().allocate(layout)) {
        x(x)
        y(y)
    }

    private val x_VH: VarHandle = layout.varHandle(groupElement("x"))

    fun x(): Float = x_VH.get(segment, 0L) as Float

    fun x(value: Float) =
        x_VH.set(segment, 0L, value)

    var x: Float
        get() = x()
        set(value) = x(value)

    private val y_VH: VarHandle = layout.varHandle(groupElement("y"))

    fun y(): Float = y_VH.get(segment, 0L) as Float

    fun y(value: Float) =
        y_VH.set(segment, 0L, value)

    var y: Float
        get() = y()
        set(value) = y(value)
} // End class

@PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 4, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 3, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 17, introducedMinor = 4, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 1, introducedSubminor = -1)
class GCPoint2Pointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): GCPoint2 {
        val offset = GCPoint2.byteSize * index
        val bytes = GCPoint2.byteSize * (index + 1L)
        return GCPoint2(segment.reinterpret(bytes).asSlice(offset, GCPoint2.byteSize))
    }
}

/**
 * {@snippet lang=c : typedef (Void)* GCInputElementName;}
 */
typealias GCInputElementName = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* GCInputButtonName;}
 */
typealias GCInputButtonName = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* GCInputAxisName;}
 */
typealias GCInputAxisName = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* GCInputSwitchName;}
 */
typealias GCInputSwitchName = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* GCInputDirectionPadName;}
 */
typealias GCInputDirectionPadName = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* GCHapticsLocality;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
typealias GCHapticsLocality = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* GCControllerAxisValueChangedHandler;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 7, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 9, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
typealias GCControllerAxisValueChangedHandler = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* GCControllerButtonValueChangedHandler;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 7, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 9, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
typealias GCControllerButtonValueChangedHandler = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* GCControllerButtonTouchedChangedHandler;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
typealias GCControllerButtonTouchedChangedHandler = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* GCControllerDirectionPadValueChangedHandler;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 7, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 9, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
typealias GCControllerDirectionPadValueChangedHandler = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* GCControllerTouchpadHandler;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
typealias GCControllerTouchpadHandler = MemorySegment

/**
 * {@snippet lang=c : STRUCT GCDualSenseAdaptiveTriggerPositionalAmplitudes
 */
class GCDualSenseAdaptiveTriggerPositionalAmplitudes internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            MemoryLayout.sequenceLayout(10, ValueLayout.JAVA_FLOAT).withByteAlignment(4L).withName("values")
        ).withByteAlignment(4L).withName("GCDualSenseAdaptiveTriggerPositionalAmplitudes")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): GCDualSenseAdaptiveTriggerPositionalAmplitudes =
            GCDualSenseAdaptiveTriggerPositionalAmplitudes(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): GCDualSenseAdaptiveTriggerPositionalAmplitudesPointer =
            GCDualSenseAdaptiveTriggerPositionalAmplitudesPointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): GCDualSenseAdaptiveTriggerPositionalAmplitudes =
            GCDualSenseAdaptiveTriggerPositionalAmplitudes(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): GCDualSenseAdaptiveTriggerPositionalAmplitudes =
            GCDualSenseAdaptiveTriggerPositionalAmplitudes(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): GCDualSenseAdaptiveTriggerPositionalAmplitudesPointer =
            GCDualSenseAdaptiveTriggerPositionalAmplitudesPointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    fun values(): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("values")), layout.select(groupElement("values")).byteSize())

    fun values(value: MemorySegment) =
        MemorySegment.copy(value, 0L, segment, layout.byteOffset(groupElement("values")), layout.select(groupElement("values")).byteSize())

    var values: MemorySegment
        get() = values()
        set(value) = values(value)
} // End class

class GCDualSenseAdaptiveTriggerPositionalAmplitudesPointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): GCDualSenseAdaptiveTriggerPositionalAmplitudes {
        val offset = GCDualSenseAdaptiveTriggerPositionalAmplitudes.byteSize * index
        val bytes = GCDualSenseAdaptiveTriggerPositionalAmplitudes.byteSize * (index + 1L)
        return GCDualSenseAdaptiveTriggerPositionalAmplitudes(segment.reinterpret(bytes).asSlice(offset, GCDualSenseAdaptiveTriggerPositionalAmplitudes.byteSize))
    }
}

/**
 * {@snippet lang=c : STRUCT GCDualSenseAdaptiveTriggerPositionalResistiveStrengths
 */
class GCDualSenseAdaptiveTriggerPositionalResistiveStrengths internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            MemoryLayout.sequenceLayout(10, ValueLayout.JAVA_FLOAT).withByteAlignment(4L).withName("values")
        ).withByteAlignment(4L).withName("GCDualSenseAdaptiveTriggerPositionalResistiveStrengths")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): GCDualSenseAdaptiveTriggerPositionalResistiveStrengths =
            GCDualSenseAdaptiveTriggerPositionalResistiveStrengths(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): GCDualSenseAdaptiveTriggerPositionalResistiveStrengthsPointer =
            GCDualSenseAdaptiveTriggerPositionalResistiveStrengthsPointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): GCDualSenseAdaptiveTriggerPositionalResistiveStrengths =
            GCDualSenseAdaptiveTriggerPositionalResistiveStrengths(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): GCDualSenseAdaptiveTriggerPositionalResistiveStrengths =
            GCDualSenseAdaptiveTriggerPositionalResistiveStrengths(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): GCDualSenseAdaptiveTriggerPositionalResistiveStrengthsPointer =
            GCDualSenseAdaptiveTriggerPositionalResistiveStrengthsPointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    fun values(): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("values")), layout.select(groupElement("values")).byteSize())

    fun values(value: MemorySegment) =
        MemorySegment.copy(value, 0L, segment, layout.byteOffset(groupElement("values")), layout.select(groupElement("values")).byteSize())

    var values: MemorySegment
        get() = values()
        set(value) = values(value)
} // End class

class GCDualSenseAdaptiveTriggerPositionalResistiveStrengthsPointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): GCDualSenseAdaptiveTriggerPositionalResistiveStrengths {
        val offset = GCDualSenseAdaptiveTriggerPositionalResistiveStrengths.byteSize * index
        val bytes = GCDualSenseAdaptiveTriggerPositionalResistiveStrengths.byteSize * (index + 1L)
        return GCDualSenseAdaptiveTriggerPositionalResistiveStrengths(segment.reinterpret(bytes).asSlice(offset, GCDualSenseAdaptiveTriggerPositionalResistiveStrengths.byteSize))
    }
}

/**
 * {@snippet lang=c : STRUCT GCAcceleration
 */
class GCAcceleration internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("x"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("y"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("z")
        ).withByteAlignment(8L).withName("GCAcceleration")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): GCAcceleration =
            GCAcceleration(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): GCAccelerationPointer =
            GCAccelerationPointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): GCAcceleration =
            GCAcceleration(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): GCAcceleration =
            GCAcceleration(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): GCAccelerationPointer =
            GCAccelerationPointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(x: Double, y: Double, z: Double) : this(Arena.ofAuto().allocate(layout)) {
        x(x)
        y(y)
        z(z)
    }

    private val x_VH: VarHandle = layout.varHandle(groupElement("x"))

    fun x(): Double = x_VH.get(segment, 0L) as Double

    fun x(value: Double) =
        x_VH.set(segment, 0L, value)

    var x: Double
        get() = x()
        set(value) = x(value)

    private val y_VH: VarHandle = layout.varHandle(groupElement("y"))

    fun y(): Double = y_VH.get(segment, 0L) as Double

    fun y(value: Double) =
        y_VH.set(segment, 0L, value)

    var y: Double
        get() = y()
        set(value) = y(value)

    private val z_VH: VarHandle = layout.varHandle(groupElement("z"))

    fun z(): Double = z_VH.get(segment, 0L) as Double

    fun z(value: Double) =
        z_VH.set(segment, 0L, value)

    var z: Double
        get() = z()
        set(value) = z(value)
} // End class

class GCAccelerationPointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): GCAcceleration {
        val offset = GCAcceleration.byteSize * index
        val bytes = GCAcceleration.byteSize * (index + 1L)
        return GCAcceleration(segment.reinterpret(bytes).asSlice(offset, GCAcceleration.byteSize))
    }
}

/**
 * {@snippet lang=c : STRUCT GCRotationRate
 */
class GCRotationRate internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("x"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("y"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("z")
        ).withByteAlignment(8L).withName("GCRotationRate")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): GCRotationRate =
            GCRotationRate(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): GCRotationRatePointer =
            GCRotationRatePointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): GCRotationRate =
            GCRotationRate(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): GCRotationRate =
            GCRotationRate(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): GCRotationRatePointer =
            GCRotationRatePointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(x: Double, y: Double, z: Double) : this(Arena.ofAuto().allocate(layout)) {
        x(x)
        y(y)
        z(z)
    }

    private val x_VH: VarHandle = layout.varHandle(groupElement("x"))

    fun x(): Double = x_VH.get(segment, 0L) as Double

    fun x(value: Double) =
        x_VH.set(segment, 0L, value)

    var x: Double
        get() = x()
        set(value) = x(value)

    private val y_VH: VarHandle = layout.varHandle(groupElement("y"))

    fun y(): Double = y_VH.get(segment, 0L) as Double

    fun y(value: Double) =
        y_VH.set(segment, 0L, value)

    var y: Double
        get() = y()
        set(value) = y(value)

    private val z_VH: VarHandle = layout.varHandle(groupElement("z"))

    fun z(): Double = z_VH.get(segment, 0L) as Double

    fun z(value: Double) =
        z_VH.set(segment, 0L, value)

    var z: Double
        get() = z()
        set(value) = z(value)
} // End class

class GCRotationRatePointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): GCRotationRate {
        val offset = GCRotationRate.byteSize * index
        val bytes = GCRotationRate.byteSize * (index + 1L)
        return GCRotationRate(segment.reinterpret(bytes).asSlice(offset, GCRotationRate.byteSize))
    }
}

/**
 * {@snippet lang=c : STRUCT GCEulerAngles
 */
class GCEulerAngles {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8).withName("pitch"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8).withName("yaw"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8).withName("roll")
        ).withByteAlignment(8L).withName("GCEulerAngles")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val pitch_VH: VarHandle = layout.varHandle(groupElement("pitch"))

    @Suppress("UNCHECKED_CAST")
    fun pitch(segment: MemorySegment): Double =
        pitch_VH.get(segment, 0L) as Double

    fun pitch(segment: MemorySegment, value: Double) =
        pitch_VH.set(segment, 0L, value)

    val yaw_VH: VarHandle = layout.varHandle(groupElement("yaw"))

    @Suppress("UNCHECKED_CAST")
    fun yaw(segment: MemorySegment): Double =
        yaw_VH.get(segment, 0L) as Double

    fun yaw(segment: MemorySegment, value: Double) =
        yaw_VH.set(segment, 0L, value)

    val roll_VH: VarHandle = layout.varHandle(groupElement("roll"))

    @Suppress("UNCHECKED_CAST")
    fun roll(segment: MemorySegment): Double =
        roll_VH.get(segment, 0L) as Double

    fun roll(segment: MemorySegment, value: Double) =
        roll_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT GCQuaternion
 */
class GCQuaternion internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("x"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("y"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("z"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("w")
        ).withByteAlignment(8L).withName("GCQuaternion")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): GCQuaternion =
            GCQuaternion(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): GCQuaternionPointer =
            GCQuaternionPointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): GCQuaternion =
            GCQuaternion(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): GCQuaternion =
            GCQuaternion(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): GCQuaternionPointer =
            GCQuaternionPointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(x: Double, y: Double, z: Double, w: Double) : this(Arena.ofAuto().allocate(layout)) {
        x(x)
        y(y)
        z(z)
        w(w)
    }

    private val x_VH: VarHandle = layout.varHandle(groupElement("x"))

    fun x(): Double = x_VH.get(segment, 0L) as Double

    fun x(value: Double) =
        x_VH.set(segment, 0L, value)

    var x: Double
        get() = x()
        set(value) = x(value)

    private val y_VH: VarHandle = layout.varHandle(groupElement("y"))

    fun y(): Double = y_VH.get(segment, 0L) as Double

    fun y(value: Double) =
        y_VH.set(segment, 0L, value)

    var y: Double
        get() = y()
        set(value) = y(value)

    private val z_VH: VarHandle = layout.varHandle(groupElement("z"))

    fun z(): Double = z_VH.get(segment, 0L) as Double

    fun z(value: Double) =
        z_VH.set(segment, 0L, value)

    var z: Double
        get() = z()
        set(value) = z(value)

    private val w_VH: VarHandle = layout.varHandle(groupElement("w"))

    fun w(): Double = w_VH.get(segment, 0L) as Double

    fun w(value: Double) =
        w_VH.set(segment, 0L, value)

    var w: Double
        get() = w()
        set(value) = w(value)
} // End class

class GCQuaternionPointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): GCQuaternion {
        val offset = GCQuaternion.byteSize * index
        val bytes = GCQuaternion.byteSize * (index + 1L)
        return GCQuaternion(segment.reinterpret(bytes).asSlice(offset, GCQuaternion.byteSize))
    }
}

/**
 * {@snippet lang=c : typedef (Void)* GCMotionValueChangedHandler;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 10, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
typealias GCMotionValueChangedHandler = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* GCGamepadValueChangedHandler;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 7, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 9, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
typealias GCGamepadValueChangedHandler = MemorySegment

/**
 * {@snippet lang=c : STRUCT GCGamepadSnapShotDataV100
 */
class GCGamepadSnapShotDataV100 {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_SHORT.withByteAlignment(1).withName("version"),
            ValueLayout.JAVA_SHORT.withByteAlignment(1).withName("size"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("dpadX"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("dpadY"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("buttonA"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("buttonB"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("buttonX"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("buttonY"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("leftShoulder"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("rightShoulder")
        ).withByteAlignment(1L).withName("GCGamepadSnapShotDataV100")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Short =
        version_VH.get(segment, 0L) as Short

    fun version(segment: MemorySegment, value: Short) =
        version_VH.set(segment, 0L, value)

    val size_VH: VarHandle = layout.varHandle(groupElement("size"))

    @Suppress("UNCHECKED_CAST")
    fun size(segment: MemorySegment): Short =
        size_VH.get(segment, 0L) as Short

    fun size(segment: MemorySegment, value: Short) =
        size_VH.set(segment, 0L, value)

    val dpadX_VH: VarHandle = layout.varHandle(groupElement("dpadX"))

    @Suppress("UNCHECKED_CAST")
    fun dpadX(segment: MemorySegment): Float =
        dpadX_VH.get(segment, 0L) as Float

    fun dpadX(segment: MemorySegment, value: Float) =
        dpadX_VH.set(segment, 0L, value)

    val dpadY_VH: VarHandle = layout.varHandle(groupElement("dpadY"))

    @Suppress("UNCHECKED_CAST")
    fun dpadY(segment: MemorySegment): Float =
        dpadY_VH.get(segment, 0L) as Float

    fun dpadY(segment: MemorySegment, value: Float) =
        dpadY_VH.set(segment, 0L, value)

    val buttonA_VH: VarHandle = layout.varHandle(groupElement("buttonA"))

    @Suppress("UNCHECKED_CAST")
    fun buttonA(segment: MemorySegment): Float =
        buttonA_VH.get(segment, 0L) as Float

    fun buttonA(segment: MemorySegment, value: Float) =
        buttonA_VH.set(segment, 0L, value)

    val buttonB_VH: VarHandle = layout.varHandle(groupElement("buttonB"))

    @Suppress("UNCHECKED_CAST")
    fun buttonB(segment: MemorySegment): Float =
        buttonB_VH.get(segment, 0L) as Float

    fun buttonB(segment: MemorySegment, value: Float) =
        buttonB_VH.set(segment, 0L, value)

    val buttonX_VH: VarHandle = layout.varHandle(groupElement("buttonX"))

    @Suppress("UNCHECKED_CAST")
    fun buttonX(segment: MemorySegment): Float =
        buttonX_VH.get(segment, 0L) as Float

    fun buttonX(segment: MemorySegment, value: Float) =
        buttonX_VH.set(segment, 0L, value)

    val buttonY_VH: VarHandle = layout.varHandle(groupElement("buttonY"))

    @Suppress("UNCHECKED_CAST")
    fun buttonY(segment: MemorySegment): Float =
        buttonY_VH.get(segment, 0L) as Float

    fun buttonY(segment: MemorySegment, value: Float) =
        buttonY_VH.set(segment, 0L, value)

    val leftShoulder_VH: VarHandle = layout.varHandle(groupElement("leftShoulder"))

    @Suppress("UNCHECKED_CAST")
    fun leftShoulder(segment: MemorySegment): Float =
        leftShoulder_VH.get(segment, 0L) as Float

    fun leftShoulder(segment: MemorySegment, value: Float) =
        leftShoulder_VH.set(segment, 0L, value)

    val rightShoulder_VH: VarHandle = layout.varHandle(groupElement("rightShoulder"))

    @Suppress("UNCHECKED_CAST")
    fun rightShoulder(segment: MemorySegment): Float =
        rightShoulder_VH.get(segment, 0L) as Float

    fun rightShoulder(segment: MemorySegment, value: Float) =
        rightShoulder_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Void)* GCExtendedGamepadValueChangedHandler;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 7, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 9, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
typealias GCExtendedGamepadValueChangedHandler = MemorySegment

/**
 * {@snippet lang=c : STRUCT GCExtendedGamepadSnapshotData
 */
class GCExtendedGamepadSnapshotData {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_SHORT.withByteAlignment(1).withName("version"),
            ValueLayout.JAVA_SHORT.withByteAlignment(1).withName("size"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("dpadX"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("dpadY"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("buttonA"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("buttonB"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("buttonX"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("buttonY"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("leftShoulder"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("rightShoulder"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("leftThumbstickX"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("leftThumbstickY"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("rightThumbstickX"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("rightThumbstickY"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("leftTrigger"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("rightTrigger"),
            ValueLayout.JAVA_BOOLEAN.withByteAlignment(1).withName("supportsClickableThumbsticks"),
            ValueLayout.JAVA_BOOLEAN.withByteAlignment(1).withName("leftThumbstickButton"),
            ValueLayout.JAVA_BOOLEAN.withByteAlignment(1).withName("rightThumbstickButton")
        ).withByteAlignment(1L).withName("GCExtendedGamepadSnapshotData")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Short =
        version_VH.get(segment, 0L) as Short

    fun version(segment: MemorySegment, value: Short) =
        version_VH.set(segment, 0L, value)

    val size_VH: VarHandle = layout.varHandle(groupElement("size"))

    @Suppress("UNCHECKED_CAST")
    fun size(segment: MemorySegment): Short =
        size_VH.get(segment, 0L) as Short

    fun size(segment: MemorySegment, value: Short) =
        size_VH.set(segment, 0L, value)

    val dpadX_VH: VarHandle = layout.varHandle(groupElement("dpadX"))

    @Suppress("UNCHECKED_CAST")
    fun dpadX(segment: MemorySegment): Float =
        dpadX_VH.get(segment, 0L) as Float

    fun dpadX(segment: MemorySegment, value: Float) =
        dpadX_VH.set(segment, 0L, value)

    val dpadY_VH: VarHandle = layout.varHandle(groupElement("dpadY"))

    @Suppress("UNCHECKED_CAST")
    fun dpadY(segment: MemorySegment): Float =
        dpadY_VH.get(segment, 0L) as Float

    fun dpadY(segment: MemorySegment, value: Float) =
        dpadY_VH.set(segment, 0L, value)

    val buttonA_VH: VarHandle = layout.varHandle(groupElement("buttonA"))

    @Suppress("UNCHECKED_CAST")
    fun buttonA(segment: MemorySegment): Float =
        buttonA_VH.get(segment, 0L) as Float

    fun buttonA(segment: MemorySegment, value: Float) =
        buttonA_VH.set(segment, 0L, value)

    val buttonB_VH: VarHandle = layout.varHandle(groupElement("buttonB"))

    @Suppress("UNCHECKED_CAST")
    fun buttonB(segment: MemorySegment): Float =
        buttonB_VH.get(segment, 0L) as Float

    fun buttonB(segment: MemorySegment, value: Float) =
        buttonB_VH.set(segment, 0L, value)

    val buttonX_VH: VarHandle = layout.varHandle(groupElement("buttonX"))

    @Suppress("UNCHECKED_CAST")
    fun buttonX(segment: MemorySegment): Float =
        buttonX_VH.get(segment, 0L) as Float

    fun buttonX(segment: MemorySegment, value: Float) =
        buttonX_VH.set(segment, 0L, value)

    val buttonY_VH: VarHandle = layout.varHandle(groupElement("buttonY"))

    @Suppress("UNCHECKED_CAST")
    fun buttonY(segment: MemorySegment): Float =
        buttonY_VH.get(segment, 0L) as Float

    fun buttonY(segment: MemorySegment, value: Float) =
        buttonY_VH.set(segment, 0L, value)

    val leftShoulder_VH: VarHandle = layout.varHandle(groupElement("leftShoulder"))

    @Suppress("UNCHECKED_CAST")
    fun leftShoulder(segment: MemorySegment): Float =
        leftShoulder_VH.get(segment, 0L) as Float

    fun leftShoulder(segment: MemorySegment, value: Float) =
        leftShoulder_VH.set(segment, 0L, value)

    val rightShoulder_VH: VarHandle = layout.varHandle(groupElement("rightShoulder"))

    @Suppress("UNCHECKED_CAST")
    fun rightShoulder(segment: MemorySegment): Float =
        rightShoulder_VH.get(segment, 0L) as Float

    fun rightShoulder(segment: MemorySegment, value: Float) =
        rightShoulder_VH.set(segment, 0L, value)

    val leftThumbstickX_VH: VarHandle = layout.varHandle(groupElement("leftThumbstickX"))

    @Suppress("UNCHECKED_CAST")
    fun leftThumbstickX(segment: MemorySegment): Float =
        leftThumbstickX_VH.get(segment, 0L) as Float

    fun leftThumbstickX(segment: MemorySegment, value: Float) =
        leftThumbstickX_VH.set(segment, 0L, value)

    val leftThumbstickY_VH: VarHandle = layout.varHandle(groupElement("leftThumbstickY"))

    @Suppress("UNCHECKED_CAST")
    fun leftThumbstickY(segment: MemorySegment): Float =
        leftThumbstickY_VH.get(segment, 0L) as Float

    fun leftThumbstickY(segment: MemorySegment, value: Float) =
        leftThumbstickY_VH.set(segment, 0L, value)

    val rightThumbstickX_VH: VarHandle = layout.varHandle(groupElement("rightThumbstickX"))

    @Suppress("UNCHECKED_CAST")
    fun rightThumbstickX(segment: MemorySegment): Float =
        rightThumbstickX_VH.get(segment, 0L) as Float

    fun rightThumbstickX(segment: MemorySegment, value: Float) =
        rightThumbstickX_VH.set(segment, 0L, value)

    val rightThumbstickY_VH: VarHandle = layout.varHandle(groupElement("rightThumbstickY"))

    @Suppress("UNCHECKED_CAST")
    fun rightThumbstickY(segment: MemorySegment): Float =
        rightThumbstickY_VH.get(segment, 0L) as Float

    fun rightThumbstickY(segment: MemorySegment, value: Float) =
        rightThumbstickY_VH.set(segment, 0L, value)

    val leftTrigger_VH: VarHandle = layout.varHandle(groupElement("leftTrigger"))

    @Suppress("UNCHECKED_CAST")
    fun leftTrigger(segment: MemorySegment): Float =
        leftTrigger_VH.get(segment, 0L) as Float

    fun leftTrigger(segment: MemorySegment, value: Float) =
        leftTrigger_VH.set(segment, 0L, value)

    val rightTrigger_VH: VarHandle = layout.varHandle(groupElement("rightTrigger"))

    @Suppress("UNCHECKED_CAST")
    fun rightTrigger(segment: MemorySegment): Float =
        rightTrigger_VH.get(segment, 0L) as Float

    fun rightTrigger(segment: MemorySegment, value: Float) =
        rightTrigger_VH.set(segment, 0L, value)

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 1, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = 1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 12, introducedMinor = 1, introducedSubminor = -1)
    val supportsClickableThumbsticks_VH: VarHandle = layout.varHandle(groupElement("supportsClickableThumbsticks"))

    @Suppress("UNCHECKED_CAST")
    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 1, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = 1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 12, introducedMinor = 1, introducedSubminor = -1)
    fun supportsClickableThumbsticks(segment: MemorySegment): Boolean =
        supportsClickableThumbsticks_VH.get(segment, 0L) as Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 1, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = 1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 12, introducedMinor = 1, introducedSubminor = -1)
    fun supportsClickableThumbsticks(segment: MemorySegment, value: Boolean) =
        supportsClickableThumbsticks_VH.set(segment, 0L, value)

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 1, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = 1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 12, introducedMinor = 1, introducedSubminor = -1)
    val leftThumbstickButton_VH: VarHandle = layout.varHandle(groupElement("leftThumbstickButton"))

    @Suppress("UNCHECKED_CAST")
    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 1, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = 1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 12, introducedMinor = 1, introducedSubminor = -1)
    fun leftThumbstickButton(segment: MemorySegment): Boolean =
        leftThumbstickButton_VH.get(segment, 0L) as Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 1, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = 1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 12, introducedMinor = 1, introducedSubminor = -1)
    fun leftThumbstickButton(segment: MemorySegment, value: Boolean) =
        leftThumbstickButton_VH.set(segment, 0L, value)

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 1, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = 1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 12, introducedMinor = 1, introducedSubminor = -1)
    val rightThumbstickButton_VH: VarHandle = layout.varHandle(groupElement("rightThumbstickButton"))

    @Suppress("UNCHECKED_CAST")
    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 1, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = 1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 12, introducedMinor = 1, introducedSubminor = -1)
    fun rightThumbstickButton(segment: MemorySegment): Boolean =
        rightThumbstickButton_VH.get(segment, 0L) as Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 1, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = 1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 12, introducedMinor = 1, introducedSubminor = -1)
    fun rightThumbstickButton(segment: MemorySegment, value: Boolean) =
        rightThumbstickButton_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT GCExtendedGamepadSnapShotDataV100
 */
class GCExtendedGamepadSnapShotDataV100 {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_SHORT.withByteAlignment(2).withName("version"),
            ValueLayout.JAVA_SHORT.withByteAlignment(2).withName("size"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("dpadX"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("dpadY"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("buttonA"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("buttonB"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("buttonX"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("buttonY"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("leftShoulder"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("rightShoulder"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("leftThumbstickX"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("leftThumbstickY"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("rightThumbstickX"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("rightThumbstickY"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("leftTrigger"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("rightTrigger")
        ).withByteAlignment(4L).withName("GCExtendedGamepadSnapShotDataV100")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Short =
        version_VH.get(segment, 0L) as Short

    fun version(segment: MemorySegment, value: Short) =
        version_VH.set(segment, 0L, value)

    val size_VH: VarHandle = layout.varHandle(groupElement("size"))

    @Suppress("UNCHECKED_CAST")
    fun size(segment: MemorySegment): Short =
        size_VH.get(segment, 0L) as Short

    fun size(segment: MemorySegment, value: Short) =
        size_VH.set(segment, 0L, value)

    val dpadX_VH: VarHandle = layout.varHandle(groupElement("dpadX"))

    @Suppress("UNCHECKED_CAST")
    fun dpadX(segment: MemorySegment): Float =
        dpadX_VH.get(segment, 0L) as Float

    fun dpadX(segment: MemorySegment, value: Float) =
        dpadX_VH.set(segment, 0L, value)

    val dpadY_VH: VarHandle = layout.varHandle(groupElement("dpadY"))

    @Suppress("UNCHECKED_CAST")
    fun dpadY(segment: MemorySegment): Float =
        dpadY_VH.get(segment, 0L) as Float

    fun dpadY(segment: MemorySegment, value: Float) =
        dpadY_VH.set(segment, 0L, value)

    val buttonA_VH: VarHandle = layout.varHandle(groupElement("buttonA"))

    @Suppress("UNCHECKED_CAST")
    fun buttonA(segment: MemorySegment): Float =
        buttonA_VH.get(segment, 0L) as Float

    fun buttonA(segment: MemorySegment, value: Float) =
        buttonA_VH.set(segment, 0L, value)

    val buttonB_VH: VarHandle = layout.varHandle(groupElement("buttonB"))

    @Suppress("UNCHECKED_CAST")
    fun buttonB(segment: MemorySegment): Float =
        buttonB_VH.get(segment, 0L) as Float

    fun buttonB(segment: MemorySegment, value: Float) =
        buttonB_VH.set(segment, 0L, value)

    val buttonX_VH: VarHandle = layout.varHandle(groupElement("buttonX"))

    @Suppress("UNCHECKED_CAST")
    fun buttonX(segment: MemorySegment): Float =
        buttonX_VH.get(segment, 0L) as Float

    fun buttonX(segment: MemorySegment, value: Float) =
        buttonX_VH.set(segment, 0L, value)

    val buttonY_VH: VarHandle = layout.varHandle(groupElement("buttonY"))

    @Suppress("UNCHECKED_CAST")
    fun buttonY(segment: MemorySegment): Float =
        buttonY_VH.get(segment, 0L) as Float

    fun buttonY(segment: MemorySegment, value: Float) =
        buttonY_VH.set(segment, 0L, value)

    val leftShoulder_VH: VarHandle = layout.varHandle(groupElement("leftShoulder"))

    @Suppress("UNCHECKED_CAST")
    fun leftShoulder(segment: MemorySegment): Float =
        leftShoulder_VH.get(segment, 0L) as Float

    fun leftShoulder(segment: MemorySegment, value: Float) =
        leftShoulder_VH.set(segment, 0L, value)

    val rightShoulder_VH: VarHandle = layout.varHandle(groupElement("rightShoulder"))

    @Suppress("UNCHECKED_CAST")
    fun rightShoulder(segment: MemorySegment): Float =
        rightShoulder_VH.get(segment, 0L) as Float

    fun rightShoulder(segment: MemorySegment, value: Float) =
        rightShoulder_VH.set(segment, 0L, value)

    val leftThumbstickX_VH: VarHandle = layout.varHandle(groupElement("leftThumbstickX"))

    @Suppress("UNCHECKED_CAST")
    fun leftThumbstickX(segment: MemorySegment): Float =
        leftThumbstickX_VH.get(segment, 0L) as Float

    fun leftThumbstickX(segment: MemorySegment, value: Float) =
        leftThumbstickX_VH.set(segment, 0L, value)

    val leftThumbstickY_VH: VarHandle = layout.varHandle(groupElement("leftThumbstickY"))

    @Suppress("UNCHECKED_CAST")
    fun leftThumbstickY(segment: MemorySegment): Float =
        leftThumbstickY_VH.get(segment, 0L) as Float

    fun leftThumbstickY(segment: MemorySegment, value: Float) =
        leftThumbstickY_VH.set(segment, 0L, value)

    val rightThumbstickX_VH: VarHandle = layout.varHandle(groupElement("rightThumbstickX"))

    @Suppress("UNCHECKED_CAST")
    fun rightThumbstickX(segment: MemorySegment): Float =
        rightThumbstickX_VH.get(segment, 0L) as Float

    fun rightThumbstickX(segment: MemorySegment, value: Float) =
        rightThumbstickX_VH.set(segment, 0L, value)

    val rightThumbstickY_VH: VarHandle = layout.varHandle(groupElement("rightThumbstickY"))

    @Suppress("UNCHECKED_CAST")
    fun rightThumbstickY(segment: MemorySegment): Float =
        rightThumbstickY_VH.get(segment, 0L) as Float

    fun rightThumbstickY(segment: MemorySegment, value: Float) =
        rightThumbstickY_VH.set(segment, 0L, value)

    val leftTrigger_VH: VarHandle = layout.varHandle(groupElement("leftTrigger"))

    @Suppress("UNCHECKED_CAST")
    fun leftTrigger(segment: MemorySegment): Float =
        leftTrigger_VH.get(segment, 0L) as Float

    fun leftTrigger(segment: MemorySegment, value: Float) =
        leftTrigger_VH.set(segment, 0L, value)

    val rightTrigger_VH: VarHandle = layout.varHandle(groupElement("rightTrigger"))

    @Suppress("UNCHECKED_CAST")
    fun rightTrigger(segment: MemorySegment): Float =
        rightTrigger_VH.get(segment, 0L) as Float

    fun rightTrigger(segment: MemorySegment, value: Float) =
        rightTrigger_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef Long GCKeyCode;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
typealias GCKeyCode = Long

/**
 * {@snippet lang=c : typedef (Void)* GCKeyboardValueChangedHandler;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
typealias GCKeyboardValueChangedHandler = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* GCMouseMoved;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
typealias GCMouseMoved = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* GCMicroGamepadValueChangedHandler;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
typealias GCMicroGamepadValueChangedHandler = MemorySegment

/**
 * {@snippet lang=c : STRUCT GCMicroGamepadSnapshotData
 */
class GCMicroGamepadSnapshotData {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_SHORT.withByteAlignment(1).withName("version"),
            ValueLayout.JAVA_SHORT.withByteAlignment(1).withName("size"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("dpadX"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("dpadY"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("buttonA"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("buttonX")
        ).withByteAlignment(1L).withName("GCMicroGamepadSnapshotData")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Short =
        version_VH.get(segment, 0L) as Short

    fun version(segment: MemorySegment, value: Short) =
        version_VH.set(segment, 0L, value)

    val size_VH: VarHandle = layout.varHandle(groupElement("size"))

    @Suppress("UNCHECKED_CAST")
    fun size(segment: MemorySegment): Short =
        size_VH.get(segment, 0L) as Short

    fun size(segment: MemorySegment, value: Short) =
        size_VH.set(segment, 0L, value)

    val dpadX_VH: VarHandle = layout.varHandle(groupElement("dpadX"))

    @Suppress("UNCHECKED_CAST")
    fun dpadX(segment: MemorySegment): Float =
        dpadX_VH.get(segment, 0L) as Float

    fun dpadX(segment: MemorySegment, value: Float) =
        dpadX_VH.set(segment, 0L, value)

    val dpadY_VH: VarHandle = layout.varHandle(groupElement("dpadY"))

    @Suppress("UNCHECKED_CAST")
    fun dpadY(segment: MemorySegment): Float =
        dpadY_VH.get(segment, 0L) as Float

    fun dpadY(segment: MemorySegment, value: Float) =
        dpadY_VH.set(segment, 0L, value)

    val buttonA_VH: VarHandle = layout.varHandle(groupElement("buttonA"))

    @Suppress("UNCHECKED_CAST")
    fun buttonA(segment: MemorySegment): Float =
        buttonA_VH.get(segment, 0L) as Float

    fun buttonA(segment: MemorySegment, value: Float) =
        buttonA_VH.set(segment, 0L, value)

    val buttonX_VH: VarHandle = layout.varHandle(groupElement("buttonX"))

    @Suppress("UNCHECKED_CAST")
    fun buttonX(segment: MemorySegment): Float =
        buttonX_VH.get(segment, 0L) as Float

    fun buttonX(segment: MemorySegment, value: Float) =
        buttonX_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT GCMicroGamepadSnapShotDataV100
 */
class GCMicroGamepadSnapShotDataV100 {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_SHORT.withByteAlignment(1).withName("version"),
            ValueLayout.JAVA_SHORT.withByteAlignment(1).withName("size"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("dpadX"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("dpadY"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("buttonA"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(1).withName("buttonX")
        ).withByteAlignment(1L).withName("GCMicroGamepadSnapShotDataV100")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val version_VH: VarHandle = layout.varHandle(groupElement("version"))

    @Suppress("UNCHECKED_CAST")
    fun version(segment: MemorySegment): Short =
        version_VH.get(segment, 0L) as Short

    fun version(segment: MemorySegment, value: Short) =
        version_VH.set(segment, 0L, value)

    val size_VH: VarHandle = layout.varHandle(groupElement("size"))

    @Suppress("UNCHECKED_CAST")
    fun size(segment: MemorySegment): Short =
        size_VH.get(segment, 0L) as Short

    fun size(segment: MemorySegment, value: Short) =
        size_VH.set(segment, 0L, value)

    val dpadX_VH: VarHandle = layout.varHandle(groupElement("dpadX"))

    @Suppress("UNCHECKED_CAST")
    fun dpadX(segment: MemorySegment): Float =
        dpadX_VH.get(segment, 0L) as Float

    fun dpadX(segment: MemorySegment, value: Float) =
        dpadX_VH.set(segment, 0L, value)

    val dpadY_VH: VarHandle = layout.varHandle(groupElement("dpadY"))

    @Suppress("UNCHECKED_CAST")
    fun dpadY(segment: MemorySegment): Float =
        dpadY_VH.get(segment, 0L) as Float

    fun dpadY(segment: MemorySegment, value: Float) =
        dpadY_VH.set(segment, 0L, value)

    val buttonA_VH: VarHandle = layout.varHandle(groupElement("buttonA"))

    @Suppress("UNCHECKED_CAST")
    fun buttonA(segment: MemorySegment): Float =
        buttonA_VH.get(segment, 0L) as Float

    fun buttonA(segment: MemorySegment, value: Float) =
        buttonA_VH.set(segment, 0L, value)

    val buttonX_VH: VarHandle = layout.varHandle(groupElement("buttonX"))

    @Suppress("UNCHECKED_CAST")
    fun buttonX(segment: MemorySegment): Float =
        buttonX_VH.get(segment, 0L) as Float

    fun buttonX(segment: MemorySegment, value: Float) =
        buttonX_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IOMessage;}
 */
typealias IOMessage = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IOHIDElementCookie;}
 */
typealias IOHIDElementCookie = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IOHIDElementFlags;}
 */
typealias IOHIDElementFlags = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IOHIDValueScaleType;}
 */
typealias IOHIDValueScaleType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IOHIDValueOptions;}
 */
typealias IOHIDValueOptions = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IOHIDOptionsType;}
 */
typealias IOHIDOptionsType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IOHIDQueueOptionsType;}
 */
typealias IOHIDQueueOptionsType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IOHIDStandardType;}
 */
typealias IOHIDStandardType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int IOHIDKeyboardPhysicalLayoutType;}
 */
typealias IOHIDKeyboardPhysicalLayoutType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Char IOHIDAccelerationAlgorithmType;}
 */
typealias IOHIDAccelerationAlgorithmType = Byte

/**
 * {@snippet lang=c : STRUCT __IOHIDDevice
 */
class _IOHIDDevicePointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef (Declared(__IOHIDDevice))* IOHIDDeviceRef;}
 */
typealias IOHIDDeviceRef = _IOHIDDevicePointer

/**
 * {@snippet lang=c : typedef (Void)* GCControllerHomeButtonSettingsDidChangeHandler;}
 */
typealias GCControllerHomeButtonSettingsDidChangeHandler = MemorySegment

/**
 * {@snippet lang=c : typedef Int HRESULT;}
 */
typealias HRESULT = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int ULONG;}
 */
typealias ULONG = Int

/**
 * {@snippet lang=c : typedef (Void)* LPVOID;}
 */
typealias LPVOID = MemorySegment

/**
 * {@snippet lang=c : typedef Declared(CFUUIDBytes) REFIID;}
 */
typealias REFIID = MemorySegment

/**
 * {@snippet lang=c : STRUCT IUnknownVTbl
 */
class IUnknownVTbl {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.ADDRESS.withByteAlignment(8).withName("_reserved"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("QueryInterface"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("AddRef"),
            ValueLayout.ADDRESS.withByteAlignment(8).withName("Release")
        ).withByteAlignment(8L).withName("IUnknownVTbl")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val _reserved_VH: VarHandle = layout.varHandle(groupElement("_reserved"))

    @Suppress("UNCHECKED_CAST")
    fun _reserved(segment: MemorySegment): MemorySegment =
        _reserved_VH.get(segment, 0L) as MemorySegment

    fun _reserved(segment: MemorySegment, value: MemorySegment) =
        _reserved_VH.set(segment, 0L, value)

    val QueryInterface_VH: VarHandle = layout.varHandle(groupElement("QueryInterface"))

    @Suppress("UNCHECKED_CAST")
    fun QueryInterface(segment: MemorySegment): MemorySegment =
        QueryInterface_VH.get(segment, 0L) as MemorySegment

    fun QueryInterface(segment: MemorySegment, value: MemorySegment) =
        QueryInterface_VH.set(segment, 0L, value)

    val AddRef_VH: VarHandle = layout.varHandle(groupElement("AddRef"))

    @Suppress("UNCHECKED_CAST")
    fun AddRef(segment: MemorySegment): MemorySegment =
        AddRef_VH.get(segment, 0L) as MemorySegment

    fun AddRef(segment: MemorySegment, value: MemorySegment) =
        AddRef_VH.set(segment, 0L, value)

    val Release_VH: VarHandle = layout.varHandle(groupElement("Release"))

    @Suppress("UNCHECKED_CAST")
    fun Release(segment: MemorySegment): MemorySegment =
        Release_VH.get(segment, 0L) as MemorySegment

    fun Release(segment: MemorySegment, value: MemorySegment) =
        Release_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT MTLOrigin
 */
class MTLOrigin internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8L).withName("x"),
            ValueLayout.JAVA_LONG.withByteAlignment(8L).withName("y"),
            ValueLayout.JAVA_LONG.withByteAlignment(8L).withName("z")
        ).withByteAlignment(8L).withName("MTLOrigin")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MTLOrigin =
            MTLOrigin(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MTLOriginPointer =
            MTLOriginPointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): MTLOrigin =
            MTLOrigin(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): MTLOrigin =
            MTLOrigin(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): MTLOriginPointer =
            MTLOriginPointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(x: Long, y: Long, z: Long) : this(Arena.ofAuto().allocate(layout)) {
        x(x)
        y(y)
        z(z)
    }

    private val x_VH: VarHandle = layout.varHandle(groupElement("x"))

    fun x(): Long = x_VH.get(segment, 0L) as Long

    fun x(value: Long) =
        x_VH.set(segment, 0L, value)

    var x: Long
        get() = x()
        set(value) = x(value)

    private val y_VH: VarHandle = layout.varHandle(groupElement("y"))

    fun y(): Long = y_VH.get(segment, 0L) as Long

    fun y(value: Long) =
        y_VH.set(segment, 0L, value)

    var y: Long
        get() = y()
        set(value) = y(value)

    private val z_VH: VarHandle = layout.varHandle(groupElement("z"))

    fun z(): Long = z_VH.get(segment, 0L) as Long

    fun z(value: Long) =
        z_VH.set(segment, 0L, value)

    var z: Long
        get() = z()
        set(value) = z(value)
} // End class

class MTLOriginPointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): MTLOrigin {
        val offset = MTLOrigin.byteSize * index
        val bytes = MTLOrigin.byteSize * (index + 1L)
        return MTLOrigin(segment.reinterpret(bytes).asSlice(offset, MTLOrigin.byteSize))
    }
}

/**
 * {@snippet lang=c : STRUCT MTLSize
 */
class MTLSize internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8L).withName("width"),
            ValueLayout.JAVA_LONG.withByteAlignment(8L).withName("height"),
            ValueLayout.JAVA_LONG.withByteAlignment(8L).withName("depth")
        ).withByteAlignment(8L).withName("MTLSize")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MTLSize =
            MTLSize(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MTLSizePointer =
            MTLSizePointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): MTLSize =
            MTLSize(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): MTLSize =
            MTLSize(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): MTLSizePointer =
            MTLSizePointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(width: Long, height: Long, depth: Long) : this(Arena.ofAuto().allocate(layout)) {
        width(width)
        height(height)
        depth(depth)
    }

    private val width_VH: VarHandle = layout.varHandle(groupElement("width"))

    fun width(): Long = width_VH.get(segment, 0L) as Long

    fun width(value: Long) =
        width_VH.set(segment, 0L, value)

    var width: Long
        get() = width()
        set(value) = width(value)

    private val height_VH: VarHandle = layout.varHandle(groupElement("height"))

    fun height(): Long = height_VH.get(segment, 0L) as Long

    fun height(value: Long) =
        height_VH.set(segment, 0L, value)

    var height: Long
        get() = height()
        set(value) = height(value)

    private val depth_VH: VarHandle = layout.varHandle(groupElement("depth"))

    fun depth(): Long = depth_VH.get(segment, 0L) as Long

    fun depth(value: Long) =
        depth_VH.set(segment, 0L, value)

    var depth: Long
        get() = depth()
        set(value) = depth(value)
} // End class

class MTLSizePointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): MTLSize {
        val offset = MTLSize.byteSize * index
        val bytes = MTLSize.byteSize * (index + 1L)
        return MTLSize(segment.reinterpret(bytes).asSlice(offset, MTLSize.byteSize))
    }
}

/**
 * {@snippet lang=c : STRUCT MTLRegion
 */
class MTLRegion internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            MTLOrigin.layout.withByteAlignment(8L).withName("origin"),
            MTLSize.layout.withByteAlignment(8L).withName("size")
        ).withByteAlignment(8L).withName("MTLRegion")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MTLRegion =
            MTLRegion(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MTLRegionPointer =
            MTLRegionPointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): MTLRegion =
            MTLRegion(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): MTLRegion =
            MTLRegion(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): MTLRegionPointer =
            MTLRegionPointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(origin: MTLOrigin, size: MTLSize) : this(Arena.ofAuto().allocate(layout)) {
        origin(origin)
        size(size)
    }

    fun origin(): MTLOrigin =
        MTLOrigin(segment.asSlice(layout.byteOffset(groupElement("origin")), MTLOrigin.byteSize))

    fun origin(value: MTLOrigin) =
        MemorySegment.copy(value.segment, 0L, segment, layout.byteOffset(groupElement("origin")), MTLOrigin.byteSize)

    var origin: MTLOrigin
        get() = origin()
        set(value) = origin(value)

    fun size(): MTLSize =
        MTLSize(segment.asSlice(layout.byteOffset(groupElement("size")), MTLSize.byteSize))

    fun size(value: MTLSize) =
        MemorySegment.copy(value.segment, 0L, segment, layout.byteOffset(groupElement("size")), MTLSize.byteSize)

    var size: MTLSize
        get() = size()
        set(value) = size(value)
} // End class

class MTLRegionPointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): MTLRegion {
        val offset = MTLRegion.byteSize * index
        val bytes = MTLRegion.byteSize * (index + 1L)
        return MTLRegion(segment.reinterpret(bytes).asSlice(offset, MTLRegion.byteSize))
    }
}

/**
 * {@snippet lang=c : STRUCT MTLSamplePosition
 */
class MTLSamplePosition internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_FLOAT.withByteAlignment(4L).withName("x"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4L).withName("y")
        ).withByteAlignment(4L).withName("MTLSamplePosition")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MTLSamplePosition =
            MTLSamplePosition(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MTLSamplePositionPointer =
            MTLSamplePositionPointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): MTLSamplePosition =
            MTLSamplePosition(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): MTLSamplePosition =
            MTLSamplePosition(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): MTLSamplePositionPointer =
            MTLSamplePositionPointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(x: Float, y: Float) : this(Arena.ofAuto().allocate(layout)) {
        x(x)
        y(y)
    }

    private val x_VH: VarHandle = layout.varHandle(groupElement("x"))

    fun x(): Float = x_VH.get(segment, 0L) as Float

    fun x(value: Float) =
        x_VH.set(segment, 0L, value)

    var x: Float
        get() = x()
        set(value) = x(value)

    private val y_VH: VarHandle = layout.varHandle(groupElement("y"))

    fun y(): Float = y_VH.get(segment, 0L) as Float

    fun y(value: Float) =
        y_VH.set(segment, 0L, value)

    var y: Float
        get() = y()
        set(value) = y(value)
} // End class

class MTLSamplePositionPointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): MTLSamplePosition {
        val offset = MTLSamplePosition.byteSize * index
        val bytes = MTLSamplePosition.byteSize * (index + 1L)
        return MTLSamplePosition(segment.reinterpret(bytes).asSlice(offset, MTLSamplePosition.byteSize))
    }
}

/**
 * {@snippet lang=c : typedef Declared(MTLSamplePosition) MTLCoordinate2D;}
 */
typealias MTLCoordinate2D = MTLSamplePosition

typealias MTLCoordinate2DPointer = MTLSamplePositionPointer

/**
 * {@snippet lang=c : STRUCT MTLResourceID
 */
class MTLResourceID internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8L).withName("_impl")
        ).withByteAlignment(8L).withName("MTLResourceID")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MTLResourceID =
            MTLResourceID(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MTLResourceIDPointer =
            MTLResourceIDPointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): MTLResourceID =
            MTLResourceID(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): MTLResourceID =
            MTLResourceID(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): MTLResourceIDPointer =
            MTLResourceIDPointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(_impl: Long) : this(Arena.ofAuto().allocate(layout)) {
        _impl(_impl)
    }

    private val _impl_VH: VarHandle = layout.varHandle(groupElement("_impl"))

    fun _impl(): Long = _impl_VH.get(segment, 0L) as Long

    fun _impl(value: Long) =
        _impl_VH.set(segment, 0L, value)

    var _impl: Long
        get() = _impl()
        set(value) = _impl(value)
} // End class

class MTLResourceIDPointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): MTLResourceID {
        val offset = MTLResourceID.byteSize * index
        val bytes = MTLResourceID.byteSize * (index + 1L)
        return MTLResourceID(segment.reinterpret(bytes).asSlice(offset, MTLResourceID.byteSize))
    }
}

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong MTLGPUAddress;}
 */
typealias MTLGPUAddress = Long

/**
 * {@snippet lang=c : STRUCT MTLTextureSwizzleChannels
 */
class MTLTextureSwizzleChannels internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_BYTE.withByteAlignment(1L).withName("red"),
            ValueLayout.JAVA_BYTE.withByteAlignment(1L).withName("green"),
            ValueLayout.JAVA_BYTE.withByteAlignment(1L).withName("blue"),
            ValueLayout.JAVA_BYTE.withByteAlignment(1L).withName("alpha")
        ).withByteAlignment(1L).withName("MTLTextureSwizzleChannels")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MTLTextureSwizzleChannels =
            MTLTextureSwizzleChannels(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MTLTextureSwizzleChannelsPointer =
            MTLTextureSwizzleChannelsPointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): MTLTextureSwizzleChannels =
            MTLTextureSwizzleChannels(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): MTLTextureSwizzleChannels =
            MTLTextureSwizzleChannels(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): MTLTextureSwizzleChannelsPointer =
            MTLTextureSwizzleChannelsPointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(red: MTLTextureSwizzle, green: MTLTextureSwizzle, blue: MTLTextureSwizzle, alpha: MTLTextureSwizzle) : this(Arena.ofAuto().allocate(layout)) {
        red(red)
        green(green)
        blue(blue)
        alpha(alpha)
    }

    private val red_VH: VarHandle = layout.varHandle(groupElement("red"))

    fun red(): MTLTextureSwizzle = MTLTextureSwizzle(java.lang.Byte.toUnsignedInt(red_VH.get(segment, 0L) as Byte).toLong())

    fun red(value: MTLTextureSwizzle) =
        red_VH.set(segment, 0L, value.rawValue.toByte())

    var red: MTLTextureSwizzle
        get() = red()
        set(value) = red(value)

    private val green_VH: VarHandle = layout.varHandle(groupElement("green"))

    fun green(): MTLTextureSwizzle = MTLTextureSwizzle(java.lang.Byte.toUnsignedInt(green_VH.get(segment, 0L) as Byte).toLong())

    fun green(value: MTLTextureSwizzle) =
        green_VH.set(segment, 0L, value.rawValue.toByte())

    var green: MTLTextureSwizzle
        get() = green()
        set(value) = green(value)

    private val blue_VH: VarHandle = layout.varHandle(groupElement("blue"))

    fun blue(): MTLTextureSwizzle = MTLTextureSwizzle(java.lang.Byte.toUnsignedInt(blue_VH.get(segment, 0L) as Byte).toLong())

    fun blue(value: MTLTextureSwizzle) =
        blue_VH.set(segment, 0L, value.rawValue.toByte())

    var blue: MTLTextureSwizzle
        get() = blue()
        set(value) = blue(value)

    private val alpha_VH: VarHandle = layout.varHandle(groupElement("alpha"))

    fun alpha(): MTLTextureSwizzle = MTLTextureSwizzle(java.lang.Byte.toUnsignedInt(alpha_VH.get(segment, 0L) as Byte).toLong())

    fun alpha(value: MTLTextureSwizzle) =
        alpha_VH.set(segment, 0L, value.rawValue.toByte())

    var alpha: MTLTextureSwizzle
        get() = alpha()
        set(value) = alpha(value)
} // End class

class MTLTextureSwizzleChannelsPointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): MTLTextureSwizzleChannels {
        val offset = MTLTextureSwizzleChannels.byteSize * index
        val bytes = MTLTextureSwizzleChannels.byteSize * (index + 1L)
        return MTLTextureSwizzleChannels(segment.reinterpret(bytes).asSlice(offset, MTLTextureSwizzleChannels.byteSize))
    }
}

/**
 * {@snippet lang=c : typedef Declared(MTLBindingAccess) MTLArgumentAccess;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 17, deprecatedMinor = 0, deprecatedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1, deprecated = true, deprecatedMajor = 14, deprecatedMinor = 0, deprecatedSubminor = -1)
typealias MTLArgumentAccess = MTLBindingAccess

/**
 * {@snippet lang=c : typedef (Void)* MTLAutoreleasedRenderPipelineReflection;}
 */
typealias MTLAutoreleasedRenderPipelineReflection = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* MTLAutoreleasedComputePipelineReflection;}
 */
typealias MTLAutoreleasedComputePipelineReflection = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* MTLNewLibraryCompletionHandler;}
 */
typealias MTLNewLibraryCompletionHandler = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* MTLNewRenderPipelineStateCompletionHandler;}
 */
typealias MTLNewRenderPipelineStateCompletionHandler = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* MTLNewRenderPipelineStateWithReflectionCompletionHandler;}
 */
typealias MTLNewRenderPipelineStateWithReflectionCompletionHandler = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* MTLNewComputePipelineStateCompletionHandler;}
 */
typealias MTLNewComputePipelineStateCompletionHandler = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* MTLNewComputePipelineStateWithReflectionCompletionHandler;}
 */
typealias MTLNewComputePipelineStateWithReflectionCompletionHandler = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* MTLNewDynamicLibraryCompletionHandler;}
 */
typealias MTLNewDynamicLibraryCompletionHandler = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* MTLAutoreleasedArgument;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 16, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use MTLBinding and cast to specific Binding (MTLTextureBinding, MTLBufferBinding, .etc) instead")
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1, deprecated = true, deprecatedMajor = 13, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use MTLBinding and cast to specific Binding (MTLTextureBinding, MTLBufferBinding, .etc) instead")
typealias MTLAutoreleasedArgument = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* MTLCommonCounter;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
typealias MTLCommonCounter = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* MTLCommonCounterSet;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
typealias MTLCommonCounterSet = MemorySegment

/**
 * {@snippet lang=c : STRUCT MTLCounterResultTimestamp
 */
class MTLCounterResultTimestamp {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("timestamp")
        ).withByteAlignment(8L).withName("MTLCounterResultTimestamp")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val timestamp_VH: VarHandle = layout.varHandle(groupElement("timestamp"))

    @Suppress("UNCHECKED_CAST")
    fun timestamp(segment: MemorySegment): Long =
        timestamp_VH.get(segment, 0L) as Long

    fun timestamp(segment: MemorySegment, value: Long) =
        timestamp_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT MTLCounterResultStageUtilization
 */
class MTLCounterResultStageUtilization {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("totalCycles"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("vertexCycles"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("tessellationCycles"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("postTessellationVertexCycles"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("fragmentCycles"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("renderTargetCycles")
        ).withByteAlignment(8L).withName("MTLCounterResultStageUtilization")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val totalCycles_VH: VarHandle = layout.varHandle(groupElement("totalCycles"))

    @Suppress("UNCHECKED_CAST")
    fun totalCycles(segment: MemorySegment): Long =
        totalCycles_VH.get(segment, 0L) as Long

    fun totalCycles(segment: MemorySegment, value: Long) =
        totalCycles_VH.set(segment, 0L, value)

    val vertexCycles_VH: VarHandle = layout.varHandle(groupElement("vertexCycles"))

    @Suppress("UNCHECKED_CAST")
    fun vertexCycles(segment: MemorySegment): Long =
        vertexCycles_VH.get(segment, 0L) as Long

    fun vertexCycles(segment: MemorySegment, value: Long) =
        vertexCycles_VH.set(segment, 0L, value)

    val tessellationCycles_VH: VarHandle = layout.varHandle(groupElement("tessellationCycles"))

    @Suppress("UNCHECKED_CAST")
    fun tessellationCycles(segment: MemorySegment): Long =
        tessellationCycles_VH.get(segment, 0L) as Long

    fun tessellationCycles(segment: MemorySegment, value: Long) =
        tessellationCycles_VH.set(segment, 0L, value)

    val postTessellationVertexCycles_VH: VarHandle = layout.varHandle(groupElement("postTessellationVertexCycles"))

    @Suppress("UNCHECKED_CAST")
    fun postTessellationVertexCycles(segment: MemorySegment): Long =
        postTessellationVertexCycles_VH.get(segment, 0L) as Long

    fun postTessellationVertexCycles(segment: MemorySegment, value: Long) =
        postTessellationVertexCycles_VH.set(segment, 0L, value)

    val fragmentCycles_VH: VarHandle = layout.varHandle(groupElement("fragmentCycles"))

    @Suppress("UNCHECKED_CAST")
    fun fragmentCycles(segment: MemorySegment): Long =
        fragmentCycles_VH.get(segment, 0L) as Long

    fun fragmentCycles(segment: MemorySegment, value: Long) =
        fragmentCycles_VH.set(segment, 0L, value)

    val renderTargetCycles_VH: VarHandle = layout.varHandle(groupElement("renderTargetCycles"))

    @Suppress("UNCHECKED_CAST")
    fun renderTargetCycles(segment: MemorySegment): Long =
        renderTargetCycles_VH.get(segment, 0L) as Long

    fun renderTargetCycles(segment: MemorySegment, value: Long) =
        renderTargetCycles_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT MTLCounterResultStatistic
 */
class MTLCounterResultStatistic {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("tessellationInputPatches"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("vertexInvocations"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("postTessellationVertexInvocations"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("clipperInvocations"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("clipperPrimitivesOut"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("fragmentInvocations"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("fragmentsPassed"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("computeKernelInvocations")
        ).withByteAlignment(8L).withName("MTLCounterResultStatistic")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val tessellationInputPatches_VH: VarHandle = layout.varHandle(groupElement("tessellationInputPatches"))

    @Suppress("UNCHECKED_CAST")
    fun tessellationInputPatches(segment: MemorySegment): Long =
        tessellationInputPatches_VH.get(segment, 0L) as Long

    fun tessellationInputPatches(segment: MemorySegment, value: Long) =
        tessellationInputPatches_VH.set(segment, 0L, value)

    val vertexInvocations_VH: VarHandle = layout.varHandle(groupElement("vertexInvocations"))

    @Suppress("UNCHECKED_CAST")
    fun vertexInvocations(segment: MemorySegment): Long =
        vertexInvocations_VH.get(segment, 0L) as Long

    fun vertexInvocations(segment: MemorySegment, value: Long) =
        vertexInvocations_VH.set(segment, 0L, value)

    val postTessellationVertexInvocations_VH: VarHandle = layout.varHandle(groupElement("postTessellationVertexInvocations"))

    @Suppress("UNCHECKED_CAST")
    fun postTessellationVertexInvocations(segment: MemorySegment): Long =
        postTessellationVertexInvocations_VH.get(segment, 0L) as Long

    fun postTessellationVertexInvocations(segment: MemorySegment, value: Long) =
        postTessellationVertexInvocations_VH.set(segment, 0L, value)

    val clipperInvocations_VH: VarHandle = layout.varHandle(groupElement("clipperInvocations"))

    @Suppress("UNCHECKED_CAST")
    fun clipperInvocations(segment: MemorySegment): Long =
        clipperInvocations_VH.get(segment, 0L) as Long

    fun clipperInvocations(segment: MemorySegment, value: Long) =
        clipperInvocations_VH.set(segment, 0L, value)

    val clipperPrimitivesOut_VH: VarHandle = layout.varHandle(groupElement("clipperPrimitivesOut"))

    @Suppress("UNCHECKED_CAST")
    fun clipperPrimitivesOut(segment: MemorySegment): Long =
        clipperPrimitivesOut_VH.get(segment, 0L) as Long

    fun clipperPrimitivesOut(segment: MemorySegment, value: Long) =
        clipperPrimitivesOut_VH.set(segment, 0L, value)

    val fragmentInvocations_VH: VarHandle = layout.varHandle(groupElement("fragmentInvocations"))

    @Suppress("UNCHECKED_CAST")
    fun fragmentInvocations(segment: MemorySegment): Long =
        fragmentInvocations_VH.get(segment, 0L) as Long

    fun fragmentInvocations(segment: MemorySegment, value: Long) =
        fragmentInvocations_VH.set(segment, 0L, value)

    val fragmentsPassed_VH: VarHandle = layout.varHandle(groupElement("fragmentsPassed"))

    @Suppress("UNCHECKED_CAST")
    fun fragmentsPassed(segment: MemorySegment): Long =
        fragmentsPassed_VH.get(segment, 0L) as Long

    fun fragmentsPassed(segment: MemorySegment, value: Long) =
        fragmentsPassed_VH.set(segment, 0L, value)

    val computeKernelInvocations_VH: VarHandle = layout.varHandle(groupElement("computeKernelInvocations"))

    @Suppress("UNCHECKED_CAST")
    fun computeKernelInvocations(segment: MemorySegment): Long =
        computeKernelInvocations_VH.get(segment, 0L) as Long

    fun computeKernelInvocations(segment: MemorySegment, value: Long) =
        computeKernelInvocations_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Void)* MTL4NewBinaryFunctionCompletionHandler;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
typealias MTL4NewBinaryFunctionCompletionHandler = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* MTL4NewMachineLearningPipelineStateCompletionHandler;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
typealias MTL4NewMachineLearningPipelineStateCompletionHandler = MemorySegment

/**
 * {@snippet lang=c : STRUCT MTL4TimestampHeapEntry
 */
class MTL4TimestampHeapEntry {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("timestamp")
        ).withByteAlignment(8L).withName("MTL4TimestampHeapEntry")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val timestamp_VH: VarHandle = layout.varHandle(groupElement("timestamp"))

    @Suppress("UNCHECKED_CAST")
    fun timestamp(segment: MemorySegment): Long =
        timestamp_VH.get(segment, 0L) as Long

    fun timestamp(segment: MemorySegment, value: Long) =
        timestamp_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* MTLDeviceNotificationName;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Device notifications are not applicable on Apple Silicon")
typealias MTLDeviceNotificationName = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* MTLDeviceNotificationHandler;}
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Device notifications are not applicable on Apple Silicon")
typealias MTLDeviceNotificationHandler = MemorySegment

/**
 * {@snippet lang=c : STRUCT MTLAccelerationStructureSizes
 */
class MTLAccelerationStructureSizes internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8L).withName("accelerationStructureSize"),
            ValueLayout.JAVA_LONG.withByteAlignment(8L).withName("buildScratchBufferSize"),
            ValueLayout.JAVA_LONG.withByteAlignment(8L).withName("refitScratchBufferSize")
        ).withByteAlignment(8L).withName("MTLAccelerationStructureSizes")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MTLAccelerationStructureSizes =
            MTLAccelerationStructureSizes(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MTLAccelerationStructureSizesPointer =
            MTLAccelerationStructureSizesPointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): MTLAccelerationStructureSizes =
            MTLAccelerationStructureSizes(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): MTLAccelerationStructureSizes =
            MTLAccelerationStructureSizes(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): MTLAccelerationStructureSizesPointer =
            MTLAccelerationStructureSizesPointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(accelerationStructureSize: Long, buildScratchBufferSize: Long, refitScratchBufferSize: Long) : this(Arena.ofAuto().allocate(layout)) {
        accelerationStructureSize(accelerationStructureSize)
        buildScratchBufferSize(buildScratchBufferSize)
        refitScratchBufferSize(refitScratchBufferSize)
    }

    private val accelerationStructureSize_VH: VarHandle = layout.varHandle(groupElement("accelerationStructureSize"))

    fun accelerationStructureSize(): Long = accelerationStructureSize_VH.get(segment, 0L) as Long

    fun accelerationStructureSize(value: Long) =
        accelerationStructureSize_VH.set(segment, 0L, value)

    var accelerationStructureSize: Long
        get() = accelerationStructureSize()
        set(value) = accelerationStructureSize(value)

    private val buildScratchBufferSize_VH: VarHandle = layout.varHandle(groupElement("buildScratchBufferSize"))

    fun buildScratchBufferSize(): Long = buildScratchBufferSize_VH.get(segment, 0L) as Long

    fun buildScratchBufferSize(value: Long) =
        buildScratchBufferSize_VH.set(segment, 0L, value)

    var buildScratchBufferSize: Long
        get() = buildScratchBufferSize()
        set(value) = buildScratchBufferSize(value)

    private val refitScratchBufferSize_VH: VarHandle = layout.varHandle(groupElement("refitScratchBufferSize"))

    fun refitScratchBufferSize(): Long = refitScratchBufferSize_VH.get(segment, 0L) as Long

    fun refitScratchBufferSize(value: Long) =
        refitScratchBufferSize_VH.set(segment, 0L, value)

    var refitScratchBufferSize: Long
        get() = refitScratchBufferSize()
        set(value) = refitScratchBufferSize(value)
} // End class

class MTLAccelerationStructureSizesPointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): MTLAccelerationStructureSizes {
        val offset = MTLAccelerationStructureSizes.byteSize * index
        val bytes = MTLAccelerationStructureSizes.byteSize * (index + 1L)
        return MTLAccelerationStructureSizes(segment.reinterpret(bytes).asSlice(offset, MTLAccelerationStructureSizes.byteSize))
    }
}

/**
 * {@snippet lang=c : STRUCT MTLSizeAndAlign
 */
class MTLSizeAndAlign internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8L).withName("size"),
            ValueLayout.JAVA_LONG.withByteAlignment(8L).withName("align")
        ).withByteAlignment(8L).withName("MTLSizeAndAlign")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MTLSizeAndAlign =
            MTLSizeAndAlign(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MTLSizeAndAlignPointer =
            MTLSizeAndAlignPointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): MTLSizeAndAlign =
            MTLSizeAndAlign(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): MTLSizeAndAlign =
            MTLSizeAndAlign(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): MTLSizeAndAlignPointer =
            MTLSizeAndAlignPointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(size: Long, align: Long) : this(Arena.ofAuto().allocate(layout)) {
        size(size)
        align(align)
    }

    private val size_VH: VarHandle = layout.varHandle(groupElement("size"))

    fun size(): Long = size_VH.get(segment, 0L) as Long

    fun size(value: Long) =
        size_VH.set(segment, 0L, value)

    var size: Long
        get() = size()
        set(value) = size(value)

    private val align_VH: VarHandle = layout.varHandle(groupElement("align"))

    fun align(): Long = align_VH.get(segment, 0L) as Long

    fun align(value: Long) =
        align_VH.set(segment, 0L, value)

    var align: Long
        get() = align()
        set(value) = align(value)
} // End class

class MTLSizeAndAlignPointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): MTLSizeAndAlign {
        val offset = MTLSizeAndAlign.byteSize * index
        val bytes = MTLSizeAndAlign.byteSize * (index + 1L)
        return MTLSizeAndAlign(segment.reinterpret(bytes).asSlice(offset, MTLSizeAndAlign.byteSize))
    }
}

/**
 * {@snippet lang=c : typedef UNSIGNED = LongLong MTLTimestamp;}
 */
typealias MTLTimestamp = Long

/**
 * {@snippet lang=c : STRUCT MTLMapIndirectArguments
 */
class MTLMapIndirectArguments {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("regionOriginX"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("regionOriginY"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("regionOriginZ"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("regionSizeWidth"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("regionSizeHeight"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("regionSizeDepth"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("mipMapLevel"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("sliceId")
        ).withByteAlignment(4L).withName("MTLMapIndirectArguments")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val regionOriginX_VH: VarHandle = layout.varHandle(groupElement("regionOriginX"))

    @Suppress("UNCHECKED_CAST")
    fun regionOriginX(segment: MemorySegment): Int =
        regionOriginX_VH.get(segment, 0L) as Int

    fun regionOriginX(segment: MemorySegment, value: Int) =
        regionOriginX_VH.set(segment, 0L, value)

    val regionOriginY_VH: VarHandle = layout.varHandle(groupElement("regionOriginY"))

    @Suppress("UNCHECKED_CAST")
    fun regionOriginY(segment: MemorySegment): Int =
        regionOriginY_VH.get(segment, 0L) as Int

    fun regionOriginY(segment: MemorySegment, value: Int) =
        regionOriginY_VH.set(segment, 0L, value)

    val regionOriginZ_VH: VarHandle = layout.varHandle(groupElement("regionOriginZ"))

    @Suppress("UNCHECKED_CAST")
    fun regionOriginZ(segment: MemorySegment): Int =
        regionOriginZ_VH.get(segment, 0L) as Int

    fun regionOriginZ(segment: MemorySegment, value: Int) =
        regionOriginZ_VH.set(segment, 0L, value)

    val regionSizeWidth_VH: VarHandle = layout.varHandle(groupElement("regionSizeWidth"))

    @Suppress("UNCHECKED_CAST")
    fun regionSizeWidth(segment: MemorySegment): Int =
        regionSizeWidth_VH.get(segment, 0L) as Int

    fun regionSizeWidth(segment: MemorySegment, value: Int) =
        regionSizeWidth_VH.set(segment, 0L, value)

    val regionSizeHeight_VH: VarHandle = layout.varHandle(groupElement("regionSizeHeight"))

    @Suppress("UNCHECKED_CAST")
    fun regionSizeHeight(segment: MemorySegment): Int =
        regionSizeHeight_VH.get(segment, 0L) as Int

    fun regionSizeHeight(segment: MemorySegment, value: Int) =
        regionSizeHeight_VH.set(segment, 0L, value)

    val regionSizeDepth_VH: VarHandle = layout.varHandle(groupElement("regionSizeDepth"))

    @Suppress("UNCHECKED_CAST")
    fun regionSizeDepth(segment: MemorySegment): Int =
        regionSizeDepth_VH.get(segment, 0L) as Int

    fun regionSizeDepth(segment: MemorySegment, value: Int) =
        regionSizeDepth_VH.set(segment, 0L, value)

    val mipMapLevel_VH: VarHandle = layout.varHandle(groupElement("mipMapLevel"))

    @Suppress("UNCHECKED_CAST")
    fun mipMapLevel(segment: MemorySegment): Int =
        mipMapLevel_VH.get(segment, 0L) as Int

    fun mipMapLevel(segment: MemorySegment, value: Int) =
        mipMapLevel_VH.set(segment, 0L, value)

    val sliceId_VH: VarHandle = layout.varHandle(groupElement("sliceId"))

    @Suppress("UNCHECKED_CAST")
    fun sliceId(segment: MemorySegment): Int =
        sliceId_VH.get(segment, 0L) as Int

    fun sliceId(segment: MemorySegment, value: Int) =
        sliceId_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT MTLClearColor
 */
class MTLClearColor internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("red"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("green"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("blue"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("alpha")
        ).withByteAlignment(8L).withName("MTLClearColor")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MTLClearColor =
            MTLClearColor(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MTLClearColorPointer =
            MTLClearColorPointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): MTLClearColor =
            MTLClearColor(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): MTLClearColor =
            MTLClearColor(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): MTLClearColorPointer =
            MTLClearColorPointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(red: Double, green: Double, blue: Double, alpha: Double) : this(Arena.ofAuto().allocate(layout)) {
        red(red)
        green(green)
        blue(blue)
        alpha(alpha)
    }

    private val red_VH: VarHandle = layout.varHandle(groupElement("red"))

    fun red(): Double = red_VH.get(segment, 0L) as Double

    fun red(value: Double) =
        red_VH.set(segment, 0L, value)

    var red: Double
        get() = red()
        set(value) = red(value)

    private val green_VH: VarHandle = layout.varHandle(groupElement("green"))

    fun green(): Double = green_VH.get(segment, 0L) as Double

    fun green(value: Double) =
        green_VH.set(segment, 0L, value)

    var green: Double
        get() = green()
        set(value) = green(value)

    private val blue_VH: VarHandle = layout.varHandle(groupElement("blue"))

    fun blue(): Double = blue_VH.get(segment, 0L) as Double

    fun blue(value: Double) =
        blue_VH.set(segment, 0L, value)

    var blue: Double
        get() = blue()
        set(value) = blue(value)

    private val alpha_VH: VarHandle = layout.varHandle(groupElement("alpha"))

    fun alpha(): Double = alpha_VH.get(segment, 0L) as Double

    fun alpha(value: Double) =
        alpha_VH.set(segment, 0L, value)

    var alpha: Double
        get() = alpha()
        set(value) = alpha(value)
} // End class

class MTLClearColorPointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): MTLClearColor {
        val offset = MTLClearColor.byteSize * index
        val bytes = MTLClearColor.byteSize * (index + 1L)
        return MTLClearColor(segment.reinterpret(bytes).asSlice(offset, MTLClearColor.byteSize))
    }
}

/**
 * {@snippet lang=c : typedef (Void)* MTLCommandBufferHandler;}
 */
typealias MTLCommandBufferHandler = MemorySegment

/**
 * {@snippet lang=c : STRUCT MTLDispatchThreadgroupsIndirectArguments
 */
class MTLDispatchThreadgroupsIndirectArguments {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            MemoryLayout.sequenceLayout(3, ValueLayout.JAVA_INT.withByteAlignment(4)).withByteAlignment(4).withName("threadgroupsPerGrid")
        ).withByteAlignment(4L).withName("MTLDispatchThreadgroupsIndirectArguments")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    fun threadgroupsPerGrid(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("threadgroupsPerGrid")), layout.select(groupElement("threadgroupsPerGrid")).byteSize())
} // End class

/**
 * {@snippet lang=c : STRUCT MTLDispatchThreadsIndirectArguments
 */
class MTLDispatchThreadsIndirectArguments {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            MemoryLayout.sequenceLayout(3, ValueLayout.JAVA_INT.withByteAlignment(4)).withByteAlignment(4).withName("threadsPerGrid"),
            MemoryLayout.sequenceLayout(3, ValueLayout.JAVA_INT.withByteAlignment(4)).withByteAlignment(4).withName("threadsPerThreadgroup")
        ).withByteAlignment(4L).withName("MTLDispatchThreadsIndirectArguments")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    fun threadsPerGrid(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("threadsPerGrid")), layout.select(groupElement("threadsPerGrid")).byteSize())

    fun threadsPerThreadgroup(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("threadsPerThreadgroup")), layout.select(groupElement("threadsPerThreadgroup")).byteSize())
} // End class

/**
 * {@snippet lang=c : STRUCT MTLStageInRegionIndirectArguments
 */
class MTLStageInRegionIndirectArguments {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            MemoryLayout.sequenceLayout(3, ValueLayout.JAVA_INT.withByteAlignment(4)).withByteAlignment(4).withName("stageInOrigin"),
            MemoryLayout.sequenceLayout(3, ValueLayout.JAVA_INT.withByteAlignment(4)).withByteAlignment(4).withName("stageInSize")
        ).withByteAlignment(4L).withName("MTLStageInRegionIndirectArguments")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    fun stageInOrigin(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("stageInOrigin")), layout.select(groupElement("stageInOrigin")).byteSize())

    fun stageInSize(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("stageInSize")), layout.select(groupElement("stageInSize")).byteSize())
} // End class

/**
 * {@snippet lang=c : typedef Long NSDeviceCertification;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
typealias NSDeviceCertification = Long

/**
 * {@snippet lang=c : typedef Long NSProcessPerformanceProfile;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
typealias NSProcessPerformanceProfile = Long

/**
 * {@snippet lang=c : typedef (Void)* MTLDrawablePresentedHandler;}
 */
typealias MTLDrawablePresentedHandler = MemorySegment

/**
 * {@snippet lang=c : STRUCT MTLScissorRect
 */
class MTLScissorRect internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8L).withName("x"),
            ValueLayout.JAVA_LONG.withByteAlignment(8L).withName("y"),
            ValueLayout.JAVA_LONG.withByteAlignment(8L).withName("width"),
            ValueLayout.JAVA_LONG.withByteAlignment(8L).withName("height")
        ).withByteAlignment(8L).withName("MTLScissorRect")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MTLScissorRect =
            MTLScissorRect(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MTLScissorRectPointer =
            MTLScissorRectPointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): MTLScissorRect =
            MTLScissorRect(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): MTLScissorRect =
            MTLScissorRect(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): MTLScissorRectPointer =
            MTLScissorRectPointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(x: Long, y: Long, width: Long, height: Long) : this(Arena.ofAuto().allocate(layout)) {
        x(x)
        y(y)
        width(width)
        height(height)
    }

    private val x_VH: VarHandle = layout.varHandle(groupElement("x"))

    fun x(): Long = x_VH.get(segment, 0L) as Long

    fun x(value: Long) =
        x_VH.set(segment, 0L, value)

    var x: Long
        get() = x()
        set(value) = x(value)

    private val y_VH: VarHandle = layout.varHandle(groupElement("y"))

    fun y(): Long = y_VH.get(segment, 0L) as Long

    fun y(value: Long) =
        y_VH.set(segment, 0L, value)

    var y: Long
        get() = y()
        set(value) = y(value)

    private val width_VH: VarHandle = layout.varHandle(groupElement("width"))

    fun width(): Long = width_VH.get(segment, 0L) as Long

    fun width(value: Long) =
        width_VH.set(segment, 0L, value)

    var width: Long
        get() = width()
        set(value) = width(value)

    private val height_VH: VarHandle = layout.varHandle(groupElement("height"))

    fun height(): Long = height_VH.get(segment, 0L) as Long

    fun height(value: Long) =
        height_VH.set(segment, 0L, value)

    var height: Long
        get() = height()
        set(value) = height(value)
} // End class

class MTLScissorRectPointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): MTLScissorRect {
        val offset = MTLScissorRect.byteSize * index
        val bytes = MTLScissorRect.byteSize * (index + 1L)
        return MTLScissorRect(segment.reinterpret(bytes).asSlice(offset, MTLScissorRect.byteSize))
    }
}

/**
 * {@snippet lang=c : STRUCT MTLViewport
 */
class MTLViewport internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("originX"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("originY"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("width"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("height"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("znear"),
            ValueLayout.JAVA_DOUBLE.withByteAlignment(8L).withName("zfar")
        ).withByteAlignment(8L).withName("MTLViewport")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MTLViewport =
            MTLViewport(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MTLViewportPointer =
            MTLViewportPointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): MTLViewport =
            MTLViewport(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): MTLViewport =
            MTLViewport(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): MTLViewportPointer =
            MTLViewportPointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(originX: Double, originY: Double, width: Double, height: Double, znear: Double, zfar: Double) : this(Arena.ofAuto().allocate(layout)) {
        originX(originX)
        originY(originY)
        width(width)
        height(height)
        znear(znear)
        zfar(zfar)
    }

    private val originX_VH: VarHandle = layout.varHandle(groupElement("originX"))

    fun originX(): Double = originX_VH.get(segment, 0L) as Double

    fun originX(value: Double) =
        originX_VH.set(segment, 0L, value)

    var originX: Double
        get() = originX()
        set(value) = originX(value)

    private val originY_VH: VarHandle = layout.varHandle(groupElement("originY"))

    fun originY(): Double = originY_VH.get(segment, 0L) as Double

    fun originY(value: Double) =
        originY_VH.set(segment, 0L, value)

    var originY: Double
        get() = originY()
        set(value) = originY(value)

    private val width_VH: VarHandle = layout.varHandle(groupElement("width"))

    fun width(): Double = width_VH.get(segment, 0L) as Double

    fun width(value: Double) =
        width_VH.set(segment, 0L, value)

    var width: Double
        get() = width()
        set(value) = width(value)

    private val height_VH: VarHandle = layout.varHandle(groupElement("height"))

    fun height(): Double = height_VH.get(segment, 0L) as Double

    fun height(value: Double) =
        height_VH.set(segment, 0L, value)

    var height: Double
        get() = height()
        set(value) = height(value)

    private val znear_VH: VarHandle = layout.varHandle(groupElement("znear"))

    fun znear(): Double = znear_VH.get(segment, 0L) as Double

    fun znear(value: Double) =
        znear_VH.set(segment, 0L, value)

    var znear: Double
        get() = znear()
        set(value) = znear(value)

    private val zfar_VH: VarHandle = layout.varHandle(groupElement("zfar"))

    fun zfar(): Double = zfar_VH.get(segment, 0L) as Double

    fun zfar(value: Double) =
        zfar_VH.set(segment, 0L, value)

    var zfar: Double
        get() = zfar()
        set(value) = zfar(value)
} // End class

class MTLViewportPointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): MTLViewport {
        val offset = MTLViewport.byteSize * index
        val bytes = MTLViewport.byteSize * (index + 1L)
        return MTLViewport(segment.reinterpret(bytes).asSlice(offset, MTLViewport.byteSize))
    }
}

/**
 * {@snippet lang=c : STRUCT MTLDrawPrimitivesIndirectArguments
 */
class MTLDrawPrimitivesIndirectArguments {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("vertexCount"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("instanceCount"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("vertexStart"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("baseInstance")
        ).withByteAlignment(4L).withName("MTLDrawPrimitivesIndirectArguments")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val vertexCount_VH: VarHandle = layout.varHandle(groupElement("vertexCount"))

    @Suppress("UNCHECKED_CAST")
    fun vertexCount(segment: MemorySegment): Int =
        vertexCount_VH.get(segment, 0L) as Int

    fun vertexCount(segment: MemorySegment, value: Int) =
        vertexCount_VH.set(segment, 0L, value)

    val instanceCount_VH: VarHandle = layout.varHandle(groupElement("instanceCount"))

    @Suppress("UNCHECKED_CAST")
    fun instanceCount(segment: MemorySegment): Int =
        instanceCount_VH.get(segment, 0L) as Int

    fun instanceCount(segment: MemorySegment, value: Int) =
        instanceCount_VH.set(segment, 0L, value)

    val vertexStart_VH: VarHandle = layout.varHandle(groupElement("vertexStart"))

    @Suppress("UNCHECKED_CAST")
    fun vertexStart(segment: MemorySegment): Int =
        vertexStart_VH.get(segment, 0L) as Int

    fun vertexStart(segment: MemorySegment, value: Int) =
        vertexStart_VH.set(segment, 0L, value)

    val baseInstance_VH: VarHandle = layout.varHandle(groupElement("baseInstance"))

    @Suppress("UNCHECKED_CAST")
    fun baseInstance(segment: MemorySegment): Int =
        baseInstance_VH.get(segment, 0L) as Int

    fun baseInstance(segment: MemorySegment, value: Int) =
        baseInstance_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT MTLDrawIndexedPrimitivesIndirectArguments
 */
class MTLDrawIndexedPrimitivesIndirectArguments {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("indexCount"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("instanceCount"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("indexStart"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("baseVertex"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("baseInstance")
        ).withByteAlignment(4L).withName("MTLDrawIndexedPrimitivesIndirectArguments")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val indexCount_VH: VarHandle = layout.varHandle(groupElement("indexCount"))

    @Suppress("UNCHECKED_CAST")
    fun indexCount(segment: MemorySegment): Int =
        indexCount_VH.get(segment, 0L) as Int

    fun indexCount(segment: MemorySegment, value: Int) =
        indexCount_VH.set(segment, 0L, value)

    val instanceCount_VH: VarHandle = layout.varHandle(groupElement("instanceCount"))

    @Suppress("UNCHECKED_CAST")
    fun instanceCount(segment: MemorySegment): Int =
        instanceCount_VH.get(segment, 0L) as Int

    fun instanceCount(segment: MemorySegment, value: Int) =
        instanceCount_VH.set(segment, 0L, value)

    val indexStart_VH: VarHandle = layout.varHandle(groupElement("indexStart"))

    @Suppress("UNCHECKED_CAST")
    fun indexStart(segment: MemorySegment): Int =
        indexStart_VH.get(segment, 0L) as Int

    fun indexStart(segment: MemorySegment, value: Int) =
        indexStart_VH.set(segment, 0L, value)

    val baseVertex_VH: VarHandle = layout.varHandle(groupElement("baseVertex"))

    @Suppress("UNCHECKED_CAST")
    fun baseVertex(segment: MemorySegment): Int =
        baseVertex_VH.get(segment, 0L) as Int

    fun baseVertex(segment: MemorySegment, value: Int) =
        baseVertex_VH.set(segment, 0L, value)

    val baseInstance_VH: VarHandle = layout.varHandle(groupElement("baseInstance"))

    @Suppress("UNCHECKED_CAST")
    fun baseInstance(segment: MemorySegment): Int =
        baseInstance_VH.get(segment, 0L) as Int

    fun baseInstance(segment: MemorySegment, value: Int) =
        baseInstance_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT MTLVertexAmplificationViewMapping
 */
class MTLVertexAmplificationViewMappingPointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : STRUCT MTLDrawPatchIndirectArguments
 */
class MTLDrawPatchIndirectArguments {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("patchCount"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("instanceCount"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("patchStart"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("baseInstance")
        ).withByteAlignment(4L).withName("MTLDrawPatchIndirectArguments")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val patchCount_VH: VarHandle = layout.varHandle(groupElement("patchCount"))

    @Suppress("UNCHECKED_CAST")
    fun patchCount(segment: MemorySegment): Int =
        patchCount_VH.get(segment, 0L) as Int

    fun patchCount(segment: MemorySegment, value: Int) =
        patchCount_VH.set(segment, 0L, value)

    val instanceCount_VH: VarHandle = layout.varHandle(groupElement("instanceCount"))

    @Suppress("UNCHECKED_CAST")
    fun instanceCount(segment: MemorySegment): Int =
        instanceCount_VH.get(segment, 0L) as Int

    fun instanceCount(segment: MemorySegment, value: Int) =
        instanceCount_VH.set(segment, 0L, value)

    val patchStart_VH: VarHandle = layout.varHandle(groupElement("patchStart"))

    @Suppress("UNCHECKED_CAST")
    fun patchStart(segment: MemorySegment): Int =
        patchStart_VH.get(segment, 0L) as Int

    fun patchStart(segment: MemorySegment, value: Int) =
        patchStart_VH.set(segment, 0L, value)

    val baseInstance_VH: VarHandle = layout.varHandle(groupElement("baseInstance"))

    @Suppress("UNCHECKED_CAST")
    fun baseInstance(segment: MemorySegment): Int =
        baseInstance_VH.get(segment, 0L) as Int

    fun baseInstance(segment: MemorySegment, value: Int) =
        baseInstance_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT MTLQuadTessellationFactorsHalf
 */
class MTLQuadTessellationFactorsHalf {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            MemoryLayout.sequenceLayout(4, ValueLayout.JAVA_SHORT.withByteAlignment(2)).withByteAlignment(2).withName("edgeTessellationFactor"),
            MemoryLayout.sequenceLayout(2, ValueLayout.JAVA_SHORT.withByteAlignment(2)).withByteAlignment(2).withName("insideTessellationFactor")
        ).withByteAlignment(2L).withName("MTLQuadTessellationFactorsHalf")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    fun edgeTessellationFactor(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("edgeTessellationFactor")), layout.select(groupElement("edgeTessellationFactor")).byteSize())

    fun insideTessellationFactor(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("insideTessellationFactor")), layout.select(groupElement("insideTessellationFactor")).byteSize())
} // End class

/**
 * {@snippet lang=c : STRUCT MTLTriangleTessellationFactorsHalf
 */
class MTLTriangleTessellationFactorsHalf {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            MemoryLayout.sequenceLayout(3, ValueLayout.JAVA_SHORT.withByteAlignment(2)).withByteAlignment(2).withName("edgeTessellationFactor"),
            ValueLayout.JAVA_SHORT.withByteAlignment(2).withName("insideTessellationFactor")
        ).withByteAlignment(2L).withName("MTLTriangleTessellationFactorsHalf")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    fun edgeTessellationFactor(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("edgeTessellationFactor")), layout.select(groupElement("edgeTessellationFactor")).byteSize())

    val insideTessellationFactor_VH: VarHandle = layout.varHandle(groupElement("insideTessellationFactor"))

    @Suppress("UNCHECKED_CAST")
    fun insideTessellationFactor(segment: MemorySegment): Short =
        insideTessellationFactor_VH.get(segment, 0L) as Short

    fun insideTessellationFactor(segment: MemorySegment, value: Short) =
        insideTessellationFactor_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT MTL4BufferRange
 */
class MTL4BufferRange internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8L).withName("bufferAddress"),
            ValueLayout.JAVA_LONG.withByteAlignment(8L).withName("length")
        ).withByteAlignment(8L).withName("MTL4BufferRange")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MTL4BufferRange =
            MTL4BufferRange(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MTL4BufferRangePointer =
            MTL4BufferRangePointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): MTL4BufferRange =
            MTL4BufferRange(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): MTL4BufferRange =
            MTL4BufferRange(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): MTL4BufferRangePointer =
            MTL4BufferRangePointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(bufferAddress: Long, length: Long) : this(Arena.ofAuto().allocate(layout)) {
        bufferAddress(bufferAddress)
        length(length)
    }

    private val bufferAddress_VH: VarHandle = layout.varHandle(groupElement("bufferAddress"))

    fun bufferAddress(): Long = bufferAddress_VH.get(segment, 0L) as Long

    fun bufferAddress(value: Long) =
        bufferAddress_VH.set(segment, 0L, value)

    var bufferAddress: Long
        get() = bufferAddress()
        set(value) = bufferAddress(value)

    private val length_VH: VarHandle = layout.varHandle(groupElement("length"))

    fun length(): Long = length_VH.get(segment, 0L) as Long

    fun length(value: Long) =
        length_VH.set(segment, 0L, value)

    var length: Long
        get() = length()
        set(value) = length(value)
} // End class

class MTL4BufferRangePointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): MTL4BufferRange {
        val offset = MTL4BufferRange.byteSize * index
        val bytes = MTL4BufferRange.byteSize * (index + 1L)
        return MTL4BufferRange(segment.reinterpret(bytes).asSlice(offset, MTL4BufferRange.byteSize))
    }
}

/**
 * {@snippet lang=c : STRUCT _MTLPackedFloat3
 */
class _MTLPackedFloat3 {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            MemoryLayout.paddingLayout(12L)
        ).withByteAlignment(4L).withName("_MTLPackedFloat3")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object
} // End class

/**
 * {@snippet lang=c : typedef Declared(_MTLPackedFloat3) MTLPackedFloat3;}
 */
typealias MTLPackedFloat3 = MemorySegment

/**
 * {@snippet lang=c : STRUCT MTLPackedFloatQuaternion
 */
class MTLPackedFloatQuaternion {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("x"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("y"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("z"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("w")
        ).withByteAlignment(4L).withName("MTLPackedFloatQuaternion")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val x_VH: VarHandle = layout.varHandle(groupElement("x"))

    @Suppress("UNCHECKED_CAST")
    fun x(segment: MemorySegment): Float =
        x_VH.get(segment, 0L) as Float

    fun x(segment: MemorySegment, value: Float) =
        x_VH.set(segment, 0L, value)

    val y_VH: VarHandle = layout.varHandle(groupElement("y"))

    @Suppress("UNCHECKED_CAST")
    fun y(segment: MemorySegment): Float =
        y_VH.get(segment, 0L) as Float

    fun y(segment: MemorySegment, value: Float) =
        y_VH.set(segment, 0L, value)

    val z_VH: VarHandle = layout.varHandle(groupElement("z"))

    @Suppress("UNCHECKED_CAST")
    fun z(segment: MemorySegment): Float =
        z_VH.get(segment, 0L) as Float

    fun z(segment: MemorySegment, value: Float) =
        z_VH.set(segment, 0L, value)

    val w_VH: VarHandle = layout.varHandle(groupElement("w"))

    @Suppress("UNCHECKED_CAST")
    fun w(segment: MemorySegment): Float =
        w_VH.get(segment, 0L) as Float

    fun w(segment: MemorySegment, value: Float) =
        w_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT _MTLPackedFloat4x3
 */
class _MTLPackedFloat4x3 {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            MemoryLayout.sequenceLayout(4, _MTLPackedFloat3.layout.withByteAlignment(4)).withByteAlignment(4).withName("columns")
        ).withByteAlignment(4L).withName("_MTLPackedFloat4x3")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    fun columns(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("columns")), layout.select(groupElement("columns")).byteSize())
} // End class

/**
 * {@snippet lang=c : typedef Declared(_MTLPackedFloat4x3) MTLPackedFloat4x3;}
 */
typealias MTLPackedFloat4x3 = MemorySegment

/**
 * {@snippet lang=c : STRUCT _MTLAxisAlignedBoundingBox
 */
class _MTLAxisAlignedBoundingBox {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            _MTLPackedFloat3.layout.withByteAlignment(4).withName("min"),
            _MTLPackedFloat3.layout.withByteAlignment(4).withName("max")
        ).withByteAlignment(4L).withName("_MTLAxisAlignedBoundingBox")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    fun min(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("min")), layout.select(groupElement("min")).byteSize())

    fun max(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("max")), layout.select(groupElement("max")).byteSize())
} // End class

/**
 * {@snippet lang=c : typedef Declared(_MTLAxisAlignedBoundingBox) MTLAxisAlignedBoundingBox;}
 */
typealias MTLAxisAlignedBoundingBox = MemorySegment

/**
 * {@snippet lang=c : STRUCT MTLComponentTransform
 */
class MTLComponentTransform {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            _MTLPackedFloat3.layout.withByteAlignment(4).withName("scale"),
            _MTLPackedFloat3.layout.withByteAlignment(4).withName("shear"),
            _MTLPackedFloat3.layout.withByteAlignment(4).withName("pivot"),
            MTLPackedFloatQuaternion.layout.withByteAlignment(4).withName("rotation"),
            _MTLPackedFloat3.layout.withByteAlignment(4).withName("translation")
        ).withByteAlignment(4L).withName("MTLComponentTransform")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    fun scale(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("scale")), layout.select(groupElement("scale")).byteSize())

    fun shear(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("shear")), layout.select(groupElement("shear")).byteSize())

    fun pivot(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("pivot")), layout.select(groupElement("pivot")).byteSize())

    fun rotation(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("rotation")), layout.select(groupElement("rotation")).byteSize())

    fun translation(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("translation")), layout.select(groupElement("translation")).byteSize())
} // End class

/**
 * {@snippet lang=c : STRUCT MTLAccelerationStructureInstanceDescriptor
 */
class MTLAccelerationStructureInstanceDescriptor {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            _MTLPackedFloat4x3.layout.withByteAlignment(4).withName("transformationMatrix"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("options"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("mask"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("intersectionFunctionTableOffset"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("accelerationStructureIndex")
        ).withByteAlignment(4L).withName("MTLAccelerationStructureInstanceDescriptor")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    fun transformationMatrix(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("transformationMatrix")), layout.select(groupElement("transformationMatrix")).byteSize())

    val options_VH: VarHandle = layout.varHandle(groupElement("options"))

    @Suppress("UNCHECKED_CAST")
    fun options(segment: MemorySegment): MTLAccelerationStructureInstanceOptions =
        options_VH.get(segment, 0L) as MTLAccelerationStructureInstanceOptions

    fun options(segment: MemorySegment, value: MTLAccelerationStructureInstanceOptions) =
        options_VH.set(segment, 0L, value)

    val mask_VH: VarHandle = layout.varHandle(groupElement("mask"))

    @Suppress("UNCHECKED_CAST")
    fun mask(segment: MemorySegment): Int =
        mask_VH.get(segment, 0L) as Int

    fun mask(segment: MemorySegment, value: Int) =
        mask_VH.set(segment, 0L, value)

    val intersectionFunctionTableOffset_VH: VarHandle = layout.varHandle(groupElement("intersectionFunctionTableOffset"))

    @Suppress("UNCHECKED_CAST")
    fun intersectionFunctionTableOffset(segment: MemorySegment): Int =
        intersectionFunctionTableOffset_VH.get(segment, 0L) as Int

    fun intersectionFunctionTableOffset(segment: MemorySegment, value: Int) =
        intersectionFunctionTableOffset_VH.set(segment, 0L, value)

    val accelerationStructureIndex_VH: VarHandle = layout.varHandle(groupElement("accelerationStructureIndex"))

    @Suppress("UNCHECKED_CAST")
    fun accelerationStructureIndex(segment: MemorySegment): Int =
        accelerationStructureIndex_VH.get(segment, 0L) as Int

    fun accelerationStructureIndex(segment: MemorySegment, value: Int) =
        accelerationStructureIndex_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT MTLAccelerationStructureUserIDInstanceDescriptor
 */
class MTLAccelerationStructureUserIDInstanceDescriptor {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            _MTLPackedFloat4x3.layout.withByteAlignment(4).withName("transformationMatrix"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("options"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("mask"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("intersectionFunctionTableOffset"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("accelerationStructureIndex"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("userID")
        ).withByteAlignment(4L).withName("MTLAccelerationStructureUserIDInstanceDescriptor")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    fun transformationMatrix(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("transformationMatrix")), layout.select(groupElement("transformationMatrix")).byteSize())

    val options_VH: VarHandle = layout.varHandle(groupElement("options"))

    @Suppress("UNCHECKED_CAST")
    fun options(segment: MemorySegment): MTLAccelerationStructureInstanceOptions =
        options_VH.get(segment, 0L) as MTLAccelerationStructureInstanceOptions

    fun options(segment: MemorySegment, value: MTLAccelerationStructureInstanceOptions) =
        options_VH.set(segment, 0L, value)

    val mask_VH: VarHandle = layout.varHandle(groupElement("mask"))

    @Suppress("UNCHECKED_CAST")
    fun mask(segment: MemorySegment): Int =
        mask_VH.get(segment, 0L) as Int

    fun mask(segment: MemorySegment, value: Int) =
        mask_VH.set(segment, 0L, value)

    val intersectionFunctionTableOffset_VH: VarHandle = layout.varHandle(groupElement("intersectionFunctionTableOffset"))

    @Suppress("UNCHECKED_CAST")
    fun intersectionFunctionTableOffset(segment: MemorySegment): Int =
        intersectionFunctionTableOffset_VH.get(segment, 0L) as Int

    fun intersectionFunctionTableOffset(segment: MemorySegment, value: Int) =
        intersectionFunctionTableOffset_VH.set(segment, 0L, value)

    val accelerationStructureIndex_VH: VarHandle = layout.varHandle(groupElement("accelerationStructureIndex"))

    @Suppress("UNCHECKED_CAST")
    fun accelerationStructureIndex(segment: MemorySegment): Int =
        accelerationStructureIndex_VH.get(segment, 0L) as Int

    fun accelerationStructureIndex(segment: MemorySegment, value: Int) =
        accelerationStructureIndex_VH.set(segment, 0L, value)

    val userID_VH: VarHandle = layout.varHandle(groupElement("userID"))

    @Suppress("UNCHECKED_CAST")
    fun userID(segment: MemorySegment): Int =
        userID_VH.get(segment, 0L) as Int

    fun userID(segment: MemorySegment, value: Int) =
        userID_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT MTLAccelerationStructureMotionInstanceDescriptor
 */
class MTLAccelerationStructureMotionInstanceDescriptor {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("options"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("mask"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("intersectionFunctionTableOffset"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("accelerationStructureIndex"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("userID"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("motionTransformsStartIndex"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("motionTransformsCount"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("motionStartBorderMode"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("motionEndBorderMode"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("motionStartTime"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("motionEndTime")
        ).withByteAlignment(4L).withName("MTLAccelerationStructureMotionInstanceDescriptor")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val options_VH: VarHandle = layout.varHandle(groupElement("options"))

    @Suppress("UNCHECKED_CAST")
    fun options(segment: MemorySegment): MTLAccelerationStructureInstanceOptions =
        options_VH.get(segment, 0L) as MTLAccelerationStructureInstanceOptions

    fun options(segment: MemorySegment, value: MTLAccelerationStructureInstanceOptions) =
        options_VH.set(segment, 0L, value)

    val mask_VH: VarHandle = layout.varHandle(groupElement("mask"))

    @Suppress("UNCHECKED_CAST")
    fun mask(segment: MemorySegment): Int =
        mask_VH.get(segment, 0L) as Int

    fun mask(segment: MemorySegment, value: Int) =
        mask_VH.set(segment, 0L, value)

    val intersectionFunctionTableOffset_VH: VarHandle = layout.varHandle(groupElement("intersectionFunctionTableOffset"))

    @Suppress("UNCHECKED_CAST")
    fun intersectionFunctionTableOffset(segment: MemorySegment): Int =
        intersectionFunctionTableOffset_VH.get(segment, 0L) as Int

    fun intersectionFunctionTableOffset(segment: MemorySegment, value: Int) =
        intersectionFunctionTableOffset_VH.set(segment, 0L, value)

    val accelerationStructureIndex_VH: VarHandle = layout.varHandle(groupElement("accelerationStructureIndex"))

    @Suppress("UNCHECKED_CAST")
    fun accelerationStructureIndex(segment: MemorySegment): Int =
        accelerationStructureIndex_VH.get(segment, 0L) as Int

    fun accelerationStructureIndex(segment: MemorySegment, value: Int) =
        accelerationStructureIndex_VH.set(segment, 0L, value)

    val userID_VH: VarHandle = layout.varHandle(groupElement("userID"))

    @Suppress("UNCHECKED_CAST")
    fun userID(segment: MemorySegment): Int =
        userID_VH.get(segment, 0L) as Int

    fun userID(segment: MemorySegment, value: Int) =
        userID_VH.set(segment, 0L, value)

    val motionTransformsStartIndex_VH: VarHandle = layout.varHandle(groupElement("motionTransformsStartIndex"))

    @Suppress("UNCHECKED_CAST")
    fun motionTransformsStartIndex(segment: MemorySegment): Int =
        motionTransformsStartIndex_VH.get(segment, 0L) as Int

    fun motionTransformsStartIndex(segment: MemorySegment, value: Int) =
        motionTransformsStartIndex_VH.set(segment, 0L, value)

    val motionTransformsCount_VH: VarHandle = layout.varHandle(groupElement("motionTransformsCount"))

    @Suppress("UNCHECKED_CAST")
    fun motionTransformsCount(segment: MemorySegment): Int =
        motionTransformsCount_VH.get(segment, 0L) as Int

    fun motionTransformsCount(segment: MemorySegment, value: Int) =
        motionTransformsCount_VH.set(segment, 0L, value)

    val motionStartBorderMode_VH: VarHandle = layout.varHandle(groupElement("motionStartBorderMode"))

    @Suppress("UNCHECKED_CAST")
    fun motionStartBorderMode(segment: MemorySegment): MTLMotionBorderMode =
        motionStartBorderMode_VH.get(segment, 0L) as MTLMotionBorderMode

    fun motionStartBorderMode(segment: MemorySegment, value: MTLMotionBorderMode) =
        motionStartBorderMode_VH.set(segment, 0L, value)

    val motionEndBorderMode_VH: VarHandle = layout.varHandle(groupElement("motionEndBorderMode"))

    @Suppress("UNCHECKED_CAST")
    fun motionEndBorderMode(segment: MemorySegment): MTLMotionBorderMode =
        motionEndBorderMode_VH.get(segment, 0L) as MTLMotionBorderMode

    fun motionEndBorderMode(segment: MemorySegment, value: MTLMotionBorderMode) =
        motionEndBorderMode_VH.set(segment, 0L, value)

    val motionStartTime_VH: VarHandle = layout.varHandle(groupElement("motionStartTime"))

    @Suppress("UNCHECKED_CAST")
    fun motionStartTime(segment: MemorySegment): Float =
        motionStartTime_VH.get(segment, 0L) as Float

    fun motionStartTime(segment: MemorySegment, value: Float) =
        motionStartTime_VH.set(segment, 0L, value)

    val motionEndTime_VH: VarHandle = layout.varHandle(groupElement("motionEndTime"))

    @Suppress("UNCHECKED_CAST")
    fun motionEndTime(segment: MemorySegment): Float =
        motionEndTime_VH.get(segment, 0L) as Float

    fun motionEndTime(segment: MemorySegment, value: Float) =
        motionEndTime_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT MTLIndirectAccelerationStructureInstanceDescriptor
 */
class MTLIndirectAccelerationStructureInstanceDescriptor {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            _MTLPackedFloat4x3.layout.withByteAlignment(4).withName("transformationMatrix"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("options"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("mask"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("intersectionFunctionTableOffset"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("userID"),
            MTLResourceID.layout.withByteAlignment(8).withName("accelerationStructureID")
        ).withByteAlignment(8L).withName("MTLIndirectAccelerationStructureInstanceDescriptor")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    fun transformationMatrix(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("transformationMatrix")), layout.select(groupElement("transformationMatrix")).byteSize())

    val options_VH: VarHandle = layout.varHandle(groupElement("options"))

    @Suppress("UNCHECKED_CAST")
    fun options(segment: MemorySegment): MTLAccelerationStructureInstanceOptions =
        options_VH.get(segment, 0L) as MTLAccelerationStructureInstanceOptions

    fun options(segment: MemorySegment, value: MTLAccelerationStructureInstanceOptions) =
        options_VH.set(segment, 0L, value)

    val mask_VH: VarHandle = layout.varHandle(groupElement("mask"))

    @Suppress("UNCHECKED_CAST")
    fun mask(segment: MemorySegment): Int =
        mask_VH.get(segment, 0L) as Int

    fun mask(segment: MemorySegment, value: Int) =
        mask_VH.set(segment, 0L, value)

    val intersectionFunctionTableOffset_VH: VarHandle = layout.varHandle(groupElement("intersectionFunctionTableOffset"))

    @Suppress("UNCHECKED_CAST")
    fun intersectionFunctionTableOffset(segment: MemorySegment): Int =
        intersectionFunctionTableOffset_VH.get(segment, 0L) as Int

    fun intersectionFunctionTableOffset(segment: MemorySegment, value: Int) =
        intersectionFunctionTableOffset_VH.set(segment, 0L, value)

    val userID_VH: VarHandle = layout.varHandle(groupElement("userID"))

    @Suppress("UNCHECKED_CAST")
    fun userID(segment: MemorySegment): Int =
        userID_VH.get(segment, 0L) as Int

    fun userID(segment: MemorySegment, value: Int) =
        userID_VH.set(segment, 0L, value)

    fun accelerationStructureID(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("accelerationStructureID")), layout.select(groupElement("accelerationStructureID")).byteSize())
} // End class

/**
 * {@snippet lang=c : STRUCT MTLIndirectAccelerationStructureMotionInstanceDescriptor
 */
class MTLIndirectAccelerationStructureMotionInstanceDescriptor {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("options"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("mask"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("intersectionFunctionTableOffset"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("userID"),
            MTLResourceID.layout.withByteAlignment(8).withName("accelerationStructureID"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("motionTransformsStartIndex"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("motionTransformsCount"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("motionStartBorderMode"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("motionEndBorderMode"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("motionStartTime"),
            ValueLayout.JAVA_FLOAT.withByteAlignment(4).withName("motionEndTime")
        ).withByteAlignment(8L).withName("MTLIndirectAccelerationStructureMotionInstanceDescriptor")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val options_VH: VarHandle = layout.varHandle(groupElement("options"))

    @Suppress("UNCHECKED_CAST")
    fun options(segment: MemorySegment): MTLAccelerationStructureInstanceOptions =
        options_VH.get(segment, 0L) as MTLAccelerationStructureInstanceOptions

    fun options(segment: MemorySegment, value: MTLAccelerationStructureInstanceOptions) =
        options_VH.set(segment, 0L, value)

    val mask_VH: VarHandle = layout.varHandle(groupElement("mask"))

    @Suppress("UNCHECKED_CAST")
    fun mask(segment: MemorySegment): Int =
        mask_VH.get(segment, 0L) as Int

    fun mask(segment: MemorySegment, value: Int) =
        mask_VH.set(segment, 0L, value)

    val intersectionFunctionTableOffset_VH: VarHandle = layout.varHandle(groupElement("intersectionFunctionTableOffset"))

    @Suppress("UNCHECKED_CAST")
    fun intersectionFunctionTableOffset(segment: MemorySegment): Int =
        intersectionFunctionTableOffset_VH.get(segment, 0L) as Int

    fun intersectionFunctionTableOffset(segment: MemorySegment, value: Int) =
        intersectionFunctionTableOffset_VH.set(segment, 0L, value)

    val userID_VH: VarHandle = layout.varHandle(groupElement("userID"))

    @Suppress("UNCHECKED_CAST")
    fun userID(segment: MemorySegment): Int =
        userID_VH.get(segment, 0L) as Int

    fun userID(segment: MemorySegment, value: Int) =
        userID_VH.set(segment, 0L, value)

    fun accelerationStructureID(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("accelerationStructureID")), layout.select(groupElement("accelerationStructureID")).byteSize())

    val motionTransformsStartIndex_VH: VarHandle = layout.varHandle(groupElement("motionTransformsStartIndex"))

    @Suppress("UNCHECKED_CAST")
    fun motionTransformsStartIndex(segment: MemorySegment): Int =
        motionTransformsStartIndex_VH.get(segment, 0L) as Int

    fun motionTransformsStartIndex(segment: MemorySegment, value: Int) =
        motionTransformsStartIndex_VH.set(segment, 0L, value)

    val motionTransformsCount_VH: VarHandle = layout.varHandle(groupElement("motionTransformsCount"))

    @Suppress("UNCHECKED_CAST")
    fun motionTransformsCount(segment: MemorySegment): Int =
        motionTransformsCount_VH.get(segment, 0L) as Int

    fun motionTransformsCount(segment: MemorySegment, value: Int) =
        motionTransformsCount_VH.set(segment, 0L, value)

    val motionStartBorderMode_VH: VarHandle = layout.varHandle(groupElement("motionStartBorderMode"))

    @Suppress("UNCHECKED_CAST")
    fun motionStartBorderMode(segment: MemorySegment): MTLMotionBorderMode =
        motionStartBorderMode_VH.get(segment, 0L) as MTLMotionBorderMode

    fun motionStartBorderMode(segment: MemorySegment, value: MTLMotionBorderMode) =
        motionStartBorderMode_VH.set(segment, 0L, value)

    val motionEndBorderMode_VH: VarHandle = layout.varHandle(groupElement("motionEndBorderMode"))

    @Suppress("UNCHECKED_CAST")
    fun motionEndBorderMode(segment: MemorySegment): MTLMotionBorderMode =
        motionEndBorderMode_VH.get(segment, 0L) as MTLMotionBorderMode

    fun motionEndBorderMode(segment: MemorySegment, value: MTLMotionBorderMode) =
        motionEndBorderMode_VH.set(segment, 0L, value)

    val motionStartTime_VH: VarHandle = layout.varHandle(groupElement("motionStartTime"))

    @Suppress("UNCHECKED_CAST")
    fun motionStartTime(segment: MemorySegment): Float =
        motionStartTime_VH.get(segment, 0L) as Float

    fun motionStartTime(segment: MemorySegment, value: Float) =
        motionStartTime_VH.set(segment, 0L, value)

    val motionEndTime_VH: VarHandle = layout.varHandle(groupElement("motionEndTime"))

    @Suppress("UNCHECKED_CAST")
    fun motionEndTime(segment: MemorySegment): Float =
        motionEndTime_VH.get(segment, 0L) as Float

    fun motionEndTime(segment: MemorySegment, value: Float) =
        motionEndTime_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Void)* MTLSharedEventNotificationBlock;}
 */
typealias MTLSharedEventNotificationBlock = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* MTL4CommitFeedbackHandler;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
typealias MTL4CommitFeedbackHandler = MemorySegment

/**
 * {@snippet lang=c : STRUCT MTL4UpdateSparseTextureMappingOperation
 */
class MTL4UpdateSparseTextureMappingOperation {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("mode"),
            MTLRegion.layout.withByteAlignment(8).withName("textureRegion"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("textureLevel"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("textureSlice"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("heapOffset")
        ).withByteAlignment(8L).withName("MTL4UpdateSparseTextureMappingOperation")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val mode_VH: VarHandle = layout.varHandle(groupElement("mode"))

    @Suppress("UNCHECKED_CAST")
    fun mode(segment: MemorySegment): MTLSparseTextureMappingMode =
        mode_VH.get(segment, 0L) as MTLSparseTextureMappingMode

    fun mode(segment: MemorySegment, value: MTLSparseTextureMappingMode) =
        mode_VH.set(segment, 0L, value)

    fun textureRegion(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("textureRegion")), layout.select(groupElement("textureRegion")).byteSize())

    val textureLevel_VH: VarHandle = layout.varHandle(groupElement("textureLevel"))

    @Suppress("UNCHECKED_CAST")
    fun textureLevel(segment: MemorySegment): Long =
        textureLevel_VH.get(segment, 0L) as Long

    fun textureLevel(segment: MemorySegment, value: Long) =
        textureLevel_VH.set(segment, 0L, value)

    val textureSlice_VH: VarHandle = layout.varHandle(groupElement("textureSlice"))

    @Suppress("UNCHECKED_CAST")
    fun textureSlice(segment: MemorySegment): Long =
        textureSlice_VH.get(segment, 0L) as Long

    fun textureSlice(segment: MemorySegment, value: Long) =
        textureSlice_VH.set(segment, 0L, value)

    val heapOffset_VH: VarHandle = layout.varHandle(groupElement("heapOffset"))

    @Suppress("UNCHECKED_CAST")
    fun heapOffset(segment: MemorySegment): Long =
        heapOffset_VH.get(segment, 0L) as Long

    fun heapOffset(segment: MemorySegment, value: Long) =
        heapOffset_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT MTL4CopySparseTextureMappingOperation
 */
class MTL4CopySparseTextureMappingOperation {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            MTLRegion.layout.withByteAlignment(8).withName("sourceRegion"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("sourceLevel"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("sourceSlice"),
            MTLOrigin.layout.withByteAlignment(8).withName("destinationOrigin"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("destinationLevel"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("destinationSlice")
        ).withByteAlignment(8L).withName("MTL4CopySparseTextureMappingOperation")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    fun sourceRegion(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("sourceRegion")), layout.select(groupElement("sourceRegion")).byteSize())

    val sourceLevel_VH: VarHandle = layout.varHandle(groupElement("sourceLevel"))

    @Suppress("UNCHECKED_CAST")
    fun sourceLevel(segment: MemorySegment): Long =
        sourceLevel_VH.get(segment, 0L) as Long

    fun sourceLevel(segment: MemorySegment, value: Long) =
        sourceLevel_VH.set(segment, 0L, value)

    val sourceSlice_VH: VarHandle = layout.varHandle(groupElement("sourceSlice"))

    @Suppress("UNCHECKED_CAST")
    fun sourceSlice(segment: MemorySegment): Long =
        sourceSlice_VH.get(segment, 0L) as Long

    fun sourceSlice(segment: MemorySegment, value: Long) =
        sourceSlice_VH.set(segment, 0L, value)

    fun destinationOrigin(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("destinationOrigin")), layout.select(groupElement("destinationOrigin")).byteSize())

    val destinationLevel_VH: VarHandle = layout.varHandle(groupElement("destinationLevel"))

    @Suppress("UNCHECKED_CAST")
    fun destinationLevel(segment: MemorySegment): Long =
        destinationLevel_VH.get(segment, 0L) as Long

    fun destinationLevel(segment: MemorySegment, value: Long) =
        destinationLevel_VH.set(segment, 0L, value)

    val destinationSlice_VH: VarHandle = layout.varHandle(groupElement("destinationSlice"))

    @Suppress("UNCHECKED_CAST")
    fun destinationSlice(segment: MemorySegment): Long =
        destinationSlice_VH.get(segment, 0L) as Long

    fun destinationSlice(segment: MemorySegment, value: Long) =
        destinationSlice_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT MTL4UpdateSparseBufferMappingOperation
 */
class MTL4UpdateSparseBufferMappingOperation {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("mode"),
            _NSRange.layout.withByteAlignment(8).withName("bufferRange"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("heapOffset")
        ).withByteAlignment(8L).withName("MTL4UpdateSparseBufferMappingOperation")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val mode_VH: VarHandle = layout.varHandle(groupElement("mode"))

    @Suppress("UNCHECKED_CAST")
    fun mode(segment: MemorySegment): MTLSparseTextureMappingMode =
        mode_VH.get(segment, 0L) as MTLSparseTextureMappingMode

    fun mode(segment: MemorySegment, value: MTLSparseTextureMappingMode) =
        mode_VH.set(segment, 0L, value)

    fun bufferRange(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("bufferRange")), layout.select(groupElement("bufferRange")).byteSize())

    val heapOffset_VH: VarHandle = layout.varHandle(groupElement("heapOffset"))

    @Suppress("UNCHECKED_CAST")
    fun heapOffset(segment: MemorySegment): Long =
        heapOffset_VH.get(segment, 0L) as Long

    fun heapOffset(segment: MemorySegment, value: Long) =
        heapOffset_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT MTL4CopySparseBufferMappingOperation
 */
class MTL4CopySparseBufferMappingOperation {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            _NSRange.layout.withByteAlignment(8).withName("sourceRange"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("destinationOffset")
        ).withByteAlignment(8L).withName("MTL4CopySparseBufferMappingOperation")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    fun sourceRange(segment: MemorySegment): MemorySegment =
        segment.asSlice(layout.byteOffset(groupElement("sourceRange")), layout.select(groupElement("sourceRange")).byteSize())

    val destinationOffset_VH: VarHandle = layout.varHandle(groupElement("destinationOffset"))

    @Suppress("UNCHECKED_CAST")
    fun destinationOffset(segment: MemorySegment): Long =
        destinationOffset_VH.get(segment, 0L) as Long

    fun destinationOffset(segment: MemorySegment, value: Long) =
        destinationOffset_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT MTLIndirectCommandBufferExecutionRange
 */
class MTLIndirectCommandBufferExecutionRange {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("location"),
            ValueLayout.JAVA_INT.withByteAlignment(4).withName("length")
        ).withByteAlignment(4L).withName("MTLIndirectCommandBufferExecutionRange")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val location_VH: VarHandle = layout.varHandle(groupElement("location"))

    @Suppress("UNCHECKED_CAST")
    fun location(segment: MemorySegment): Int =
        location_VH.get(segment, 0L) as Int

    fun location(segment: MemorySegment, value: Int) =
        location_VH.set(segment, 0L, value)

    val length_VH: VarHandle = layout.varHandle(groupElement("length"))

    @Suppress("UNCHECKED_CAST")
    fun length(segment: MemorySegment): Int =
        length_VH.get(segment, 0L) as Int

    fun length(segment: MemorySegment, value: Int) =
        length_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : STRUCT MTLIntersectionFunctionBufferArguments
 */
class MTLIntersectionFunctionBufferArguments {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("intersectionFunctionBuffer"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("intersectionFunctionBufferSize"),
            ValueLayout.JAVA_LONG.withByteAlignment(8).withName("intersectionFunctionStride")
        ).withByteAlignment(8L).withName("MTLIntersectionFunctionBufferArguments")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(layout)

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): MemorySegment =
            allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout))

        fun asSlice(array: MemorySegment, index: Long): MemorySegment =
            array.asSlice(byteSize * index)

        fun reinterpret(addr: MemorySegment): MemorySegment =
            addr.reinterpret(byteSize)

        fun reinterpret(addr: MemorySegment, elementCount: Long): MemorySegment =
            addr.reinterpret(byteSize * elementCount)

    } // End companion object

    val intersectionFunctionBuffer_VH: VarHandle = layout.varHandle(groupElement("intersectionFunctionBuffer"))

    @Suppress("UNCHECKED_CAST")
    fun intersectionFunctionBuffer(segment: MemorySegment): Long =
        intersectionFunctionBuffer_VH.get(segment, 0L) as Long

    fun intersectionFunctionBuffer(segment: MemorySegment, value: Long) =
        intersectionFunctionBuffer_VH.set(segment, 0L, value)

    val intersectionFunctionBufferSize_VH: VarHandle = layout.varHandle(groupElement("intersectionFunctionBufferSize"))

    @Suppress("UNCHECKED_CAST")
    fun intersectionFunctionBufferSize(segment: MemorySegment): Long =
        intersectionFunctionBufferSize_VH.get(segment, 0L) as Long

    fun intersectionFunctionBufferSize(segment: MemorySegment, value: Long) =
        intersectionFunctionBufferSize_VH.set(segment, 0L, value)

    val intersectionFunctionStride_VH: VarHandle = layout.varHandle(groupElement("intersectionFunctionStride"))

    @Suppress("UNCHECKED_CAST")
    fun intersectionFunctionStride(segment: MemorySegment): Long =
        intersectionFunctionStride_VH.get(segment, 0L) as Long

    fun intersectionFunctionStride(segment: MemorySegment, value: Long) =
        intersectionFunctionStride_VH.set(segment, 0L, value)
} // End class

/**
 * {@snippet lang=c : typedef (Void)* MTLIOCommandBufferHandler;}
 */
typealias MTLIOCommandBufferHandler = MemorySegment

/**
 * {@snippet lang=c : typedef (Void)* MTLIOCompressionContext;}
 */
typealias MTLIOCompressionContext = MemorySegment

/**
 * {@snippet lang=c : typedef Long CMItemCount;}
 */
typealias CMItemCount = Long

/**
 * {@snippet lang=c : typedef Long CMItemIndex;}
 */
typealias CMItemIndex = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long CMBaseClassVersion;}
 */
typealias CMBaseClassVersion = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long CMStructVersion;}
 */
typealias CMStructVersion = Long

/**
 * {@snippet lang=c : typedef Int CMPersistentTrackID;}
 */
typealias CMPersistentTrackID = Int

/**
 * {@snippet lang=c : typedef LongLong CMTimeValue;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 4, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 7, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 6, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias CMTimeValue = Long

/**
 * {@snippet lang=c : typedef Int CMTimeScale;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 4, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 7, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 6, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias CMTimeScale = Int

/**
 * {@snippet lang=c : typedef LongLong CMTimeEpoch;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 4, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 7, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 6, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias CMTimeEpoch = Long

/**
 * {@snippet lang=c : STRUCT CMTime
 */
class CMTime internal constructor(internal val segment: MemorySegment) {
    companion object {
        val layout: GroupLayout = MemoryLayout.structLayout(
            ValueLayout.JAVA_LONG.withByteAlignment(4L).withName("value"),
            ValueLayout.JAVA_INT.withByteAlignment(4L).withName("timescale"),
            ValueLayout.JAVA_INT.withByteAlignment(4L).withName("flags"),
            ValueLayout.JAVA_LONG.withByteAlignment(4L).withName("epoch")
        ).withByteAlignment(4L).withName("CMTime")

        val byteSize: Long
            get() = layout.byteSize()

        fun allocate(allocator: SegmentAllocator): CMTime =
            CMTime(allocator.allocate(layout))

        fun allocateArray(elementCount: Long, allocator: SegmentAllocator): CMTimePointer =
            CMTimePointer(allocator.allocate(MemoryLayout.sequenceLayout(elementCount, layout)))

        internal fun asSlice(array: MemorySegment, index: Long): CMTime =
            CMTime(array.asSlice(byteSize * index, byteSize))

        internal fun reinterpret(addr: MemorySegment): CMTime =
            CMTime(addr.reinterpret(byteSize))

        internal fun reinterpret(addr: MemorySegment, elementCount: Long): CMTimePointer =
            CMTimePointer(addr.reinterpret(byteSize * elementCount))

    } // End companion object

    constructor(value: Long, timescale: Int, flags: CMTimeFlags, epoch: Long) : this(Arena.ofAuto().allocate(layout)) {
        value(value)
        timescale(timescale)
        flags(flags)
        epoch(epoch)
    }

    private val value_VH: VarHandle = layout.varHandle(groupElement("value"))

    fun value(): Long = value_VH.get(segment, 0L) as Long

    fun value(value: Long) =
        value_VH.set(segment, 0L, value)

    var value: Long
        get() = value()
        set(value) = value(value)

    private val timescale_VH: VarHandle = layout.varHandle(groupElement("timescale"))

    fun timescale(): Int = timescale_VH.get(segment, 0L) as Int

    fun timescale(value: Int) =
        timescale_VH.set(segment, 0L, value)

    var timescale: Int
        get() = timescale()
        set(value) = timescale(value)

    private val flags_VH: VarHandle = layout.varHandle(groupElement("flags"))

    fun flags(): CMTimeFlags = CMTimeFlags(Integer.toUnsignedLong(flags_VH.get(segment, 0L) as Int))

    fun flags(value: CMTimeFlags) =
        flags_VH.set(segment, 0L, value.rawValue.toInt())

    var flags: CMTimeFlags
        get() = flags()
        set(value) = flags(value)

    private val epoch_VH: VarHandle = layout.varHandle(groupElement("epoch"))

    fun epoch(): Long = epoch_VH.get(segment, 0L) as Long

    fun epoch(value: Long) =
        epoch_VH.set(segment, 0L, value)

    var epoch: Long
        get() = epoch()
        set(value) = epoch(value)
} // End class

class CMTimePointer internal constructor(internal val segment: MemorySegment) {
    fun pointed(index: Long = 0L): CMTime {
        val offset = CMTime.byteSize * index
        val bytes = CMTime.byteSize * (index + 1L)
        return CMTime(segment.reinterpret(bytes).asSlice(offset, CMTime.byteSize))
    }
}

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CMAttachmentMode;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 4, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 7, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 6, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias CMAttachmentMode = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CMBlockBufferFlags;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 4, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 7, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 6, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias CMBlockBufferFlags = Int

/**
 * {@snippet lang=c : typedef Float AudioSampleType;}
 */
@PlatformAvailability(platform = "all", deprecated = true, message = "The concept of canonical formats is deprecated")
typealias AudioSampleType = Float

/**
 * {@snippet lang=c : typedef Float AudioUnitSampleType;}
 */
@PlatformAvailability(platform = "all", deprecated = true, message = "The concept of canonical formats is deprecated")
typealias AudioUnitSampleType = Float

/**
 * {@snippet lang=c : typedef UNSIGNED = Int AudioFormatID;}
 */
typealias AudioFormatID = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int AudioFormatFlags;}
 */
typealias AudioFormatFlags = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int AudioChannelLabel;}
 */
typealias AudioChannelLabel = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int AudioChannelLayoutTag;}
 */
typealias AudioChannelLayoutTag = Int

/**
 * {@snippet lang=c : typedef Long AVAudioInteger;}
 */
typealias AVAudioInteger = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Long AVAudioUInteger;}
 */
typealias AVAudioUInteger = Long

/**
 * {@snippet lang=c : typedef UNSIGNED = Int AudioSessionID;}
 */
typealias AudioSessionID = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CMMediaType;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 4, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 7, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 6, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias CMMediaType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CMAudioCodecType;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 4, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 7, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 6, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias CMAudioCodecType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CMAudioFormatDescriptionMask;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 4, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 7, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 6, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias CMAudioFormatDescriptionMask = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CMPixelFormatType;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 4, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 7, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 6, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias CMPixelFormatType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CMVideoCodecType;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 4, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 7, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 6, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias CMVideoCodecType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CMTaggedBufferGroupFormatType;}
 */
typealias CMTaggedBufferGroupFormatType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CMMuxedStreamType;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 4, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 7, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 6, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias CMMuxedStreamType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CMClosedCaptionFormatType;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 4, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 7, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 6, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias CMClosedCaptionFormatType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CMTextFormatType;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 4, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 7, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 6, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias CMTextFormatType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CMTextDisplayFlags;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 4, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 7, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 6, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias CMTextDisplayFlags = Int

/**
 * {@snippet lang=c : typedef SIGNED = Char CMTextJustificationValue;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 4, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 7, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 6, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias CMTextJustificationValue = Byte

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CMSubtitleFormatType;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 4, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 7, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 6, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias CMSubtitleFormatType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CMTimeCodeFormatType;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 4, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 7, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 6, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias CMTimeCodeFormatType = Int

/**
 * {@snippet lang=c : typedef UNSIGNED = Int CMMetadataFormatType;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 4, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 7, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 6, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias CMMetadataFormatType = Int

/**
 * {@snippet lang=c : STRUCT opaqueCMSampleBuffer
 */
class opaqueCMSampleBufferPointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef (Declared(opaqueCMSampleBuffer))* CMSampleBufferRef;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 4, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 7, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 6, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias CMSampleBufferRef = opaqueCMSampleBufferPointer

/**
 * {@snippet lang=c : STRUCT OpaqueCMClock
 */
class OpaqueCMClockPointer internal constructor(internal val segment: MemorySegment)

/**
 * {@snippet lang=c : typedef (Declared(OpaqueCMClock))* CMClockRef;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 6, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 8, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", introducedMajor = 6, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
typealias CMClockRef = OpaqueCMClockPointer

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* AVVideoCodecType;}
 */
typealias AVVideoCodecType = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* AVVideoApertureMode;}
 */
typealias AVVideoApertureMode = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* AVMediaType;}
 */
typealias AVMediaType = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* AVVideoRange;}
 */
typealias AVVideoRange = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* AVMediaCharacteristic;}
 */
typealias AVMediaCharacteristic = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* AVFileType;}
 */
typealias AVFileType = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* AVFileTypeProfile;}
 */
typealias AVFileTypeProfile = MemorySegment

/**
 * {@snippet lang=c : typedef typedef NSString = (Void)* SCStreamFrameInfo;}
 */
@PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "maccatalyst", introducedMajor = 18, introducedMinor = 2, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 3, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "xros", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
typealias SCStreamFrameInfo = MemorySegment
