package p379f2;

import android.graphics.Matrix;
import android.graphics.Rect;

/* JADX INFO: renamed from: f2.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C6419A extends AbstractC6440p {

    /* JADX INFO: renamed from: l */
    public static final InterfaceC6441q f24752l = new C6419A();

    private C6419A() {
    }

    @Override // p379f2.AbstractC6440p
    /* JADX INFO: renamed from: b */
    public void mo21333b(Matrix matrix, Rect rect, int i10, int i11, float f10, float f11, float f12, float f13) {
        float fWidth = rect.left + ((rect.width() - (i10 * f13)) * 0.5f);
        float f14 = rect.top;
        matrix.setScale(f13, f13);
        matrix.postTranslate((int) (fWidth + 0.5f), (int) (f14 + 0.5f));
    }

    public String toString() {
        return "fit_y";
    }
}
