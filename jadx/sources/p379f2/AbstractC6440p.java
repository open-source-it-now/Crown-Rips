package p379f2;

import android.graphics.Matrix;
import android.graphics.Rect;

/* JADX INFO: renamed from: f2.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6440p implements InterfaceC6441q {
    @Override // p379f2.InterfaceC6441q
    /* JADX INFO: renamed from: a */
    public Matrix mo27459a(Matrix matrix, Rect rect, int i10, int i11, float f10, float f11) {
        mo21333b(matrix, rect, i10, i11, f10, f11, rect.width() / i10, rect.height() / i11);
        return matrix;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo21333b(Matrix matrix, Rect rect, int i10, int i11, float f10, float f11, float f12, float f13);
}
