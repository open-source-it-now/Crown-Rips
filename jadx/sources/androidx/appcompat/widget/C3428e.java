package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import p156N.AbstractC1618W;
import p376f.AbstractC6399j;

/* JADX INFO: renamed from: androidx.appcompat.widget.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3428e {

    /* JADX INFO: renamed from: a */
    private final View f12706a;

    /* JADX INFO: renamed from: d */
    private C3417X f12709d;

    /* JADX INFO: renamed from: e */
    private C3417X f12710e;

    /* JADX INFO: renamed from: f */
    private C3417X f12711f;

    /* JADX INFO: renamed from: c */
    private int f12708c = -1;

    /* JADX INFO: renamed from: b */
    private final C3437k f12707b = C3437k.m13758b();

    C3428e(View view) {
        this.f12706a = view;
    }

    /* JADX INFO: renamed from: a */
    private boolean m13724a(Drawable drawable) {
        if (this.f12711f == null) {
            this.f12711f = new C3417X();
        }
        C3417X c3417x = this.f12711f;
        c3417x.m13658a();
        ColorStateList colorStateListM6115o = AbstractC1618W.m6115o(this.f12706a);
        if (colorStateListM6115o != null) {
            c3417x.f12631d = true;
            c3417x.f12628a = colorStateListM6115o;
        }
        PorterDuff.Mode modeM6117p = AbstractC1618W.m6117p(this.f12706a);
        if (modeM6117p != null) {
            c3417x.f12630c = true;
            c3417x.f12629b = modeM6117p;
        }
        if (!c3417x.f12631d && !c3417x.f12630c) {
            return false;
        }
        C3437k.m13761i(drawable, c3417x, this.f12706a.getDrawableState());
        return true;
    }

    /* JADX INFO: renamed from: k */
    private boolean m13725k() {
        return this.f12709d != null;
    }

    /* JADX INFO: renamed from: b */
    void m13726b() {
        Drawable background = this.f12706a.getBackground();
        if (background != null) {
            if (m13725k() && m13724a(background)) {
                return;
            }
            C3417X c3417x = this.f12710e;
            if (c3417x != null) {
                C3437k.m13761i(background, c3417x, this.f12706a.getDrawableState());
                return;
            }
            C3417X c3417x2 = this.f12709d;
            if (c3417x2 != null) {
                C3437k.m13761i(background, c3417x2, this.f12706a.getDrawableState());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    ColorStateList m13727c() {
        C3417X c3417x = this.f12710e;
        if (c3417x != null) {
            return c3417x.f12628a;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    PorterDuff.Mode m13728d() {
        C3417X c3417x = this.f12710e;
        if (c3417x != null) {
            return c3417x.f12629b;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    void m13729e(AttributeSet attributeSet, int i10) {
        C3419Z c3419zM13661v = C3419Z.m13661v(this.f12706a.getContext(), attributeSet, AbstractC6399j.f24659z3, i10, 0);
        View view = this.f12706a;
        AbstractC1618W.m6100g0(view, view.getContext(), AbstractC6399j.f24659z3, attributeSet, c3419zM13661v.m13679r(), i10, 0);
        try {
            if (c3419zM13661v.m13680s(AbstractC6399j.f24423A3)) {
                this.f12708c = c3419zM13661v.m13675n(AbstractC6399j.f24423A3, -1);
                ColorStateList colorStateListM13764f = this.f12707b.m13764f(this.f12706a.getContext(), this.f12708c);
                if (colorStateListM13764f != null) {
                    m13732h(colorStateListM13764f);
                }
            }
            if (c3419zM13661v.m13680s(AbstractC6399j.f24428B3)) {
                AbstractC1618W.m6114n0(this.f12706a, c3419zM13661v.m13664c(AbstractC6399j.f24428B3));
            }
            if (c3419zM13661v.m13680s(AbstractC6399j.f24433C3)) {
                AbstractC1618W.m6116o0(this.f12706a, AbstractC3391H.m13438e(c3419zM13661v.m13672k(AbstractC6399j.f24433C3, -1), null));
            }
        } finally {
            c3419zM13661v.m13682x();
        }
    }

    /* JADX INFO: renamed from: f */
    void m13730f(Drawable drawable) {
        this.f12708c = -1;
        m13732h(null);
        m13726b();
    }

    /* JADX INFO: renamed from: g */
    void m13731g(int i10) {
        this.f12708c = i10;
        C3437k c3437k = this.f12707b;
        m13732h(c3437k != null ? c3437k.m13764f(this.f12706a.getContext(), i10) : null);
        m13726b();
    }

    /* JADX INFO: renamed from: h */
    void m13732h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f12709d == null) {
                this.f12709d = new C3417X();
            }
            C3417X c3417x = this.f12709d;
            c3417x.f12628a = colorStateList;
            c3417x.f12631d = true;
        } else {
            this.f12709d = null;
        }
        m13726b();
    }

    /* JADX INFO: renamed from: i */
    void m13733i(ColorStateList colorStateList) {
        if (this.f12710e == null) {
            this.f12710e = new C3417X();
        }
        C3417X c3417x = this.f12710e;
        c3417x.f12628a = colorStateList;
        c3417x.f12631d = true;
        m13726b();
    }

    /* JADX INFO: renamed from: j */
    void m13734j(PorterDuff.Mode mode) {
        if (this.f12710e == null) {
            this.f12710e = new C3417X();
        }
        C3417X c3417x = this.f12710e;
        c3417x.f12629b = mode;
        c3417x.f12630c = true;
        m13726b();
    }
}
