package p379f2;

import android.graphics.Matrix;
import android.graphics.Rect;

/* JADX INFO: renamed from: f2.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C6443s extends AbstractC6440p {

    /* JADX INFO: renamed from: l */
    public static final InterfaceC6441q f24891l = new C6443s();

    private C6443s() {
    }

    @Override // p379f2.AbstractC6440p
    /* JADX INFO: renamed from: b */
    public void mo21333b(Matrix matrix, Rect rect, int i10, int i11, float f10, float f11, float f12, float f13) {
        float fWidth;
        float fHeight;
        if (f13 > f12) {
            fWidth = rect.left + ((rect.width() - (i10 * f13)) * 0.5f);
            fHeight = rect.top;
            f12 = f13;
        } else {
            fWidth = rect.left;
            fHeight = ((rect.height() - (i11 * f12)) * 0.5f) + rect.top;
        }
        matrix.setScale(f12, f12);
        matrix.postTranslate((int) (fWidth + 0.5f), (int) (fHeight + 0.5f));
    }

    public String toString() {
        return "center_crop";
    }
}
