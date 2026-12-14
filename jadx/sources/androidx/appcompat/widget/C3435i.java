package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import androidx.core.widget.AbstractC3569b;
import p036D.AbstractC0428a;
import p156N.AbstractC1618W;
import p376f.AbstractC6399j;
import p389g.AbstractC6628a;

/* JADX INFO: renamed from: androidx.appcompat.widget.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3435i {

    /* JADX INFO: renamed from: a */
    private final CheckedTextView f12726a;

    /* JADX INFO: renamed from: b */
    private ColorStateList f12727b = null;

    /* JADX INFO: renamed from: c */
    private PorterDuff.Mode f12728c = null;

    /* JADX INFO: renamed from: d */
    private boolean f12729d = false;

    /* JADX INFO: renamed from: e */
    private boolean f12730e = false;

    /* JADX INFO: renamed from: f */
    private boolean f12731f;

    C3435i(CheckedTextView checkedTextView) {
        this.f12726a = checkedTextView;
    }

    /* JADX INFO: renamed from: a */
    void m13743a() {
        Drawable drawableM14735a = AbstractC3569b.m14735a(this.f12726a);
        if (drawableM14735a != null) {
            if (this.f12729d || this.f12730e) {
                Drawable drawableMutate = AbstractC0428a.m1628r(drawableM14735a).mutate();
                if (this.f12729d) {
                    AbstractC0428a.m1625o(drawableMutate, this.f12727b);
                }
                if (this.f12730e) {
                    AbstractC0428a.m1626p(drawableMutate, this.f12728c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f12726a.getDrawableState());
                }
                this.f12726a.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    ColorStateList m13744b() {
        return this.f12727b;
    }

    /* JADX INFO: renamed from: c */
    PorterDuff.Mode m13745c() {
        return this.f12728c;
    }

    /* JADX INFO: renamed from: d */
    void m13746d(AttributeSet attributeSet, int i10) {
        int iM13675n;
        int iM13675n2;
        C3419Z c3419zM13661v = C3419Z.m13661v(this.f12726a.getContext(), attributeSet, AbstractC6399j.f24487P0, i10, 0);
        CheckedTextView checkedTextView = this.f12726a;
        AbstractC1618W.m6100g0(checkedTextView, checkedTextView.getContext(), AbstractC6399j.f24487P0, attributeSet, c3419zM13661v.m13679r(), i10, 0);
        try {
            if (c3419zM13661v.m13680s(AbstractC6399j.f24495R0) && (iM13675n2 = c3419zM13661v.m13675n(AbstractC6399j.f24495R0, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.f12726a;
                    checkedTextView2.setCheckMarkDrawable(AbstractC6628a.m29023b(checkedTextView2.getContext(), iM13675n2));
                } catch (Resources.NotFoundException unused) {
                    if (c3419zM13661v.m13680s(AbstractC6399j.f24491Q0)) {
                        CheckedTextView checkedTextView3 = this.f12726a;
                        checkedTextView3.setCheckMarkDrawable(AbstractC6628a.m29023b(checkedTextView3.getContext(), iM13675n));
                    }
                }
            } else if (c3419zM13661v.m13680s(AbstractC6399j.f24491Q0) && (iM13675n = c3419zM13661v.m13675n(AbstractC6399j.f24491Q0, 0)) != 0) {
                CheckedTextView checkedTextView4 = this.f12726a;
                checkedTextView4.setCheckMarkDrawable(AbstractC6628a.m29023b(checkedTextView4.getContext(), iM13675n));
            }
            if (c3419zM13661v.m13680s(AbstractC6399j.f24499S0)) {
                AbstractC3569b.m14736b(this.f12726a, c3419zM13661v.m13664c(AbstractC6399j.f24499S0));
            }
            if (c3419zM13661v.m13680s(AbstractC6399j.f24503T0)) {
                AbstractC3569b.m14737c(this.f12726a, AbstractC3391H.m13438e(c3419zM13661v.m13672k(AbstractC6399j.f24503T0, -1), null));
            }
        } finally {
            c3419zM13661v.m13682x();
        }
    }

    /* JADX INFO: renamed from: e */
    void m13747e() {
        if (this.f12731f) {
            this.f12731f = false;
        } else {
            this.f12731f = true;
            m13743a();
        }
    }

    /* JADX INFO: renamed from: f */
    void m13748f(ColorStateList colorStateList) {
        this.f12727b = colorStateList;
        this.f12729d = true;
        m13743a();
    }

    /* JADX INFO: renamed from: g */
    void m13749g(PorterDuff.Mode mode) {
        this.f12728c = mode;
        this.f12730e = true;
        m13743a();
    }
}
