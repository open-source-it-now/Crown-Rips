package p303Z2;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p039D2.C0433b;
import p110J1.AbstractC1026a;
import p135L2.C1306f;
import p135L2.C1307g;
import p207R2.C2141k;

/* JADX INFO: renamed from: Z2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3118a {

    /* JADX INFO: renamed from: a */
    public static final C3118a f11145a = new C3118a();

    private C3118a() {
    }

    /* JADX INFO: renamed from: a */
    public static final float m12155a(C1307g rotationOptions, C1306f c1306f, C2141k encodedImage) {
        Intrinsics.checkNotNullParameter(rotationOptions, "rotationOptions");
        Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
        if (!C2141k.m8190k1(encodedImage)) {
            throw new IllegalStateException("Check failed.");
        }
        if (c1306f == null || c1306f.f4327b <= 0 || c1306f.f4326a <= 0 || encodedImage.getWidth() == 0 || encodedImage.getHeight() == 0) {
            return 1.0f;
        }
        int iM12158d = f11145a.m12158d(rotationOptions, encodedImage);
        boolean z10 = iM12158d == 90 || iM12158d == 270;
        int height = z10 ? encodedImage.getHeight() : encodedImage.getWidth();
        int width = z10 ? encodedImage.getWidth() : encodedImage.getHeight();
        float f10 = c1306f.f4326a / height;
        float f11 = c1306f.f4327b / width;
        float fB = AbstractC8056f.m34707b(f10, f11);
        AbstractC1026a.m3939A("DownsampleUtil", "Downsample - Specified size: %dx%d, image size: %dx%d ratio: %.1f x %.1f, ratio: %.3f", Integer.valueOf(c1306f.f4326a), Integer.valueOf(c1306f.f4327b), Integer.valueOf(height), Integer.valueOf(width), Float.valueOf(f10), Float.valueOf(f11), Float.valueOf(fB));
        return fB;
    }

    /* JADX INFO: renamed from: b */
    public static final int m12156b(C1307g rotationOptions, C1306f c1306f, C2141k encodedImage, int i10) {
        Intrinsics.checkNotNullParameter(rotationOptions, "rotationOptions");
        Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
        if (!C2141k.m8190k1(encodedImage)) {
            return 1;
        }
        float fM12155a = m12155a(rotationOptions, c1306f, encodedImage);
        int iM12160f = encodedImage.m8192A() == C0433b.f1495b ? m12160f(fM12155a) : m12159e(fM12155a);
        int iMax = Math.max(encodedImage.getHeight(), encodedImage.getWidth());
        float f10 = c1306f != null ? c1306f.f4328c : i10;
        while (iMax / iM12160f > f10) {
            iM12160f = encodedImage.m8192A() == C0433b.f1495b ? iM12160f * 2 : iM12160f + 1;
        }
        return iM12160f;
    }

    /* JADX INFO: renamed from: c */
    public static final int m12157c(C2141k encodedImage, int i10, int i11) {
        Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
        int iM8205U = encodedImage.m8205U();
        while ((((encodedImage.getWidth() * encodedImage.getHeight()) * i10) / iM8205U) / iM8205U > i11) {
            iM8205U *= 2;
        }
        return iM8205U;
    }

    /* JADX INFO: renamed from: d */
    private final int m12158d(C1307g c1307g, C2141k c2141k) {
        if (!c1307g.m4906h()) {
            return 0;
        }
        int iM8208c0 = c2141k.m8208c0();
        if (iM8208c0 == 0 || iM8208c0 == 90 || iM8208c0 == 180 || iM8208c0 == 270) {
            return iM8208c0;
        }
        throw new IllegalStateException("Check failed.");
    }

    /* JADX INFO: renamed from: e */
    public static final int m12159e(float f10) {
        if (f10 > 0.6666667f) {
            return 1;
        }
        int i10 = 2;
        while (true) {
            double d10 = i10;
            if ((1.0d / d10) + ((1.0d / (Math.pow(d10, 2.0d) - d10)) * ((double) 0.33333334f)) <= f10) {
                return i10 - 1;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: f */
    public static final int m12160f(float f10) {
        if (f10 > 0.6666667f) {
            return 1;
        }
        int i10 = 2;
        while (true) {
            int i11 = i10 * 2;
            double d10 = 1.0d / ((double) i11);
            if (d10 + (((double) 0.33333334f) * d10) <= f10) {
                return i10;
            }
            i10 = i11;
        }
    }
}
