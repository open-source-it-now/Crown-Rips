package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.core.widget.AbstractC3570c;
import p036D.AbstractC0428a;
import p156N.AbstractC1618W;
import p376f.AbstractC6399j;
import p389g.AbstractC6628a;

/* JADX INFO: renamed from: androidx.appcompat.widget.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3436j {

    /* JADX INFO: renamed from: a */
    private final CompoundButton f12732a;

    /* JADX INFO: renamed from: b */
    private ColorStateList f12733b = null;

    /* JADX INFO: renamed from: c */
    private PorterDuff.Mode f12734c = null;

    /* JADX INFO: renamed from: d */
    private boolean f12735d = false;

    /* JADX INFO: renamed from: e */
    private boolean f12736e = false;

    /* JADX INFO: renamed from: f */
    private boolean f12737f;

    C3436j(CompoundButton compoundButton) {
        this.f12732a = compoundButton;
    }

    /* JADX INFO: renamed from: a */
    void m13750a() {
        Drawable drawableM14740a = AbstractC3570c.m14740a(this.f12732a);
        if (drawableM14740a != null) {
            if (this.f12735d || this.f12736e) {
                Drawable drawableMutate = AbstractC0428a.m1628r(drawableM14740a).mutate();
                if (this.f12735d) {
                    AbstractC0428a.m1625o(drawableMutate, this.f12733b);
                }
                if (this.f12736e) {
                    AbstractC0428a.m1626p(drawableMutate, this.f12734c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f12732a.getDrawableState());
                }
                this.f12732a.setButtonDrawable(drawableMutate);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    ColorStateList m13751b() {
        return this.f12733b;
    }

    /* JADX INFO: renamed from: c */
    PorterDuff.Mode m13752c() {
        return this.f12734c;
    }

    /* JADX INFO: renamed from: d */
    void m13753d(AttributeSet attributeSet, int i10) {
        int iM13675n;
        int iM13675n2;
        C3419Z c3419zM13661v = C3419Z.m13661v(this.f12732a.getContext(), attributeSet, AbstractC6399j.f24507U0, i10, 0);
        CompoundButton compoundButton = this.f12732a;
        AbstractC1618W.m6100g0(compoundButton, compoundButton.getContext(), AbstractC6399j.f24507U0, attributeSet, c3419zM13661v.m13679r(), i10, 0);
        try {
            if (c3419zM13661v.m13680s(AbstractC6399j.f24515W0) && (iM13675n2 = c3419zM13661v.m13675n(AbstractC6399j.f24515W0, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f12732a;
                    compoundButton2.setButtonDrawable(AbstractC6628a.m29023b(compoundButton2.getContext(), iM13675n2));
                } catch (Resources.NotFoundException unused) {
                    if (c3419zM13661v.m13680s(AbstractC6399j.f24511V0)) {
                        CompoundButton compoundButton3 = this.f12732a;
                        compoundButton3.setButtonDrawable(AbstractC6628a.m29023b(compoundButton3.getContext(), iM13675n));
                    }
                }
            } else if (c3419zM13661v.m13680s(AbstractC6399j.f24511V0) && (iM13675n = c3419zM13661v.m13675n(AbstractC6399j.f24511V0, 0)) != 0) {
                CompoundButton compoundButton4 = this.f12732a;
                compoundButton4.setButtonDrawable(AbstractC6628a.m29023b(compoundButton4.getContext(), iM13675n));
            }
            if (c3419zM13661v.m13680s(AbstractC6399j.f24519X0)) {
                AbstractC3570c.m14743d(this.f12732a, c3419zM13661v.m13664c(AbstractC6399j.f24519X0));
            }
            if (c3419zM13661v.m13680s(AbstractC6399j.f24523Y0)) {
                AbstractC3570c.m14744e(this.f12732a, AbstractC3391H.m13438e(c3419zM13661v.m13672k(AbstractC6399j.f24523Y0, -1), null));
            }
        } finally {
            c3419zM13661v.m13682x();
        }
    }

    /* JADX INFO: renamed from: e */
    void m13754e() {
        if (this.f12737f) {
            this.f12737f = false;
        } else {
            this.f12737f = true;
            m13750a();
        }
    }

    /* JADX INFO: renamed from: f */
    void m13755f(ColorStateList colorStateList) {
        this.f12733b = colorStateList;
        this.f12735d = true;
        m13750a();
    }

    /* JADX INFO: renamed from: g */
    void m13756g(PorterDuff.Mode mode) {
        this.f12734c = mode;
        this.f12736e = true;
        m13750a();
    }
}
