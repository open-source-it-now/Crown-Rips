package com.facebook.imageutils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.AbstractC7941I;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8219x;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\tJ%\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\tJ#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\tJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u0013\u0010\u001b\u001a\u00020\u0007*\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0018¨\u0006\u001c"}, m34231d2 = {"Lcom/facebook/imageutils/WebpUtil;", "", "<init>", "()V", "Ljava/io/InputStream;", "stream", "Lkotlin/Pair;", "", "getSize", "(Ljava/io/InputStream;)Lkotlin/Pair;", "e", "f", "g", "", "what", "", "with", "", "a", "([BLjava/lang/String;)Z", "header", "b", "([B)Ljava/lang/String;", "c", "(Ljava/io/InputStream;)I", "get2BytesAsInt", "h", "d", "imagepipeline-base_release"}, m34232k = 1, m34233mv = {2, 0, 0}, m34235xi = 48)
public final class WebpUtil {
    public static final WebpUtil INSTANCE = new WebpUtil();

    private WebpUtil() {
    }

    /* JADX INFO: renamed from: a */
    private final boolean m19799a(byte[] what, String with) {
        if (what.length != with.length()) {
            return false;
        }
        Iterable iterableI = AbstractC7967j.m34448I(what);
        if ((iterableI instanceof Collection) && ((Collection) iterableI).isEmpty()) {
            return true;
        }
        Iterator it = iterableI.iterator();
        while (it.hasNext()) {
            int iNextInt = ((AbstractC7941I) it).nextInt();
            if (((byte) with.charAt(iNextInt)) != what[iNextInt]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private final String m19800b(byte[] header) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : header) {
            sb2.append((char) (C8219x.m35267b(b10) & 65535));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: c */
    private final int m19801c(InputStream stream) {
        int iM19802d = m19802d(stream);
        int iM19802d2 = m19802d(stream);
        return (m19802d(stream) << 24) | (m19802d(stream) << 16) | (iM19802d2 << 8) | iM19802d;
    }

    /* JADX INFO: renamed from: d */
    private final int m19802d(InputStream inputStream) {
        return inputStream.read() & JfifUtil.MARKER_FIRST_BYTE;
    }

    /* JADX INFO: renamed from: e */
    private final Pair m19803e(InputStream stream) throws IOException {
        stream.skip(7L);
        int iM19802d = m19802d(stream);
        int iM19802d2 = m19802d(stream);
        int iM19802d3 = m19802d(stream);
        if (iM19802d == 157 && iM19802d2 == 1 && iM19802d3 == 42) {
            return new Pair(Integer.valueOf(get2BytesAsInt(stream)), Integer.valueOf(get2BytesAsInt(stream)));
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    private final Pair m19804f(InputStream stream) throws IOException {
        m19801c(stream);
        if (m19802d(stream) != 47) {
            return null;
        }
        int i10 = stream.read() & JfifUtil.MARKER_FIRST_BYTE;
        int i11 = stream.read();
        return new Pair(Integer.valueOf((i10 | ((i11 & 63) << 8)) + 1), Integer.valueOf((((stream.read() & 15) << 10) | ((stream.read() & JfifUtil.MARKER_FIRST_BYTE) << 2) | ((i11 & JfifUtil.MARKER_SOFn) >> 6)) + 1));
    }

    /* JADX INFO: renamed from: g */
    private final Pair m19805g(InputStream stream) throws IOException {
        stream.skip(8L);
        return new Pair(Integer.valueOf(m19806h(stream) + 1), Integer.valueOf(m19806h(stream) + 1));
    }

    public static final int get2BytesAsInt(InputStream stream) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        WebpUtil webpUtil = INSTANCE;
        return (webpUtil.m19802d(stream) << 8) | webpUtil.m19802d(stream);
    }

    public static final Pair<Integer, Integer> getSize(InputStream stream) {
        Pair<Integer, Integer> pairM19803e;
        Intrinsics.checkNotNullParameter(stream, "stream");
        byte[] bArr = new byte[4];
        try {
            try {
                stream.read(bArr);
                WebpUtil webpUtil = INSTANCE;
                if (webpUtil.m19799a(bArr, "RIFF")) {
                    webpUtil.m19801c(stream);
                    stream.read(bArr);
                    if (webpUtil.m19799a(bArr, "WEBP")) {
                        stream.read(bArr);
                        String strM19800b = webpUtil.m19800b(bArr);
                        int iHashCode = strM19800b.hashCode();
                        if (iHashCode == 2640674) {
                            if (strM19800b.equals("VP8 ")) {
                                pairM19803e = webpUtil.m19803e(stream);
                                return pairM19803e;
                            }
                            return null;
                        }
                        if (iHashCode == 2640718) {
                            if (!strM19800b.equals("VP8L")) {
                                return null;
                            }
                            pairM19803e = webpUtil.m19804f(stream);
                            return pairM19803e;
                        }
                        if (iHashCode != 2640730 || !strM19800b.equals("VP8X")) {
                            return null;
                        }
                        pairM19803e = webpUtil.m19805g(stream);
                        try {
                            return pairM19803e;
                        } catch (IOException e10) {
                            return pairM19803e;
                        }
                    }
                }
                try {
                    return null;
                } catch (IOException e11) {
                    return null;
                }
            } catch (IOException e12) {
                e12.printStackTrace();
            }
        } finally {
            try {
                stream.close();
            } catch (IOException e13) {
                e13.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private final int m19806h(InputStream stream) {
        return (m19802d(stream) << 16) | (m19802d(stream) << 8) | m19802d(stream);
    }
}
