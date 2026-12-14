package p401h0;

import android.view.animation.Interpolator;

/* JADX INFO: renamed from: h0.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractInterpolatorC6701d implements Interpolator {

    /* JADX INFO: renamed from: a */
    private final float[] f26527a;

    /* JADX INFO: renamed from: b */
    private final float f26528b;

    protected AbstractInterpolatorC6701d(float[] fArr) {
        this.f26527a = fArr;
        this.f26528b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f10) {
        if (f10 >= 1.0f) {
            return 1.0f;
        }
        if (f10 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f26527a;
        int iMin = Math.min((int) ((fArr.length - 1) * f10), fArr.length - 2);
        float f11 = this.f26528b;
        float f12 = (f10 - (iMin * f11)) / f11;
        float[] fArr2 = this.f26527a;
        float f13 = fArr2[iMin];
        return f13 + (f12 * (fArr2[iMin + 1] - f13));
    }
}
