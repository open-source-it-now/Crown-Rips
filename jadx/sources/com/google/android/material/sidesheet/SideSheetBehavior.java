package com.google.android.material.sidesheet;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.AbstractC3267b;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.firebase.messaging.ServiceStarter;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p072G.AbstractC0760a;
import p156N.AbstractC1618W;
import p168O.C1759i;
import p168O.InterfaceC1762l;
import p173O4.AbstractC1792h;
import p173O4.AbstractC1793i;
import p173O4.AbstractC1794j;
import p204R.AbstractC2105a;
import p216S.C2238c;
import p332b5.C3991c;
import p355d5.AbstractC6011c;
import p395g5.C6671h;
import p395g5.C6675l;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.AbstractC3526b {

    /* JADX INFO: renamed from: a */
    private AbstractC5235c f21083a;

    /* JADX INFO: renamed from: b */
    private float f21084b;

    /* JADX INFO: renamed from: c */
    private C6671h f21085c;

    /* JADX INFO: renamed from: d */
    private ColorStateList f21086d;

    /* JADX INFO: renamed from: e */
    private C6675l f21087e;

    /* JADX INFO: renamed from: f */
    private final C5232c f21088f;

    /* JADX INFO: renamed from: g */
    private float f21089g;

    /* JADX INFO: renamed from: h */
    private boolean f21090h;

    /* JADX INFO: renamed from: i */
    private int f21091i;

    /* JADX INFO: renamed from: j */
    private int f21092j;

    /* JADX INFO: renamed from: k */
    private C2238c f21093k;

    /* JADX INFO: renamed from: l */
    private boolean f21094l;

    /* JADX INFO: renamed from: m */
    private float f21095m;

    /* JADX INFO: renamed from: n */
    private int f21096n;

    /* JADX INFO: renamed from: o */
    private int f21097o;

    /* JADX INFO: renamed from: p */
    private int f21098p;

    /* JADX INFO: renamed from: q */
    private int f21099q;

    /* JADX INFO: renamed from: r */
    private WeakReference f21100r;

    /* JADX INFO: renamed from: s */
    private WeakReference f21101s;

    /* JADX INFO: renamed from: t */
    private int f21102t;

    /* JADX INFO: renamed from: u */
    private VelocityTracker f21103u;

    /* JADX INFO: renamed from: v */
    private C3991c f21104v;

    /* JADX INFO: renamed from: w */
    private int f21105w;

    /* JADX INFO: renamed from: x */
    private final Set f21106x;

    /* JADX INFO: renamed from: y */
    private final C2238c.c f21107y;

    /* JADX INFO: renamed from: z */
    private static final int f21082z = AbstractC1792h.f6088y;

    /* JADX INFO: renamed from: A */
    private static final int f21081A = AbstractC1793i.f6094f;

    /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5230a extends C2238c.c {
        C5230a() {
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: a */
        public int mo8684a(View view, int i10, int i11) {
            return AbstractC0760a.m2998b(i10, SideSheetBehavior.this.f21083a.mo23349f(), SideSheetBehavior.this.f21083a.mo23348e());
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: b */
        public int mo8685b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: d */
        public int mo8687d(View view) {
            return SideSheetBehavior.this.f21096n + SideSheetBehavior.this.m23329d0();
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: j */
        public void mo8693j(int i10) {
            if (i10 == 1 && SideSheetBehavior.this.f21090h) {
                SideSheetBehavior.this.m23338z0(1);
            }
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: k */
        public void mo8694k(View view, int i10, int i11, int i12, int i13) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View viewM23325Z = SideSheetBehavior.this.m23325Z();
            if (viewM23325Z != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewM23325Z.getLayoutParams()) != null) {
                SideSheetBehavior.this.f21083a.mo23357n(marginLayoutParams, view.getLeft(), view.getRight());
                viewM23325Z.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.m23306V(view, i10);
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: l */
        public void mo8695l(View view, float f10, float f11) {
            int iM23302R = SideSheetBehavior.this.m23302R(view, f10, f11);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.m23286E0(view, iM23302R, sideSheetBehavior.m23323D0());
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: m */
        public boolean mo8696m(View view, int i10) {
            return (SideSheetBehavior.this.f21091i == 1 || SideSheetBehavior.this.f21100r == null || SideSheetBehavior.this.f21100r.get() != view) ? false : true;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C5232c {

        /* JADX INFO: renamed from: a */
        private int f21110a;

        /* JADX INFO: renamed from: b */
        private boolean f21111b;

        /* JADX INFO: renamed from: c */
        private final Runnable f21112c = new Runnable() { // from class: com.google.android.material.sidesheet.e
            @Override // java.lang.Runnable
            public final void run() {
                SideSheetBehavior.C5232c.m23342a(this.f21116a);
            }
        };

        C5232c() {
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m23342a(C5232c c5232c) {
            c5232c.f21111b = false;
            if (SideSheetBehavior.this.f21093k != null && SideSheetBehavior.this.f21093k.m8678m(true)) {
                c5232c.m23343b(c5232c.f21110a);
            } else if (SideSheetBehavior.this.f21091i == 2) {
                SideSheetBehavior.this.m23338z0(c5232c.f21110a);
            }
        }

        /* JADX INFO: renamed from: b */
        void m23343b(int i10) {
            if (SideSheetBehavior.this.f21100r == null || SideSheetBehavior.this.f21100r.get() == null) {
                return;
            }
            this.f21110a = i10;
            if (this.f21111b) {
                return;
            }
            ((View) SideSheetBehavior.this.f21100r.get()).postOnAnimation(this.f21112c);
            this.f21111b = true;
        }
    }

    public SideSheetBehavior() {
        this.f21088f = new C5232c();
        this.f21090h = true;
        this.f21091i = 5;
        this.f21092j = 5;
        this.f21095m = 0.1f;
        this.f21102t = -1;
        this.f21106x = new LinkedHashSet();
        this.f21107y = new C5230a();
    }

    /* JADX INFO: renamed from: A0 */
    private boolean m23283A0() {
        if (this.f21093k != null) {
            return this.f21090h || this.f21091i == 1;
        }
        return false;
    }

    /* JADX INFO: renamed from: C0 */
    private boolean m23284C0(View view) {
        return (view.isShown() || AbstractC1618W.m6109l(view) != null) && this.f21090h;
    }

    /* JADX INFO: renamed from: E */
    public static /* synthetic */ boolean m23285E(SideSheetBehavior sideSheetBehavior, int i10, View view, InterfaceC1762l.a aVar) {
        sideSheetBehavior.m23337y0(i10);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public void m23286E0(View view, int i10, boolean z10) {
        if (!m23315p0(view, i10, z10)) {
            m23338z0(i10);
        } else {
            m23338z0(2);
            this.f21088f.m23343b(i10);
        }
    }

    /* JADX INFO: renamed from: F */
    public static /* synthetic */ void m23287F(SideSheetBehavior sideSheetBehavior, int i10) {
        View view = (View) sideSheetBehavior.f21100r.get();
        if (view != null) {
            sideSheetBehavior.m23286E0(view, i10, false);
        }
    }

    /* JADX INFO: renamed from: F0 */
    private void m23288F0() {
        View view;
        WeakReference weakReference = this.f21100r;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        AbstractC1618W.m6092c0(view, 262144);
        AbstractC1618W.m6092c0(view, 1048576);
        if (this.f21091i != 5) {
            m23317r0(view, C1759i.a.f5816y, 5);
        }
        if (this.f21091i != 3) {
            m23317r0(view, C1759i.a.f5814w, 3);
        }
    }

    /* JADX INFO: renamed from: G0 */
    private void m23290G0(C6675l c6675l) {
        C6671h c6671h = this.f21085c;
        if (c6671h != null) {
            c6671h.setShapeAppearanceModel(c6675l);
        }
    }

    /* JADX INFO: renamed from: H0 */
    private void m23292H0(View view) {
        int i10 = this.f21091i == 5 ? 4 : 0;
        if (view.getVisibility() != i10) {
            view.setVisibility(i10);
        }
    }

    /* JADX INFO: renamed from: P */
    private int m23300P(int i10, View view) {
        int i11 = this.f21091i;
        if (i11 == 1 || i11 == 2) {
            return i10 - this.f21083a.mo23350g(view);
        }
        if (i11 == 3) {
            return 0;
        }
        if (i11 == 5) {
            return this.f21083a.mo23347d();
        }
        throw new IllegalStateException("Unexpected value: " + this.f21091i);
    }

    /* JADX INFO: renamed from: Q */
    private float m23301Q(float f10, float f11) {
        return Math.abs(f10 - f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public int m23302R(View view, float f10, float f11) {
        if (m23313n0(f10)) {
            return 3;
        }
        if (m23322B0(view, f10)) {
            return (this.f21083a.mo23355l(f10, f11) || this.f21083a.mo23354k(view)) ? 5 : 3;
        }
        if (f10 != 0.0f && AbstractC5236d.m23358a(f10, f11)) {
            return 5;
        }
        int left = view.getLeft();
        return Math.abs(left - m23326a0()) < Math.abs(left - this.f21083a.mo23347d()) ? 3 : 5;
    }

    /* JADX INFO: renamed from: S */
    private void m23303S() {
        WeakReference weakReference = this.f21101s;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f21101s = null;
    }

    /* JADX INFO: renamed from: T */
    private InterfaceC1762l m23304T(final int i10) {
        return new InterfaceC1762l() { // from class: h5.a
            @Override // p168O.InterfaceC1762l
            /* JADX INFO: renamed from: a */
            public final boolean mo6976a(View view, InterfaceC1762l.a aVar) {
                return SideSheetBehavior.m23285E(this.f26697a, i10, view, aVar);
            }
        };
    }

    /* JADX INFO: renamed from: U */
    private void m23305U(Context context) {
        if (this.f21087e == null) {
            return;
        }
        C6671h c6671h = new C6671h(this.f21087e);
        this.f21085c = c6671h;
        c6671h.m29243P(context);
        ColorStateList colorStateList = this.f21086d;
        if (colorStateList != null) {
            this.f21085c.m29250a0(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f21085c.setTint(typedValue.data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public void m23306V(View view, int i10) {
        if (this.f21106x.isEmpty()) {
            return;
        }
        this.f21083a.mo23345b(i10);
        Iterator it = this.f21106x.iterator();
        if (it.hasNext()) {
            AbstractC3267b.m12643a(it.next());
            throw null;
        }
    }

    /* JADX INFO: renamed from: W */
    private void m23307W(View view) {
        if (AbstractC1618W.m6109l(view) == null) {
            AbstractC1618W.m6110l0(view, view.getResources().getString(f21082z));
        }
    }

    /* JADX INFO: renamed from: X */
    private int m23308X(int i10, int i11, int i12, int i13) {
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

    /* JADX INFO: renamed from: j0 */
    private CoordinatorLayout.C3529e m23309j0() {
        View view;
        WeakReference weakReference = this.f21100r;
        if (weakReference == null || (view = (View) weakReference.get()) == null || !(view.getLayoutParams() instanceof CoordinatorLayout.C3529e)) {
            return null;
        }
        return (CoordinatorLayout.C3529e) view.getLayoutParams();
    }

    /* JADX INFO: renamed from: k0 */
    private boolean m23310k0() {
        CoordinatorLayout.C3529e c3529eM23309j0 = m23309j0();
        return c3529eM23309j0 != null && ((ViewGroup.MarginLayoutParams) c3529eM23309j0).leftMargin > 0;
    }

    /* JADX INFO: renamed from: l0 */
    private boolean m23311l0() {
        CoordinatorLayout.C3529e c3529eM23309j0 = m23309j0();
        return c3529eM23309j0 != null && ((ViewGroup.MarginLayoutParams) c3529eM23309j0).rightMargin > 0;
    }

    /* JADX INFO: renamed from: m0 */
    private boolean m23312m0(MotionEvent motionEvent) {
        return m23283A0() && m23301Q((float) this.f21105w, motionEvent.getX()) > ((float) this.f21093k.m8683z());
    }

    /* JADX INFO: renamed from: n0 */
    private boolean m23313n0(float f10) {
        return this.f21083a.mo23353j(f10);
    }

    /* JADX INFO: renamed from: o0 */
    private boolean m23314o0(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && view.isAttachedToWindow();
    }

    /* JADX INFO: renamed from: p0 */
    private boolean m23315p0(View view, int i10, boolean z10) {
        int iM23330e0 = m23330e0(i10);
        C2238c c2238cM23334i0 = m23334i0();
        if (c2238cM23334i0 == null) {
            return false;
        }
        if (z10) {
            return c2238cM23334i0.m8670O(iM23330e0, view.getTop());
        }
        return c2238cM23334i0.m8672Q(view, iM23330e0, view.getTop());
    }

    /* JADX INFO: renamed from: q0 */
    private void m23316q0(CoordinatorLayout coordinatorLayout) {
        int i10;
        View viewFindViewById;
        if (this.f21101s != null || (i10 = this.f21102t) == -1 || (viewFindViewById = coordinatorLayout.findViewById(i10)) == null) {
            return;
        }
        this.f21101s = new WeakReference(viewFindViewById);
    }

    /* JADX INFO: renamed from: r0 */
    private void m23317r0(View view, C1759i.a aVar, int i10) {
        AbstractC1618W.m6096e0(view, aVar, null, m23304T(i10));
    }

    /* JADX INFO: renamed from: s0 */
    private void m23318s0() {
        VelocityTracker velocityTracker = this.f21103u;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f21103u = null;
        }
    }

    /* JADX INFO: renamed from: t0 */
    private void m23319t0(View view, Runnable runnable) {
        if (m23314o0(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: w0 */
    private void m23320w0(int i10) {
        AbstractC5235c abstractC5235c = this.f21083a;
        if (abstractC5235c == null || abstractC5235c.mo23352i() != i10) {
            if (i10 == 0) {
                this.f21083a = new C5234b(this);
                if (this.f21087e == null || m23311l0()) {
                    return;
                }
                C6675l.b bVarM29300w = this.f21087e.m29300w();
                bVarM29300w.m29323G(0.0f).m29336y(0.0f);
                m23290G0(bVarM29300w.m29325m());
                return;
            }
            if (i10 == 1) {
                this.f21083a = new C5233a(this);
                if (this.f21087e == null || m23310k0()) {
                    return;
                }
                C6675l.b bVarM29300w2 = this.f21087e.m29300w();
                bVarM29300w2.m29319C(0.0f).m29332u(0.0f);
                m23290G0(bVarM29300w2.m29325m());
                return;
            }
            throw new IllegalArgumentException("Invalid sheet edge position value: " + i10 + ". Must be 0 or 1.");
        }
    }

    /* JADX INFO: renamed from: x0 */
    private void m23321x0(View view, int i10) {
        m23320w0(Gravity.getAbsoluteGravity(((CoordinatorLayout.C3529e) view.getLayoutParams()).f13847c, i10) == 3 ? 1 : 0);
    }

    /* JADX INFO: renamed from: B0 */
    boolean m23322B0(View view, float f10) {
        return this.f21083a.mo23356m(view, f10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: D */
    public boolean mo14374D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f21091i == 1 && actionMasked == 0) {
            return true;
        }
        if (m23283A0()) {
            this.f21093k.m8665F(motionEvent);
        }
        if (actionMasked == 0) {
            m23318s0();
        }
        if (this.f21103u == null) {
            this.f21103u = VelocityTracker.obtain();
        }
        this.f21103u.addMovement(motionEvent);
        if (m23283A0() && actionMasked == 2 && !this.f21094l && m23312m0(motionEvent)) {
            this.f21093k.m8675b(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f21094l;
    }

    /* JADX INFO: renamed from: D0 */
    public boolean m23323D0() {
        return true;
    }

    /* JADX INFO: renamed from: Y */
    int m23324Y() {
        return this.f21096n;
    }

    /* JADX INFO: renamed from: Z */
    public View m23325Z() {
        WeakReference weakReference = this.f21101s;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: a0 */
    public int m23326a0() {
        return this.f21083a.mo23346c();
    }

    /* JADX INFO: renamed from: b0 */
    public float m23327b0() {
        return this.f21095m;
    }

    /* JADX INFO: renamed from: c0 */
    float m23328c0() {
        return 0.5f;
    }

    /* JADX INFO: renamed from: d0 */
    int m23329d0() {
        return this.f21099q;
    }

    /* JADX INFO: renamed from: e0 */
    int m23330e0(int i10) {
        if (i10 == 3) {
            return m23326a0();
        }
        if (i10 == 5) {
            return this.f21083a.mo23347d();
        }
        throw new IllegalArgumentException("Invalid state to get outer edge offset: " + i10);
    }

    /* JADX INFO: renamed from: f0 */
    int m23331f0() {
        return this.f21098p;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: g */
    public void mo14381g(CoordinatorLayout.C3529e c3529e) {
        super.mo14381g(c3529e);
        this.f21100r = null;
        this.f21093k = null;
        this.f21104v = null;
    }

    /* JADX INFO: renamed from: g0 */
    int m23332g0() {
        return this.f21097o;
    }

    /* JADX INFO: renamed from: h0 */
    int m23333h0() {
        return ServiceStarter.ERROR_UNKNOWN;
    }

    /* JADX INFO: renamed from: i0 */
    C2238c m23334i0() {
        return this.f21093k;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: j */
    public void mo14384j() {
        super.mo14384j();
        this.f21100r = null;
        this.f21093k = null;
        this.f21104v = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: k */
    public boolean mo14385k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        C2238c c2238c;
        if (!m23284C0(view)) {
            this.f21094l = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m23318s0();
        }
        if (this.f21103u == null) {
            this.f21103u = VelocityTracker.obtain();
        }
        this.f21103u.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f21105w = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f21094l) {
            this.f21094l = false;
            return false;
        }
        return (this.f21094l || (c2238c = this.f21093k) == null || !c2238c.m8671P(motionEvent)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: l */
    public boolean mo14386l(CoordinatorLayout coordinatorLayout, View view, int i10) {
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        if (this.f21100r == null) {
            this.f21100r = new WeakReference(view);
            this.f21104v = new C3991c(view);
            C6671h c6671h = this.f21085c;
            if (c6671h != null) {
                view.setBackground(c6671h);
                C6671h c6671h2 = this.f21085c;
                float elevation = this.f21089g;
                if (elevation == -1.0f) {
                    elevation = view.getElevation();
                }
                c6671h2.m29249Z(elevation);
            } else {
                ColorStateList colorStateList = this.f21086d;
                if (colorStateList != null) {
                    AbstractC1618W.m6114n0(view, colorStateList);
                }
            }
            m23292H0(view);
            m23288F0();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            m23307W(view);
        }
        m23321x0(view, i10);
        if (this.f21093k == null) {
            this.f21093k = C2238c.m8654o(coordinatorLayout, this.f21107y);
        }
        int iMo23350g = this.f21083a.mo23350g(view);
        coordinatorLayout.m14354G(view, i10);
        this.f21097o = coordinatorLayout.getWidth();
        this.f21098p = this.f21083a.mo23351h(coordinatorLayout);
        this.f21096n = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.f21099q = marginLayoutParams != null ? this.f21083a.mo23344a(marginLayoutParams) : 0;
        AbstractC1618W.m6079S(view, m23300P(iMo23350g, view));
        m23316q0(coordinatorLayout);
        Iterator it = this.f21106x.iterator();
        while (it.hasNext()) {
            AbstractC3267b.m12643a(it.next());
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: m */
    public boolean mo14387m(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(m23308X(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, -1, marginLayoutParams.width), m23308X(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, -1, marginLayoutParams.height));
        return true;
    }

    /* JADX INFO: renamed from: u0 */
    public void m23335u0(int i10) {
        this.f21102t = i10;
        m23303S();
        WeakReference weakReference = this.f21100r;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (i10 == -1 || !view.isLaidOut()) {
                return;
            }
            view.requestLayout();
        }
    }

    /* JADX INFO: renamed from: v0 */
    public void m23336v0(boolean z10) {
        this.f21090h = z10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: x */
    public void mo14398x(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        C5231b c5231b = (C5231b) parcelable;
        if (c5231b.m8120a() != null) {
            super.mo14398x(coordinatorLayout, view, c5231b.m8120a());
        }
        int i10 = c5231b.f21109c;
        if (i10 == 1 || i10 == 2) {
            i10 = 5;
        }
        this.f21091i = i10;
        this.f21092j = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3526b
    /* JADX INFO: renamed from: y */
    public Parcelable mo14399y(CoordinatorLayout coordinatorLayout, View view) {
        return new C5231b(super.mo14399y(coordinatorLayout, view), this);
    }

    /* JADX INFO: renamed from: y0 */
    public void m23337y0(final int i10) {
        if (i10 == 1 || i10 == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("STATE_");
            sb2.append(i10 == 1 ? "DRAGGING" : "SETTLING");
            sb2.append(" should not be set externally.");
            throw new IllegalArgumentException(sb2.toString());
        }
        WeakReference weakReference = this.f21100r;
        if (weakReference == null || weakReference.get() == null) {
            m23338z0(i10);
        } else {
            m23319t0((View) this.f21100r.get(), new Runnable() { // from class: h5.b
                @Override // java.lang.Runnable
                public final void run() {
                    SideSheetBehavior.m23287F(this.f26699a, i10);
                }
            });
        }
    }

    /* JADX INFO: renamed from: z0 */
    void m23338z0(int i10) {
        View view;
        if (this.f21091i == i10) {
            return;
        }
        this.f21091i = i10;
        if (i10 == 3 || i10 == 5) {
            this.f21092j = i10;
        }
        WeakReference weakReference = this.f21100r;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        m23292H0(view);
        Iterator it = this.f21106x.iterator();
        if (it.hasNext()) {
            AbstractC3267b.m12643a(it.next());
            throw null;
        }
        m23288F0();
    }

    /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected static class C5231b extends AbstractC2105a {
        public static final Parcelable.Creator<C5231b> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        final int f21109c;

        /* JADX INFO: renamed from: com.google.android.material.sidesheet.SideSheetBehavior$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C5231b createFromParcel(Parcel parcel) {
                return new C5231b(parcel, (ClassLoader) null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C5231b createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C5231b(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C5231b[] newArray(int i10) {
                return new C5231b[i10];
            }
        }

        public C5231b(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f21109c = parcel.readInt();
        }

        @Override // p204R.AbstractC2105a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f21109c);
        }

        public C5231b(Parcelable parcelable, SideSheetBehavior sideSheetBehavior) {
            super(parcelable);
            this.f21109c = sideSheetBehavior.f21091i;
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21088f = new C5232c();
        this.f21090h = true;
        this.f21091i = 5;
        this.f21092j = 5;
        this.f21095m = 0.1f;
        this.f21102t = -1;
        this.f21106x = new LinkedHashSet();
        this.f21107y = new C5230a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1794j.f6144F3);
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC1794j.f6157H3)) {
            this.f21086d = AbstractC6011c.m25551a(context, typedArrayObtainStyledAttributes, AbstractC1794j.f6157H3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC1794j.f6175K3)) {
            this.f21087e = C6675l.m29282e(context, attributeSet, 0, f21081A).m29325m();
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC1794j.f6169J3)) {
            m23335u0(typedArrayObtainStyledAttributes.getResourceId(AbstractC1794j.f6169J3, -1));
        }
        m23305U(context);
        this.f21089g = typedArrayObtainStyledAttributes.getDimension(AbstractC1794j.f6151G3, -1.0f);
        m23336v0(typedArrayObtainStyledAttributes.getBoolean(AbstractC1794j.f6163I3, true));
        typedArrayObtainStyledAttributes.recycle();
        this.f21084b = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
