package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.widget.AbstractC3572e;
import p156N.AbstractC1618W;
import p376f.AbstractC6399j;
import p389g.AbstractC6628a;

/* JADX INFO: renamed from: androidx.appcompat.widget.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3443q {

    /* JADX INFO: renamed from: a */
    private final ImageView f12761a;

    /* JADX INFO: renamed from: b */
    private C3417X f12762b;

    /* JADX INFO: renamed from: c */
    private C3417X f12763c;

    /* JADX INFO: renamed from: d */
    private C3417X f12764d;

    /* JADX INFO: renamed from: e */
    private int f12765e = 0;

    public C3443q(ImageView imageView) {
        this.f12761a = imageView;
    }

    /* JADX INFO: renamed from: a */
    private boolean m13791a(Drawable drawable) {
        if (this.f12764d == null) {
            this.f12764d = new C3417X();
        }
        C3417X c3417x = this.f12764d;
        c3417x.m13658a();
        ColorStateList colorStateListM14758a = AbstractC3572e.m14758a(this.f12761a);
        if (colorStateListM14758a != null) {
            c3417x.f12631d = true;
            c3417x.f12628a = colorStateListM14758a;
        }
        PorterDuff.Mode modeM14759b = AbstractC3572e.m14759b(this.f12761a);
        if (modeM14759b != null) {
            c3417x.f12630c = true;
            c3417x.f12629b = modeM14759b;
        }
        if (!c3417x.f12631d && !c3417x.f12630c) {
            return false;
        }
        C3437k.m13761i(drawable, c3417x, this.f12761a.getDrawableState());
        return true;
    }

    /* JADX INFO: renamed from: l */
    private boolean m13792l() {
        return this.f12762b != null;
    }

    /* JADX INFO: renamed from: b */
    void m13793b() {
        if (this.f12761a.getDrawable() != null) {
            this.f12761a.getDrawable().setLevel(this.f12765e);
        }
    }

    /* JADX INFO: renamed from: c */
    void m13794c() {
        Drawable drawable = this.f12761a.getDrawable();
        if (drawable != null) {
            AbstractC3391H.m13435b(drawable);
        }
        if (drawable != null) {
            if (m13792l() && m13791a(drawable)) {
                return;
            }
            C3417X c3417x = this.f12763c;
            if (c3417x != null) {
                C3437k.m13761i(drawable, c3417x, this.f12761a.getDrawableState());
                return;
            }
            C3417X c3417x2 = this.f12762b;
            if (c3417x2 != null) {
                C3437k.m13761i(drawable, c3417x2, this.f12761a.getDrawableState());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    ColorStateList m13795d() {
        C3417X c3417x = this.f12763c;
        if (c3417x != null) {
            return c3417x.f12628a;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    PorterDuff.Mode m13796e() {
        C3417X c3417x = this.f12763c;
        if (c3417x != null) {
            return c3417x.f12629b;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    boolean m13797f() {
        return !(this.f12761a.getBackground() instanceof RippleDrawable);
    }

    /* JADX INFO: renamed from: g */
    public void m13798g(AttributeSet attributeSet, int i10) {
        int iM13675n;
        C3419Z c3419zM13661v = C3419Z.m13661v(this.f12761a.getContext(), attributeSet, AbstractC6399j.f24486P, i10, 0);
        ImageView imageView = this.f12761a;
        AbstractC1618W.m6100g0(imageView, imageView.getContext(), AbstractC6399j.f24486P, attributeSet, c3419zM13661v.m13679r(), i10, 0);
        try {
            Drawable drawable = this.f12761a.getDrawable();
            if (drawable == null && (iM13675n = c3419zM13661v.m13675n(AbstractC6399j.f24490Q, -1)) != -1 && (drawable = AbstractC6628a.m29023b(this.f12761a.getContext(), iM13675n)) != null) {
                this.f12761a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                AbstractC3391H.m13435b(drawable);
            }
            if (c3419zM13661v.m13680s(AbstractC6399j.f24494R)) {
                AbstractC3572e.m14760c(this.f12761a, c3419zM13661v.m13664c(AbstractC6399j.f24494R));
            }
            if (c3419zM13661v.m13680s(AbstractC6399j.f24498S)) {
                AbstractC3572e.m14761d(this.f12761a, AbstractC3391H.m13438e(c3419zM13661v.m13672k(AbstractC6399j.f24498S, -1), null));
            }
        } finally {
            c3419zM13661v.m13682x();
        }
    }

    /* JADX INFO: renamed from: h */
    void m13799h(Drawable drawable) {
        this.f12765e = drawable.getLevel();
    }

    /* JADX INFO: renamed from: i */
    public void m13800i(int i10) {
        if (i10 != 0) {
            Drawable drawableM29023b = AbstractC6628a.m29023b(this.f12761a.getContext(), i10);
            if (drawableM29023b != null) {
                AbstractC3391H.m13435b(drawableM29023b);
            }
            this.f12761a.setImageDrawable(drawableM29023b);
        } else {
            this.f12761a.setImageDrawable(null);
        }
        m13794c();
    }

    /* JADX INFO: renamed from: j */
    void m13801j(ColorStateList colorStateList) {
        if (this.f12763c == null) {
            this.f12763c = new C3417X();
        }
        C3417X c3417x = this.f12763c;
        c3417x.f12628a = colorStateList;
        c3417x.f12631d = true;
        m13794c();
    }

    /* JADX INFO: renamed from: k */
    void m13802k(PorterDuff.Mode mode) {
        if (this.f12763c == null) {
            this.f12763c = new C3417X();
        }
        C3417X c3417x = this.f12763c;
        c3417x.f12629b = mode;
        c3417x.f12630c = true;
        m13794c();
    }
}
