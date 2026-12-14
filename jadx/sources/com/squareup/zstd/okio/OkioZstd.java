package com.squareup.zstd.okio;

import com.squareup.zstd.Zstd;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.AbstractC8560s;
import okio.InterfaceC8537E;
import okio.InterfaceC8538F;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0003*\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\"\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34231d2 = {"Lokio/E;", "zstdCompress", "(Lokio/E;)Lokio/E;", "Lokio/F;", "zstdDecompress", "(Lokio/F;)Lokio/F;", "", "emptyByteArray", "[B", "getEmptyByteArray", "()[B", "zstd-kmp-okio_release"}, m34232k = 2, m34233mv = {2, 2, 0}, m34235xi = 48)
public final class OkioZstd {
    private static final byte[] emptyByteArray = new byte[0];

    public static final byte[] getEmptyByteArray() {
        return emptyByteArray;
    }

    public static final InterfaceC8537E zstdCompress(InterfaceC8537E interfaceC8537E) {
        Intrinsics.checkNotNullParameter(interfaceC8537E, "<this>");
        return new ZstdCompressSink(AbstractC8560s.m37039c(interfaceC8537E), Zstd.zstdCompressor());
    }

    public static final InterfaceC8538F zstdDecompress(InterfaceC8538F interfaceC8538F) {
        Intrinsics.checkNotNullParameter(interfaceC8538F, "<this>");
        return new ZstdDecompressSource(AbstractC8560s.m37040d(interfaceC8538F), Zstd.zstdDecompressor());
    }
}
