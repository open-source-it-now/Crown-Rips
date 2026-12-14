package com.squareup.zstd;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m34231d2 = {"getErrorName", "", "code", "", "zstdCompressor", "Lcom/squareup/zstd/ZstdCompressor;", "zstdDecompressor", "Lcom/squareup/zstd/ZstdDecompressor;", "zstd-kmp_release"}, m34232k = 5, m34233mv = {2, 2, 0}, m34235xi = 48, m34236xs = "com/squareup/zstd/Zstd")
final /* synthetic */ class Zstd__Zstd_jniKt {
    public static final String getErrorName(long j10) {
        return JniZstdKt.jniGetErrorName(j10);
    }

    public static final ZstdCompressor zstdCompressor() {
        return new JniZstdCompressor();
    }

    public static final ZstdDecompressor zstdDecompressor() {
        return new JniZstdDecompressor();
    }
}
