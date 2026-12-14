package p216S;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.collection.C3504r;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.ArrayList;
import java.util.List;
import p156N.AbstractC1618W;
import p156N.C1622a;
import p168O.AbstractC1761k;
import p168O.C1759i;
import p168O.C1760j;

/* JADX INFO: renamed from: S.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2236a extends C1622a {

    /* JADX INFO: renamed from: n */
    private static final Rect f7531n = new Rect(Api.BaseClientBuilder.API_PRIORITY_OTHER, Api.BaseClientBuilder.API_PRIORITY_OTHER, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: o */
    private static final AbstractC2237b.a f7532o = new a();

    /* JADX INFO: renamed from: p */
    private static final AbstractC2237b.b f7533p = new b();

    /* JADX INFO: renamed from: h */
    private final AccessibilityManager f7538h;

    /* JADX INFO: renamed from: i */
    private final View f7539i;

    /* JADX INFO: renamed from: j */
    private c f7540j;

    /* JADX INFO: renamed from: d */
    private final Rect f7534d = new Rect();

    /* JADX INFO: renamed from: e */
    private final Rect f7535e = new Rect();

    /* JADX INFO: renamed from: f */
    private final Rect f7536f = new Rect();

    /* JADX INFO: renamed from: g */
    private final int[] f7537g = new int[2];

    /* JADX INFO: renamed from: k */
    int f7541k = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: l */
    int f7542l = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: m */
    private int f7543m = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: S.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements AbstractC2237b.a {
        a() {
        }

        @Override // p216S.AbstractC2237b.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo8619a(C1759i c1759i, Rect rect) {
            c1759i.m6913k(rect);
        }
    }

    /* JADX INFO: renamed from: S.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements AbstractC2237b.b {
        b() {
        }

        @Override // p216S.AbstractC2237b.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public C1759i mo8621a(C3504r c3504r, int i10) {
            return (C1759i) c3504r.m14212n(i10);
        }

        @Override // p216S.AbstractC2237b.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int mo8622b(C3504r c3504r) {
            return c3504r.m14211m();
        }
    }

    /* JADX INFO: renamed from: S.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class c extends C1760j {
        c() {
        }

        @Override // p168O.C1760j
        /* JADX INFO: renamed from: b */
        public C1759i mo6968b(int i10) {
            return C1759i.m6845f0(AbstractC2236a.this.m8604H(i10));
        }

        @Override // p168O.C1760j
        /* JADX INFO: renamed from: d */
        public C1759i mo6970d(int i10) {
            int i11 = i10 == 2 ? AbstractC2236a.this.f7541k : AbstractC2236a.this.f7542l;
            if (i11 == Integer.MIN_VALUE) {
                return null;
            }
            return mo6968b(i11);
        }

        @Override // p168O.C1760j
        /* JADX INFO: renamed from: f */
        public boolean mo6972f(int i10, int i11, Bundle bundle) {
            return AbstractC2236a.this.m8612P(i10, i11, bundle);
        }
    }

    public AbstractC2236a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f7539i = view;
        this.f7538h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (AbstractC1618W.m6127u(view) == 0) {
            AbstractC1618W.m6120q0(view, 1);
        }
    }

    /* JADX INFO: renamed from: D */
    private static Rect m8584D(View view, int i10, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i10 == 17) {
            rect.set(width, 0, width, height);
            return rect;
        }
        if (i10 == 33) {
            rect.set(0, height, width, height);
            return rect;
        }
        if (i10 == 66) {
            rect.set(-1, 0, -1, height);
            return rect;
        }
        if (i10 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        rect.set(0, -1, width, -1);
        return rect;
    }

    /* JADX INFO: renamed from: E */
    private boolean m8585E(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f7539i.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.f7539i.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    /* JADX INFO: renamed from: F */
    private static int m8586F(int i10) {
        if (i10 == 19) {
            return 33;
        }
        if (i10 != 21) {
            return i10 != 22 ? 130 : 66;
        }
        return 17;
    }

    /* JADX INFO: renamed from: G */
    private boolean m8587G(int i10, Rect rect) {
        C1759i c1759i;
        C3504r c3504rM8599y = m8599y();
        int i11 = this.f7542l;
        C1759i c1759i2 = i11 == Integer.MIN_VALUE ? null : (C1759i) c3504rM8599y.m14205e(i11);
        if (i10 == 1 || i10 == 2) {
            c1759i = (C1759i) AbstractC2237b.m8628d(c3504rM8599y, f7533p, f7532o, c1759i2, i10, AbstractC1618W.m6131w(this.f7539i) == 1, false);
        } else {
            if (i10 != 17 && i10 != 33 && i10 != 66 && i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i12 = this.f7542l;
            if (i12 != Integer.MIN_VALUE) {
                m8600z(i12, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                m8584D(this.f7539i, i10, rect2);
            }
            c1759i = (C1759i) AbstractC2237b.m8627c(c3504rM8599y, f7533p, f7532o, c1759i2, rect2, i10);
        }
        return m8613T(c1759i != null ? c3504rM8599y.m14208j(c3504rM8599y.m14207h(c1759i)) : Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: Q */
    private boolean m8588Q(int i10, int i11, Bundle bundle) {
        if (i11 == 1) {
            return m8613T(i10);
        }
        if (i11 == 2) {
            return m8615o(i10);
        }
        if (i11 != 64) {
            return i11 != 128 ? mo8606J(i10, i11, bundle) : m8592n(i10);
        }
        return m8590S(i10);
    }

    /* JADX INFO: renamed from: R */
    private boolean m8589R(int i10, Bundle bundle) {
        return AbstractC1618W.m6084X(this.f7539i, i10, bundle);
    }

    /* JADX INFO: renamed from: S */
    private boolean m8590S(int i10) {
        int i11;
        if (!this.f7538h.isEnabled() || !this.f7538h.isTouchExplorationEnabled() || (i11 = this.f7541k) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            m8592n(i11);
        }
        this.f7541k = i10;
        this.f7539i.invalidate();
        m8614U(i10, 32768);
        return true;
    }

    /* JADX INFO: renamed from: V */
    private void m8591V(int i10) {
        int i11 = this.f7543m;
        if (i11 == i10) {
            return;
        }
        this.f7543m = i10;
        m8614U(i10, 128);
        m8614U(i11, UserVerificationMethods.USER_VERIFY_HANDPRINT);
    }

    /* JADX INFO: renamed from: n */
    private boolean m8592n(int i10) {
        if (this.f7541k != i10) {
            return false;
        }
        this.f7541k = Integer.MIN_VALUE;
        this.f7539i.invalidate();
        m8614U(i10, 65536);
        return true;
    }

    /* JADX INFO: renamed from: p */
    private boolean m8593p() {
        int i10 = this.f7542l;
        return i10 != Integer.MIN_VALUE && mo8606J(i10, 16, null);
    }

    /* JADX INFO: renamed from: q */
    private AccessibilityEvent m8594q(int i10, int i11) {
        return i10 != -1 ? m8595r(i10, i11) : m8596s(i11);
    }

    /* JADX INFO: renamed from: r */
    private AccessibilityEvent m8595r(int i10, int i11) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i11);
        C1759i c1759iM8604H = m8604H(i10);
        accessibilityEventObtain.getText().add(c1759iM8604H.m6862F());
        accessibilityEventObtain.setContentDescription(c1759iM8604H.m6931u());
        accessibilityEventObtain.setScrollable(c1759iM8604H.m6898Z());
        accessibilityEventObtain.setPassword(c1759iM8604H.m6896X());
        accessibilityEventObtain.setEnabled(c1759iM8604H.m6883Q());
        accessibilityEventObtain.setChecked(c1759iM8604H.m6877N());
        m8608L(i10, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(c1759iM8604H.m6924q());
        AbstractC1761k.m6975c(accessibilityEventObtain, this.f7539i, i10);
        accessibilityEventObtain.setPackageName(this.f7539i.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    /* JADX INFO: renamed from: s */
    private AccessibilityEvent m8596s(int i10) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i10);
        this.f7539i.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    /* JADX INFO: renamed from: t */
    private C1759i m8597t(int i10) {
        C1759i c1759iM6843e0 = C1759i.m6843e0();
        c1759iM6843e0.m6932u0(true);
        c1759iM6843e0.m6936w0(true);
        c1759iM6843e0.m6923p0("android.view.View");
        Rect rect = f7531n;
        c1759iM6843e0.m6916l0(rect);
        c1759iM6843e0.m6918m0(rect);
        c1759iM6843e0.m6863F0(this.f7539i);
        mo8610N(i10, c1759iM6843e0);
        if (c1759iM6843e0.m6862F() == null && c1759iM6843e0.m6931u() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        c1759iM6843e0.m6913k(this.f7535e);
        if (this.f7535e.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int iM6910i = c1759iM6843e0.m6910i();
        if ((iM6910i & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((iM6910i & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        c1759iM6843e0.m6859D0(this.f7539i.getContext().getPackageName());
        c1759iM6843e0.m6880O0(this.f7539i, i10);
        if (this.f7541k == i10) {
            c1759iM6843e0.m6914k0(true);
            c1759iM6843e0.m6899a(128);
        } else {
            c1759iM6843e0.m6914k0(false);
            c1759iM6843e0.m6899a(64);
        }
        boolean z10 = this.f7542l == i10;
        if (z10) {
            c1759iM6843e0.m6899a(2);
        } else if (c1759iM6843e0.m6887S()) {
            c1759iM6843e0.m6899a(1);
        }
        c1759iM6843e0.m6937x0(z10);
        this.f7539i.getLocationOnScreen(this.f7537g);
        c1759iM6843e0.m6915l(this.f7534d);
        if (this.f7534d.equals(rect)) {
            c1759iM6843e0.m6913k(this.f7534d);
            if (c1759iM6843e0.f5772b != -1) {
                C1759i c1759iM6843e1 = C1759i.m6843e0();
                for (int i11 = c1759iM6843e0.f5772b; i11 != -1; i11 = c1759iM6843e1.f5772b) {
                    c1759iM6843e1.m6865G0(this.f7539i, -1);
                    c1759iM6843e1.m6916l0(f7531n);
                    mo8610N(i11, c1759iM6843e1);
                    c1759iM6843e1.m6913k(this.f7535e);
                    Rect rect2 = this.f7534d;
                    Rect rect3 = this.f7535e;
                    rect2.offset(rect3.left, rect3.top);
                }
                c1759iM6843e1.m6911i0();
            }
            this.f7534d.offset(this.f7537g[0] - this.f7539i.getScrollX(), this.f7537g[1] - this.f7539i.getScrollY());
        }
        if (this.f7539i.getLocalVisibleRect(this.f7536f)) {
            this.f7536f.offset(this.f7537g[0] - this.f7539i.getScrollX(), this.f7537g[1] - this.f7539i.getScrollY());
            if (this.f7534d.intersect(this.f7536f)) {
                c1759iM6843e0.m6918m0(this.f7534d);
                if (m8585E(this.f7534d)) {
                    c1759iM6843e0.m6892U0(true);
                }
            }
        }
        return c1759iM6843e0;
    }

    /* JADX INFO: renamed from: u */
    private C1759i m8598u() {
        C1759i c1759iM6846g0 = C1759i.m6846g0(this.f7539i);
        AbstractC1618W.m6082V(this.f7539i, c1759iM6846g0);
        ArrayList arrayList = new ArrayList();
        mo8603C(arrayList);
        if (c1759iM6846g0.m6922p() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            c1759iM6846g0.m6905d(this.f7539i, ((Integer) arrayList.get(i10)).intValue());
        }
        return c1759iM6846g0;
    }

    /* JADX INFO: renamed from: y */
    private C3504r m8599y() {
        ArrayList arrayList = new ArrayList();
        mo8603C(arrayList);
        C3504r c3504r = new C3504r();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            c3504r.m14209k(((Integer) arrayList.get(i10)).intValue(), m8597t(((Integer) arrayList.get(i10)).intValue()));
        }
        return c3504r;
    }

    /* JADX INFO: renamed from: z */
    private void m8600z(int i10, Rect rect) {
        m8604H(i10).m6913k(rect);
    }

    /* JADX INFO: renamed from: A */
    public final int m8601A() {
        return this.f7542l;
    }

    /* JADX INFO: renamed from: B */
    protected abstract int mo8602B(float f10, float f11);

    /* JADX INFO: renamed from: C */
    protected abstract void mo8603C(List list);

    /* JADX INFO: renamed from: H */
    C1759i m8604H(int i10) {
        return i10 == -1 ? m8598u() : m8597t(i10);
    }

    /* JADX INFO: renamed from: I */
    public final void m8605I(boolean z10, int i10, Rect rect) {
        int i11 = this.f7542l;
        if (i11 != Integer.MIN_VALUE) {
            m8615o(i11);
        }
        if (z10) {
            m8587G(i10, rect);
        }
    }

    /* JADX INFO: renamed from: J */
    protected abstract boolean mo8606J(int i10, int i11, Bundle bundle);

    /* JADX INFO: renamed from: N */
    protected abstract void mo8610N(int i10, C1759i c1759i);

    /* JADX INFO: renamed from: P */
    boolean m8612P(int i10, int i11, Bundle bundle) {
        return i10 != -1 ? m8588Q(i10, i11, bundle) : m8589R(i11, bundle);
    }

    /* JADX INFO: renamed from: T */
    public final boolean m8613T(int i10) {
        int i11;
        if ((!this.f7539i.isFocused() && !this.f7539i.requestFocus()) || (i11 = this.f7542l) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            m8615o(i11);
        }
        if (i10 == Integer.MIN_VALUE) {
            return false;
        }
        this.f7542l = i10;
        mo8611O(i10, true);
        m8614U(i10, 8);
        return true;
    }

    /* JADX INFO: renamed from: U */
    public final boolean m8614U(int i10, int i11) {
        ViewParent parent;
        if (i10 == Integer.MIN_VALUE || !this.f7538h.isEnabled() || (parent = this.f7539i.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f7539i, m8594q(i10, i11));
    }

    @Override // p156N.C1622a
    /* JADX INFO: renamed from: b */
    public C1760j mo6220b(View view) {
        if (this.f7540j == null) {
            this.f7540j = new c();
        }
        return this.f7540j;
    }

    @Override // p156N.C1622a
    /* JADX INFO: renamed from: f */
    public void mo6222f(View view, AccessibilityEvent accessibilityEvent) {
        super.mo6222f(view, accessibilityEvent);
        m8607K(accessibilityEvent);
    }

    @Override // p156N.C1622a
    /* JADX INFO: renamed from: g */
    public void mo6223g(View view, C1759i c1759i) {
        super.mo6223g(view, c1759i);
        mo8609M(c1759i);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m8615o(int i10) {
        if (this.f7542l != i10) {
            return false;
        }
        this.f7542l = Integer.MIN_VALUE;
        mo8611O(i10, false);
        m8614U(i10, 8);
        return true;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m8616v(MotionEvent motionEvent) {
        if (this.f7538h.isEnabled() && this.f7538h.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7 && action != 9) {
                if (action != 10 || this.f7543m == Integer.MIN_VALUE) {
                    return false;
                }
                m8591V(Integer.MIN_VALUE);
                return true;
            }
            int iMo8602B = mo8602B(motionEvent.getX(), motionEvent.getY());
            m8591V(iMo8602B);
            if (iMo8602B != Integer.MIN_VALUE) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    /* JADX INFO: renamed from: w */
    public final boolean m8617w(KeyEvent keyEvent) {
        int i10 = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                int iM8586F = m8586F(keyCode);
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z10 = false;
                                while (i10 < repeatCount && m8587G(iM8586F, null)) {
                                    i10++;
                                    z10 = true;
                                }
                                return z10;
                            }
                            break;
                        case ConnectionResult.API_DISABLED /* 23 */:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                m8593p();
                                return true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    m8593p();
                    return true;
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    return m8587G(2, null);
                }
                if (keyEvent.hasModifiers(1)) {
                    return m8587G(1, null);
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: x */
    public final int m8618x() {
        return this.f7541k;
    }

    /* JADX INFO: renamed from: L */
    protected void m8608L(int i10, AccessibilityEvent accessibilityEvent) {
    }

    /* JADX INFO: renamed from: O */
    protected void mo8611O(int i10, boolean z10) {
    }

    /* JADX INFO: renamed from: K */
    protected void m8607K(AccessibilityEvent accessibilityEvent) {
    }

    /* JADX INFO: renamed from: M */
    protected void mo8609M(C1759i c1759i) {
    }
}
