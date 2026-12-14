package p303Z2;

import android.graphics.Matrix;
import kotlin.jvm.internal.Intrinsics;
import p098I1.C0919f;
import p135L2.C1306f;
import p135L2.C1307g;
import p207R2.C2141k;

/* JADX INFO: renamed from: Z2.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3122e {

    /* JADX INFO: renamed from: a */
    public static final C3122e f11147a = new C3122e();

    /* JADX INFO: renamed from: b */
    public static final C0919f f11148b;

    static {
        C0919f c0919fM3484b = C0919f.m3484b(2, 7, 4, 5);
        Intrinsics.checkNotNullExpressionValue(c0919fM3484b, "of(...)");
        f11148b = c0919fM3484b;
    }

    private C3122e() {
    }

    /* JADX INFO: renamed from: a */
    public static final int m12166a(int i10) {
        return Math.max(1, 8 / i10);
    }

    /* JADX INFO: renamed from: b */
    public static final float m12167b(C1306f c1306f, int i10, int i11) {
        if (c1306f == null) {
            return 1.0f;
        }
        float f10 = i10;
        float f11 = i11;
        float fMax = Math.max(c1306f.f4326a / f10, c1306f.f4327b / f11);
        float f12 = f10 * fMax;
        float f13 = c1306f.f4328c;
        if (f12 > f13) {
            fMax = f13 / f10;
        }
        return f11 * fMax > f13 ? f13 / f11 : fMax;
    }

    /* JADX INFO: renamed from: c */
    private final int m12168c(C2141k c2141k) {
        int iM8208c0 = c2141k.m8208c0();
        if (iM8208c0 == 90 || iM8208c0 == 180 || iM8208c0 == 270) {
            return c2141k.m8208c0();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static final int m12169d(C1307g rotationOptions, C2141k encodedImage) {
        Intrinsics.checkNotNullParameter(rotationOptions, "rotationOptions");
        Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
        int iM8196F1 = encodedImage.m8196F1();
        C0919f c0919f = f11148b;
        int iIndexOf = c0919f.indexOf(Integer.valueOf(iM8196F1));
        if (iIndexOf < 0) {
            throw new IllegalArgumentException("Only accepts inverted exif orientations");
        }
        E e10 = c0919f.get((iIndexOf + ((!rotationOptions.m4906h() ? rotationOptions.m4904f() : 0) / 90)) % c0919f.size());
        Intrinsics.checkNotNullExpressionValue(e10, "get(...)");
        return ((Number) e10).intValue();
    }

    /* JADX INFO: renamed from: e */
    public static final int m12170e(C1307g rotationOptions, C2141k encodedImage) {
        Intrinsics.checkNotNullParameter(rotationOptions, "rotationOptions");
        Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
        if (!rotationOptions.m4905g()) {
            return 0;
        }
        int iM12168c = f11147a.m12168c(encodedImage);
        return rotationOptions.m4906h() ? iM12168c : (iM12168c + rotationOptions.m4904f()) % 360;
    }

    /* JADX INFO: renamed from: f */
    public static final int m12171f(C1307g rotationOptions, C1306f c1306f, C2141k encodedImage, boolean z10) {
        Intrinsics.checkNotNullParameter(rotationOptions, "rotationOptions");
        Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
        if (!z10 || c1306f == null) {
            return 8;
        }
        int iM12170e = m12170e(rotationOptions, encodedImage);
        int iM12169d = f11148b.contains(Integer.valueOf(encodedImage.m8196F1())) ? m12169d(rotationOptions, encodedImage) : 0;
        boolean z11 = iM12170e == 90 || iM12170e == 270 || iM12169d == 5 || iM12169d == 7;
        int iM12176k = m12176k(m12167b(c1306f, z11 ? encodedImage.getHeight() : encodedImage.getWidth(), z11 ? encodedImage.getWidth() : encodedImage.getHeight()), c1306f.f4329d);
        if (iM12176k > 8) {
            return 8;
        }
        if (iM12176k < 1) {
            return 1;
        }
        return iM12176k;
    }

    /* JADX INFO: renamed from: g */
    public static final Matrix m12172g(C2141k encodedImage, C1307g rotationOptions) {
        Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
        Intrinsics.checkNotNullParameter(rotationOptions, "rotationOptions");
        if (f11148b.contains(Integer.valueOf(encodedImage.m8196F1()))) {
            return f11147a.m12173h(m12169d(rotationOptions, encodedImage));
        }
        int iM12170e = m12170e(rotationOptions, encodedImage);
        if (iM12170e == 0) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.setRotate(iM12170e);
        return matrix;
    }

    /* JADX INFO: renamed from: h */
    private final Matrix m12173h(int i10) {
        Matrix matrix = new Matrix();
        if (i10 == 2) {
            matrix.setScale(-1.0f, 1.0f);
            return matrix;
        }
        if (i10 == 7) {
            matrix.setRotate(-90.0f);
            matrix.postScale(-1.0f, 1.0f);
            return matrix;
        }
        if (i10 == 4) {
            matrix.setRotate(180.0f);
            matrix.postScale(-1.0f, 1.0f);
            return matrix;
        }
        if (i10 != 5) {
            return null;
        }
        matrix.setRotate(90.0f);
        matrix.postScale(-1.0f, 1.0f);
        return matrix;
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m12174i(int i10) {
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m12175j(int i10) {
        return i10 >= 0 && i10 <= 270 && i10 % 90 == 0;
    }

    /* JADX INFO: renamed from: k */
    public static final int m12176k(float f10, float f11) {
        return (int) (f11 + (f10 * 8));
    }
}
