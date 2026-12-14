package com.google.android.material.carousel;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import p072G.AbstractC0760a;
import p233T4.InterfaceC2364a;

/* JADX INFO: renamed from: com.google.android.material.carousel.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5184g extends AbstractC5180c {

    /* JADX INFO: renamed from: d */
    private static final int[] f20693d = {1};

    /* JADX INFO: renamed from: e */
    private static final int[] f20694e = {1, 0};

    /* JADX INFO: renamed from: c */
    private int f20695c = 0;

    @Override // com.google.android.material.carousel.AbstractC5180c
    /* JADX INFO: renamed from: g */
    public C5182e mo22742g(InterfaceC2364a interfaceC2364a, View view) {
        boolean z10;
        int iMo9236b = interfaceC2364a.mo9236b();
        if (interfaceC2364a.mo9239f()) {
            iMo9236b = interfaceC2364a.mo9235a();
        }
        RecyclerView.C3834q c3834q = (RecyclerView.C3834q) view.getLayoutParams();
        float f10 = ((ViewGroup.MarginLayoutParams) c3834q).topMargin + ((ViewGroup.MarginLayoutParams) c3834q).bottomMargin;
        float measuredHeight = view.getMeasuredHeight();
        if (interfaceC2364a.mo9239f()) {
            f10 = ((ViewGroup.MarginLayoutParams) c3834q).leftMargin + ((ViewGroup.MarginLayoutParams) c3834q).rightMargin;
            measuredHeight = view.getMeasuredWidth();
        }
        float fM22739d = m22739d() + f10;
        float fMax = Math.max(m22738c() + f10, fM22739d);
        float f11 = iMo9236b;
        float fMin = Math.min(measuredHeight + f10, f11);
        float fM2997a = AbstractC0760a.m2997a((measuredHeight / 3.0f) + f10, fM22739d + f10, fMax + f10);
        float f12 = (fMin + fM2997a) / 2.0f;
        int[] iArrM22736a = f20693d;
        float f13 = 2.0f * fM22739d;
        if (f11 <= f13) {
            iArrM22736a = new int[]{0};
        }
        int[] iArrM22736a2 = f20694e;
        if (interfaceC2364a.mo9237d() == 1) {
            iArrM22736a = AbstractC5180c.m22736a(iArrM22736a);
            iArrM22736a2 = AbstractC5180c.m22736a(iArrM22736a2);
        }
        int[] iArr = iArrM22736a2;
        int[] iArr2 = iArrM22736a;
        float f14 = f10;
        int iMax = (int) Math.max(1.0d, Math.floor(((f11 - (AbstractC5181d.m22753i(iArr) * f12)) - (AbstractC5181d.m22753i(iArr2) * fMax)) / fMin));
        int iCeil = (int) Math.ceil(f11 / fMin);
        int i10 = (iCeil - iMax) + 1;
        int[] iArr3 = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr3[i11] = iCeil - i11;
        }
        C5178a c5178aM22719c = C5178a.m22719c(f11, fM2997a, fM22739d, fMax, iArr2, f12, iArr, fMin, iArr3);
        this.f20695c = c5178aM22719c.m22723e();
        boolean zM22806i = m22806i(c5178aM22719c, interfaceC2364a.m9238e());
        int i12 = c5178aM22719c.f20649d;
        if (i12 == 0 && c5178aM22719c.f20648c == 0 && f11 > f13) {
            c5178aM22719c.f20648c = 1;
            z10 = true;
        } else {
            z10 = zM22806i;
        }
        if (z10) {
            c5178aM22719c = C5178a.m22719c(f11, fM2997a, fM22739d, fMax, new int[]{c5178aM22719c.f20648c}, f12, new int[]{i12}, fMin, new int[]{c5178aM22719c.f20652g});
        }
        return AbstractC5181d.m22748d(view.getContext(), f14, iMo9236b, c5178aM22719c, interfaceC2364a.mo9237d());
    }

    @Override // com.google.android.material.carousel.AbstractC5180c
    /* JADX INFO: renamed from: h */
    public boolean mo22743h(InterfaceC2364a interfaceC2364a, int i10) {
        if (i10 >= this.f20695c || interfaceC2364a.m9238e() < this.f20695c) {
            return i10 >= this.f20695c && interfaceC2364a.m9238e() < this.f20695c;
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    boolean m22806i(C5178a c5178a, int i10) {
        int iM22723e = c5178a.m22723e() - i10;
        boolean z10 = iM22723e > 0 && (c5178a.f20648c > 0 || c5178a.f20649d > 1);
        while (iM22723e > 0) {
            int i11 = c5178a.f20648c;
            if (i11 > 0) {
                c5178a.f20648c = i11 - 1;
            } else {
                int i12 = c5178a.f20649d;
                if (i12 > 1) {
                    c5178a.f20649d = i12 - 1;
                }
            }
            iM22723e--;
        }
        return z10;
    }
}
