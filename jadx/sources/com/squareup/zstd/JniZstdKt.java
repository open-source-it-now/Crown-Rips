package com.squareup.zstd;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\t\u0010\u0004\u001a\u00020\u0001H\u0081 \u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0001H\u0081 \u001a\t\u0010\b\u001a\u00020\u0001H\u0081 \u001a\t\u0010\t\u001a\u00020\u0001H\u0081 \"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\n"}, m34231d2 = {"jniZstdPointer", "", "getJniZstdPointer", "()J", "createJniZstd", "jniGetErrorName", "", "code", "createZstdCompressor", "createZstdDecompressor", "zstd-kmp_release"}, m34232k = 2, m34233mv = {2, 2, 0}, m34235xi = 48)
public final class JniZstdKt {
    private static final long jniZstdPointer;

    static {
        AndroidZstdKt.loadNativeLibrary();
        jniZstdPointer = createJniZstd();
    }

    public static final native long createJniZstd();

    public static final native long createZstdCompressor();

    public static final native long createZstdDecompressor();

    public static final long getJniZstdPointer() {
        return jniZstdPointer;
    }

    public static final native String jniGetErrorName(long j10);
}
