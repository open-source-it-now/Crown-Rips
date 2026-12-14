package p024C;

import android.graphics.Color;
import com.facebook.imageutils.JfifUtil;

/* JADX INFO: renamed from: C.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0225d {

    /* JADX INFO: renamed from: a */
    private static final ThreadLocal f884a = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    public static void m877a(int i10, int i11, int i12, double[] dArr) {
        if (dArr.length != 3) {
            throw new IllegalArgumentException("outXyz must have a length of 3.");
        }
        double d10 = ((double) i10) / 255.0d;
        double dPow = d10 < 0.04045d ? d10 / 12.92d : Math.pow((d10 + 0.055d) / 1.055d, 2.4d);
        double d11 = ((double) i11) / 255.0d;
        double dPow2 = d11 < 0.04045d ? d11 / 12.92d : Math.pow((d11 + 0.055d) / 1.055d, 2.4d);
        double d12 = ((double) i12) / 255.0d;
        double dPow3 = d12 < 0.04045d ? d12 / 12.92d : Math.pow((d12 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.4124d * dPow) + (0.3576d * dPow2) + (0.1805d * dPow3)) * 100.0d;
        dArr[1] = ((0.2126d * dPow) + (0.7152d * dPow2) + (0.0722d * dPow3)) * 100.0d;
        dArr[2] = ((dPow * 0.0193d) + (dPow2 * 0.1192d) + (dPow3 * 0.9505d)) * 100.0d;
    }

    /* JADX INFO: renamed from: b */
    public static int m878b(double d10, double d11, double d12) {
        double d13 = (((3.2406d * d10) + ((-1.5372d) * d11)) + ((-0.4986d) * d12)) / 100.0d;
        double d14 = ((((-0.9689d) * d10) + (1.8758d * d11)) + (0.0415d * d12)) / 100.0d;
        double d15 = (((0.0557d * d10) + ((-0.204d) * d11)) + (1.057d * d12)) / 100.0d;
        return Color.rgb(m885i((int) Math.round((d13 > 0.0031308d ? (Math.pow(d13, 0.4166666666666667d) * 1.055d) - 0.055d : d13 * 12.92d) * 255.0d), 0, JfifUtil.MARKER_FIRST_BYTE), m885i((int) Math.round((d14 > 0.0031308d ? (Math.pow(d14, 0.4166666666666667d) * 1.055d) - 0.055d : d14 * 12.92d) * 255.0d), 0, JfifUtil.MARKER_FIRST_BYTE), m885i((int) Math.round((d15 > 0.0031308d ? (Math.pow(d15, 0.4166666666666667d) * 1.055d) - 0.055d : d15 * 12.92d) * 255.0d), 0, JfifUtil.MARKER_FIRST_BYTE));
    }

    /* JADX INFO: renamed from: c */
    public static int m879c(int i10, int i11, float f10) {
        float f11 = 1.0f - f10;
        return Color.argb((int) ((Color.alpha(i10) * f11) + (Color.alpha(i11) * f10)), (int) ((Color.red(i10) * f11) + (Color.red(i11) * f10)), (int) ((Color.green(i10) * f11) + (Color.green(i11) * f10)), (int) ((Color.blue(i10) * f11) + (Color.blue(i11) * f10)));
    }

    /* JADX INFO: renamed from: d */
    public static double m880d(int i10) {
        double[] dArrM886j = m886j();
        m881e(i10, dArrM886j);
        return dArrM886j[1] / 100.0d;
    }

    /* JADX INFO: renamed from: e */
    public static void m881e(int i10, double[] dArr) {
        m877a(Color.red(i10), Color.green(i10), Color.blue(i10), dArr);
    }

    /* JADX INFO: renamed from: f */
    private static int m882f(int i10, int i11) {
        return 255 - (((255 - i11) * (255 - i10)) / JfifUtil.MARKER_FIRST_BYTE);
    }

    /* JADX INFO: renamed from: g */
    public static int m883g(int i10, int i11) {
        int iAlpha = Color.alpha(i11);
        int iAlpha2 = Color.alpha(i10);
        int iM882f = m882f(iAlpha2, iAlpha);
        return Color.argb(iM882f, m884h(Color.red(i10), iAlpha2, Color.red(i11), iAlpha, iM882f), m884h(Color.green(i10), iAlpha2, Color.green(i11), iAlpha, iM882f), m884h(Color.blue(i10), iAlpha2, Color.blue(i11), iAlpha, iM882f));
    }

    /* JADX INFO: renamed from: h */
    private static int m884h(int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            return 0;
        }
        return (((i10 * JfifUtil.MARKER_FIRST_BYTE) * i11) + ((i12 * i13) * (255 - i11))) / (i14 * JfifUtil.MARKER_FIRST_BYTE);
    }

    /* JADX INFO: renamed from: i */
    private static int m885i(int i10, int i11, int i12) {
        return i10 < i11 ? i11 : Math.min(i10, i12);
    }

    /* JADX INFO: renamed from: j */
    private static double[] m886j() {
        ThreadLocal threadLocal = f884a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr != null) {
            return dArr;
        }
        double[] dArr2 = new double[3];
        threadLocal.set(dArr2);
        return dArr2;
    }

    /* JADX INFO: renamed from: k */
    public static int m887k(int i10, int i11) {
        if (i11 < 0 || i11 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i10 & 16777215) | (i11 << 24);
    }
}
