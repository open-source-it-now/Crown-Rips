package p379f2;

import android.graphics.Matrix;
import android.graphics.Rect;

/* JADX INFO: renamed from: f2.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C6420B extends AbstractC6440p {

    /* JADX INFO: renamed from: l */
    public static final InterfaceC6441q f24753l = new C6420B();

    private C6420B() {
    }

    @Override // p379f2.AbstractC6440p
    /* JADX INFO: renamed from: b */
    public void mo21333b(Matrix matrix, Rect rect, int i10, int i11, float f10, float f11, float f12, float f13) {
        float fMax;
        float f14;
        if (f13 > f12) {
            float f15 = i10 * f13;
            fMax = rect.left + Math.max(Math.min((rect.width() * 0.5f) - (f10 * f15), 0.0f), rect.width() - f15);
            f14 = rect.top;
            f12 = f13;
        } else {
            float f16 = rect.left;
            float f17 = i11 * f12;
            float fMax2 = Math.max(Math.min((rect.height() * 0.5f) - (f11 * f17), 0.0f), rect.height() - f17) + rect.top;
            fMax = f16;
            f14 = fMax2;
        }
        matrix.setScale(f12, f12);
        matrix.postTranslate((int) (fMax + 0.5f), (int) (f14 + 0.5f));
    }

    public String toString() {
        return "focus_crop";
    }
}
