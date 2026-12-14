package p367e4;

import kotlin.ranges.AbstractC8056f;

/* JADX INFO: renamed from: e4.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6160d {
    /* JADX INFO: renamed from: a */
    public static final float m26409a(float f10, float f11) {
        float fPow;
        if (f10 < Math.abs(f11)) {
            float f12 = 1;
            fPow = f12 + ((float) Math.pow((f10 / Math.abs(f11)) - f12, 3));
        } else {
            fPow = 1.0f;
        }
        return AbstractC8056f.m34707b(f10 + (f11 * fPow), 0.0f);
    }
}
