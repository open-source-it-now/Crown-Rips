package com.facebook.imageutils;

import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0016B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u000f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J/\u0010\u0014\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0016\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u001c¨\u0006 "}, m34231d2 = {"Lcom/facebook/imageutils/TiffUtil;", "", "<init>", "()V", "", "orientation", "getAutoRotateAngleFromOrientation", "(I)I", "Ljava/io/InputStream;", "stream", "length", "readOrientationFromTIFF", "(Ljava/io/InputStream;I)I", "Lcom/facebook/imageutils/TiffUtil$a;", "tiffHeader", "c", "(Ljava/io/InputStream;ILcom/facebook/imageutils/TiffUtil$a;)I", "", "isLittleEndian", "tagToFind", "b", "(Ljava/io/InputStream;IZI)I", "a", "(Ljava/io/InputStream;IZ)I", "Ljava/lang/Class;", "Ljava/lang/Class;", "TAG", "TIFF_BYTE_ORDER_BIG_END", "I", "TIFF_BYTE_ORDER_LITTLE_END", "TIFF_TAG_ORIENTATION", "TIFF_TYPE_SHORT", "imagepipeline-base_release"}, m34232k = 1, m34233mv = {2, 0, 0}, m34235xi = 48)
public final class TiffUtil {
    public static final int TIFF_BYTE_ORDER_BIG_END = 1296891946;
    public static final int TIFF_BYTE_ORDER_LITTLE_END = 1229531648;
    public static final int TIFF_TAG_ORIENTATION = 274;
    public static final int TIFF_TYPE_SHORT = 3;
    public static final TiffUtil INSTANCE = new TiffUtil();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private static final Class TAG = TiffUtil.class;

    /* JADX INFO: renamed from: com.facebook.imageutils.TiffUtil$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C4452a {

        /* JADX INFO: renamed from: a */
        private boolean f18021a;

        /* JADX INFO: renamed from: b */
        private int f18022b;

        /* JADX INFO: renamed from: c */
        private int f18023c;

        /* JADX INFO: renamed from: a */
        public final int m19793a() {
            return this.f18022b;
        }

        /* JADX INFO: renamed from: b */
        public final int m19794b() {
            return this.f18023c;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m19795c() {
            return this.f18021a;
        }

        /* JADX INFO: renamed from: d */
        public final void m19796d(int i10) {
            this.f18022b = i10;
        }

        /* JADX INFO: renamed from: e */
        public final void m19797e(int i10) {
            this.f18023c = i10;
        }

        /* JADX INFO: renamed from: f */
        public final void m19798f(boolean z10) {
            this.f18021a = z10;
        }
    }

    private TiffUtil() {
    }

    /* JADX INFO: renamed from: a */
    private final int m19790a(InputStream stream, int length, boolean isLittleEndian) {
        if (length >= 10 && StreamProcessor.readPackedInt(stream, 2, isLittleEndian) == 3 && StreamProcessor.readPackedInt(stream, 4, isLittleEndian) == 1) {
            return StreamProcessor.readPackedInt(stream, 2, isLittleEndian);
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    private final int m19791b(InputStream stream, int length, boolean isLittleEndian, int tagToFind) throws IOException {
        if (length < 14) {
            return 0;
        }
        int packedInt = StreamProcessor.readPackedInt(stream, 2, isLittleEndian);
        int i10 = length - 2;
        while (true) {
            int i11 = packedInt - 1;
            if (packedInt <= 0 || i10 < 12) {
                break;
            }
            int i12 = i10 - 2;
            if (StreamProcessor.readPackedInt(stream, 2, isLittleEndian) == tagToFind) {
                return i12;
            }
            stream.skip(10L);
            i10 -= 12;
            packedInt = i11;
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    private final int m19792c(InputStream stream, int length, C4452a tiffHeader) {
        if (length <= 8) {
            return 0;
        }
        tiffHeader.m19796d(StreamProcessor.readPackedInt(stream, 4, false));
        if (tiffHeader.m19793a() != 1229531648 && tiffHeader.m19793a() != 1296891946) {
            AbstractC1026a.m3955f(TAG, "Invalid TIFF header");
            return 0;
        }
        tiffHeader.m19798f(tiffHeader.m19793a() == 1229531648);
        tiffHeader.m19797e(StreamProcessor.readPackedInt(stream, 4, tiffHeader.m19795c()));
        int i10 = length - 8;
        if (tiffHeader.m19794b() >= 8 && tiffHeader.m19794b() - 8 <= i10) {
            return i10;
        }
        AbstractC1026a.m3955f(TAG, "Invalid offset");
        return 0;
    }

    public static final int getAutoRotateAngleFromOrientation(int orientation) {
        if (orientation == 0 || orientation == 1) {
            return 0;
        }
        if (orientation == 3) {
            return 180;
        }
        if (orientation != 6) {
            return orientation != 8 ? 0 : 270;
        }
        return 90;
    }

    public static final int readOrientationFromTIFF(InputStream stream, int length) throws IOException {
        Intrinsics.checkNotNullParameter(stream, "stream");
        C4452a c4452a = new C4452a();
        TiffUtil tiffUtil = INSTANCE;
        int iM19792c = tiffUtil.m19792c(stream, length, c4452a);
        int iM19794b = c4452a.m19794b() - 8;
        if (iM19792c == 0 || iM19794b > iM19792c) {
            return 0;
        }
        stream.skip(iM19794b);
        return tiffUtil.m19790a(stream, tiffUtil.m19791b(stream, iM19792c - iM19794b, c4452a.m19795c(), TIFF_TAG_ORIENTATION), c4452a.m19795c());
    }
}
