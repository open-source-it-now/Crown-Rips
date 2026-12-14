package p185P4;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import p401h0.C6698a;
import p401h0.C6699b;
import p401h0.C6700c;

/* JADX INFO: renamed from: P4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1910a {

    /* JADX INFO: renamed from: a */
    public static final TimeInterpolator f6817a = new LinearInterpolator();

    /* JADX INFO: renamed from: b */
    public static final TimeInterpolator f6818b = new C6699b();

    /* JADX INFO: renamed from: c */
    public static final TimeInterpolator f6819c = new C6698a();

    /* JADX INFO: renamed from: d */
    public static final TimeInterpolator f6820d = new C6700c();

    /* JADX INFO: renamed from: e */
    public static final TimeInterpolator f6821e = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a */
    public static float m7384a(float f10, float f11, float f12) {
        return f10 + (f12 * (f11 - f10));
    }

    /* JADX INFO: renamed from: b */
    public static float m7385b(float f10, float f11, float f12, float f13, float f14) {
        if (f14 <= f12) {
            return f10;
        }
        return f14 >= f13 ? f11 : m7384a(f10, f11, (f14 - f12) / (f13 - f12));
    }

    /* JADX INFO: renamed from: c */
    public static int m7386c(int i10, int i11, float f10) {
        return i10 + Math.round(f10 * (i11 - i10));
    }
}
