package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* JADX INFO: renamed from: androidx.cardview.widget.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3482a implements InterfaceC3484c {
    C3482a() {
    }

    /* JADX INFO: renamed from: o */
    private C3485d m14092o(InterfaceC3483b interfaceC3483b) {
        return (C3485d) interfaceC3483b.mo14089d();
    }

    @Override // androidx.cardview.widget.InterfaceC3484c
    /* JADX INFO: renamed from: a */
    public void mo14093a(InterfaceC3483b interfaceC3483b, Context context, ColorStateList colorStateList, float f10, float f11, float f12) {
        interfaceC3483b.mo14086a(new C3485d(colorStateList, f10));
        View viewMo14090e = interfaceC3483b.mo14090e();
        viewMo14090e.setClipToOutline(true);
        viewMo14090e.setElevation(f11);
        mo14106n(interfaceC3483b, f12);
    }

    @Override // androidx.cardview.widget.InterfaceC3484c
    /* JADX INFO: renamed from: b */
    public void mo14094b(InterfaceC3483b interfaceC3483b, float f10) {
        m14092o(interfaceC3483b).m14116h(f10);
    }

    @Override // androidx.cardview.widget.InterfaceC3484c
    /* JADX INFO: renamed from: c */
    public float mo14095c(InterfaceC3483b interfaceC3483b) {
        return interfaceC3483b.mo14090e().getElevation();
    }

    @Override // androidx.cardview.widget.InterfaceC3484c
    /* JADX INFO: renamed from: d */
    public float mo14096d(InterfaceC3483b interfaceC3483b) {
        return m14092o(interfaceC3483b).m14113d();
    }

    @Override // androidx.cardview.widget.InterfaceC3484c
    /* JADX INFO: renamed from: e */
    public void mo14097e(InterfaceC3483b interfaceC3483b) {
        mo14106n(interfaceC3483b, mo14099g(interfaceC3483b));
    }

    @Override // androidx.cardview.widget.InterfaceC3484c
    /* JADX INFO: renamed from: f */
    public void mo14098f(InterfaceC3483b interfaceC3483b, float f10) {
        interfaceC3483b.mo14090e().setElevation(f10);
    }

    @Override // androidx.cardview.widget.InterfaceC3484c
    /* JADX INFO: renamed from: g */
    public float mo14099g(InterfaceC3483b interfaceC3483b) {
        return m14092o(interfaceC3483b).m14112c();
    }

    @Override // androidx.cardview.widget.InterfaceC3484c
    /* JADX INFO: renamed from: h */
    public ColorStateList mo14100h(InterfaceC3483b interfaceC3483b) {
        return m14092o(interfaceC3483b).m14111b();
    }

    @Override // androidx.cardview.widget.InterfaceC3484c
    /* JADX INFO: renamed from: j */
    public float mo14102j(InterfaceC3483b interfaceC3483b) {
        return mo14096d(interfaceC3483b) * 2.0f;
    }

    @Override // androidx.cardview.widget.InterfaceC3484c
    /* JADX INFO: renamed from: k */
    public float mo14103k(InterfaceC3483b interfaceC3483b) {
        return mo14096d(interfaceC3483b) * 2.0f;
    }

    @Override // androidx.cardview.widget.InterfaceC3484c
    /* JADX INFO: renamed from: l */
    public void mo14104l(InterfaceC3483b interfaceC3483b) {
        mo14106n(interfaceC3483b, mo14099g(interfaceC3483b));
    }

    @Override // androidx.cardview.widget.InterfaceC3484c
    /* JADX INFO: renamed from: m */
    public void mo14105m(InterfaceC3483b interfaceC3483b, ColorStateList colorStateList) {
        m14092o(interfaceC3483b).m14114f(colorStateList);
    }

    @Override // androidx.cardview.widget.InterfaceC3484c
    /* JADX INFO: renamed from: n */
    public void mo14106n(InterfaceC3483b interfaceC3483b, float f10) {
        m14092o(interfaceC3483b).m14115g(f10, interfaceC3483b.mo14088c(), interfaceC3483b.mo14087b());
        m14107p(interfaceC3483b);
    }

    /* JADX INFO: renamed from: p */
    public void m14107p(InterfaceC3483b interfaceC3483b) {
        if (!interfaceC3483b.mo14088c()) {
            interfaceC3483b.mo14091f(0, 0, 0, 0);
            return;
        }
        float fMo14099g = mo14099g(interfaceC3483b);
        float fMo14096d = mo14096d(interfaceC3483b);
        int iCeil = (int) Math.ceil(AbstractC3486e.m14117a(fMo14099g, fMo14096d, interfaceC3483b.mo14087b()));
        int iCeil2 = (int) Math.ceil(AbstractC3486e.m14118b(fMo14099g, fMo14096d, interfaceC3483b.mo14087b()));
        interfaceC3483b.mo14091f(iCeil, iCeil2, iCeil, iCeil2);
    }

    @Override // androidx.cardview.widget.InterfaceC3484c
    /* JADX INFO: renamed from: i */
    public void mo14101i() {
    }
}
