package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: renamed from: com.google.android.material.sidesheet.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5233a extends AbstractC5235c {

    /* JADX INFO: renamed from: a */
    final SideSheetBehavior f21114a;

    C5233a(SideSheetBehavior sideSheetBehavior) {
        this.f21114a = sideSheetBehavior;
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: a */
    int mo23344a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: b */
    float mo23345b(int i10) {
        float fMo23347d = mo23347d();
        return (i10 - fMo23347d) / (mo23346c() - fMo23347d);
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: c */
    int mo23346c() {
        return Math.max(0, this.f21114a.m23331f0() + this.f21114a.m23329d0());
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: d */
    int mo23347d() {
        return (-this.f21114a.m23324Y()) - this.f21114a.m23329d0();
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: e */
    int mo23348e() {
        return this.f21114a.m23329d0();
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: f */
    int mo23349f() {
        return -this.f21114a.m23324Y();
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: g */
    int mo23350g(View view) {
        return view.getRight() + this.f21114a.m23329d0();
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: h */
    public int mo23351h(CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getLeft();
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: i */
    int mo23352i() {
        return 1;
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: j */
    boolean mo23353j(float f10) {
        return f10 > 0.0f;
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: k */
    boolean mo23354k(View view) {
        return view.getRight() < (mo23346c() - mo23347d()) / 2;
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: l */
    boolean mo23355l(float f10, float f11) {
        return AbstractC5236d.m23358a(f10, f11) && Math.abs(f10) > ((float) this.f21114a.m23333h0());
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: m */
    boolean mo23356m(View view, float f10) {
        return Math.abs(((float) view.getLeft()) + (f10 * this.f21114a.m23327b0())) > this.f21114a.m23328c0();
    }

    @Override // com.google.android.material.sidesheet.AbstractC5235c
    /* JADX INFO: renamed from: n */
    void mo23357n(ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        if (i10 <= this.f21114a.m23332g0()) {
            marginLayoutParams.leftMargin = i11;
        }
    }
}
