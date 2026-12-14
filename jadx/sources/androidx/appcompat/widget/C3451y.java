package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import p036D.AbstractC0428a;
import p156N.AbstractC1618W;
import p376f.AbstractC6399j;

/* JADX INFO: renamed from: androidx.appcompat.widget.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3451y extends C3446t {

    /* JADX INFO: renamed from: d */
    private final SeekBar f12781d;

    /* JADX INFO: renamed from: e */
    private Drawable f12782e;

    /* JADX INFO: renamed from: f */
    private ColorStateList f12783f;

    /* JADX INFO: renamed from: g */
    private PorterDuff.Mode f12784g;

    /* JADX INFO: renamed from: h */
    private boolean f12785h;

    /* JADX INFO: renamed from: i */
    private boolean f12786i;

    C3451y(SeekBar seekBar) {
        super(seekBar);
        this.f12783f = null;
        this.f12784g = null;
        this.f12785h = false;
        this.f12786i = false;
        this.f12781d = seekBar;
    }

    /* JADX INFO: renamed from: f */
    private void m13817f() {
        Drawable drawable = this.f12782e;
        if (drawable != null) {
            if (this.f12785h || this.f12786i) {
                Drawable drawableM1628r = AbstractC0428a.m1628r(drawable.mutate());
                this.f12782e = drawableM1628r;
                if (this.f12785h) {
                    AbstractC0428a.m1625o(drawableM1628r, this.f12783f);
                }
                if (this.f12786i) {
                    AbstractC0428a.m1626p(this.f12782e, this.f12784g);
                }
                if (this.f12782e.isStateful()) {
                    this.f12782e.setState(this.f12781d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.C3446t
    /* JADX INFO: renamed from: c */
    void mo13809c(AttributeSet attributeSet, int i10) {
        super.mo13809c(attributeSet, i10);
        C3419Z c3419zM13661v = C3419Z.m13661v(this.f12781d.getContext(), attributeSet, AbstractC6399j.f24502T, i10, 0);
        SeekBar seekBar = this.f12781d;
        AbstractC1618W.m6100g0(seekBar, seekBar.getContext(), AbstractC6399j.f24502T, attributeSet, c3419zM13661v.m13679r(), i10, 0);
        Drawable drawableM13669h = c3419zM13661v.m13669h(AbstractC6399j.f24506U);
        if (drawableM13669h != null) {
            this.f12781d.setThumb(drawableM13669h);
        }
        m13821j(c3419zM13661v.m13668g(AbstractC6399j.f24510V));
        if (c3419zM13661v.m13680s(AbstractC6399j.f24518X)) {
            this.f12784g = AbstractC3391H.m13438e(c3419zM13661v.m13672k(AbstractC6399j.f24518X, -1), this.f12784g);
            this.f12786i = true;
        }
        if (c3419zM13661v.m13680s(AbstractC6399j.f24514W)) {
            this.f12783f = c3419zM13661v.m13664c(AbstractC6399j.f24514W);
            this.f12785h = true;
        }
        c3419zM13661v.m13682x();
        m13817f();
    }

    /* JADX INFO: renamed from: g */
    void m13818g(Canvas canvas) {
        if (this.f12782e != null) {
            int max = this.f12781d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f12782e.getIntrinsicWidth();
                int intrinsicHeight = this.f12782e.getIntrinsicHeight();
                int i10 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i11 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f12782e.setBounds(-i10, -i11, i10, i11);
                float width = ((this.f12781d.getWidth() - this.f12781d.getPaddingLeft()) - this.f12781d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f12781d.getPaddingLeft(), this.f12781d.getHeight() / 2);
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f12782e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    void m13819h() {
        Drawable drawable = this.f12782e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f12781d.getDrawableState())) {
            this.f12781d.invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: renamed from: i */
    void m13820i() {
        Drawable drawable = this.f12782e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* JADX INFO: renamed from: j */
    void m13821j(Drawable drawable) {
        Drawable drawable2 = this.f12782e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f12782e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f12781d);
            AbstractC0428a.m1623m(drawable, this.f12781d.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.f12781d.getDrawableState());
            }
            m13817f();
        }
        this.f12781d.invalidate();
    }
}
