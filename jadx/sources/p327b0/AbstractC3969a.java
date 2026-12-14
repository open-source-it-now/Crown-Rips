package p327b0;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import com.facebook.imageutils.JfifUtil;
import java.util.ArrayList;
import java.util.List;
import p024C.C0226e;
import p036D.AbstractC0428a;
import p156N.AbstractC1618W;
import p156N.AbstractC1656r;
import p156N.C1622a;
import p156N.C1669x0;
import p168O.C1759i;
import p168O.InterfaceC1762l;
import p204R.AbstractC2105a;
import p216S.C2238c;
import p313a0.AbstractC3176a;
import p313a0.AbstractC3177b;
import p313a0.AbstractC3178c;
import p627z.AbstractC9471b;

/* JADX INFO: renamed from: b0.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3969a extends ViewGroup {

    /* JADX INFO: renamed from: R */
    private static final int[] f16270R = {R.attr.colorPrimaryDark};

    /* JADX INFO: renamed from: S */
    static final int[] f16271S = {R.attr.layout_gravity};

    /* JADX INFO: renamed from: T */
    static final boolean f16272T = true;

    /* JADX INFO: renamed from: U */
    private static final boolean f16273U = true;

    /* JADX INFO: renamed from: V */
    private static boolean f16274V = true;

    /* JADX INFO: renamed from: A */
    private float f16275A;

    /* JADX INFO: renamed from: B */
    private float f16276B;

    /* JADX INFO: renamed from: C */
    private Drawable f16277C;

    /* JADX INFO: renamed from: D */
    private Drawable f16278D;

    /* JADX INFO: renamed from: E */
    private Drawable f16279E;

    /* JADX INFO: renamed from: F */
    private CharSequence f16280F;

    /* JADX INFO: renamed from: G */
    private CharSequence f16281G;

    /* JADX INFO: renamed from: H */
    private Object f16282H;

    /* JADX INFO: renamed from: I */
    private boolean f16283I;

    /* JADX INFO: renamed from: J */
    private Drawable f16284J;

    /* JADX INFO: renamed from: K */
    private Drawable f16285K;

    /* JADX INFO: renamed from: L */
    private Drawable f16286L;

    /* JADX INFO: renamed from: M */
    private Drawable f16287M;

    /* JADX INFO: renamed from: N */
    private final ArrayList f16288N;

    /* JADX INFO: renamed from: O */
    private Rect f16289O;

    /* JADX INFO: renamed from: P */
    private Matrix f16290P;

    /* JADX INFO: renamed from: Q */
    private final InterfaceC1762l f16291Q;

    /* JADX INFO: renamed from: a */
    private final d f16292a;

    /* JADX INFO: renamed from: b */
    private float f16293b;

    /* JADX INFO: renamed from: c */
    private int f16294c;

    /* JADX INFO: renamed from: d */
    private int f16295d;

    /* JADX INFO: renamed from: e */
    private float f16296e;

    /* JADX INFO: renamed from: f */
    private Paint f16297f;

    /* JADX INFO: renamed from: i */
    private final C2238c f16298i;

    /* JADX INFO: renamed from: n */
    private final C2238c f16299n;

    /* JADX INFO: renamed from: o */
    private final h f16300o;

    /* JADX INFO: renamed from: p */
    private final h f16301p;

    /* JADX INFO: renamed from: q */
    private int f16302q;

    /* JADX INFO: renamed from: r */
    private boolean f16303r;

    /* JADX INFO: renamed from: s */
    private boolean f16304s;

    /* JADX INFO: renamed from: t */
    private int f16305t;

    /* JADX INFO: renamed from: u */
    private int f16306u;

    /* JADX INFO: renamed from: v */
    private int f16307v;

    /* JADX INFO: renamed from: w */
    private int f16308w;

    /* JADX INFO: renamed from: x */
    private boolean f16309x;

    /* JADX INFO: renamed from: y */
    private e f16310y;

    /* JADX INFO: renamed from: z */
    private List f16311z;

    /* JADX INFO: renamed from: b0.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC1762l {
        a() {
        }

        @Override // p168O.InterfaceC1762l
        /* JADX INFO: renamed from: a */
        public boolean mo6976a(View view, InterfaceC1762l.a aVar) {
            if (!AbstractC3969a.this.m18044C(view) || AbstractC3969a.this.m18073r(view) == 2) {
                return false;
            }
            AbstractC3969a.this.m18062f(view);
            return true;
        }
    }

    /* JADX INFO: renamed from: b0.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements View.OnApplyWindowInsetsListener {
        b() {
        }

        @Override // android.view.View.OnApplyWindowInsetsListener
        public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
            ((AbstractC3969a) view).m18053Q(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
            return windowInsets.consumeSystemWindowInsets();
        }
    }

    /* JADX INFO: renamed from: b0.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c extends C1622a {

        /* JADX INFO: renamed from: d */
        private final Rect f16314d = new Rect();

        c() {
        }

        /* JADX INFO: renamed from: n */
        private void m18077n(C1759i c1759i, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (AbstractC3969a.m18029A(childAt)) {
                    c1759i.m6903c(childAt);
                }
            }
        }

        /* JADX INFO: renamed from: o */
        private void m18078o(C1759i c1759i, C1759i c1759i2) {
            Rect rect = this.f16314d;
            c1759i2.m6915l(rect);
            c1759i.m6918m0(rect);
            c1759i.m6892U0(c1759i2.m6906d0());
            c1759i.m6859D0(c1759i2.m6854B());
            c1759i.m6923p0(c1759i2.m6924q());
            c1759i.m6930t0(c1759i2.m6931u());
            c1759i.m6932u0(c1759i2.m6883Q());
            c1759i.m6937x0(c1759i2.m6889T());
            c1759i.m6914k0(c1759i2.m6873L());
            c1759i.m6874L0(c1759i2.m6900a0());
            c1759i.m6899a(c1759i2.m6910i());
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: a */
        public boolean mo6219a(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() != 32) {
                return super.mo6219a(view, accessibilityEvent);
            }
            List<CharSequence> text = accessibilityEvent.getText();
            View viewM18071p = AbstractC3969a.this.m18071p();
            if (viewM18071p == null) {
                return true;
            }
            CharSequence charSequenceM18074s = AbstractC3969a.this.m18074s(AbstractC3969a.this.m18075t(viewM18071p));
            if (charSequenceM18074s == null) {
                return true;
            }
            text.add(charSequenceM18074s);
            return true;
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: f */
        public void mo6222f(View view, AccessibilityEvent accessibilityEvent) {
            super.mo6222f(view, accessibilityEvent);
            accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: g */
        public void mo6223g(View view, C1759i c1759i) {
            if (AbstractC3969a.f16272T) {
                super.mo6223g(view, c1759i);
            } else {
                C1759i c1759iM6845f0 = C1759i.m6845f0(c1759i);
                super.mo6223g(view, c1759iM6845f0);
                c1759i.m6878N0(view);
                Object objM6062C = AbstractC1618W.m6062C(view);
                if (objM6062C instanceof View) {
                    c1759i.m6863F0((View) objM6062C);
                }
                m18078o(c1759i, c1759iM6845f0);
                c1759iM6845f0.m6911i0();
                m18077n(c1759i, (ViewGroup) view);
            }
            c1759i.m6923p0("androidx.drawerlayout.widget.DrawerLayout");
            c1759i.m6936w0(false);
            c1759i.m6937x0(false);
            c1759i.m6912j0(C1759i.a.f5796e);
            c1759i.m6912j0(C1759i.a.f5797f);
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: i */
        public boolean mo6225i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (AbstractC3969a.f16272T || AbstractC3969a.m18029A(view)) {
                return super.mo6225i(viewGroup, view, accessibilityEvent);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: b0.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class d extends C1622a {
        d() {
        }

        @Override // p156N.C1622a
        /* JADX INFO: renamed from: g */
        public void mo6223g(View view, C1759i c1759i) {
            super.mo6223g(view, c1759i);
            if (AbstractC3969a.m18029A(view)) {
                return;
            }
            c1759i.m6863F0(null);
        }
    }

    /* JADX INFO: renamed from: b0.a$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo18079a(View view);

        /* JADX INFO: renamed from: b */
        void mo18080b(View view);

        /* JADX INFO: renamed from: c */
        void mo18081c(int i10);

        /* JADX INFO: renamed from: d */
        void mo18082d(View view, float f10);
    }

    /* JADX INFO: renamed from: b0.a$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class h extends C2238c.c {

        /* JADX INFO: renamed from: a */
        private final int f16325a;

        /* JADX INFO: renamed from: b */
        private C2238c f16326b;

        /* JADX INFO: renamed from: c */
        private final Runnable f16327c = new a();

        /* JADX INFO: renamed from: b0.a$h$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.m18087o();
            }
        }

        h(int i10) {
            this.f16325a = i10;
        }

        /* JADX INFO: renamed from: n */
        private void m18086n() {
            View viewM18069n = AbstractC3969a.this.m18069n(this.f16325a == 3 ? 5 : 3);
            if (viewM18069n != null) {
                AbstractC3969a.this.m18062f(viewM18069n);
            }
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: a */
        public int mo8684a(View view, int i10, int i11) {
            if (AbstractC3969a.this.m18059c(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i10, 0));
            }
            int width = AbstractC3969a.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i10, width));
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: b */
        public int mo8685b(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: d */
        public int mo8687d(View view) {
            if (AbstractC3969a.this.m18045D(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: f */
        public void mo8689f(int i10, int i11) {
            View viewM18069n = (i10 & 1) == 1 ? AbstractC3969a.this.m18069n(3) : AbstractC3969a.this.m18069n(5);
            if (viewM18069n == null || AbstractC3969a.this.m18073r(viewM18069n) != 0) {
                return;
            }
            this.f16326b.m8675b(viewM18069n, i11);
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: g */
        public boolean mo8690g(int i10) {
            return false;
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: h */
        public void mo8691h(int i10, int i11) {
            AbstractC3969a.this.postDelayed(this.f16327c, 160L);
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: i */
        public void mo8692i(View view, int i10) {
            ((f) view.getLayoutParams()).f16318c = false;
            m18086n();
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: j */
        public void mo8693j(int i10) {
            AbstractC3969a.this.m18056V(i10, this.f16326b.m8680v());
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: k */
        public void mo8694k(View view, int i10, int i11, int i12, int i13) {
            int width = view.getWidth();
            float width2 = (AbstractC3969a.this.m18059c(view, 3) ? i10 + width : AbstractC3969a.this.getWidth() - i10) / width;
            AbstractC3969a.this.m18055S(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            AbstractC3969a.this.invalidate();
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: l */
        public void mo8695l(View view, float f10, float f11) {
            int i10;
            float fM18076u = AbstractC3969a.this.m18076u(view);
            int width = view.getWidth();
            if (AbstractC3969a.this.m18059c(view, 3)) {
                i10 = (f10 > 0.0f || (f10 == 0.0f && fM18076u > 0.5f)) ? 0 : -width;
            } else {
                int width2 = AbstractC3969a.this.getWidth();
                if (f10 < 0.0f || (f10 == 0.0f && fM18076u > 0.5f)) {
                    width2 -= width;
                }
                i10 = width2;
            }
            this.f16326b.m8670O(i10, view.getTop());
            AbstractC3969a.this.invalidate();
        }

        @Override // p216S.C2238c.c
        /* JADX INFO: renamed from: m */
        public boolean mo8696m(View view, int i10) {
            return AbstractC3969a.this.m18045D(view) && AbstractC3969a.this.m18059c(view, this.f16325a) && AbstractC3969a.this.m18073r(view) == 0;
        }

        /* JADX INFO: renamed from: o */
        void m18087o() {
            View viewM18069n;
            int width;
            int iM8682x = this.f16326b.m8682x();
            boolean z10 = this.f16325a == 3;
            if (z10) {
                viewM18069n = AbstractC3969a.this.m18069n(3);
                width = (viewM18069n != null ? -viewM18069n.getWidth() : 0) + iM8682x;
            } else {
                viewM18069n = AbstractC3969a.this.m18069n(5);
                width = AbstractC3969a.this.getWidth() - iM8682x;
            }
            if (viewM18069n != null) {
                if (((!z10 || viewM18069n.getLeft() >= width) && (z10 || viewM18069n.getLeft() <= width)) || AbstractC3969a.this.m18073r(viewM18069n) != 0) {
                    return;
                }
                f fVar = (f) viewM18069n.getLayoutParams();
                this.f16326b.m8672Q(viewM18069n, width, viewM18069n.getTop());
                fVar.f16318c = true;
                AbstractC3969a.this.invalidate();
                m18086n();
                AbstractC3969a.this.m18058b();
            }
        }

        /* JADX INFO: renamed from: p */
        public void m18088p() {
            AbstractC3969a.this.removeCallbacks(this.f16327c);
        }

        /* JADX INFO: renamed from: q */
        public void m18089q(C2238c c2238c) {
            this.f16326b = c2238c;
        }
    }

    public AbstractC3969a(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: A */
    static boolean m18029A(View view) {
        return (AbstractC1618W.m6127u(view) == 4 || AbstractC1618W.m6127u(view) == 2) ? false : true;
    }

    /* JADX INFO: renamed from: F */
    private boolean m18030F(float f10, float f11, View view) {
        if (this.f16289O == null) {
            this.f16289O = new Rect();
        }
        view.getHitRect(this.f16289O);
        return this.f16289O.contains((int) f10, (int) f11);
    }

    /* JADX INFO: renamed from: G */
    private void m18031G(Drawable drawable, int i10) {
        if (drawable == null || !AbstractC0428a.m1618h(drawable)) {
            return;
        }
        AbstractC0428a.m1623m(drawable, i10);
    }

    /* JADX INFO: renamed from: N */
    private Drawable m18032N() {
        int iM6131w = AbstractC1618W.m6131w(this);
        if (iM6131w == 0) {
            Drawable drawable = this.f16284J;
            if (drawable != null) {
                m18031G(drawable, iM6131w);
                return this.f16284J;
            }
        } else {
            Drawable drawable2 = this.f16285K;
            if (drawable2 != null) {
                m18031G(drawable2, iM6131w);
                return this.f16285K;
            }
        }
        return this.f16286L;
    }

    /* JADX INFO: renamed from: O */
    private Drawable m18033O() {
        int iM6131w = AbstractC1618W.m6131w(this);
        if (iM6131w == 0) {
            Drawable drawable = this.f16285K;
            if (drawable != null) {
                m18031G(drawable, iM6131w);
                return this.f16285K;
            }
        } else {
            Drawable drawable2 = this.f16284J;
            if (drawable2 != null) {
                m18031G(drawable2, iM6131w);
                return this.f16284J;
            }
        }
        return this.f16287M;
    }

    /* JADX INFO: renamed from: P */
    private void m18034P() {
        if (f16273U) {
            return;
        }
        this.f16278D = m18032N();
        this.f16279E = m18033O();
    }

    /* JADX INFO: renamed from: T */
    private void m18035T(View view) {
        C1759i.a aVar = C1759i.a.f5816y;
        AbstractC1618W.m6092c0(view, aVar.m6943b());
        if (!m18044C(view) || m18073r(view) == 2) {
            return;
        }
        AbstractC1618W.m6096e0(view, aVar, null, this.f16291Q);
    }

    /* JADX INFO: renamed from: U */
    private void m18036U(View view, boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((z10 || m18045D(childAt)) && !(z10 && childAt == view)) {
                AbstractC1618W.m6120q0(childAt, 4);
            } else {
                AbstractC1618W.m6120q0(childAt, 1);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    private boolean m18037m(MotionEvent motionEvent, View view) {
        if (!view.getMatrix().isIdentity()) {
            MotionEvent motionEventM18038v = m18038v(motionEvent, view);
            boolean zDispatchGenericMotionEvent = view.dispatchGenericMotionEvent(motionEventM18038v);
            motionEventM18038v.recycle();
            return zDispatchGenericMotionEvent;
        }
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        motionEvent.offsetLocation(scrollX, scrollY);
        boolean zDispatchGenericMotionEvent2 = view.dispatchGenericMotionEvent(motionEvent);
        motionEvent.offsetLocation(-scrollX, -scrollY);
        return zDispatchGenericMotionEvent2;
    }

    /* JADX INFO: renamed from: v */
    private MotionEvent m18038v(MotionEvent motionEvent, View view) {
        float scrollX = getScrollX() - view.getLeft();
        float scrollY = getScrollY() - view.getTop();
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(scrollX, scrollY);
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            if (this.f16290P == null) {
                this.f16290P = new Matrix();
            }
            matrix.invert(this.f16290P);
            motionEventObtain.transform(this.f16290P);
        }
        return motionEventObtain;
    }

    /* JADX INFO: renamed from: w */
    static String m18039w(int i10) {
        if ((i10 & 3) == 3) {
            return "LEFT";
        }
        return (i10 & 5) == 5 ? "RIGHT" : Integer.toHexString(i10);
    }

    /* JADX INFO: renamed from: x */
    private static boolean m18040x(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    /* JADX INFO: renamed from: y */
    private boolean m18041y() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            if (((f) getChildAt(i10).getLayoutParams()).f16318c) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    private boolean m18042z() {
        return m18071p() != null;
    }

    /* JADX INFO: renamed from: B */
    boolean m18043B(View view) {
        return ((f) view.getLayoutParams()).f16316a == 0;
    }

    /* JADX INFO: renamed from: C */
    public boolean m18044C(View view) {
        if (m18045D(view)) {
            return (((f) view.getLayoutParams()).f16319d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* JADX INFO: renamed from: D */
    boolean m18045D(View view) {
        int iM6370b = AbstractC1656r.m6370b(((f) view.getLayoutParams()).f16316a, AbstractC1618W.m6131w(view));
        return ((iM6370b & 3) == 0 && (iM6370b & 5) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: E */
    public boolean m18046E(View view) {
        if (m18045D(view)) {
            return ((f) view.getLayoutParams()).f16317b > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* JADX INFO: renamed from: H */
    void m18047H(View view, float f10) {
        float fM18076u = m18076u(view);
        float width = view.getWidth();
        int i10 = ((int) (width * f10)) - ((int) (fM18076u * width));
        if (!m18059c(view, 3)) {
            i10 = -i10;
        }
        view.offsetLeftAndRight(i10);
        m18055S(view, f10);
    }

    /* JADX INFO: renamed from: I */
    public void m18048I(int i10) {
        m18049J(i10, true);
    }

    /* JADX INFO: renamed from: J */
    public void m18049J(int i10, boolean z10) {
        View viewM18069n = m18069n(i10);
        if (viewM18069n != null) {
            m18051L(viewM18069n, z10);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + m18039w(i10));
    }

    /* JADX INFO: renamed from: K */
    public void m18050K(View view) {
        m18051L(view, true);
    }

    /* JADX INFO: renamed from: L */
    public void m18051L(View view, boolean z10) {
        if (!m18045D(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        f fVar = (f) view.getLayoutParams();
        if (this.f16304s) {
            fVar.f16317b = 1.0f;
            fVar.f16319d = 1;
            m18036U(view, true);
            m18035T(view);
        } else if (z10) {
            fVar.f16319d |= 2;
            if (m18059c(view, 3)) {
                this.f16298i.m8672Q(view, 0, view.getTop());
            } else {
                this.f16299n.m8672Q(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            m18047H(view, 1.0f);
            m18056V(0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    /* JADX INFO: renamed from: M */
    public void m18052M(e eVar) {
        List list;
        if (eVar == null || (list = this.f16311z) == null) {
            return;
        }
        list.remove(eVar);
    }

    /* JADX INFO: renamed from: Q */
    public void m18053Q(Object obj, boolean z10) {
        this.f16282H = obj;
        this.f16283I = z10;
        setWillNotDraw(!z10 && getBackground() == null);
        requestLayout();
    }

    /* JADX INFO: renamed from: R */
    public void m18054R(int i10, int i11) {
        View viewM18069n;
        int iM6370b = AbstractC1656r.m6370b(i11, AbstractC1618W.m6131w(this));
        if (i11 == 3) {
            this.f16305t = i10;
        } else if (i11 == 5) {
            this.f16306u = i10;
        } else if (i11 == 8388611) {
            this.f16307v = i10;
        } else if (i11 == 8388613) {
            this.f16308w = i10;
        }
        if (i10 != 0) {
            (iM6370b == 3 ? this.f16298i : this.f16299n).m8674a();
        }
        if (i10 != 1) {
            if (i10 == 2 && (viewM18069n = m18069n(iM6370b)) != null) {
                m18050K(viewM18069n);
                return;
            }
            return;
        }
        View viewM18069n2 = m18069n(iM6370b);
        if (viewM18069n2 != null) {
            m18062f(viewM18069n2);
        }
    }

    /* JADX INFO: renamed from: S */
    void m18055S(View view, float f10) {
        f fVar = (f) view.getLayoutParams();
        if (f10 == fVar.f16317b) {
            return;
        }
        fVar.f16317b = f10;
        m18068l(view, f10);
    }

    /* JADX INFO: renamed from: V */
    void m18056V(int i10, View view) {
        int i11;
        int iM8661A = this.f16298i.m8661A();
        int iM8661A2 = this.f16299n.m8661A();
        if (iM8661A == 1 || iM8661A2 == 1) {
            i11 = 1;
        } else {
            i11 = 2;
            if (iM8661A != 2 && iM8661A2 != 2) {
                i11 = 0;
            }
        }
        if (view != null && i10 == 0) {
            float f10 = ((f) view.getLayoutParams()).f16317b;
            if (f10 == 0.0f) {
                m18066j(view);
            } else if (f10 == 1.0f) {
                m18067k(view);
            }
        }
        if (i11 != this.f16302q) {
            this.f16302q = i11;
            List list = this.f16311z;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((e) this.f16311z.get(size)).mo18081c(i11);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18057a(e eVar) {
        if (eVar == null) {
            return;
        }
        if (this.f16311z == null) {
            this.f16311z = new ArrayList();
        }
        this.f16311z.add(eVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i10, int i11) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (!m18045D(childAt)) {
                this.f16288N.add(childAt);
            } else if (m18044C(childAt)) {
                childAt.addFocusables(arrayList, i10, i11);
                z10 = true;
            }
        }
        if (!z10) {
            int size = this.f16288N.size();
            for (int i13 = 0; i13 < size; i13++) {
                View view = (View) this.f16288N.get(i13);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i10, i11);
                }
            }
        }
        this.f16288N.clear();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (m18070o() != null || m18045D(view)) {
            AbstractC1618W.m6120q0(view, 4);
        } else {
            AbstractC1618W.m6120q0(view, 1);
        }
        if (f16272T) {
            return;
        }
        AbstractC1618W.m6104i0(view, this.f16292a);
    }

    /* JADX INFO: renamed from: b */
    void m18058b() {
        if (this.f16309x) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            getChildAt(i10).dispatchTouchEvent(motionEventObtain);
        }
        motionEventObtain.recycle();
        this.f16309x = true;
    }

    /* JADX INFO: renamed from: c */
    boolean m18059c(View view, int i10) {
        return (m18075t(view) & i10) == i10;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < childCount; i10++) {
            fMax = Math.max(fMax, ((f) getChildAt(i10).getLayoutParams()).f16317b);
        }
        this.f16296e = fMax;
        boolean zM8678m = this.f16298i.m8678m(true);
        boolean zM8678m2 = this.f16299n.m8678m(true);
        if (zM8678m || zM8678m2) {
            AbstractC1618W.m6086Z(this);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m18060d(int i10) {
        m18061e(i10, true);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f16296e <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        for (int i10 = childCount - 1; i10 >= 0; i10--) {
            View childAt = getChildAt(i10);
            if (m18030F(x10, y10, childAt) && !m18043B(childAt) && m18037m(motionEvent, childAt)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j10) {
        int height = getHeight();
        boolean zM18043B = m18043B(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i10 = 0;
        if (zM18043B) {
            int childCount = getChildCount();
            int i11 = 0;
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt != view && childAt.getVisibility() == 0 && m18040x(childAt) && m18045D(childAt) && childAt.getHeight() >= height) {
                    if (m18059c(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i11) {
                            i11 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i11, 0, width, getHeight());
            i10 = i11;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j10);
        canvas.restoreToCount(iSave);
        float f10 = this.f16296e;
        if (f10 > 0.0f && zM18043B) {
            int i13 = this.f16295d;
            this.f16297f.setColor((i13 & 16777215) | (((int) ((((-16777216) & i13) >>> 24) * f10)) << 24));
            canvas.drawRect(i10, 0.0f, width, getHeight(), this.f16297f);
            return zDrawChild;
        }
        if (this.f16278D != null && m18059c(view, 3)) {
            int intrinsicWidth = this.f16278D.getIntrinsicWidth();
            int right2 = view.getRight();
            float fMax = Math.max(0.0f, Math.min(right2 / this.f16298i.m8682x(), 1.0f));
            this.f16278D.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.f16278D.setAlpha((int) (fMax * 255.0f));
            this.f16278D.draw(canvas);
            return zDrawChild;
        }
        if (this.f16279E != null && m18059c(view, 5)) {
            int intrinsicWidth2 = this.f16279E.getIntrinsicWidth();
            int left2 = view.getLeft();
            float fMax2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f16299n.m8682x(), 1.0f));
            this.f16279E.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.f16279E.setAlpha((int) (fMax2 * 255.0f));
            this.f16279E.draw(canvas);
        }
        return zDrawChild;
    }

    /* JADX INFO: renamed from: e */
    public void m18061e(int i10, boolean z10) {
        View viewM18069n = m18069n(i10);
        if (viewM18069n != null) {
            m18063g(viewM18069n, z10);
            return;
        }
        throw new IllegalArgumentException("No drawer view found with gravity " + m18039w(i10));
    }

    /* JADX INFO: renamed from: f */
    public void m18062f(View view) {
        m18063g(view, true);
    }

    /* JADX INFO: renamed from: g */
    public void m18063g(View view, boolean z10) {
        if (!m18045D(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        f fVar = (f) view.getLayoutParams();
        if (this.f16304s) {
            fVar.f16317b = 0.0f;
            fVar.f16319d = 0;
        } else if (z10) {
            fVar.f16319d |= 4;
            if (m18059c(view, 3)) {
                this.f16298i.m8672Q(view, -view.getWidth(), view.getTop());
            } else {
                this.f16299n.m8672Q(view, getWidth(), view.getTop());
            }
        } else {
            m18047H(view, 0.0f);
            m18056V(0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof f) {
            return new f((f) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
    }

    public float getDrawerElevation() {
        if (f16273U) {
            return this.f16293b;
        }
        return 0.0f;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f16277C;
    }

    /* JADX INFO: renamed from: h */
    public void m18064h() {
        m18065i(false);
    }

    /* JADX INFO: renamed from: i */
    void m18065i(boolean z10) {
        int childCount = getChildCount();
        boolean zM8672Q = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            f fVar = (f) childAt.getLayoutParams();
            if (m18045D(childAt) && (!z10 || fVar.f16318c)) {
                zM8672Q |= m18059c(childAt, 3) ? this.f16298i.m8672Q(childAt, -childAt.getWidth(), childAt.getTop()) : this.f16299n.m8672Q(childAt, getWidth(), childAt.getTop());
                fVar.f16318c = false;
            }
        }
        this.f16300o.m18088p();
        this.f16301p.m18088p();
        if (zM8672Q) {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: j */
    void m18066j(View view) {
        View rootView;
        f fVar = (f) view.getLayoutParams();
        if ((fVar.f16319d & 1) == 1) {
            fVar.f16319d = 0;
            List list = this.f16311z;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((e) this.f16311z.get(size)).mo18080b(view);
                }
            }
            m18036U(view, false);
            m18035T(view);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    /* JADX INFO: renamed from: k */
    void m18067k(View view) {
        f fVar = (f) view.getLayoutParams();
        if ((fVar.f16319d & 1) == 0) {
            fVar.f16319d = 1;
            List list = this.f16311z;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((e) this.f16311z.get(size)).mo18079a(view);
                }
            }
            m18036U(view, true);
            m18035T(view);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    void m18068l(View view, float f10) {
        List list = this.f16311z;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((e) this.f16311z.get(size)).mo18082d(view, f10);
            }
        }
    }

    /* JADX INFO: renamed from: n */
    View m18069n(int i10) {
        int iM6370b = AbstractC1656r.m6370b(i10, AbstractC1618W.m6131w(this)) & 7;
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if ((m18075t(childAt) & 7) == iM6370b) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    View m18070o() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if ((((f) childAt.getLayoutParams()).f16319d & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f16304s = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f16304s = true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f16283I || this.f16277C == null) {
            return;
        }
        Object obj = this.f16282H;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f16277C.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f16277C.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0031  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewM8679t;
        int actionMasked = motionEvent.getActionMasked();
        boolean zM8671P = this.f16298i.m8671P(motionEvent) | this.f16299n.m8671P(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                m18065i(true);
                this.f16309x = false;
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    m18065i(true);
                    this.f16309x = false;
                }
            } else if (this.f16298i.m8676d(3)) {
                this.f16300o.m18088p();
                this.f16301p.m18088p();
            }
            z10 = false;
        } else {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f16275A = x10;
            this.f16276B = y10;
            z10 = this.f16296e > 0.0f && (viewM8679t = this.f16298i.m8679t((int) x10, (int) y10)) != null && m18043B(viewM8679t);
            this.f16309x = false;
        }
        return zM8671P || z10 || m18041y() || this.f16309x;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 4 || !m18042z()) {
            return super.onKeyDown(i10, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            return super.onKeyUp(i10, keyEvent);
        }
        View viewM18071p = m18071p();
        if (viewM18071p != null && m18073r(viewM18071p) == 0) {
            m18064h();
        }
        return viewM18071p != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        WindowInsets rootWindowInsets;
        float f10;
        int i14;
        boolean z11 = true;
        this.f16303r = true;
        int i15 = i12 - i10;
        int childCount = getChildCount();
        int i16 = 0;
        while (i16 < childCount) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (m18043B(childAt)) {
                    int i17 = ((ViewGroup.MarginLayoutParams) fVar).leftMargin;
                    childAt.layout(i17, ((ViewGroup.MarginLayoutParams) fVar).topMargin, childAt.getMeasuredWidth() + i17, ((ViewGroup.MarginLayoutParams) fVar).topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (m18059c(childAt, 3)) {
                        float f11 = measuredWidth;
                        i14 = (-measuredWidth) + ((int) (fVar.f16317b * f11));
                        f10 = (measuredWidth + i14) / f11;
                    } else {
                        float f12 = measuredWidth;
                        int i18 = i15 - ((int) (fVar.f16317b * f12));
                        f10 = (i15 - i18) / f12;
                        i14 = i18;
                    }
                    boolean z12 = f10 != fVar.f16317b ? z11 : false;
                    int i19 = fVar.f16316a & 112;
                    if (i19 == 16) {
                        int i20 = i13 - i11;
                        int i21 = (i20 - measuredHeight) / 2;
                        int i22 = ((ViewGroup.MarginLayoutParams) fVar).topMargin;
                        if (i21 < i22) {
                            i21 = i22;
                        } else {
                            int i23 = i21 + measuredHeight;
                            int i24 = ((ViewGroup.MarginLayoutParams) fVar).bottomMargin;
                            if (i23 > i20 - i24) {
                                i21 = (i20 - i24) - measuredHeight;
                            }
                        }
                        childAt.layout(i14, i21, measuredWidth + i14, measuredHeight + i21);
                    } else if (i19 != 80) {
                        int i25 = ((ViewGroup.MarginLayoutParams) fVar).topMargin;
                        childAt.layout(i14, i25, measuredWidth + i14, measuredHeight + i25);
                    } else {
                        int i26 = i13 - i11;
                        childAt.layout(i14, (i26 - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i14, i26 - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    }
                    if (z12) {
                        m18055S(childAt, f10);
                    }
                    int i27 = fVar.f16317b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i27) {
                        childAt.setVisibility(i27);
                    }
                }
            }
            i16++;
            z11 = true;
        }
        if (f16274V && (rootWindowInsets = getRootWindowInsets()) != null) {
            C0226e c0226eM6402h = C1669x0.m6393w(rootWindowInsets).m6402h();
            C2238c c2238c = this.f16298i;
            c2238c.m8667L(Math.max(c2238c.m8681w(), c0226eM6402h.f886a));
            C2238c c2238c2 = this.f16299n;
            c2238c2.m8667L(Math.max(c2238c2.m8681w(), c0226eM6402h.f888c));
        }
        this.f16303r = false;
        this.f16304s = false;
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode == 0) {
                size = 300;
            }
            if (mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        boolean z10 = this.f16282H != null && AbstractC1618W.m6125t(this);
        int iM6131w = AbstractC1618W.m6131w(this);
        int childCount = getChildCount();
        boolean z11 = false;
        boolean z12 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (z10) {
                    int iM6370b = AbstractC1656r.m6370b(fVar.f16316a, iM6131w);
                    if (AbstractC1618W.m6125t(childAt)) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets = (WindowInsets) this.f16282H;
                        if (iM6370b == 3) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        } else if (iM6370b == 5) {
                            windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                        }
                        childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                    } else {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = (WindowInsets) this.f16282H;
                        if (iM6370b == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), 0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (iM6370b == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(0, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        ((ViewGroup.MarginLayoutParams) fVar).leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        ((ViewGroup.MarginLayoutParams) fVar).topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        ((ViewGroup.MarginLayoutParams) fVar).rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (m18043B(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - ((ViewGroup.MarginLayoutParams) fVar).leftMargin) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - ((ViewGroup.MarginLayoutParams) fVar).topMargin) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin, 1073741824));
                } else {
                    if (!m18045D(childAt)) {
                        throw new IllegalStateException("Child " + childAt + " at index " + i12 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                    }
                    if (f16273U) {
                        float fM6121r = AbstractC1618W.m6121r(childAt);
                        float f10 = this.f16293b;
                        if (fM6121r != f10) {
                            AbstractC1618W.m6118p0(childAt, f10);
                        }
                    }
                    int iM18075t = m18075t(childAt) & 7;
                    boolean z13 = iM18075t == 3;
                    if ((z13 && z11) || (!z13 && z12)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + m18039w(iM18075t) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z13) {
                        z11 = true;
                    } else {
                        z12 = true;
                    }
                    childAt.measure(ViewGroup.getChildMeasureSpec(i10, this.f16294c + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin, ((ViewGroup.MarginLayoutParams) fVar).width), ViewGroup.getChildMeasureSpec(i11, ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin, ((ViewGroup.MarginLayoutParams) fVar).height));
                }
            }
        }
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        View viewM18069n;
        if (!(parcelable instanceof g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.m8120a());
        int i10 = gVar.f16320c;
        if (i10 != 0 && (viewM18069n = m18069n(i10)) != null) {
            m18050K(viewM18069n);
        }
        int i11 = gVar.f16321d;
        if (i11 != 3) {
            m18054R(i11, 3);
        }
        int i12 = gVar.f16322e;
        if (i12 != 3) {
            m18054R(i12, 5);
        }
        int i13 = gVar.f16323f;
        if (i13 != 3) {
            m18054R(i13, 8388611);
        }
        int i14 = gVar.f16324i;
        if (i14 != 3) {
            m18054R(i14, 8388613);
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        m18034P();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        g gVar = new g(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            f fVar = (f) getChildAt(i10).getLayoutParams();
            int i11 = fVar.f16319d;
            boolean z10 = i11 == 1;
            boolean z11 = i11 == 2;
            if (z10 || z11) {
                gVar.f16320c = fVar.f16316a;
                break;
            }
        }
        gVar.f16321d = this.f16305t;
        gVar.f16322e = this.f16306u;
        gVar.f16323f = this.f16307v;
        gVar.f16324i = this.f16308w;
        return gVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        View viewM18070o;
        this.f16298i.m8665F(motionEvent);
        this.f16299n.m8665F(motionEvent);
        int action = motionEvent.getAction() & JfifUtil.MARKER_FIRST_BYTE;
        if (action == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            this.f16275A = x10;
            this.f16276B = y10;
            this.f16309x = false;
        } else if (action == 1) {
            float x11 = motionEvent.getX();
            float y11 = motionEvent.getY();
            View viewM8679t = this.f16298i.m8679t((int) x11, (int) y11);
            if (viewM8679t != null && m18043B(viewM8679t)) {
                float f10 = x11 - this.f16275A;
                float f11 = y11 - this.f16276B;
                int iM8683z = this.f16298i.m8683z();
                z10 = (f10 * f10) + (f11 * f11) >= ((float) (iM8683z * iM8683z)) || (viewM18070o = m18070o()) == null || m18073r(viewM18070o) == 2;
            }
            m18065i(z10);
        } else if (action == 3) {
            m18065i(true);
            this.f16309x = false;
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    View m18071p() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (m18045D(childAt) && m18046E(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public int m18072q(int i10) {
        int iM6131w = AbstractC1618W.m6131w(this);
        if (i10 == 3) {
            int i11 = this.f16305t;
            if (i11 != 3) {
                return i11;
            }
            int i12 = iM6131w == 0 ? this.f16307v : this.f16308w;
            if (i12 != 3) {
                return i12;
            }
            return 0;
        }
        if (i10 == 5) {
            int i13 = this.f16306u;
            if (i13 != 3) {
                return i13;
            }
            int i14 = iM6131w == 0 ? this.f16308w : this.f16307v;
            if (i14 != 3) {
                return i14;
            }
            return 0;
        }
        if (i10 == 8388611) {
            int i15 = this.f16307v;
            if (i15 != 3) {
                return i15;
            }
            int i16 = iM6131w == 0 ? this.f16305t : this.f16306u;
            if (i16 != 3) {
                return i16;
            }
            return 0;
        }
        if (i10 != 8388613) {
            return 0;
        }
        int i17 = this.f16308w;
        if (i17 != 3) {
            return i17;
        }
        int i18 = iM6131w == 0 ? this.f16306u : this.f16305t;
        if (i18 != 3) {
            return i18;
        }
        return 0;
    }

    /* JADX INFO: renamed from: r */
    public int m18073r(View view) {
        if (m18045D(view)) {
            return m18072q(((f) view.getLayoutParams()).f16316a);
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (z10) {
            m18065i(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f16303r) {
            return;
        }
        super.requestLayout();
    }

    /* JADX INFO: renamed from: s */
    public CharSequence m18074s(int i10) {
        int iM6370b = AbstractC1656r.m6370b(i10, AbstractC1618W.m6131w(this));
        if (iM6370b == 3) {
            return this.f16280F;
        }
        if (iM6370b == 5) {
            return this.f16281G;
        }
        return null;
    }

    public void setDrawerElevation(float f10) {
        this.f16293b = f10;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (m18045D(childAt)) {
                AbstractC1618W.m6118p0(childAt, this.f16293b);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(e eVar) {
        e eVar2 = this.f16310y;
        if (eVar2 != null) {
            m18052M(eVar2);
        }
        if (eVar != null) {
            m18057a(eVar);
        }
        this.f16310y = eVar;
    }

    public void setDrawerLockMode(int i10) {
        m18054R(i10, 3);
        m18054R(i10, 5);
    }

    public void setScrimColor(int i10) {
        this.f16295d = i10;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f16277C = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i10) {
        this.f16277C = new ColorDrawable(i10);
        invalidate();
    }

    /* JADX INFO: renamed from: t */
    int m18075t(View view) {
        return AbstractC1656r.m6370b(((f) view.getLayoutParams()).f16316a, AbstractC1618W.m6131w(this));
    }

    /* JADX INFO: renamed from: u */
    float m18076u(View view) {
        return ((f) view.getLayoutParams()).f16317b;
    }

    public AbstractC3969a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC3176a.f11307a);
    }

    public AbstractC3969a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f16292a = new d();
        this.f16295d = -1728053248;
        this.f16297f = new Paint();
        this.f16304s = true;
        this.f16305t = 3;
        this.f16306u = 3;
        this.f16307v = 3;
        this.f16308w = 3;
        this.f16284J = null;
        this.f16285K = null;
        this.f16286L = null;
        this.f16287M = null;
        this.f16291Q = new a();
        setDescendantFocusability(262144);
        float f10 = getResources().getDisplayMetrics().density;
        this.f16294c = (int) ((64.0f * f10) + 0.5f);
        float f11 = f10 * 400.0f;
        h hVar = new h(3);
        this.f16300o = hVar;
        h hVar2 = new h(5);
        this.f16301p = hVar2;
        C2238c c2238cM8653n = C2238c.m8653n(this, 1.0f, hVar);
        this.f16298i = c2238cM8653n;
        c2238cM8653n.m8668M(1);
        c2238cM8653n.m8669N(f11);
        hVar.m18089q(c2238cM8653n);
        C2238c c2238cM8653n2 = C2238c.m8653n(this, 1.0f, hVar2);
        this.f16299n = c2238cM8653n2;
        c2238cM8653n2.m8668M(2);
        c2238cM8653n2.m8669N(f11);
        hVar2.m18089q(c2238cM8653n2);
        setFocusableInTouchMode(true);
        AbstractC1618W.m6120q0(this, 1);
        AbstractC1618W.m6104i0(this, new c());
        setMotionEventSplittingEnabled(false);
        if (AbstractC1618W.m6125t(this)) {
            setOnApplyWindowInsetsListener(new b());
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f16270R);
            try {
                this.f16277C = typedArrayObtainStyledAttributes.getDrawable(0);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC3178c.f11310b, i10, 0);
        try {
            if (typedArrayObtainStyledAttributes2.hasValue(AbstractC3178c.f11311c)) {
                this.f16293b = typedArrayObtainStyledAttributes2.getDimension(AbstractC3178c.f11311c, 0.0f);
            } else {
                this.f16293b = getResources().getDimension(AbstractC3177b.f11308a);
            }
            typedArrayObtainStyledAttributes2.recycle();
            this.f16288N = new ArrayList();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th2;
        }
    }

    public void setStatusBarBackground(int i10) {
        this.f16277C = i10 != 0 ? AbstractC9471b.m40257f(getContext(), i10) : null;
        invalidate();
    }

    /* JADX INFO: renamed from: b0.a$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class f extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a */
        public int f16316a;

        /* JADX INFO: renamed from: b */
        float f16317b;

        /* JADX INFO: renamed from: c */
        boolean f16318c;

        /* JADX INFO: renamed from: d */
        int f16319d;

        public f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f16316a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3969a.f16271S);
            this.f16316a = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public f(int i10, int i11) {
            super(i10, i11);
            this.f16316a = 0;
        }

        public f(f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.f16316a = 0;
            this.f16316a = fVar.f16316a;
        }

        public f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f16316a = 0;
        }

        public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f16316a = 0;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    /* JADX INFO: renamed from: b0.a$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected static class g extends AbstractC2105a {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        int f16320c;

        /* JADX INFO: renamed from: d */
        int f16321d;

        /* JADX INFO: renamed from: e */
        int f16322e;

        /* JADX INFO: renamed from: f */
        int f16323f;

        /* JADX INFO: renamed from: i */
        int f16324i;

        /* JADX INFO: renamed from: b0.a$g$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new g(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public g[] newArray(int i10) {
                return new g[i10];
            }
        }

        public g(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f16320c = 0;
            this.f16320c = parcel.readInt();
            this.f16321d = parcel.readInt();
            this.f16322e = parcel.readInt();
            this.f16323f = parcel.readInt();
            this.f16324i = parcel.readInt();
        }

        @Override // p204R.AbstractC2105a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f16320c);
            parcel.writeInt(this.f16321d);
            parcel.writeInt(this.f16322e);
            parcel.writeInt(this.f16323f);
            parcel.writeInt(this.f16324i);
        }

        public g(Parcelable parcelable) {
            super(parcelable);
            this.f16320c = 0;
        }
    }
}
