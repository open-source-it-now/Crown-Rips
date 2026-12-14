package com.squareup.zstd;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000¨\u0006\u0002"}, m34231d2 = {"loadNativeLibrary", "", "zstd-kmp_release"}, m34232k = 2, m34233mv = {2, 2, 0}, m34235xi = 48)
public final class AndroidZstdKt {
    public static final void loadNativeLibrary() {
        System.loadLibrary("zstd-kmp");
    }
}
