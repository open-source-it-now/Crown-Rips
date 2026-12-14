package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: renamed from: androidx.transition.D */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3882D extends AbstractC3881C {
    C3882D() {
    }

    @Override // androidx.transition.AbstractC3909z
    /* JADX INFO: renamed from: b */
    public float mo17531b(View view) {
        return view.getTransitionAlpha();
    }

    @Override // androidx.transition.AbstractC3909z
    /* JADX INFO: renamed from: d */
    public void mo17532d(View view, int i10, int i11, int i12, int i13) {
        view.setLeftTopRightBottom(i10, i11, i12, i13);
    }

    @Override // androidx.transition.AbstractC3909z
    /* JADX INFO: renamed from: e */
    public void mo17533e(View view, float f10) {
        view.setTransitionAlpha(f10);
    }

    @Override // androidx.transition.AbstractC3909z
    /* JADX INFO: renamed from: f */
    public void mo17534f(View view, int i10) {
        view.setTransitionVisibility(i10);
    }

    @Override // androidx.transition.AbstractC3909z
    /* JADX INFO: renamed from: g */
    public void mo17535g(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // androidx.transition.AbstractC3909z
    /* JADX INFO: renamed from: h */
    public void mo17536h(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
