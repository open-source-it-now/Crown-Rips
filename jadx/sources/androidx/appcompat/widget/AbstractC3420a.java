package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import p156N.AbstractC1618W;
import p156N.C1633f0;
import p156N.InterfaceC1635g0;
import p376f.AbstractC6390a;
import p376f.AbstractC6399j;

/* JADX INFO: renamed from: androidx.appcompat.widget.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3420a extends ViewGroup {

    /* JADX INFO: renamed from: a */
    protected final a f12636a;

    /* JADX INFO: renamed from: b */
    protected final Context f12637b;

    /* JADX INFO: renamed from: c */
    protected ActionMenuView f12638c;

    /* JADX INFO: renamed from: d */
    protected C3424c f12639d;

    /* JADX INFO: renamed from: e */
    protected int f12640e;

    /* JADX INFO: renamed from: f */
    protected C1633f0 f12641f;

    /* JADX INFO: renamed from: i */
    private boolean f12642i;

    /* JADX INFO: renamed from: n */
    private boolean f12643n;

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected class a implements InterfaceC1635g0 {

        /* JADX INFO: renamed from: a */
        private boolean f12644a = false;

        /* JADX INFO: renamed from: b */
        int f12645b;

        protected a() {
        }

        @Override // p156N.InterfaceC1635g0
        /* JADX INFO: renamed from: a */
        public void mo6292a(View view) {
            this.f12644a = true;
        }

        @Override // p156N.InterfaceC1635g0
        /* JADX INFO: renamed from: b */
        public void mo6293b(View view) {
            if (this.f12644a) {
                return;
            }
            AbstractC3420a abstractC3420a = AbstractC3420a.this;
            abstractC3420a.f12641f = null;
            AbstractC3420a.super.setVisibility(this.f12645b);
        }

        @Override // p156N.InterfaceC1635g0
        /* JADX INFO: renamed from: c */
        public void mo6294c(View view) {
            AbstractC3420a.super.setVisibility(0);
            this.f12644a = false;
        }

        /* JADX INFO: renamed from: d */
        public a m13688d(C1633f0 c1633f0, int i10) {
            AbstractC3420a.this.f12641f = c1633f0;
            this.f12645b = i10;
            return this;
        }
    }

    AbstractC3420a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f12636a = new a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(AbstractC6390a.f24268a, typedValue, true) || typedValue.resourceId == 0) {
            this.f12637b = context;
        } else {
            this.f12637b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    /* JADX INFO: renamed from: d */
    protected static int m13685d(int i10, int i11, boolean z10) {
        return z10 ? i10 - i11 : i10 + i11;
    }

    /* JADX INFO: renamed from: c */
    protected int m13686c(View view, int i10, int i11, int i12) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE), i11);
        return Math.max(0, (i10 - view.getMeasuredWidth()) - i12);
    }

    /* JADX INFO: renamed from: e */
    protected int m13687e(View view, int i10, int i11, int i12, boolean z10) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i13 = i11 + ((i12 - measuredHeight) / 2);
        if (z10) {
            view.layout(i10 - measuredWidth, i13, i10, measuredHeight + i13);
        } else {
            view.layout(i10, i13, i10 + measuredWidth, measuredHeight + i13);
        }
        return z10 ? -measuredWidth : measuredWidth;
    }

    /* JADX INFO: renamed from: f */
    public C1633f0 mo13268f(int i10, long j10) {
        C1633f0 c1633f0 = this.f12641f;
        if (c1633f0 != null) {
            c1633f0.m6282c();
        }
        if (i10 != 0) {
            C1633f0 c1633f0M6281b = AbstractC1618W.m6095e(this).m6281b(0.0f);
            c1633f0M6281b.m6284e(j10);
            c1633f0M6281b.m6286g(this.f12636a.m13688d(c1633f0M6281b, i10));
            return c1633f0M6281b;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        C1633f0 c1633f0M6281b2 = AbstractC1618W.m6095e(this).m6281b(1.0f);
        c1633f0M6281b2.m6284e(j10);
        c1633f0M6281b2.m6286g(this.f12636a.m13688d(c1633f0M6281b2, i10));
        return c1633f0M6281b2;
    }

    public int getAnimatedVisibility() {
        return this.f12641f != null ? this.f12636a.f12645b : getVisibility();
    }

    public int getContentHeight() {
        return this.f12640e;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC6399j.f24530a, AbstractC6390a.f24270c, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(AbstractC6399j.f24575j, 0));
        typedArrayObtainStyledAttributes.recycle();
        C3424c c3424c = this.f12639d;
        if (c3424c != null) {
            c3424c.m13703F(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f12643n = false;
        }
        if (!this.f12643n) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f12643n = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f12643n = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f12642i = false;
        }
        if (!this.f12642i) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f12642i = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f12642i = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i10);

    @Override // android.view.View
    public void setVisibility(int i10) {
        if (i10 != getVisibility()) {
            C1633f0 c1633f0 = this.f12641f;
            if (c1633f0 != null) {
                c1633f0.m6282c();
            }
            super.setVisibility(i10);
        }
    }
}
