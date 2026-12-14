package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import p395g5.C6671h;
import p395g5.C6675l;

/* JADX INFO: renamed from: com.google.android.material.textfield.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5260h extends C6671h {

    /* JADX INFO: renamed from: P */
    b f21252P;

    /* JADX INFO: renamed from: com.google.android.material.textfield.h$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c extends AbstractC5260h {
        c(b bVar) {
            super(bVar);
        }

        @Override // p395g5.C6671h
        /* JADX INFO: renamed from: w */
        protected void mo23490w(Canvas canvas) {
            if (this.f21252P.f21253x.isEmpty()) {
                super.mo23490w(canvas);
                return;
            }
            canvas.save();
            canvas.clipOutRect(this.f21252P.f21253x);
            super.mo23490w(canvas);
            canvas.restore();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public static AbstractC5260h m23483r0(b bVar) {
        return new c(bVar);
    }

    /* JADX INFO: renamed from: s0 */
    static AbstractC5260h m23484s0(C6675l c6675l) {
        if (c6675l == null) {
            c6675l = new C6675l();
        }
        return m23483r0(new b(c6675l, new RectF()));
    }

    @Override // p395g5.C6671h, android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f21252P = new b(this.f21252P);
        return this;
    }

    /* JADX INFO: renamed from: t0 */
    boolean m23485t0() {
        return !this.f21252P.f21253x.isEmpty();
    }

    /* JADX INFO: renamed from: u0 */
    void m23486u0() {
        m23487v0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    /* JADX INFO: renamed from: v0 */
    void m23487v0(float f10, float f11, float f12, float f13) {
        if (f10 == this.f21252P.f21253x.left && f11 == this.f21252P.f21253x.top && f12 == this.f21252P.f21253x.right && f13 == this.f21252P.f21253x.bottom) {
            return;
        }
        this.f21252P.f21253x.set(f10, f11, f12, f13);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: w0 */
    void m23488w0(RectF rectF) {
        m23487v0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b extends C6671h.c {

        /* JADX INFO: renamed from: x */
        private final RectF f21253x;

        @Override // p395g5.C6671h.c, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            AbstractC5260h abstractC5260hM23483r0 = AbstractC5260h.m23483r0(this);
            abstractC5260hM23483r0.invalidateSelf();
            return abstractC5260hM23483r0;
        }

        private b(C6675l c6675l, RectF rectF) {
            super(c6675l, null);
            this.f21253x = rectF;
        }

        private b(b bVar) {
            super(bVar);
            this.f21253x = bVar.f21253x;
        }
    }

    private AbstractC5260h(b bVar) {
        super(bVar);
        this.f21252P = bVar;
    }
}
