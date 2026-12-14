package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: renamed from: androidx.recyclerview.widget.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3856g extends RecyclerView.AbstractC3843z {

    /* JADX INFO: renamed from: k */
    protected PointF f15543k;

    /* JADX INFO: renamed from: l */
    private final DisplayMetrics f15544l;

    /* JADX INFO: renamed from: n */
    private float f15546n;

    /* JADX INFO: renamed from: i */
    protected final LinearInterpolator f15541i = new LinearInterpolator();

    /* JADX INFO: renamed from: j */
    protected final DecelerateInterpolator f15542j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: m */
    private boolean f15545m = false;

    /* JADX INFO: renamed from: o */
    protected int f15547o = 0;

    /* JADX INFO: renamed from: p */
    protected int f15548p = 0;

    public C3856g(Context context) {
        this.f15544l = context.getResources().getDisplayMetrics();
    }

    /* JADX INFO: renamed from: A */
    private float m17282A() {
        if (!this.f15545m) {
            this.f15546n = mo17289v(this.f15544l);
            this.f15545m = true;
        }
        return this.f15546n;
    }

    /* JADX INFO: renamed from: y */
    private int m17283y(int i10, int i11) {
        int i12 = i10 - i11;
        if (i10 * i12 <= 0) {
            return 0;
        }
        return i12;
    }

    /* JADX INFO: renamed from: B */
    protected int m17284B() {
        PointF pointF = this.f15543k;
        if (pointF == null) {
            return 0;
        }
        float f10 = pointF.y;
        if (f10 == 0.0f) {
            return 0;
        }
        return f10 > 0.0f ? 1 : -1;
    }

    /* JADX INFO: renamed from: C */
    protected void m17285C(RecyclerView.AbstractC3843z.a aVar) {
        PointF pointFMo17049a = mo17049a(m17054f());
        if (pointFMo17049a == null || (pointFMo17049a.x == 0.0f && pointFMo17049a.y == 0.0f)) {
            aVar.m17069b(m17054f());
            m17066r();
            return;
        }
        m17057i(pointFMo17049a);
        this.f15543k = pointFMo17049a;
        this.f15547o = (int) (pointFMo17049a.x * 10000.0f);
        this.f15548p = (int) (pointFMo17049a.y * 10000.0f);
        aVar.m17071d((int) (this.f15547o * 1.2f), (int) (this.f15548p * 1.2f), (int) (mo17291x(10000) * 1.2f), this.f15541i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3843z
    /* JADX INFO: renamed from: l */
    protected void mo17060l(int i10, int i11, RecyclerView.C3814A c3814a, RecyclerView.AbstractC3843z.a aVar) {
        if (m17051c() == 0) {
            m17066r();
            return;
        }
        this.f15547o = m17283y(this.f15547o, i10);
        int iM17283y = m17283y(this.f15548p, i11);
        this.f15548p = iM17283y;
        if (this.f15547o == 0 && iM17283y == 0) {
            m17285C(aVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3843z
    /* JADX INFO: renamed from: n */
    protected void mo17062n() {
        this.f15548p = 0;
        this.f15547o = 0;
        this.f15543k = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3843z
    /* JADX INFO: renamed from: o */
    protected void mo17063o(View view, RecyclerView.C3814A c3814a, RecyclerView.AbstractC3843z.a aVar) {
        int iMo17287t = mo17287t(view, m17292z());
        int iMo17288u = mo17288u(view, m17284B());
        int iM17290w = m17290w((int) Math.sqrt((iMo17287t * iMo17287t) + (iMo17288u * iMo17288u)));
        if (iM17290w > 0) {
            aVar.m17071d(-iMo17287t, -iMo17288u, iM17290w, this.f15542j);
        }
    }

    /* JADX INFO: renamed from: s */
    public int m17286s(int i10, int i11, int i12, int i13, int i14) {
        if (i14 == -1) {
            return i12 - i10;
        }
        if (i14 != 0) {
            if (i14 == 1) {
                return i13 - i11;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i15 = i12 - i10;
        if (i15 > 0) {
            return i15;
        }
        int i16 = i13 - i11;
        if (i16 < 0) {
            return i16;
        }
        return 0;
    }

    /* JADX INFO: renamed from: t */
    public int mo17287t(View view, int i10) {
        RecyclerView.AbstractC3833p abstractC3833pM17053e = m17053e();
        if (abstractC3833pM17053e == null || !abstractC3833pM17053e.mo16595p()) {
            return 0;
        }
        RecyclerView.C3834q c3834q = (RecyclerView.C3834q) view.getLayoutParams();
        return m17286s(abstractC3833pM17053e.m16922V(view) - ((ViewGroup.MarginLayoutParams) c3834q).leftMargin, abstractC3833pM17053e.m16925Y(view) + ((ViewGroup.MarginLayoutParams) c3834q).rightMargin, abstractC3833pM17053e.m16943i0(), abstractC3833pM17053e.m16965s0() - abstractC3833pM17053e.m16946j0(), i10);
    }

    /* JADX INFO: renamed from: u */
    public int mo17288u(View view, int i10) {
        RecyclerView.AbstractC3833p abstractC3833pM17053e = m17053e();
        if (abstractC3833pM17053e == null || !abstractC3833pM17053e.mo16597q()) {
            return 0;
        }
        RecyclerView.C3834q c3834q = (RecyclerView.C3834q) view.getLayoutParams();
        return m17286s(abstractC3833pM17053e.m16926Z(view) - ((ViewGroup.MarginLayoutParams) c3834q).topMargin, abstractC3833pM17053e.m16919T(view) + ((ViewGroup.MarginLayoutParams) c3834q).bottomMargin, abstractC3833pM17053e.m16948k0(), abstractC3833pM17053e.m16929b0() - abstractC3833pM17053e.m16941h0(), i10);
    }

    /* JADX INFO: renamed from: v */
    protected float mo17289v(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    /* JADX INFO: renamed from: w */
    protected int m17290w(int i10) {
        return (int) Math.ceil(((double) mo17291x(i10)) / 0.3356d);
    }

    /* JADX INFO: renamed from: x */
    protected int mo17291x(int i10) {
        return (int) Math.ceil(Math.abs(i10) * m17282A());
    }

    /* JADX INFO: renamed from: z */
    protected int m17292z() {
        PointF pointF = this.f15543k;
        if (pointF == null) {
            return 0;
        }
        float f10 = pointF.x;
        if (f10 == 0.0f) {
            return 0;
        }
        return f10 > 0.0f ? 1 : -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3843z
    /* JADX INFO: renamed from: m */
    protected void mo17061m() {
    }
}
