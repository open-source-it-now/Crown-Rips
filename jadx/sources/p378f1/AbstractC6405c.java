package p378f1;

import com.facebook.imageutils.JfifUtil;

/* JADX INFO: renamed from: f1.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6405c {
    /* JADX INFO: renamed from: a */
    private static float m27300a(float f10) {
        return f10 <= 0.04045f ? f10 / 12.92f : (float) Math.pow((f10 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    /* JADX INFO: renamed from: b */
    private static float m27301b(float f10) {
        return f10 <= 0.0031308f ? f10 * 12.92f : (float) ((Math.pow(f10, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    /* JADX INFO: renamed from: c */
    public static int m27302c(float f10, int i10, int i11) {
        if (i10 == i11 || f10 <= 0.0f) {
            return i10;
        }
        if (f10 >= 1.0f) {
            return i11;
        }
        float f11 = ((i10 >> 24) & JfifUtil.MARKER_FIRST_BYTE) / 255.0f;
        float f12 = ((i10 >> 16) & JfifUtil.MARKER_FIRST_BYTE) / 255.0f;
        float f13 = ((i10 >> 8) & JfifUtil.MARKER_FIRST_BYTE) / 255.0f;
        float f14 = (i10 & JfifUtil.MARKER_FIRST_BYTE) / 255.0f;
        float f15 = ((i11 >> 24) & JfifUtil.MARKER_FIRST_BYTE) / 255.0f;
        float f16 = ((i11 >> 16) & JfifUtil.MARKER_FIRST_BYTE) / 255.0f;
        float f17 = ((i11 >> 8) & JfifUtil.MARKER_FIRST_BYTE) / 255.0f;
        float f18 = (i11 & JfifUtil.MARKER_FIRST_BYTE) / 255.0f;
        float fM27300a = m27300a(f12);
        float fM27300a2 = m27300a(f13);
        float fM27300a3 = m27300a(f14);
        float fM27300a4 = m27300a(f16);
        float f19 = f11 + ((f15 - f11) * f10);
        float fM27300a5 = fM27300a2 + ((m27300a(f17) - fM27300a2) * f10);
        float fM27300a6 = fM27300a3 + (f10 * (m27300a(f18) - fM27300a3));
        return (Math.round(m27301b(fM27300a + ((fM27300a4 - fM27300a) * f10)) * 255.0f) << 16) | (Math.round(f19 * 255.0f) << 24) | (Math.round(m27301b(fM27300a5) * 255.0f) << 8) | Math.round(m27301b(fM27300a6) * 255.0f);
    }
}
