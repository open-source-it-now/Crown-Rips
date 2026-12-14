package p379f2;

import android.graphics.Matrix;
import android.graphics.Rect;

/* JADX INFO: renamed from: f2.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C6449y extends AbstractC6440p {

    /* JADX INFO: renamed from: l */
    public static final InterfaceC6441q f24897l = new C6449y();

    private C6449y() {
    }

    @Override // p379f2.AbstractC6440p
    /* JADX INFO: renamed from: b */
    public void mo21333b(Matrix matrix, Rect rect, int i10, int i11, float f10, float f11, float f12, float f13) {
        float f14 = rect.left;
        float fHeight = rect.top + ((rect.height() - (i11 * f12)) * 0.5f);
        matrix.setScale(f12, f12);
        matrix.postTranslate((int) (f14 + 0.5f), (int) (fHeight + 0.5f));
    }

    public String toString() {
        return "fit_x";
    }
}
