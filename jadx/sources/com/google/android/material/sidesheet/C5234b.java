package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: renamed from: com.google.android.material.sidesheet.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5234b extends AbstractC5235c {

    /* JADX INFO: renamed from: a */
    final SideSheetBehavior f21115a;

    C5234b(SideSheetBehavior sideSheetBehavior) {
        this.f21115a = sideSheetBehavior;
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: a */
    int mo23344a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: b */
    float mo23345b(int i10) {
        float fMo23347d = mo23347d();
        return (fMo23347d - i10) / (fMo23347d - mo23346c());
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: c */
    int mo23346c() {
        return Math.max(0, (mo23347d() - this.f21115a.m23324Y()) - this.f21115a.m23329d0());
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: d */
    int mo23347d() {
        return this.f21115a.m23332g0();
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: e */
    int mo23348e() {
        return this.f21115a.m23332g0();
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: f */
    int mo23349f() {
        return mo23346c();
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: g */
    int mo23350g(View view) {
        return view.getLeft() - this.f21115a.m23329d0();
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: h */
    public int mo23351h(CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getRight();
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: i */
    int mo23352i() {
        return 0;
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: j */
    boolean mo23353j(float f10) {
        return f10 < 0.0f;
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: k */
    boolean mo23354k(View view) {
        return view.getLeft() > (mo23347d() + mo23346c()) / 2;
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: l */
    boolean mo23355l(float f10, float f11) {
        return AbstractC5236d.m23358a(f10, f11) && Math.abs(f10) > ((float) this.f21115a.m23333h0());
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: m */
    boolean mo23356m(View view, float f10) {
        return Math.abs(((float) view.getRight()) + (f10 * this.f21115a.m23327b0())) > this.f21115a.m23328c0();
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: n */
    void mo23357n(ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        int iM23332g0 = this.f21115a.m23332g0();
        if (i10 <= iM23332g0) {
            marginLayoutParams.rightMargin = iM23332g0 - i10;
        }
    }
}
