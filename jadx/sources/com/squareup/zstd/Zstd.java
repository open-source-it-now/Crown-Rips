package com.squareup.zstd;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"com/squareup/zstd/Zstd__ZstdKt", "com/squareup/zstd/Zstd__Zstd_jniKt"}, m34232k = 4, m34233mv = {2, 2, 0}, m34235xi = 48)
public final class Zstd {
    public static final int ZSTD_e_continue = 0;
    public static final int ZSTD_e_end = 2;
    public static final int ZSTD_e_flush = 1;

    public static final String getErrorName(long j10) {
        return Zstd__Zstd_jniKt.getErrorName(j10);
    }

    public static final ZstdCompressor zstdCompressor() {
        return Zstd__Zstd_jniKt.zstdCompressor();
    }

    public static final ZstdDecompressor zstdDecompressor() {
        return Zstd__Zstd_jniKt.zstdDecompressor();
    }
}
