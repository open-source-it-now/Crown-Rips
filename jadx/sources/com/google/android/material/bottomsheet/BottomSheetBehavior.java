package com.google.android.material.bottomsheet;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.support.v4.media.session.AbstractC3267b;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.internal.AbstractC5228n;
import com.google.firebase.messaging.ServiceStarter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p024C.C0226e;
import p072G.AbstractC0760a;
import p156N.AbstractC1618W;
import p156N.C1669x0;
import p168O.C1759i;
import p168O.InterfaceC1762l;
import p173O4.AbstractC1785a;
import p173O4.AbstractC1787c;
import p173O4.AbstractC1792h;
import p173O4.AbstractC1793i;
import p173O4.AbstractC1794j;
import p204R.AbstractC2105a;
import p216S.C2238c;
import p332b5.C3990b;
import p355d5.AbstractC6011c;
import p395g5.C6671h;
import p395g5.C6675l;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.AbstractC3526b {

    /* JADX INFO: renamed from: l0 */
    private static final int f20454l0 = AbstractC1793i.f6090b;

    /* JADX INFO: renamed from: A */
    private boolean f20455A;

    /* JADX INFO: renamed from: B */
    private final C5162g f20456B;

    /* JADX INFO: renamed from: C */
    private ValueAnimator f20457C;

    /* JADX INFO: renamed from: D */
    int f20458D;

    /* JADX INFO: renamed from: E */
    int f20459E;

    /* JADX INFO: renamed from: F */
    int f20460F;

    /* JADX INFO: renamed from: G */
    float f20461G;

    /* JADX INFO: renamed from: H */
    int f20462H;

    /* JADX INFO: renamed from: I */
    float f20463I;

    /* JADX INFO: renamed from: J */
    boolean f20464J;

    /* JADX INFO: renamed from: K */
    private boolean f20465K;

    /* JADX INFO: renamed from: L */
    private boolean f20466L;

    /* JADX INFO: renamed from: M */
    private boolean f20467M;

    /* JADX INFO: renamed from: N */
    private boolean f20468N;

    /* JADX INFO: renamed from: O */
    int f20469O;

    /* JADX INFO: renamed from: P */
    int f20470P;

    /* JADX INFO: renamed from: Q */
    C2238c f20471Q;

    /* JADX INFO: renamed from: R */
    private boolean f20472R;

    /* JADX INFO: renamed from: S */
    private int f20473S;

    /* JADX INFO: renamed from: T */
    private boolean f20474T;

    /* JADX INFO: renamed from: U */
    private float f20475U;

    /* JADX INFO: renamed from: V */
    private int f20476V;

    /* JADX INFO: renamed from: W */
    int f20477W;

    /* JADX INFO: renamed from: X */
    int f20478X;

    /* JADX INFO: renamed from: Y */
    WeakReference f20479Y;

    /* JADX INFO: renamed from: Z */
    WeakReference f20480Z;

    /* JADX INFO: renamed from: a */
    private int f20481a;

    /* JADX INFO: renamed from: a0 */
    WeakReference f20482a0;

    /* JADX INFO: renamed from: b */
    private boolean f20483b;

    /* JADX INFO: renamed from: b0 */
    WeakReference f20484b0;

    /* JADX INFO: renamed from: c */
    private boolean f20485c;

    /* JADX INFO: renamed from: c0 */
    private final ArrayList f20486c0;

    /* JADX INFO: renamed from: d */
    private float f20487d;

    /* JADX INFO: renamed from: d0 */
    private VelocityTracker f20488d0;

    /* JADX INFO: renamed from: e */
    private int f20489e;

    /* JADX INFO: renamed from: e0 */
    C3990b f20490e0;

    /* JADX INFO: renamed from: f */
    private int f20491f;

    /* JADX INFO: renamed from: f0 */
    int f20492f0;

    /* JADX INFO: renamed from: g */
    private boolean f20493g;

    /* JADX INFO: renamed from: g0 */
    private int f20494g0;

    /* JADX INFO: renamed from: h */
    private int f20495h;

    /* JADX INFO: renamed from: h0 */
    boolean f20496h0;

    /* JADX INFO: renamed from: i */
    private int f20497i;

    /* JADX INFO: renamed from: i0 */
    private Map f20498i0;

    /* JADX INFO: renamed from: j */
    private C6671h f20499j;

    /* JADX INFO: renamed from: j0 */
    final SparseIntArray f20500j0;

    /* JADX INFO: renamed from: k */
    private ColorStateList f20501k;

    /* JADX INFO: renamed from: k0 */
    private final C2238c.c f20502k0;

    /* JADX INFO: renamed from: l */
    private int f20503l;

    /* JADX INFO: renamed from: m */
    private int f20504m;

    /* JADX INFO: renamed from: n */
    private int f20505n;

    /* JADX INFO: renamed from: o */
    private boolean f20506o;

    /* JADX INFO: renamed from: p */
    private boolean f20507p;

    /* JADX INFO: renamed from: q */
    private boolean f20508q;

    /* JADX INFO: renamed from: r */
    private boolean f20509r;

    /* JADX INFO: renamed from: s */
    private boolean f20510s;

    /* JADX INFO: renamed from: t */
    private boolean f20511t;

    /* JADX INFO: renamed from: u */
    private boolean f20512u;

    /* JADX INFO: renamed from: v */
    private boolean f20513v;

    /* JADX INFO: renamed from: w */
    private int f20514w;

    /* JADX INFO: renamed from: x */
    private int f20515x;

    /* JADX INFO: renamed from: y */
    private boolean f20516y;

    /* JADX INFO: renamed from: z */
    private C6675l f20517z;

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class RunnableC5156a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f20518a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f20519b;

        RunnableC5156a(View view, int i10) {
            this.f20518a = view;
            this.f20519b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.m22498Y0(this.f20518a, this.f20519b, false);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5157b implements ValueAnimator.AnimatorUpdateListener {
        C5157b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f20499j != null) {
                BottomSheetBehavior.this.f20499j.m29251b0(fFloatValue);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5158c implements AbstractC5228n.c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f20522a;

        C5158c(boolean z10) {
            this.f20522a = z10;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0080  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
        @Override // com.google.android.material.internal.AbstractC5228n.c
        /* JADX INFO: renamed from: a */
        public C1669x0 mo22551a(View view, C1669x0 c1669x0, AbstractC5228n.d dVar) {
            boolean z10;
            C0226e c0226eM6400f = c1669x0.m6400f(C1669x0.o.m6462h());
            C0226e c0226eM6400f2 = c1669x0.m6400f(C1669x0.o.m6459e());
            BottomSheetBehavior.this.f20515x = c0226eM6400f.f887b;
            boolean zM23277g = AbstractC5228n.m23277g(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.f20507p) {
                BottomSheetBehavior.this.f20514w = c1669x0.m6403i();
                paddingBottom = dVar.f21079d + BottomSheetBehavior.this.f20514w;
            }
            if (BottomSheetBehavior.this.f20508q) {
                paddingLeft = (zM23277g ? dVar.f21078c : dVar.f21076a) + c0226eM6400f.f886a;
            }
            if (BottomSheetBehavior.this.f20509r) {
                paddingRight = (zM23277g ? dVar.f21076a : dVar.f21078c) + c0226eM6400f.f888c;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            boolean z11 = true;
            if (BottomSheetBehavior.this.f20511t) {
                int i10 = marginLayoutParams.leftMargin;
                int i11 = c0226eM6400f.f886a;
                if (i10 != i11) {
                    marginLayoutParams.leftMargin = i11;
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (BottomSheetBehavior.this.f20512u) {
                int i12 = marginLayoutParams.rightMargin;
                int i13 = c0226eM6400f.f888c;
                if (i12 != i13) {
                    marginLayoutParams.rightMargin = i13;
                    z10 = true;
                }
            }
            if (BottomSheetBehavior.this.f20513v) {
                int i14 = marginLayoutParams.topMargin;
                int i15 = c0226eM6400f.f887b;
                if (i14 != i15) {
                    marginLayoutParams.topMargin = i15;
                } else {
                    z11 = z10;
                }
            } else {
                z11 = z10;
            }
            if (z11) {
                view.setLayoutParams(marginLayoutParams);
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            if (this.f20522a) {
                BottomSheetBehavior.this.f20505n = c0226eM6400f2.f889d;
            }
            if (!BottomSheetBehavior.this.f20507p && !this.f20522a) {
                return c1669x0;
            }
            BottomSheetBehavior.this.m22508d1(false);
            return c1669x0;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5159d extends C2238c.c {

        /* JADX INFO: renamed from: a */
        private long f20524a;

        C5159d() {
        }

        /* JADX INFO: renamed from: n */
        private boolean m22552n(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.f20478X + bottomSheetBehavior.m22546m0()) / 2;
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: a */
        public int mo8684a(View view, int i10, int i11) {
            return view.getLeft();
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: b */
        public int mo8685b(View view, int i10, int i11) {
            return AbstractC0760a.m2998b(i10, BottomSheetBehavior.this.m22546m0(), mo8688e(view));
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: e */
        public int mo8688e(View view) {
            return BottomSheetBehavior.this.m22509e0() ? BottomSheetBehavior.this.f20478X : BottomSheetBehavior.this.f20462H;
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: j */
        public void mo8693j(int i10) {
            if (i10 == 1 && BottomSheetBehavior.this.f20466L) {
                BottomSheetBehavior.this.m22539R0(1);
            }
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: k */
        public void mo8694k(View view, int i10, int i11, int i12, int i13) {
            BottomSheetBehavior.this.m22544j0(i11);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:6:0x0010  */
        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: l */
        public void mo8695l(View view, float f10, float f11) {
            int i10 = 6;
            if (f11 >= 0.0f) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f20464J && bottomSheetBehavior.m22541V0(view, f11)) {
                    if ((Math.abs(f10) < Math.abs(f11) && f11 > BottomSheetBehavior.this.f20489e) || m22552n(view)) {
                        i10 = 5;
                    } else if (BottomSheetBehavior.this.f20483b || Math.abs(view.getTop() - BottomSheetBehavior.this.m22546m0()) < Math.abs(view.getTop() - BottomSheetBehavior.this.f20460F)) {
                        i10 = 3;
                    }
                } else if (f11 == 0.0f || Math.abs(f10) > Math.abs(f11)) {
                    int top = view.getTop();
                    if (!BottomSheetBehavior.this.f20483b) {
                        BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                        int i11 = bottomSheetBehavior2.f20460F;
                        if (top < i11) {
                            if (top < Math.abs(top - bottomSheetBehavior2.f20462H)) {
                                i10 = 3;
                            } else if (BottomSheetBehavior.this.m22542W0()) {
                                i10 = 4;
                            }
                        } else if (Math.abs(top - i11) >= Math.abs(top - BottomSheetBehavior.this.f20462H) || BottomSheetBehavior.this.m22542W0()) {
                            i10 = 4;
                        }
                    } else if (Math.abs(top - BottomSheetBehavior.this.f20459E) < Math.abs(top - BottomSheetBehavior.this.f20462H)) {
                        i10 = 3;
                    } else {
                        i10 = 4;
                    }
                } else if (BottomSheetBehavior.this.f20483b) {
                    i10 = 4;
                } else {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - BottomSheetBehavior.this.f20460F) >= Math.abs(top2 - BottomSheetBehavior.this.f20462H) || BottomSheetBehavior.this.m22542W0()) {
                        i10 = 4;
                    }
                }
            } else if (BottomSheetBehavior.this.f20483b) {
                i10 = 3;
            } else {
                int top3 = view.getTop();
                long jUptimeMillis = SystemClock.uptimeMillis() - this.f20524a;
                if (BottomSheetBehavior.this.m22542W0()) {
                    BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                    if (!bottomSheetBehavior3.m22540T0(jUptimeMillis, (top3 * 100.0f) / bottomSheetBehavior3.f20478X)) {
                        i10 = 4;
                    }
                } else if (top3 <= BottomSheetBehavior.this.f20460F) {
                }
                i10 = 3;
            }
            BottomSheetBehavior bottomSheetBehavior4 = BottomSheetBehavior.this;
            bottomSheetBehavior4.m22498Y0(view, i10, bottomSheetBehavior4.m22543X0());
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: m */
        public boolean mo8696m(View view, int i10) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i11 = bottomSheetBehavior.f20469O;
            if (i11 == 1 || bottomSheetBehavior.f20496h0) {
                return false;
            }
            if (i11 == 3 && bottomSheetBehavior.f20492f0 == i10) {
                WeakReference weakReference = bottomSheetBehavior.f20484b0;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.f20524a = SystemClock.uptimeMillis();
            WeakReference weakReference2 = BottomSheetBehavior.this.f20479Y;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5160e implements InterfaceC1762l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f20526a;

        C5160e(int i10) {
            this.f20526a = i10;
        }

        @Override // p168O.InterfaceC1762l
        /* JADX INFO: renamed from: a */
        public boolean mo6976a(View view, InterfaceC1762l.a aVar) {
            BottomSheetBehavior.this.m22538Q0(this.f20526a);
            return true;
        }
    }

    public BottomSheetBehavior() {
        this.f20481a = 0;
        this.f20483b = true;
        this.f20485c = false;
        this.f20503l = -1;
        this.f20504m = -1;
        this.f20456B = new C5162g(this, null);
        this.f20461G = 0.5f;
        this.f20463I = -1.0f;
        this.f20466L = true;
        this.f20467M = true;
        this.f20469O = 4;
        this.f20470P = 4;
        this.f20475U = 0.1f;
        this.f20486c0 = new ArrayList();
        this.f20494g0 = -1;
        this.f20500j0 = new SparseIntArray();
        this.f20502k0 = new C5159d();
    }

    /* JADX INFO: renamed from: A0 */
    private void m22473A0(C5161f c5161f) {
        int i10 = this.f20481a;
        if (i10 == 0) {
            return;
        }
        if (i10 == -1 || (i10 & 1) == 1) {
            this.f20491f = c5161f.f20529d;
        }
        if (i10 == -1 || (i10 & 2) == 2) {
            this.f20483b = c5161f.f20530e;
        }
        if (i10 == -1 || (i10 & 4) == 4) {
            this.f20464J = c5161f.f20531f;
        }
        if (i10 == -1 || (i10 & 8) == 8) {
            this.f20465K = c5161f.f20532i;
        }
    }

    /* JADX INFO: renamed from: B0 */
    private void m22474B0(View view, Runnable runnable) {
        if (m22519u0(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: S0 */
    private void m22490S0(View view) {
        boolean z10 = (m22547r0() || this.f20493g) ? false : true;
        if (this.f20507p || this.f20508q || this.f20509r || this.f20511t || this.f20512u || this.f20513v || z10) {
            AbstractC5228n.m23272b(view, new C5158c(z10));
        }
    }

    /* JADX INFO: renamed from: U0 */
    private boolean m22493U0() {
        if (this.f20471Q != null) {
            return this.f20466L || this.f20469O == 1;
        }
        return false;
    }

    /* JADX INFO: renamed from: X */
    private int m22496X(View view, int i10, int i11) {
        return AbstractC1618W.m6091c(view, view.getResources().getString(i10), m22511g0(i11));
    }

    /* JADX INFO: renamed from: Y */
    private void m22497Y() {
        int iM22505c0 = m22505c0();
        if (this.f20483b) {
            this.f20462H = Math.max(this.f20478X - iM22505c0, this.f20459E);
        } else {
            this.f20462H = this.f20478X - iM22505c0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y0 */
    public void m22498Y0(View view, int i10, boolean z10) {
        int iM22515n0 = m22515n0(i10);
        C2238c c2238c = this.f20471Q;
        if (c2238c == null || (!z10 ? c2238c.m8672Q(view, view.getLeft(), iM22515n0) : c2238c.m8670O(view.getLeft(), iM22515n0))) {
            m22539R0(i10);
            return;
        }
        m22539R0(2);
        m22504b1(i10, true);
        this.f20456B.m22558c(i10);
    }

    /* JADX INFO: renamed from: Z */
    private float m22499Z(float f10, RoundedCorner roundedCorner) {
        if (roundedCorner != null) {
            float radius = roundedCorner.getRadius();
            if (radius > 0.0f && f10 > 0.0f) {
                return radius / f10;
            }
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: Z0 */
    private void m22500Z0() {
        WeakReference weakReference = this.f20479Y;
        if (weakReference != null) {
            m22502a1((View) weakReference.get(), 0);
        }
        WeakReference weakReference2 = this.f20480Z;
        if (weakReference2 != null) {
            m22502a1((View) weakReference2.get(), 1);
        }
    }

    /* JADX INFO: renamed from: a0 */
    private void m22501a0() {
        this.f20460F = (int) (this.f20478X * (1.0f - this.f20461G));
    }

    /* JADX INFO: renamed from: a1 */
    private void m22502a1(View view, int i10) {
        if (view == null) {
            return;
        }
        m22510f0(view, i10);
        if (!this.f20483b && this.f20469O != 6) {
            this.f20500j0.put(i10, m22496X(view, AbstractC1792h.f6064a, 6));
        }
        if (this.f20464J && m22549t0() && this.f20469O != 5) {
            m22522y0(view, C1759i.a.f5816y, 5);
        }
        int i11 = this.f20469O;
        if (i11 == 3) {
            m22522y0(view, C1759i.a.f5815x, this.f20483b ? 4 : 6);
            return;
        }
        if (i11 == 4) {
            m22522y0(view, C1759i.a.f5814w, this.f20483b ? 3 : 6);
        } else {
            if (i11 != 6) {
                return;
            }
            m22522y0(view, C1759i.a.f5815x, 4);
            m22522y0(view, C1759i.a.f5814w, 3);
        }
    }

    /* JADX INFO: renamed from: b0 */
    private float m22503b0() {
        WeakReference weakReference;
        WindowInsets rootWindowInsets;
        if (this.f20499j == null || (weakReference = this.f20479Y) == null || weakReference.get() == null || Build.VERSION.SDK_INT < 31) {
            return 0.0f;
        }
        View view = (View) this.f20479Y.get();
        if (!m22517p0() || (rootWindowInsets = view.getRootWindowInsets()) == null) {
            return 0.0f;
        }
        return Math.max(m22499Z(this.f20499j.m29239I(), rootWindowInsets.getRoundedCorner(0)), m22499Z(this.f20499j.m29240J(), rootWindowInsets.getRoundedCorner(1)));
    }

    /* JADX INFO: renamed from: b1 */
    private void m22504b1(int i10, boolean z10) {
        boolean zM22518q0;
        ValueAnimator valueAnimator;
        if (i10 == 2 || this.f20455A == (zM22518q0 = m22518q0()) || this.f20499j == null) {
            return;
        }
        this.f20455A = zM22518q0;
        if (!z10 || (valueAnimator = this.f20457C) == null) {
            ValueAnimator valueAnimator2 = this.f20457C;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f20457C.cancel();
            }
            this.f20499j.m29251b0(this.f20455A ? m22503b0() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            this.f20457C.reverse();
        } else {
            this.f20457C.setFloatValues(this.f20499j.m29234C(), zM22518q0 ? m22503b0() : 1.0f);
            this.f20457C.start();
        }
    }

    /* JADX INFO: renamed from: c0 */
    private int m22505c0() {
        int iMin;
        int i10;
        int i11;
        if (this.f20493g) {
            iMin = Math.min(Math.max(this.f20495h, this.f20478X - ((this.f20477W * 9) / 16)), this.f20476V);
            i10 = this.f20514w;
        } else {
            if (!this.f20506o && !this.f20507p && (i11 = this.f20505n) > 0) {
                return Math.max(this.f20491f, i11 + this.f20497i);
            }
            iMin = this.f20491f;
            i10 = this.f20514w;
        }
        return iMin + i10;
    }

    /* JADX INFO: renamed from: c1 */
    private void m22506c1(boolean z10) {
        Map map;
        WeakReference weakReference = this.f20479Y;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                if (this.f20498i0 != null) {
                    return;
                } else {
                    this.f20498i0 = new HashMap(childCount);
                }
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (childAt != this.f20479Y.get()) {
                    if (z10) {
                        this.f20498i0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.f20485c) {
                            childAt.setImportantForAccessibility(4);
                        }
                    } else if (this.f20485c && (map = this.f20498i0) != null && map.containsKey(childAt)) {
                        childAt.setImportantForAccessibility(((Integer) this.f20498i0.get(childAt)).intValue());
                    }
                }
            }
            if (!z10) {
                this.f20498i0 = null;
            } else if (this.f20485c) {
                ((View) this.f20479Y.get()).sendAccessibilityEvent(8);
            }
        }
    }

    /* JADX INFO: renamed from: d0 */
    private float m22507d0(int i10) {
        float f10;
        float fM22546m0;
        int i11 = this.f20462H;
        if (i10 > i11 || i11 == m22546m0()) {
            int i12 = this.f20462H;
            f10 = i12 - i10;
            fM22546m0 = this.f20478X - i12;
        } else {
            int i13 = this.f20462H;
            f10 = i13 - i10;
            fM22546m0 = i13 - m22546m0();
        }
        return f10 / fM22546m0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d1 */
    public void m22508d1(boolean z10) {
        View view;
        if (this.f20479Y != null) {
            m22497Y();
            if (this.f20469O != 4 || (view = (View) this.f20479Y.get()) == null) {
                return;
            }
            if (z10) {
                m22538Q0(4);
            } else {
                view.requestLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public boolean m22509e0() {
        return m22548s0() && m22549t0();
    }

    /* JADX INFO: renamed from: f0 */
    private void m22510f0(View view, int i10) {
        if (view == null) {
            return;
        }
        AbstractC1618W.m6092c0(view, 524288);
        AbstractC1618W.m6092c0(view, 262144);
        AbstractC1618W.m6092c0(view, 1048576);
        int i11 = this.f20500j0.get(i10, -1);
        if (i11 != -1) {
            AbstractC1618W.m6092c0(view, i11);
            this.f20500j0.delete(i10);
        }
    }

    /* JADX INFO: renamed from: g0 */
    private InterfaceC1762l m22511g0(int i10) {
        return new C5160e(i10);
    }

    /* JADX INFO: renamed from: h0 */
    private void m22512h0(Context context) {
        if (this.f20517z == null) {
            return;
        }
        C6671h c6671h = new C6671h(this.f20517z);
        this.f20499j = c6671h;
        c6671h.m29243P(context);
        ColorStateList colorStateList = this.f20501k;
        if (colorStateList != null) {
            this.f20499j.m29250a0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f20499j.setTint(typedValue.data);
    }

    /* JADX INFO: renamed from: i0 */
    private void m22513i0() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(m22503b0(), 1.0f);
        this.f20457C = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f20457C.addUpdateListener(new C5157b());
    }

    /* JADX INFO: renamed from: l0 */
    private int m22514l0(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), 1073741824);
        }
        if (size != 0) {
            i12 = Math.min(size, i12);
        }
        return View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: n0 */
    private int m22515n0(int i10) {
        if (i10 == 3) {
            return m22546m0();
        }
        if (i10 == 4) {
            return this.f20462H;
        }
        if (i10 == 5) {
            return this.f20478X;
        }
        if (i10 == 6) {
            return this.f20460F;
        }
        throw new IllegalArgumentException("Invalid state to get top offset: " + i10);
    }

    /* JADX INFO: renamed from: o0 */
    private float m22516o0() {
        VelocityTracker velocityTracker = this.f20488d0;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f20487d);
        return this.f20488d0.getYVelocity(this.f20492f0);
    }

    /* JADX INFO: renamed from: p0 */
    private boolean m22517p0() {
        WeakReference weakReference = this.f20479Y;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.f20479Y.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q0 */
    private boolean m22518q0() {
        if (this.f20469O == 3) {
            return this.f20516y || m22517p0();
        }
        return false;
    }

    /* JADX INFO: renamed from: u0 */
    private boolean m22519u0(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && view.isAttachedToWindow();
    }

    /* JADX INFO: renamed from: w0 */
    private boolean m22520w0(CoordinatorLayout coordinatorLayout, int i10, int i11) {
        WeakReference weakReference = this.f20482a0;
        View view = weakReference != null ? (View) weakReference.get() : null;
        return view != null && coordinatorLayout.m14370z(view, i10, i11);
    }

    /* JADX INFO: renamed from: x0 */
    private boolean m22521x0(CoordinatorLayout coordinatorLayout, int i10, int i11) {
        WeakReference weakReference = this.f20484b0;
        View view = weakReference != null ? (View) weakReference.get() : null;
        return view != null && coordinatorLayout.m14370z(view, i10, i11);
    }

    /* JADX INFO: renamed from: y0 */
    private void m22522y0(View view, C1759i.a aVar, int i10) {
        AbstractC1618W.m6096e0(view, aVar, null, m22511g0(i10));
    }

    /* JADX INFO: renamed from: z0 */
    private void m22523z0() {
        this.f20492f0 = -1;
        this.f20494g0 = -1;
        VelocityTracker velocityTracker = this.f20488d0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f20488d0 = null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: A */
    public boolean mo14371A(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
        this.f20473S = 0;
        this.f20474T = false;
        return (i10 & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: C */
    public void mo14373C(CoordinatorLayout coordinatorLayout, View view, View view2, int i10) {
        WeakReference weakReference;
        int i11 = 3;
        if (view.getTop() == m22546m0()) {
            m22539R0(3);
            return;
        }
        if (!m22550v0() || ((weakReference = this.f20484b0) != null && view2 == weakReference.get() && this.f20474T)) {
            if (this.f20473S > 0) {
                if (!this.f20483b && view.getTop() > this.f20460F) {
                    i11 = 6;
                }
            } else if (this.f20464J && m22541V0(view, m22516o0())) {
                i11 = 5;
            } else if (this.f20473S == 0) {
                int top = view.getTop();
                if (!this.f20483b) {
                    int i12 = this.f20460F;
                    if (top < i12) {
                        if (top >= Math.abs(top - this.f20462H)) {
                            if (m22542W0()) {
                                i11 = 4;
                            } else {
                                i11 = 6;
                            }
                        }
                    } else if (Math.abs(top - i12) < Math.abs(top - this.f20462H)) {
                        i11 = 6;
                    } else {
                        i11 = 4;
                    }
                } else if (Math.abs(top - this.f20459E) >= Math.abs(top - this.f20462H)) {
                    i11 = 4;
                }
            } else {
                if (!this.f20483b) {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - this.f20460F) < Math.abs(top2 - this.f20462H)) {
                        i11 = 6;
                    }
                }
                i11 = 4;
            }
            m22498Y0(view, i11, false);
            this.f20474T = false;
        }
    }

    /* JADX INFO: renamed from: C0 */
    public void m22524C0(boolean z10) {
        this.f20466L = z10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: D */
    public boolean mo14374D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f20469O == 1 && actionMasked == 0) {
            return true;
        }
        if (m22493U0()) {
            this.f20471Q.m8665F(motionEvent);
        }
        if (actionMasked == 0) {
            m22523z0();
        }
        if (this.f20488d0 == null) {
            this.f20488d0 = VelocityTracker.obtain();
        }
        this.f20488d0.addMovement(motionEvent);
        if (m22493U0() && actionMasked == 2 && !this.f20472R && Math.abs(this.f20494g0 - motionEvent.getY()) > this.f20471Q.m8683z()) {
            this.f20471Q.m8675b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f20472R;
    }

    /* JADX INFO: renamed from: D0 */
    public void m22525D0(boolean z10) {
        this.f20467M = z10;
    }

    /* JADX INFO: renamed from: E0 */
    public void m22526E0(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.f20458D = i10;
        m22504b1(this.f20469O, true);
    }

    /* JADX INFO: renamed from: F0 */
    public void m22527F0(boolean z10) {
        if (this.f20483b == z10) {
            return;
        }
        this.f20483b = z10;
        if (this.f20479Y != null) {
            m22497Y();
        }
        m22539R0((this.f20483b && this.f20469O == 6) ? 3 : this.f20469O);
        m22504b1(this.f20469O, true);
        m22500Z0();
    }

    /* JADX INFO: renamed from: G0 */
    public void m22528G0(boolean z10) {
        this.f20506o = z10;
    }

    /* JADX INFO: renamed from: H0 */
    public void m22529H0(float f10) {
        if (f10 <= 0.0f || f10 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f20461G = f10;
        if (this.f20479Y != null) {
            m22501a0();
        }
    }

    /* JADX INFO: renamed from: I0 */
    public void m22530I0(boolean z10) {
        if (this.f20464J != z10) {
            this.f20464J = z10;
            if (!z10 && this.f20469O == 5) {
                m22538Q0(4);
            }
            m22500Z0();
        }
    }

    /* JADX INFO: renamed from: J0 */
    public void m22531J0(int i10) {
        this.f20504m = i10;
    }

    /* JADX INFO: renamed from: K0 */
    public void m22532K0(int i10) {
        this.f20503l = i10;
    }

    /* JADX INFO: renamed from: L0 */
    public void m22533L0(int i10) {
        m22534M0(i10, false);
    }

    /* JADX INFO: renamed from: M0 */
    public final void m22534M0(int i10, boolean z10) {
        if (i10 == -1) {
            if (this.f20493g) {
                return;
            } else {
                this.f20493g = true;
            }
        } else {
            if (!this.f20493g && this.f20491f == i10) {
                return;
            }
            this.f20493g = false;
            this.f20491f = Math.max(0, i10);
        }
        m22508d1(z10);
    }

    /* JADX INFO: renamed from: N0 */
    public void m22535N0(int i10) {
        this.f20481a = i10;
    }

    /* JADX INFO: renamed from: O0 */
    public void m22536O0(int i10) {
        this.f20489e = i10;
    }

    /* JADX INFO: renamed from: P0 */
    public void m22537P0(boolean z10) {
        this.f20465K = z10;
    }

    /* JADX INFO: renamed from: Q0 */
    public void m22538Q0(int i10) {
        if (i10 == 1 || i10 == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("STATE_");
            sb2.append(i10 == 1 ? "DRAGGING" : "SETTLING");
            sb2.append(" should not be set externally.");
            throw new IllegalArgumentException(sb2.toString());
        }
        if (!this.f20464J && i10 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i10);
            return;
        }
        int i11 = (i10 == 6 && this.f20483b && m22515n0(i10) <= this.f20459E) ? 3 : i10;
        WeakReference weakReference = this.f20479Y;
        if (weakReference == null || weakReference.get() == null) {
            m22539R0(i10);
        } else {
            View view = (View) this.f20479Y.get();
            m22474B0(view, new RunnableC5156a(view, i11));
        }
    }

    /* JADX INFO: renamed from: R0 */
    void m22539R0(int i10) {
        if (this.f20469O == i10) {
            return;
        }
        this.f20469O = i10;
        if (i10 == 4 || i10 == 3 || i10 == 6 || (this.f20464J && i10 == 5)) {
            this.f20470P = i10;
        }
        WeakReference weakReference = this.f20479Y;
        if (weakReference == null || ((View) weakReference.get()) == null) {
            return;
        }
        if (i10 == 3) {
            m22506c1(true);
        } else if (i10 == 6 || i10 == 5 || i10 == 4) {
            m22506c1(false);
        }
        m22504b1(i10, true);
        if (this.f20486c0.size() <= 0) {
            m22500Z0();
        } else {
            AbstractC3267b.m12643a(this.f20486c0.get(0));
            throw null;
        }
    }

    /* JADX INFO: renamed from: T0 */
    public boolean m22540T0(long j10, float f10) {
        return false;
    }

    /* JADX INFO: renamed from: V0 */
    boolean m22541V0(View view, float f10) {
        if (this.f20465K) {
            return true;
        }
        if (m22549t0() && view.getTop() >= this.f20462H) {
            return Math.abs((((float) view.getTop()) + (f10 * this.f20475U)) - ((float) this.f20462H)) / ((float) m22505c0()) > 0.5f;
        }
        return false;
    }

    /* JADX INFO: renamed from: W0 */
    public boolean m22542W0() {
        return false;
    }

    /* JADX INFO: renamed from: X0 */
    public boolean m22543X0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: g */
    public void mo14381g(CoordinatorLayout.C3529e c3529e) {
        super.mo14381g(c3529e);
        this.f20479Y = null;
        this.f20471Q = null;
        this.f20490e0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: j */
    public void mo14384j() {
        super.mo14384j();
        this.f20479Y = null;
        this.f20471Q = null;
        this.f20490e0 = null;
    }

    /* JADX INFO: renamed from: j0 */
    void m22544j0(int i10) {
        if (((View) this.f20479Y.get()) == null || this.f20486c0.isEmpty()) {
            return;
        }
        m22507d0(i10);
        if (this.f20486c0.size() <= 0) {
            return;
        }
        AbstractC3267b.m12643a(this.f20486c0.get(0));
        throw null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: k */
    public boolean mo14385k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i10;
        C2238c c2238c;
        if (!view.isShown() || !this.f20466L) {
            this.f20472R = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m22523z0();
        }
        if (this.f20488d0 == null) {
            this.f20488d0 = VelocityTracker.obtain();
        }
        this.f20488d0.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            this.f20494g0 = y10;
            if (this.f20469O != 2 && m22521x0(coordinatorLayout, x10, y10)) {
                this.f20492f0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                if (!m22520w0(coordinatorLayout, x10, this.f20494g0)) {
                    this.f20496h0 = true;
                }
            }
            this.f20472R = this.f20492f0 == -1 && !coordinatorLayout.m14370z(view, x10, this.f20494g0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f20496h0 = false;
            this.f20492f0 = -1;
            if (this.f20472R) {
                this.f20472R = false;
                return false;
            }
        }
        if (!this.f20472R && (c2238c = this.f20471Q) != null && c2238c.m8671P(motionEvent)) {
            return true;
        }
        WeakReference weakReference = this.f20484b0;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        return (actionMasked != 2 || view2 == null || this.f20472R || this.f20469O == 1 || coordinatorLayout.m14370z(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f20471Q == null || (i10 = this.f20494g0) == -1 || Math.abs(((float) i10) - motionEvent.getY()) <= ((float) this.f20471Q.m8683z())) ? false : true;
    }

    /* JADX INFO: renamed from: k0 */
    View m22545k0(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (view.isNestedScrollingEnabled()) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View viewM22545k0 = m22545k0(viewGroup.getChildAt(i10));
                if (viewM22545k0 != null) {
                    return viewM22545k0;
                }
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: l */
    public boolean mo14386l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        if (this.f20479Y == null) {
            this.f20495h = coordinatorLayout.getResources().getDimensionPixelSize(AbstractC1787c.f5967a);
            m22490S0(view);
            AbstractC1618W.m6138z0(view, new C5163a(view));
            this.f20479Y = new WeakReference(view);
            this.f20490e0 = new C3990b(view);
            C6671h c6671h = this.f20499j;
            if (c6671h != null) {
                view.setBackground(c6671h);
                C6671h c6671h2 = this.f20499j;
                float elevation = this.f20463I;
                if (elevation == -1.0f) {
                    elevation = view.getElevation();
                }
                c6671h2.m29249Z(elevation);
            } else {
                ColorStateList colorStateList = this.f20501k;
                if (colorStateList != null) {
                    AbstractC1618W.m6114n0(view, colorStateList);
                }
            }
            m22500Z0();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.f20471Q == null) {
            this.f20471Q = C2238c.m8654o(coordinatorLayout, this.f20502k0);
        }
        int top = view.getTop();
        coordinatorLayout.m14354G(view, i10);
        this.f20477W = coordinatorLayout.getWidth();
        this.f20478X = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.f20476V = height;
        int iMin = this.f20478X;
        int i11 = iMin - height;
        int i12 = this.f20515x;
        if (i11 < i12) {
            if (this.f20510s) {
                int i13 = this.f20504m;
                if (i13 != -1) {
                    iMin = Math.min(iMin, i13);
                }
                this.f20476V = iMin;
            } else {
                int iMin2 = iMin - i12;
                int i14 = this.f20504m;
                if (i14 != -1) {
                    iMin2 = Math.min(iMin2, i14);
                }
                this.f20476V = iMin2;
            }
        }
        this.f20459E = Math.max(0, this.f20478X - this.f20476V);
        m22501a0();
        m22497Y();
        int i15 = this.f20469O;
        if (i15 == 3) {
            AbstractC1618W.m6080T(view, m22546m0());
        } else if (i15 == 6) {
            AbstractC1618W.m6080T(view, this.f20460F);
        } else if (this.f20464J && i15 == 5) {
            AbstractC1618W.m6080T(view, this.f20478X);
        } else if (i15 == 4) {
            AbstractC1618W.m6080T(view, this.f20462H);
        } else if (i15 == 1 || i15 == 2) {
            AbstractC1618W.m6080T(view, top - view.getTop());
        }
        m22504b1(this.f20469O, false);
        this.f20484b0 = new WeakReference(m22545k0(view));
        if (this.f20486c0.size() <= 0) {
            return true;
        }
        AbstractC3267b.m12643a(this.f20486c0.get(0));
        throw null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: m */
    public boolean mo14387m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(m22514l0(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, this.f20503l, marginLayoutParams.width), m22514l0(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, this.f20504m, marginLayoutParams.height));
        return true;
    }

    /* JADX INFO: renamed from: m0 */
    public int m22546m0() {
        if (this.f20483b) {
            return this.f20459E;
        }
        return Math.max(this.f20458D, this.f20510s ? 0 : this.f20515x);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: o */
    public boolean mo14389o(CoordinatorLayout coordinatorLayout, View view, View view2, float f10, float f11) {
        WeakReference weakReference;
        return m22550v0() && (weakReference = this.f20484b0) != null && view2 == weakReference.get() && (!(this.f20469O == 3 || this.f20468N) || super.mo14389o(coordinatorLayout, view, view2, f10, f11));
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: q */
    public void mo14391q(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 1) {
            return;
        }
        WeakReference weakReference = this.f20484b0;
        View view3 = weakReference != null ? (View) weakReference.get() : null;
        if (!m22550v0() || view2 == view3) {
            int top = view.getTop();
            int i13 = top - i11;
            if (i11 > 0) {
                if (!this.f20474T && !this.f20467M && view2 == view3 && view2.canScrollVertically(1)) {
                    this.f20468N = true;
                    return;
                }
                if (i13 < m22546m0()) {
                    int iM22546m0 = top - m22546m0();
                    iArr[1] = iM22546m0;
                    AbstractC1618W.m6080T(view, -iM22546m0);
                    m22539R0(3);
                } else {
                    if (!this.f20466L) {
                        return;
                    }
                    iArr[1] = i11;
                    AbstractC1618W.m6080T(view, -i11);
                    m22539R0(1);
                }
            } else if (i11 < 0) {
                boolean zCanScrollVertically = view2.canScrollVertically(-1);
                if (!this.f20474T && !this.f20467M && view2 == view3 && zCanScrollVertically) {
                    this.f20468N = true;
                    return;
                }
                if (!zCanScrollVertically) {
                    if (i13 > this.f20462H && !m22509e0()) {
                        int i14 = top - this.f20462H;
                        iArr[1] = i14;
                        AbstractC1618W.m6080T(view, -i14);
                        m22539R0(4);
                    } else {
                        if (!this.f20466L) {
                            return;
                        }
                        iArr[1] = i11;
                        AbstractC1618W.m6080T(view, -i11);
                        m22539R0(1);
                    }
                }
            }
            m22544j0(view.getTop());
            this.f20473S = i11;
            this.f20474T = true;
            this.f20468N = false;
        }
    }

    /* JADX INFO: renamed from: r0 */
    public boolean m22547r0() {
        return this.f20506o;
    }

    /* JADX INFO: renamed from: s0 */
    public boolean m22548s0() {
        return this.f20464J;
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m22549t0() {
        return true;
    }

    /* JADX INFO: renamed from: v0 */
    public boolean m22550v0() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: x */
    public void mo14398x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        C5161f c5161f = (C5161f) parcelable;
        super.mo14398x(coordinatorLayout, view, c5161f.m8120a());
        m22473A0(c5161f);
        int i10 = c5161f.f20528c;
        if (i10 == 1 || i10 == 2) {
            this.f20469O = 4;
            this.f20470P = 4;
        } else {
            this.f20469O = i10;
            this.f20470P = i10;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: y */
    public Parcelable mo14399y(CoordinatorLayout coordinatorLayout, View view) {
        return new C5161f(super.mo14399y(coordinatorLayout, view), this);
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class C5162g {

        /* JADX INFO: renamed from: a */
        private int f20533a;

        /* JADX INFO: renamed from: b */
        private boolean f20534b;

        /* JADX INFO: renamed from: c */
        private final Runnable f20535c;

        /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$g$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C5162g.this.f20534b = false;
                C2238c c2238c = BottomSheetBehavior.this.f20471Q;
                if (c2238c != null && c2238c.m8678m(true)) {
                    C5162g c5162g = C5162g.this;
                    c5162g.m22558c(c5162g.f20533a);
                    return;
                }
                C5162g c5162g2 = C5162g.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f20469O == 2) {
                    bottomSheetBehavior.m22539R0(c5162g2.f20533a);
                }
            }
        }

        private C5162g() {
            this.f20535c = new a();
        }

        /* JADX INFO: renamed from: c */
        void m22558c(int i10) {
            WeakReference weakReference = BottomSheetBehavior.this.f20479Y;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f20533a = i10;
            if (this.f20534b) {
                return;
            }
            ((View) BottomSheetBehavior.this.f20479Y.get()).postOnAnimation(this.f20535c);
            this.f20534b = true;
        }

        /* synthetic */ C5162g(BottomSheetBehavior bottomSheetBehavior, RunnableC5156a runnableC5156a) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected static class C5161f extends AbstractC2105a {
        public static final Parcelable.Creator<C5161f> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        final int f20528c;

        /* JADX INFO: renamed from: d */
        int f20529d;

        /* JADX INFO: renamed from: e */
        boolean f20530e;

        /* JADX INFO: renamed from: f */
        boolean f20531f;

        /* JADX INFO: renamed from: i */
        boolean f20532i;

        /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$f$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C5161f createFromParcel(Parcel parcel) {
                return new C5161f(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C5161f createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C5161f(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C5161f[] newArray(int i10) {
                return new C5161f[i10];
            }
        }

        public C5161f(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f20528c = parcel.readInt();
            this.f20529d = parcel.readInt();
            this.f20530e = parcel.readInt() == 1;
            this.f20531f = parcel.readInt() == 1;
            this.f20532i = parcel.readInt() == 1;
        }

        @Override // p204R.AbstractC2105a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f20528c);
            parcel.writeInt(this.f20529d);
            parcel.writeInt(this.f20530e ? 1 : 0);
            parcel.writeInt(this.f20531f ? 1 : 0);
            parcel.writeInt(this.f20532i ? 1 : 0);
        }

        public C5161f(Parcelable parcelable, BottomSheetBehavior bottomSheetBehavior) {
            super(parcelable);
            this.f20528c = bottomSheetBehavior.f20469O;
            this.f20529d = bottomSheetBehavior.f20491f;
            this.f20530e = bottomSheetBehavior.f20483b;
            this.f20531f = bottomSheetBehavior.f20464J;
            this.f20532i = bottomSheetBehavior.f20465K;
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i10;
        super(context, attributeSet);
        this.f20481a = 0;
        this.f20483b = true;
        this.f20485c = false;
        this.f20503l = -1;
        this.f20504m = -1;
        this.f20456B = new C5162g(this, null);
        this.f20461G = 0.5f;
        this.f20463I = -1.0f;
        this.f20466L = true;
        this.f20467M = true;
        this.f20469O = 4;
        this.f20470P = 4;
        this.f20475U = 0.1f;
        this.f20486c0 = new ArrayList();
        this.f20494g0 = -1;
        this.f20500j0 = new SparseIntArray();
        this.f20502k0 = new C5159d();
        this.f20497i = context.getResources().getDimensionPixelSize(AbstractC1787c.f5961U);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1794j.f6316h);
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC1794j.f6344l)) {
            this.f20501k = AbstractC6011c.m25551a(context, typedArrayObtainStyledAttributes, AbstractC1794j.f6344l);
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC1794j.f6133E)) {
            this.f20517z = C6675l.m29282e(context, attributeSet, AbstractC1785a.f5909a, f20454l0).m29325m();
        }
        m22512h0(context);
        m22513i0();
        this.f20463I = typedArrayObtainStyledAttributes.getDimension(AbstractC1794j.f6337k, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC1794j.f6323i)) {
            m22532K0(typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1794j.f6323i, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC1794j.f6330j)) {
            m22531J0(typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1794j.f6330j, -1));
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(AbstractC1794j.f6393s);
        if (typedValuePeekValue != null && (i10 = typedValuePeekValue.data) == -1) {
            m22533L0(i10);
        } else {
            m22533L0(typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1794j.f6393s, -1));
        }
        m22530I0(typedArrayObtainStyledAttributes.getBoolean(AbstractC1794j.f6386r, false));
        m22528G0(typedArrayObtainStyledAttributes.getBoolean(AbstractC1794j.f6421w, false));
        m22527F0(typedArrayObtainStyledAttributes.getBoolean(AbstractC1794j.f6372p, true));
        m22537P0(typedArrayObtainStyledAttributes.getBoolean(AbstractC1794j.f6414v, false));
        m22524C0(typedArrayObtainStyledAttributes.getBoolean(AbstractC1794j.f6351m, true));
        m22525D0(typedArrayObtainStyledAttributes.getBoolean(AbstractC1794j.f6358n, true));
        m22535N0(typedArrayObtainStyledAttributes.getInt(AbstractC1794j.f6400t, 0));
        m22529H0(typedArrayObtainStyledAttributes.getFloat(AbstractC1794j.f6379q, 0.5f));
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(AbstractC1794j.f6365o);
        if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
            m22526E0(typedValuePeekValue2.data);
        } else {
            m22526E0(typedArrayObtainStyledAttributes.getDimensionPixelOffset(AbstractC1794j.f6365o, 0));
        }
        m22536O0(typedArrayObtainStyledAttributes.getInt(AbstractC1794j.f6407u, ServiceStarter.ERROR_UNKNOWN));
        this.f20507p = typedArrayObtainStyledAttributes.getBoolean(AbstractC1794j.f6105A, false);
        this.f20508q = typedArrayObtainStyledAttributes.getBoolean(AbstractC1794j.f6112B, false);
        this.f20509r = typedArrayObtainStyledAttributes.getBoolean(AbstractC1794j.f6119C, false);
        this.f20510s = typedArrayObtainStyledAttributes.getBoolean(AbstractC1794j.f6126D, true);
        this.f20511t = typedArrayObtainStyledAttributes.getBoolean(AbstractC1794j.f6428x, false);
        this.f20512u = typedArrayObtainStyledAttributes.getBoolean(AbstractC1794j.f6435y, false);
        this.f20513v = typedArrayObtainStyledAttributes.getBoolean(AbstractC1794j.f6442z, false);
        this.f20516y = typedArrayObtainStyledAttributes.getBoolean(AbstractC1794j.f6140F, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f20487d = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: t */
    public void mo14394t(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
    }
}
