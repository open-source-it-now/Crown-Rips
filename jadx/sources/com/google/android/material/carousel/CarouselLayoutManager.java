package com.google.android.material.carousel;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.C3856g;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Api;
import com.google.android.material.carousel.CarouselLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p024C.AbstractC0225d;
import p072G.AbstractC0760a;
import p144M.AbstractC1455f;
import p173O4.AbstractC1787c;
import p173O4.AbstractC1794j;
import p185P4.AbstractC1910a;
import p233T4.InterfaceC2364a;
import p504p0.AbstractC8574c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class CarouselLayoutManager extends RecyclerView.AbstractC3833p implements InterfaceC2364a, RecyclerView.AbstractC3843z.b {

    /* JADX INFO: renamed from: A */
    private int f20622A;

    /* JADX INFO: renamed from: B */
    private Map f20623B;

    /* JADX INFO: renamed from: C */
    private AbstractC5179b f20624C;

    /* JADX INFO: renamed from: D */
    private final View.OnLayoutChangeListener f20625D;

    /* JADX INFO: renamed from: E */
    private int f20626E;

    /* JADX INFO: renamed from: F */
    private int f20627F;

    /* JADX INFO: renamed from: G */
    private int f20628G;

    /* JADX INFO: renamed from: s */
    int f20629s;

    /* JADX INFO: renamed from: t */
    int f20630t;

    /* JADX INFO: renamed from: u */
    int f20631u;

    /* JADX INFO: renamed from: v */
    private boolean f20632v;

    /* JADX INFO: renamed from: w */
    private final C5176c f20633w;

    /* JADX INFO: renamed from: x */
    private AbstractC5180c f20634x;

    /* JADX INFO: renamed from: y */
    private C5183f f20635y;

    /* JADX INFO: renamed from: z */
    private C5182e f20636z;

    /* JADX INFO: renamed from: com.google.android.material.carousel.CarouselLayoutManager$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5174a extends C3856g {
        C5174a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3843z
        /* JADX INFO: renamed from: a */
        public PointF mo17049a(int i10) {
            return CarouselLayoutManager.this.mo16586c(i10);
        }

        @Override // androidx.recyclerview.widget.C3856g
        /* JADX INFO: renamed from: t */
        public int mo17287t(View view, int i10) {
            if (CarouselLayoutManager.this.f20635y == null || !CarouselLayoutManager.this.mo9239f()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.m22713g2(carouselLayoutManager.m16950l0(view));
        }

        @Override // androidx.recyclerview.widget.C3856g
        /* JADX INFO: renamed from: u */
        public int mo17288u(View view, int i10) {
            if (CarouselLayoutManager.this.f20635y == null || CarouselLayoutManager.this.mo9239f()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.m22713g2(carouselLayoutManager.m16950l0(view));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.CarouselLayoutManager$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C5175b {

        /* JADX INFO: renamed from: a */
        final View f20638a;

        /* JADX INFO: renamed from: b */
        final float f20639b;

        /* JADX INFO: renamed from: c */
        final float f20640c;

        /* JADX INFO: renamed from: d */
        final C5177d f20641d;

        C5175b(View view, float f10, float f11, C5177d c5177d) {
            this.f20638a = view;
            this.f20639b = f10;
            this.f20640c = f11;
            this.f20641d = c5177d;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.CarouselLayoutManager$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class C5176c extends RecyclerView.AbstractC3832o {

        /* JADX INFO: renamed from: a */
        private final Paint f20642a;

        /* JADX INFO: renamed from: b */
        private List f20643b;

        C5176c() {
            Paint paint = new Paint();
            this.f20642a = paint;
            this.f20643b = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3832o
        /* JADX INFO: renamed from: i */
        public void mo16875i(Canvas canvas, RecyclerView recyclerView, RecyclerView.C3814A c3814a) {
            super.mo16875i(canvas, recyclerView, c3814a);
            this.f20642a.setStrokeWidth(recyclerView.getResources().getDimension(AbstractC1787c.f5978k));
            for (C5182e.c cVar : this.f20643b) {
                this.f20642a.setColor(AbstractC0225d.m879c(-65281, -16776961, cVar.f20679c));
                if (((CarouselLayoutManager) recyclerView.getLayoutManager()).mo9239f()) {
                    canvas.drawLine(cVar.f20678b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).m22656A2(), cVar.f20678b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).m22705w2(), this.f20642a);
                } else {
                    canvas.drawLine(((CarouselLayoutManager) recyclerView.getLayoutManager()).m22706x2(), cVar.f20678b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).m22707y2(), cVar.f20678b, this.f20642a);
                }
            }
        }

        /* JADX INFO: renamed from: j */
        void m22716j(List list) {
            this.f20643b = Collections.unmodifiableList(list);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.CarouselLayoutManager$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class C5177d {

        /* JADX INFO: renamed from: a */
        final C5182e.c f20644a;

        /* JADX INFO: renamed from: b */
        final C5182e.c f20645b;

        C5177d(C5182e.c cVar, C5182e.c cVar2) {
            AbstractC1455f.m5371a(cVar.f20677a <= cVar2.f20677a);
            this.f20644a = cVar;
            this.f20645b = cVar2;
        }
    }

    public CarouselLayoutManager() {
        this(new C5184g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A2 */
    public int m22656A2() {
        return this.f20624C.mo22731h();
    }

    /* JADX INFO: renamed from: B2 */
    private int m22657B2() {
        if (m16916R()) {
            return 0;
        }
        return m22715v2() == 1 ? m16941h0() : m16946j0();
    }

    /* JADX INFO: renamed from: C2 */
    private int m22658C2(int i10, C5182e c5182e) {
        return (int) (m22709F2() ? ((m22698n2() - c5182e.m22765i().f20677a) - (i10 * c5182e.m22763g())) - (c5182e.m22763g() / 2.0f) : ((i10 * c5182e.m22763g()) - c5182e.m22758b().f20677a) + (c5182e.m22763g() / 2.0f));
    }

    /* JADX INFO: renamed from: D2 */
    private int m22659D2(int i10, C5182e c5182e) {
        int i11 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        for (C5182e.c cVar : c5182e.m22762f()) {
            float fM22763g = (i10 * c5182e.m22763g()) + (c5182e.m22763g() / 2.0f);
            int iM22698n2 = (m22709F2() ? (int) ((m22698n2() - cVar.f20677a) - fM22763g) : (int) (fM22763g - cVar.f20677a)) - this.f20629s;
            if (Math.abs(i11) > Math.abs(iM22698n2)) {
                i11 = iM22698n2;
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: E2 */
    private static C5177d m22660E2(List list, float f10, boolean z10) {
        float f11 = Float.MAX_VALUE;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        float f12 = -3.4028235E38f;
        float f13 = Float.MAX_VALUE;
        float f14 = Float.MAX_VALUE;
        for (int i14 = 0; i14 < list.size(); i14++) {
            C5182e.c cVar = (C5182e.c) list.get(i14);
            float f15 = z10 ? cVar.f20678b : cVar.f20677a;
            float fAbs = Math.abs(f15 - f10);
            if (f15 <= f10 && fAbs <= f11) {
                i10 = i14;
                f11 = fAbs;
            }
            if (f15 > f10 && fAbs <= f13) {
                i12 = i14;
                f13 = fAbs;
            }
            if (f15 <= f14) {
                i11 = i14;
                f14 = f15;
            }
            if (f15 > f12) {
                i13 = i14;
                f12 = f15;
            }
        }
        if (i10 == -1) {
            i10 = i11;
        }
        if (i12 == -1) {
            i12 = i13;
        }
        return new C5177d((C5182e.c) list.get(i10), (C5182e.c) list.get(i12));
    }

    /* JADX INFO: renamed from: G2 */
    private boolean m22661G2(float f10, C5177d c5177d) {
        float fM22685Z1 = m22685Z1(f10, m22704t2(f10, c5177d) / 2.0f);
        if (m22709F2()) {
            return fM22685Z1 < 0.0f;
        }
        return fM22685Z1 > ((float) m22698n2());
    }

    /* JADX INFO: renamed from: H2 */
    private boolean m22662H2(float f10, C5177d c5177d) {
        float fM22684Y1 = m22684Y1(f10, m22704t2(f10, c5177d) / 2.0f);
        if (m22709F2()) {
            return fM22684Y1 > ((float) m22698n2());
        }
        return fM22684Y1 < 0.0f;
    }

    /* JADX INFO: renamed from: I2 */
    private void m22663I2() {
        if (this.f20632v && Log.isLoggable("CarouselLayoutManager", 3)) {
            Log.d("CarouselLayoutManager", "internal representation of views on the screen");
            for (int i10 = 0; i10 < m16912O(); i10++) {
                View viewM16910N = m16910N(i10);
                Log.d("CarouselLayoutManager", "item position " + m16950l0(viewM16910N) + ", center:" + m22699o2(viewM16910N) + ", child index:" + i10);
            }
            Log.d("CarouselLayoutManager", "==============");
        }
    }

    /* JADX INFO: renamed from: J2 */
    private C5175b m22664J2(RecyclerView.C3839v c3839v, float f10, int i10) {
        View viewM17035o = c3839v.m17035o(i10);
        mo16892E0(viewM17035o, 0, 0);
        float fM22684Y1 = m22684Y1(f10, this.f20636z.m22763g() / 2.0f);
        C5177d c5177dM22660E2 = m22660E2(this.f20636z.m22764h(), fM22684Y1, false);
        return new C5175b(viewM17035o, fM22684Y1, m22689d2(fM22684Y1, c5177dM22660E2), c5177dM22660E2);
    }

    /* JADX INFO: renamed from: K2 */
    private float m22665K2(View view, float f10, float f11, Rect rect) {
        float fM22684Y1 = m22684Y1(f10, f11);
        C5177d c5177dM22660E2 = m22660E2(this.f20636z.m22764h(), fM22684Y1, false);
        float fM22689d2 = m22689d2(fM22684Y1, c5177dM22660E2);
        super.mo16920U(view, rect);
        m22677U2(view, fM22684Y1, c5177dM22660E2);
        this.f20624C.mo22733j(view, rect, f11, fM22689d2);
        return fM22689d2;
    }

    /* JADX INFO: renamed from: L2 */
    private void m22666L2(RecyclerView.C3839v c3839v) {
        View viewM17035o = c3839v.m17035o(0);
        mo16892E0(viewM17035o, 0, 0);
        C5182e c5182eMo22742g = this.f20634x.mo22742g(this, viewM17035o);
        if (m22709F2()) {
            c5182eMo22742g = C5182e.m22756p(c5182eMo22742g, m22698n2());
        }
        this.f20635y = C5183f.m22787f(this, c5182eMo22742g, m22700p2(), m22703s2(), m22657B2(), this.f20634x.m22740e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M2 */
    public void m22667M2() {
        this.f20635y = null;
        m16974x1();
    }

    /* JADX INFO: renamed from: N2 */
    private void m22668N2(RecyclerView.C3839v c3839v) {
        while (m16912O() > 0) {
            View viewM16910N = m16910N(0);
            float fM22699o2 = m22699o2(viewM16910N);
            if (!m22662H2(fM22699o2, m22660E2(this.f20636z.m22764h(), fM22699o2, true))) {
                break;
            } else {
                m16962q1(viewM16910N, c3839v);
            }
        }
        while (m16912O() - 1 >= 0) {
            View viewM16910N2 = m16910N(m16912O() - 1);
            float fM22699o3 = m22699o2(viewM16910N2);
            if (!m22661G2(fM22699o3, m22660E2(this.f20636z.m22764h(), fM22699o3, true))) {
                return;
            } else {
                m16962q1(viewM16910N2, c3839v);
            }
        }
    }

    /* JADX INFO: renamed from: O2 */
    private int m22669O2(int i10, RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a) {
        if (m16912O() == 0 || i10 == 0) {
            return 0;
        }
        if (this.f20635y == null) {
            m22666L2(c3839v);
        }
        if (m16933e() <= m22701q2(this.f20635y).m22770n()) {
            return 0;
        }
        int iM22692h2 = m22692h2(i10, this.f20629s, this.f20630t, this.f20631u);
        this.f20629s += iM22692h2;
        m22679V2(this.f20635y);
        float fM22763g = this.f20636z.m22763g() / 2.0f;
        float fM22690e2 = m22690e2(m16950l0(m16910N(0)));
        Rect rect = new Rect();
        float f10 = m22709F2() ? this.f20636z.m22765i().f20678b : this.f20636z.m22758b().f20678b;
        float f11 = Float.MAX_VALUE;
        for (int i11 = 0; i11 < m16912O(); i11++) {
            View viewM16910N = m16910N(i11);
            float fAbs = Math.abs(f10 - m22665K2(viewM16910N, fM22690e2, fM22763g, rect));
            if (viewM16910N != null && fAbs < f11) {
                this.f20627F = m16950l0(viewM16910N);
                f11 = fAbs;
            }
            fM22690e2 = m22684Y1(fM22690e2, this.f20636z.m22763g());
        }
        m22695k2(c3839v, c3814a);
        return iM22692h2;
    }

    /* JADX INFO: renamed from: P2 */
    private void m22670P2(RecyclerView recyclerView, int i10) {
        if (mo9239f()) {
            recyclerView.scrollBy(i10, 0);
        } else {
            recyclerView.scrollBy(0, i10);
        }
    }

    /* JADX INFO: renamed from: R1 */
    public static /* synthetic */ void m22672R1(final CarouselLayoutManager carouselLayoutManager, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        carouselLayoutManager.getClass();
        if (i12 - i10 == i16 - i14 && i13 - i11 == i17 - i15) {
            return;
        }
        view.post(new Runnable() { // from class: T4.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f8140a.m22667M2();
            }
        });
    }

    /* JADX INFO: renamed from: R2 */
    private void m22673R2(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1794j.f6147G);
            m22710Q2(typedArrayObtainStyledAttributes.getInt(AbstractC1794j.f6153H, 0));
            m22712T2(typedArrayObtainStyledAttributes.getInt(AbstractC8574c.f32356g, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: V2 */
    private void m22679V2(C5183f c5183f) {
        int i10 = this.f20631u;
        int i11 = this.f20630t;
        if (i10 <= i11) {
            this.f20636z = m22701q2(c5183f);
        } else {
            this.f20636z = c5183f.m22803j(this.f20629s, i11, i10);
        }
        this.f20633w.m22716j(this.f20636z.m22764h());
    }

    /* JADX INFO: renamed from: W2 */
    private void m22681W2() {
        int iM16933e = m16933e();
        int i10 = this.f20626E;
        if (iM16933e == i10 || this.f20635y == null) {
            return;
        }
        if (this.f20634x.mo22743h(this, i10)) {
            m22667M2();
        }
        this.f20626E = iM16933e;
    }

    /* JADX INFO: renamed from: X1 */
    private void m22682X1(View view, int i10, C5175b c5175b) {
        float fM22763g = this.f20636z.m22763g() / 2.0f;
        m16945j(view, i10);
        mo16892E0(view, 0, 0);
        float f10 = c5175b.f20640c;
        this.f20624C.mo22732i(view, (int) (f10 - fM22763g), (int) (f10 + fM22763g));
        m22677U2(view, c5175b.f20639b, c5175b.f20641d);
    }

    /* JADX INFO: renamed from: X2 */
    private void m22683X2() {
        if (!this.f20632v || m16912O() < 1) {
            return;
        }
        int i10 = 0;
        while (i10 < m16912O() - 1) {
            int iM16950l0 = m16950l0(m16910N(i10));
            int i11 = i10 + 1;
            int iM16950l1 = m16950l0(m16910N(i11));
            if (iM16950l0 > iM16950l1) {
                m22663I2();
                throw new IllegalStateException("Detected invalid child order. Child at index [" + i10 + "] had adapter position [" + iM16950l0 + "] and child at index [" + i11 + "] had adapter position [" + iM16950l1 + "].");
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: Y1 */
    private float m22684Y1(float f10, float f11) {
        return m22709F2() ? f10 - f11 : f10 + f11;
    }

    /* JADX INFO: renamed from: Z1 */
    private float m22685Z1(float f10, float f11) {
        return m22709F2() ? f10 + f11 : f10 - f11;
    }

    /* JADX INFO: renamed from: a2 */
    private void m22686a2(RecyclerView.C3839v c3839v, int i10, int i11) {
        if (i10 < 0 || i10 >= m16933e()) {
            return;
        }
        C5175b c5175bM22664J2 = m22664J2(c3839v, m22690e2(i10), i10);
        m22682X1(c5175bM22664J2.f20638a, i11, c5175bM22664J2);
    }

    /* JADX INFO: renamed from: b2 */
    private void m22687b2(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a, int i10) {
        float fM22690e2 = m22690e2(i10);
        while (i10 < c3814a.m16749b()) {
            float fM22684Y1 = m22684Y1(fM22690e2, this.f20636z.m22763g() / 2.0f);
            C5177d c5177dM22660E2 = m22660E2(this.f20636z.m22764h(), fM22684Y1, false);
            float fM22689d2 = m22689d2(fM22684Y1, c5177dM22660E2);
            if (m22661G2(fM22689d2, c5177dM22660E2)) {
                return;
            }
            fM22690e2 = m22684Y1(fM22690e2, this.f20636z.m22763g());
            if (!m22662H2(fM22689d2, c5177dM22660E2)) {
                View viewM17035o = c3839v.m17035o(i10);
                m22682X1(viewM17035o, -1, new C5175b(viewM17035o, fM22684Y1, fM22689d2, c5177dM22660E2));
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: c2 */
    private void m22688c2(RecyclerView.C3839v c3839v, int i10) {
        float fM22690e2 = m22690e2(i10);
        while (i10 >= 0) {
            float fM22684Y1 = m22684Y1(fM22690e2, this.f20636z.m22763g() / 2.0f);
            C5177d c5177dM22660E2 = m22660E2(this.f20636z.m22764h(), fM22684Y1, false);
            float fM22689d2 = m22689d2(fM22684Y1, c5177dM22660E2);
            if (m22662H2(fM22689d2, c5177dM22660E2)) {
                return;
            }
            fM22690e2 = m22685Z1(fM22690e2, this.f20636z.m22763g());
            if (!m22661G2(fM22689d2, c5177dM22660E2)) {
                View viewM17035o = c3839v.m17035o(i10);
                m22682X1(viewM17035o, 0, new C5175b(viewM17035o, fM22684Y1, fM22689d2, c5177dM22660E2));
            }
            i10--;
        }
    }

    /* JADX INFO: renamed from: d2 */
    private float m22689d2(float f10, C5177d c5177d) {
        C5182e.c cVar = c5177d.f20644a;
        float f11 = cVar.f20678b;
        C5182e.c cVar2 = c5177d.f20645b;
        float fM7385b = AbstractC1910a.m7385b(f11, cVar2.f20678b, cVar.f20677a, cVar2.f20677a, f10);
        if (c5177d.f20645b != this.f20636z.m22760d() && c5177d.f20644a != this.f20636z.m22767k()) {
            return fM7385b;
        }
        C5182e.c cVar3 = c5177d.f20645b;
        return fM7385b + ((f10 - cVar3.f20677a) * (1.0f - cVar3.f20679c));
    }

    /* JADX INFO: renamed from: e2 */
    private float m22690e2(int i10) {
        return m22684Y1(m22708z2() - this.f20629s, this.f20636z.m22763g() * i10);
    }

    /* JADX INFO: renamed from: f2 */
    private int m22691f2(RecyclerView.C3814A c3814a, C5183f c5183f) {
        boolean zM22709F2 = m22709F2();
        C5182e c5182eM22805l = zM22709F2 ? c5183f.m22805l() : c5183f.m22801h();
        C5182e.c cVarM22758b = zM22709F2 ? c5182eM22805l.m22758b() : c5182eM22805l.m22765i();
        int iM16749b = (int) (((((c3814a.m16749b() - 1) * c5182eM22805l.m22763g()) * (zM22709F2 ? -1.0f : 1.0f)) - (cVarM22758b.f20677a - m22708z2())) + (((zM22709F2 ? -1 : 1) * cVarM22758b.f20680d) / 2.0f));
        return zM22709F2 ? Math.min(0, iM16749b) : Math.max(0, iM16749b);
    }

    /* JADX INFO: renamed from: h2 */
    private static int m22692h2(int i10, int i11, int i12, int i13) {
        int i14 = i11 + i10;
        if (i14 < i12) {
            return i12 - i11;
        }
        return i14 > i13 ? i13 - i11 : i10;
    }

    /* JADX INFO: renamed from: i2 */
    private int m22693i2(C5183f c5183f) {
        boolean zM22709F2 = m22709F2();
        C5182e c5182eM22801h = zM22709F2 ? c5183f.m22801h() : c5183f.m22805l();
        return (int) (m22708z2() - m22685Z1((zM22709F2 ? c5182eM22801h.m22765i() : c5182eM22801h.m22758b()).f20677a, c5182eM22801h.m22763g() / 2.0f));
    }

    /* JADX INFO: renamed from: j2 */
    private int m22694j2(int i10) {
        int iM22715v2 = m22715v2();
        if (i10 == 1) {
            return -1;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 17) {
            if (iM22715v2 == 0) {
                return m22709F2() ? 1 : -1;
            }
            return Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return iM22715v2 == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 66) {
            if (iM22715v2 == 0) {
                return m22709F2() ? -1 : 1;
            }
            return Integer.MIN_VALUE;
        }
        if (i10 == 130) {
            return iM22715v2 == 1 ? 1 : Integer.MIN_VALUE;
        }
        Log.d("CarouselLayoutManager", "Unknown focus request:" + i10);
        return Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: k2 */
    private void m22695k2(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a) {
        m22668N2(c3839v);
        if (m16912O() == 0) {
            m22688c2(c3839v, this.f20622A - 1);
            m22687b2(c3839v, c3814a, this.f20622A);
        } else {
            int iM16950l0 = m16950l0(m16910N(0));
            int iM16950l1 = m16950l0(m16910N(m16912O() - 1));
            m22688c2(c3839v, iM16950l0 - 1);
            m22687b2(c3839v, c3814a, iM16950l1 + 1);
        }
        m22683X2();
    }

    /* JADX INFO: renamed from: l2 */
    private View m22696l2() {
        return m16910N(m22709F2() ? 0 : m16912O() - 1);
    }

    /* JADX INFO: renamed from: m2 */
    private View m22697m2() {
        return m16910N(m22709F2() ? m16912O() - 1 : 0);
    }

    /* JADX INFO: renamed from: n2 */
    private int m22698n2() {
        return mo9239f() ? mo9235a() : mo9236b();
    }

    /* JADX INFO: renamed from: o2 */
    private float m22699o2(View view) {
        Rect rect = new Rect();
        super.mo16920U(view, rect);
        return mo9239f() ? rect.centerX() : rect.centerY();
    }

    /* JADX INFO: renamed from: p2 */
    private int m22700p2() {
        int i10;
        int i11;
        if (m16912O() <= 0) {
            return 0;
        }
        RecyclerView.C3834q c3834q = (RecyclerView.C3834q) m16910N(0).getLayoutParams();
        if (this.f20624C.f20654a == 0) {
            i10 = ((ViewGroup.MarginLayoutParams) c3834q).leftMargin;
            i11 = ((ViewGroup.MarginLayoutParams) c3834q).rightMargin;
        } else {
            i10 = ((ViewGroup.MarginLayoutParams) c3834q).topMargin;
            i11 = ((ViewGroup.MarginLayoutParams) c3834q).bottomMargin;
        }
        return i10 + i11;
    }

    /* JADX INFO: renamed from: q2 */
    private C5182e m22701q2(C5183f c5183f) {
        return m22709F2() ? c5183f.m22801h() : c5183f.m22805l();
    }

    /* JADX INFO: renamed from: r2 */
    private C5182e m22702r2(int i10) {
        C5182e c5182e;
        Map map = this.f20623B;
        return (map == null || (c5182e = (C5182e) map.get(Integer.valueOf(AbstractC0760a.m2998b(i10, 0, Math.max(0, m16933e() + (-1)))))) == null) ? this.f20635y.m22800g() : c5182e;
    }

    /* JADX INFO: renamed from: s2 */
    private int m22703s2() {
        if (m16916R()) {
            return 0;
        }
        return m22715v2() == 1 ? m16948k0() : m16943i0();
    }

    /* JADX INFO: renamed from: t2 */
    private float m22704t2(float f10, C5177d c5177d) {
        C5182e.c cVar = c5177d.f20644a;
        float f11 = cVar.f20680d;
        C5182e.c cVar2 = c5177d.f20645b;
        return AbstractC1910a.m7385b(f11, cVar2.f20680d, cVar.f20678b, cVar2.f20678b, f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w2 */
    public int m22705w2() {
        return this.f20624C.mo22727d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x2 */
    public int m22706x2() {
        return this.f20624C.mo22728e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y2 */
    public int m22707y2() {
        return this.f20624C.mo22729f();
    }

    /* JADX INFO: renamed from: z2 */
    private int m22708z2() {
        return this.f20624C.mo22730g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: A */
    public int mo16505A(RecyclerView.C3814A c3814a) {
        return this.f20631u - this.f20630t;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: A1 */
    public int mo16506A1(int i10, RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a) {
        if (mo16595p()) {
            return m22669O2(i10, c3839v, c3814a);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: B1 */
    public void mo16570B1(int i10) {
        this.f20627F = i10;
        if (this.f20635y == null) {
            return;
        }
        this.f20629s = m22658C2(i10, m22702r2(i10));
        this.f20622A = AbstractC0760a.m2998b(i10, 0, Math.max(0, m16933e() - 1));
        m22679V2(this.f20635y);
        m16974x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: C1 */
    public int mo16507C1(int i10, RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a) {
        if (mo16597q()) {
            return m22669O2(i10, c3839v, c3814a);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: E0 */
    public void mo16892E0(View view, int i10, int i11) {
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    /* JADX INFO: renamed from: F2 */
    boolean m22709F2() {
        return mo9239f() && m16931d0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: I */
    public RecyclerView.C3834q mo16510I() {
        return new RecyclerView.C3834q(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: K0 */
    public void mo16905K0(RecyclerView recyclerView) {
        super.mo16905K0(recyclerView);
        this.f20634x.m22741f(recyclerView.getContext());
        m22667M2();
        recyclerView.addOnLayoutChangeListener(this.f20625D);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: M0 */
    public void mo16576M0(RecyclerView recyclerView, RecyclerView.C3839v c3839v) {
        super.mo16576M0(recyclerView, c3839v);
        recyclerView.removeOnLayoutChangeListener(this.f20625D);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: M1 */
    public void mo16577M1(RecyclerView recyclerView, RecyclerView.C3814A c3814a, int i10) {
        C5174a c5174a = new C5174a(recyclerView.getContext());
        c5174a.m17064p(i10);
        m16911N1(c5174a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: N0 */
    public View mo16513N0(View view, int i10, RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a) {
        int iM22694j2;
        if (m16912O() == 0 || (iM22694j2 = m22694j2(i10)) == Integer.MIN_VALUE) {
            return null;
        }
        if (iM22694j2 == -1) {
            if (m16950l0(view) == 0) {
                return null;
            }
            m22686a2(c3839v, m16950l0(m16910N(0)) - 1, 0);
            return m22697m2();
        }
        if (m16950l0(view) == m16933e() - 1) {
            return null;
        }
        m22686a2(c3839v, m16950l0(m16910N(m16912O() - 1)) + 1, -1);
        return m22696l2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: O0 */
    public void mo16578O0(AccessibilityEvent accessibilityEvent) {
        super.mo16578O0(accessibilityEvent);
        if (m16912O() > 0) {
            accessibilityEvent.setFromIndex(m16950l0(m16910N(0)));
            accessibilityEvent.setToIndex(m16950l0(m16910N(m16912O() - 1)));
        }
    }

    /* JADX INFO: renamed from: Q2 */
    public void m22710Q2(int i10) {
        this.f20628G = i10;
        m22667M2();
    }

    /* JADX INFO: renamed from: S2 */
    public void m22711S2(AbstractC5180c abstractC5180c) {
        this.f20634x = abstractC5180c;
        m22667M2();
    }

    /* JADX INFO: renamed from: T2 */
    public void m22712T2(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i10);
        }
        mo16593l(null);
        AbstractC5179b abstractC5179b = this.f20624C;
        if (abstractC5179b == null || i10 != abstractC5179b.f20654a) {
            this.f20624C = AbstractC5179b.m22725b(this, i10);
            m22667M2();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: U */
    public void mo16920U(View view, Rect rect) {
        super.mo16920U(view, rect);
        float fCenterY = rect.centerY();
        if (mo9239f()) {
            fCenterY = rect.centerX();
        }
        float fM22704t2 = m22704t2(fCenterY, m22660E2(this.f20636z.m22764h(), fCenterY, true));
        float fWidth = mo9239f() ? (rect.width() - fM22704t2) / 2.0f : 0.0f;
        float fHeight = mo9239f() ? 0.0f : (rect.height() - fM22704t2) / 2.0f;
        rect.set((int) (rect.left + fWidth), (int) (rect.top + fHeight), (int) (rect.right - fWidth), (int) (rect.bottom - fHeight));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: V0 */
    public void mo16518V0(RecyclerView recyclerView, int i10, int i11) {
        super.mo16518V0(recyclerView, i10, i11);
        m22681W2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: W0 */
    public void mo16519W0(RecyclerView recyclerView) {
        super.mo16519W0(recyclerView);
        m22681W2();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: Y0 */
    public void mo16522Y0(RecyclerView recyclerView, int i10, int i11) {
        super.mo16522Y0(recyclerView, i10, i11);
        m22681W2();
    }

    @Override // p233T4.InterfaceC2364a
    /* JADX INFO: renamed from: a */
    public int mo9235a() {
        return m16965s0();
    }

    @Override // p233T4.InterfaceC2364a
    /* JADX INFO: renamed from: b */
    public int mo9236b() {
        return m16929b0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: b1 */
    public void mo16524b1(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a) {
        if (c3814a.m16749b() <= 0 || m22698n2() <= 0.0f) {
            m16958o1(c3839v);
            this.f20622A = 0;
            return;
        }
        boolean zM22709F2 = m22709F2();
        C5183f c5183f = this.f20635y;
        boolean z10 = c5183f == null;
        if (z10 || c5183f.m22800g().m22757a() != m22698n2()) {
            m22666L2(c3839v);
        }
        int iM22693i2 = m22693i2(this.f20635y);
        int iM22691f2 = m22691f2(c3814a, this.f20635y);
        this.f20630t = zM22709F2 ? iM22691f2 : iM22693i2;
        if (zM22709F2) {
            iM22691f2 = iM22693i2;
        }
        this.f20631u = iM22691f2;
        if (z10) {
            this.f20629s = iM22693i2;
            this.f20623B = this.f20635y.m22802i(m16933e(), this.f20630t, this.f20631u, m22709F2());
            int i10 = this.f20627F;
            if (i10 != -1) {
                this.f20629s = m22658C2(i10, m22702r2(i10));
            }
        }
        int i11 = this.f20629s;
        this.f20629s = i11 + m22692h2(0, i11, this.f20630t, this.f20631u);
        this.f20622A = AbstractC0760a.m2998b(this.f20622A, 0, c3814a.m16749b());
        m22679V2(this.f20635y);
        m16885B(c3839v);
        m22695k2(c3839v, c3814a);
        this.f20626E = m16933e();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3843z.b
    /* JADX INFO: renamed from: c */
    public PointF mo16586c(int i10) {
        if (this.f20635y == null) {
            return null;
        }
        int iM22714u2 = m22714u2(i10, m22702r2(i10));
        return mo9239f() ? new PointF(iM22714u2, 0.0f) : new PointF(0.0f, iM22714u2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: c1 */
    public void mo16525c1(RecyclerView.C3814A c3814a) {
        super.mo16525c1(c3814a);
        if (m16912O() == 0) {
            this.f20622A = 0;
        } else {
            this.f20622A = m16950l0(m16910N(0));
        }
        m22683X2();
    }

    @Override // p233T4.InterfaceC2364a
    /* JADX INFO: renamed from: d */
    public int mo9237d() {
        return this.f20628G;
    }

    @Override // p233T4.InterfaceC2364a
    /* JADX INFO: renamed from: f */
    public boolean mo9239f() {
        return this.f20624C.f20654a == 0;
    }

    /* JADX INFO: renamed from: g2 */
    int m22713g2(int i10) {
        return (int) (this.f20629s - m22658C2(i10, m22702r2(i10)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: p */
    public boolean mo16595p() {
        return mo9239f();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: q */
    public boolean mo16597q() {
        return !mo9239f();
    }

    /* JADX INFO: renamed from: u2 */
    int m22714u2(int i10, C5182e c5182e) {
        return m22658C2(i10, c5182e) - this.f20629s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: v */
    public int mo16602v(RecyclerView.C3814A c3814a) {
        if (m16912O() == 0 || this.f20635y == null || m16933e() <= 1) {
            return 0;
        }
        return (int) (m16965s0() * (this.f20635y.m22800g().m22763g() / mo16533x(c3814a)));
    }

    /* JADX INFO: renamed from: v2 */
    public int m22715v2() {
        return this.f20624C.f20654a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: w */
    public int mo16532w(RecyclerView.C3814A c3814a) {
        return this.f20629s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: w0 */
    public boolean mo16603w0() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: w1 */
    public boolean mo16973w1(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
        int iM22659D2;
        if (this.f20635y == null || (iM22659D2 = m22659D2(m16950l0(view), m22702r2(m16950l0(view)))) == 0) {
            return false;
        }
        m22670P2(recyclerView, m22659D2(m16950l0(view), this.f20635y.m22803j(this.f20629s + m22692h2(iM22659D2, this.f20629s, this.f20630t, this.f20631u), this.f20630t, this.f20631u)));
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: x */
    public int mo16533x(RecyclerView.C3814A c3814a) {
        return this.f20631u - this.f20630t;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: y */
    public int mo16604y(RecyclerView.C3814A c3814a) {
        if (m16912O() == 0 || this.f20635y == null || m16933e() <= 1) {
            return 0;
        }
        return (int) (m16929b0() * (this.f20635y.m22800g().m22763g() / mo16505A(c3814a)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: z */
    public int mo16534z(RecyclerView.C3814A c3814a) {
        return this.f20629s;
    }

    public CarouselLayoutManager(AbstractC5180c abstractC5180c) {
        this(abstractC5180c, 0);
    }

    public CarouselLayoutManager(AbstractC5180c abstractC5180c, int i10) {
        this.f20632v = false;
        this.f20633w = new C5176c();
        this.f20622A = 0;
        this.f20625D = new View.OnLayoutChangeListener() { // from class: T4.b
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                CarouselLayoutManager.m22672R1(this.f8139a, view, i11, i12, i13, i14, i15, i16, i17, i18);
            }
        };
        this.f20627F = -1;
        this.f20628G = 0;
        m22711S2(abstractC5180c);
        m22712T2(i10);
    }

    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f20632v = false;
        this.f20633w = new C5176c();
        this.f20622A = 0;
        this.f20625D = new View.OnLayoutChangeListener() { // from class: T4.b
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
                CarouselLayoutManager.m22672R1(this.f8139a, view, i12, i13, i14, i15, i16, i17, i18, i19);
            }
        };
        this.f20627F = -1;
        this.f20628G = 0;
        m22711S2(new C5184g());
        m22673R2(context, attributeSet);
    }

    /* JADX INFO: renamed from: U2 */
    private void m22677U2(View view, float f10, C5177d c5177d) {
    }
}
