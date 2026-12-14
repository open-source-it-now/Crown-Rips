package p216S;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;
import p156N.AbstractC1618W;

/* JADX INFO: renamed from: S.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2238c {

    /* JADX INFO: renamed from: x */
    private static final Interpolator f7549x = new a();

    /* JADX INFO: renamed from: a */
    private int f7550a;

    /* JADX INFO: renamed from: b */
    private int f7551b;

    /* JADX INFO: renamed from: d */
    private float[] f7553d;

    /* JADX INFO: renamed from: e */
    private float[] f7554e;

    /* JADX INFO: renamed from: f */
    private float[] f7555f;

    /* JADX INFO: renamed from: g */
    private float[] f7556g;

    /* JADX INFO: renamed from: h */
    private int[] f7557h;

    /* JADX INFO: renamed from: i */
    private int[] f7558i;

    /* JADX INFO: renamed from: j */
    private int[] f7559j;

    /* JADX INFO: renamed from: k */
    private int f7560k;

    /* JADX INFO: renamed from: l */
    private VelocityTracker f7561l;

    /* JADX INFO: renamed from: m */
    private float f7562m;

    /* JADX INFO: renamed from: n */
    private float f7563n;

    /* JADX INFO: renamed from: o */
    private int f7564o;

    /* JADX INFO: renamed from: p */
    private final int f7565p;

    /* JADX INFO: renamed from: q */
    private int f7566q;

    /* JADX INFO: renamed from: r */
    private OverScroller f7567r;

    /* JADX INFO: renamed from: s */
    private final c f7568s;

    /* JADX INFO: renamed from: t */
    private View f7569t;

    /* JADX INFO: renamed from: u */
    private boolean f7570u;

    /* JADX INFO: renamed from: v */
    private final ViewGroup f7571v;

    /* JADX INFO: renamed from: c */
    private int f7552c = -1;

    /* JADX INFO: renamed from: w */
    private final Runnable f7572w = new b();

    /* JADX INFO: renamed from: S.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: S.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2238c.this.m8666K(0);
        }
    }

    private C2238c(Context context, ViewGroup viewGroup, c cVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (cVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f7571v = viewGroup;
        this.f7568s = cVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i10 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f7565p = i10;
        this.f7564o = i10;
        this.f7551b = viewConfiguration.getScaledTouchSlop();
        this.f7562m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f7563n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f7567r = new OverScroller(context, f7549x);
    }

    /* JADX INFO: renamed from: D */
    private boolean m8640D(int i10) {
        if (m8663C(i10)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i10 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    /* JADX INFO: renamed from: G */
    private void m8641G() {
        this.f7561l.computeCurrentVelocity(1000, this.f7562m);
        m8655p(m8647g(this.f7561l.getXVelocity(this.f7552c), this.f7563n, this.f7562m), m8647g(this.f7561l.getYVelocity(this.f7552c), this.f7563n, this.f7562m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [S.c$c] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: H */
    private void m8642H(float f10, float f11, int i10) {
        boolean zM8645c = m8645c(f10, f11, i10, 1);
        ?? r10 = zM8645c;
        if (m8645c(f11, f10, i10, 4)) {
            r10 = (zM8645c ? 1 : 0) | 4;
        }
        ?? r11 = r10;
        if (m8645c(f10, f11, i10, 2)) {
            r11 = (r10 == true ? 1 : 0) | 2;
        }
        ?? r12 = r11;
        if (m8645c(f11, f10, i10, 8)) {
            r12 = (r11 == true ? 1 : 0) | 8;
        }
        if (r12 != 0) {
            int[] iArr = this.f7558i;
            iArr[i10] = (iArr[i10] | r12) == true ? 1 : 0;
            this.f7568s.mo8689f(r12, i10);
        }
    }

    /* JADX INFO: renamed from: I */
    private void m8643I(float f10, float f11, int i10) {
        m8658s(i10);
        float[] fArr = this.f7553d;
        this.f7555f[i10] = f10;
        fArr[i10] = f10;
        float[] fArr2 = this.f7554e;
        this.f7556g[i10] = f11;
        fArr2[i10] = f11;
        this.f7557h[i10] = m8660y((int) f10, (int) f11);
        this.f7560k |= 1 << i10;
    }

    /* JADX INFO: renamed from: J */
    private void m8644J(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int pointerId = motionEvent.getPointerId(i10);
            if (m8640D(pointerId)) {
                float x10 = motionEvent.getX(i10);
                float y10 = motionEvent.getY(i10);
                this.f7555f[pointerId] = x10;
                this.f7556g[pointerId] = y10;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m8645c(float f10, float f11, int i10, int i11) {
        float fAbs = Math.abs(f10);
        float fAbs2 = Math.abs(f11);
        if ((this.f7557h[i10] & i11) == i11 && (this.f7566q & i11) != 0 && (this.f7559j[i10] & i11) != i11 && (this.f7558i[i10] & i11) != i11) {
            int i12 = this.f7551b;
            if (fAbs > i12 || fAbs2 > i12) {
                if (fAbs < fAbs2 * 0.5f && this.f7568s.mo8690g(i11)) {
                    int[] iArr = this.f7559j;
                    iArr[i10] = iArr[i10] | i11;
                    return false;
                }
                if ((this.f7558i[i10] & i11) == 0 && fAbs > this.f7551b) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    private boolean m8646f(View view, float f10, float f11) {
        if (view == null) {
            return false;
        }
        boolean z10 = this.f7568s.mo8687d(view) > 0;
        boolean z11 = this.f7568s.mo8688e(view) > 0;
        if (z10 && z11) {
            float f12 = (f10 * f10) + (f11 * f11);
            int i10 = this.f7551b;
            return f12 > ((float) (i10 * i10));
        }
        if (z10) {
            return Math.abs(f10) > ((float) this.f7551b);
        }
        return z11 && Math.abs(f11) > ((float) this.f7551b);
    }

    /* JADX INFO: renamed from: g */
    private float m8647g(float f10, float f11, float f12) {
        float fAbs = Math.abs(f10);
        if (fAbs < f11) {
            return 0.0f;
        }
        if (fAbs > f12) {
            return f10 > 0.0f ? f12 : -f12;
        }
        return f10;
    }

    /* JADX INFO: renamed from: h */
    private int m8648h(int i10, int i11, int i12) {
        int iAbs = Math.abs(i10);
        if (iAbs < i11) {
            return 0;
        }
        if (iAbs > i12) {
            return i10 > 0 ? i12 : -i12;
        }
        return i10;
    }

    /* JADX INFO: renamed from: i */
    private void m8649i() {
        float[] fArr = this.f7553d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f7554e, 0.0f);
        Arrays.fill(this.f7555f, 0.0f);
        Arrays.fill(this.f7556g, 0.0f);
        Arrays.fill(this.f7557h, 0);
        Arrays.fill(this.f7558i, 0);
        Arrays.fill(this.f7559j, 0);
        this.f7560k = 0;
    }

    /* JADX INFO: renamed from: j */
    private void m8650j(int i10) {
        if (this.f7553d == null || !m8663C(i10)) {
            return;
        }
        this.f7553d[i10] = 0.0f;
        this.f7554e[i10] = 0.0f;
        this.f7555f[i10] = 0.0f;
        this.f7556g[i10] = 0.0f;
        this.f7557h[i10] = 0;
        this.f7558i[i10] = 0;
        this.f7559j[i10] = 0;
        this.f7560k = (~(1 << i10)) & this.f7560k;
    }

    /* JADX INFO: renamed from: k */
    private int m8651k(int i10, int i11, int i12) {
        if (i10 == 0) {
            return 0;
        }
        int width = this.f7571v.getWidth();
        float f10 = width / 2;
        float fM8656q = f10 + (m8656q(Math.min(1.0f, Math.abs(i10) / width)) * f10);
        int iAbs = Math.abs(i11);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fM8656q / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i10) / i12) + 1.0f) * 256.0f), 600);
    }

    /* JADX INFO: renamed from: l */
    private int m8652l(View view, int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float f12;
        float f13;
        int iM8648h = m8648h(i12, (int) this.f7563n, (int) this.f7562m);
        int iM8648h2 = m8648h(i13, (int) this.f7563n, (int) this.f7562m);
        int iAbs = Math.abs(i10);
        int iAbs2 = Math.abs(i11);
        int iAbs3 = Math.abs(iM8648h);
        int iAbs4 = Math.abs(iM8648h2);
        int i14 = iAbs3 + iAbs4;
        int i15 = iAbs + iAbs2;
        if (iM8648h != 0) {
            f10 = iAbs3;
            f11 = i14;
        } else {
            f10 = iAbs;
            f11 = i15;
        }
        float f14 = f10 / f11;
        if (iM8648h2 != 0) {
            f12 = iAbs4;
            f13 = i14;
        } else {
            f12 = iAbs2;
            f13 = i15;
        }
        return (int) ((m8651k(i10, iM8648h, this.f7568s.mo8687d(view)) * f14) + (m8651k(i11, iM8648h2, this.f7568s.mo8688e(view)) * (f12 / f13)));
    }

    /* JADX INFO: renamed from: n */
    public static C2238c m8653n(ViewGroup viewGroup, float f10, c cVar) {
        C2238c c2238cM8654o = m8654o(viewGroup, cVar);
        c2238cM8654o.f7551b = (int) (c2238cM8654o.f7551b * (1.0f / f10));
        return c2238cM8654o;
    }

    /* JADX INFO: renamed from: o */
    public static C2238c m8654o(ViewGroup viewGroup, c cVar) {
        return new C2238c(viewGroup.getContext(), viewGroup, cVar);
    }

    /* JADX INFO: renamed from: p */
    private void m8655p(float f10, float f11) {
        this.f7570u = true;
        this.f7568s.mo8695l(this.f7569t, f10, f11);
        this.f7570u = false;
        if (this.f7550a == 1) {
            m8666K(0);
        }
    }

    /* JADX INFO: renamed from: q */
    private float m8656q(float f10) {
        return (float) Math.sin((f10 - 0.5f) * 0.47123894f);
    }

    /* JADX INFO: renamed from: r */
    private void m8657r(int i10, int i11, int i12, int i13) {
        int left = this.f7569t.getLeft();
        int top = this.f7569t.getTop();
        if (i12 != 0) {
            i10 = this.f7568s.mo8684a(this.f7569t, i10, i12);
            AbstractC1618W.m6079S(this.f7569t, i10 - left);
        }
        int i14 = i10;
        if (i13 != 0) {
            i11 = this.f7568s.mo8685b(this.f7569t, i11, i13);
            AbstractC1618W.m6080T(this.f7569t, i11 - top);
        }
        int i15 = i11;
        if (i12 == 0 && i13 == 0) {
            return;
        }
        this.f7568s.mo8694k(this.f7569t, i14, i15, i14 - left, i15 - top);
    }

    /* JADX INFO: renamed from: s */
    private void m8658s(int i10) {
        float[] fArr = this.f7553d;
        if (fArr == null || fArr.length <= i10) {
            int i11 = i10 + 1;
            float[] fArr2 = new float[i11];
            float[] fArr3 = new float[i11];
            float[] fArr4 = new float[i11];
            float[] fArr5 = new float[i11];
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int[] iArr3 = new int[i11];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f7554e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f7555f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f7556g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f7557h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f7558i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f7559j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f7553d = fArr2;
            this.f7554e = fArr3;
            this.f7555f = fArr4;
            this.f7556g = fArr5;
            this.f7557h = iArr;
            this.f7558i = iArr2;
            this.f7559j = iArr3;
        }
    }

    /* JADX INFO: renamed from: u */
    private boolean m8659u(int i10, int i11, int i12, int i13) {
        int left = this.f7569t.getLeft();
        int top = this.f7569t.getTop();
        int i14 = i10 - left;
        int i15 = i11 - top;
        if (i14 == 0 && i15 == 0) {
            this.f7567r.abortAnimation();
            m8666K(0);
            return false;
        }
        this.f7567r.startScroll(left, top, i14, i15, m8652l(this.f7569t, i14, i15, i12, i13));
        m8666K(2);
        return true;
    }

    /* JADX INFO: renamed from: y */
    private int m8660y(int i10, int i11) {
        int i12 = i10 < this.f7571v.getLeft() + this.f7564o ? 1 : 0;
        if (i11 < this.f7571v.getTop() + this.f7564o) {
            i12 |= 4;
        }
        if (i10 > this.f7571v.getRight() - this.f7564o) {
            i12 |= 2;
        }
        return i11 > this.f7571v.getBottom() - this.f7564o ? i12 | 8 : i12;
    }

    /* JADX INFO: renamed from: A */
    public int m8661A() {
        return this.f7550a;
    }

    /* JADX INFO: renamed from: B */
    public boolean m8662B(int i10, int i11) {
        return m8664E(this.f7569t, i10, i11);
    }

    /* JADX INFO: renamed from: C */
    public boolean m8663C(int i10) {
        return (this.f7560k & (1 << i10)) != 0;
    }

    /* JADX INFO: renamed from: E */
    public boolean m8664E(View view, int i10, int i11) {
        return view != null && i10 >= view.getLeft() && i10 < view.getRight() && i11 >= view.getTop() && i11 < view.getBottom();
    }

    /* JADX INFO: renamed from: F */
    public void m8665F(MotionEvent motionEvent) {
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m8674a();
        }
        if (this.f7561l == null) {
            this.f7561l = VelocityTracker.obtain();
        }
        this.f7561l.addMovement(motionEvent);
        int i11 = 0;
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewM8679t = m8679t((int) x10, (int) y10);
            m8643I(x10, y10, pointerId);
            m8673R(viewM8679t, pointerId);
            int i12 = this.f7557h[pointerId];
            int i13 = this.f7566q;
            if ((i12 & i13) != 0) {
                this.f7568s.mo8691h(i12 & i13, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f7550a == 1) {
                m8641G();
            }
            m8674a();
            return;
        }
        if (actionMasked == 2) {
            if (this.f7550a == 1) {
                if (m8640D(this.f7552c)) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f7552c);
                    float x11 = motionEvent.getX(iFindPointerIndex);
                    float y11 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.f7555f;
                    int i14 = this.f7552c;
                    int i15 = (int) (x11 - fArr[i14]);
                    int i16 = (int) (y11 - this.f7556g[i14]);
                    m8657r(this.f7569t.getLeft() + i15, this.f7569t.getTop() + i16, i15, i16);
                    m8644J(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = motionEvent.getPointerCount();
            while (i11 < pointerCount) {
                int pointerId2 = motionEvent.getPointerId(i11);
                if (m8640D(pointerId2)) {
                    float x12 = motionEvent.getX(i11);
                    float y12 = motionEvent.getY(i11);
                    float f10 = x12 - this.f7553d[pointerId2];
                    float f11 = y12 - this.f7554e[pointerId2];
                    m8642H(f10, f11, pointerId2);
                    if (this.f7550a != 1) {
                        View viewM8679t2 = m8679t((int) x12, (int) y12);
                        if (m8646f(viewM8679t2, f10, f11) && m8673R(viewM8679t2, pointerId2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i11++;
            }
            m8644J(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f7550a == 1) {
                m8655p(0.0f, 0.0f);
            }
            m8674a();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x13 = motionEvent.getX(actionIndex);
            float y13 = motionEvent.getY(actionIndex);
            m8643I(x13, y13, pointerId3);
            if (this.f7550a != 0) {
                if (m8662B((int) x13, (int) y13)) {
                    m8673R(this.f7569t, pointerId3);
                    return;
                }
                return;
            } else {
                m8673R(m8679t((int) x13, (int) y13), pointerId3);
                int i17 = this.f7557h[pointerId3];
                int i18 = this.f7566q;
                if ((i17 & i18) != 0) {
                    this.f7568s.mo8691h(i17 & i18, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f7550a == 1 && pointerId4 == this.f7552c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i11 >= pointerCount2) {
                    i10 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i11);
                if (pointerId5 != this.f7552c) {
                    View viewM8679t3 = m8679t((int) motionEvent.getX(i11), (int) motionEvent.getY(i11));
                    View view = this.f7569t;
                    if (viewM8679t3 == view && m8673R(view, pointerId5)) {
                        i10 = this.f7552c;
                        break;
                    }
                }
                i11++;
            }
            if (i10 == -1) {
                m8641G();
            }
        }
        m8650j(pointerId4);
    }

    /* JADX INFO: renamed from: K */
    void m8666K(int i10) {
        this.f7571v.removeCallbacks(this.f7572w);
        if (this.f7550a != i10) {
            this.f7550a = i10;
            this.f7568s.mo8693j(i10);
            if (this.f7550a == 0) {
                this.f7569t = null;
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public void m8667L(int i10) {
        this.f7564o = i10;
    }

    /* JADX INFO: renamed from: M */
    public void m8668M(int i10) {
        this.f7566q = i10;
    }

    /* JADX INFO: renamed from: N */
    public void m8669N(float f10) {
        this.f7563n = f10;
    }

    /* JADX INFO: renamed from: O */
    public boolean m8670O(int i10, int i11) {
        if (this.f7570u) {
            return m8659u(i10, i11, (int) this.f7561l.getXVelocity(this.f7552c), (int) this.f7561l.getYVelocity(this.f7552c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:63:0x0101  */
    /* JADX INFO: renamed from: P */
    public boolean m8671P(MotionEvent motionEvent) {
        View viewM8679t;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m8674a();
        }
        if (this.f7561l == null) {
            this.f7561l = VelocityTracker.obtain();
        }
        this.f7561l.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            m8643I(x10, y10, pointerId);
            View viewM8679t2 = m8679t((int) x10, (int) y10);
            if (viewM8679t2 == this.f7569t && this.f7550a == 2) {
                m8673R(viewM8679t2, pointerId);
            }
            int i10 = this.f7557h[pointerId];
            int i11 = this.f7566q;
            if ((i10 & i11) != 0) {
                this.f7568s.mo8691h(i10 & i11, pointerId);
            }
        } else if (actionMasked == 1) {
            m8674a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                m8674a();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x11 = motionEvent.getX(actionIndex);
                float y11 = motionEvent.getY(actionIndex);
                m8643I(x11, y11, pointerId2);
                int i12 = this.f7550a;
                if (i12 == 0) {
                    int i13 = this.f7557h[pointerId2];
                    int i14 = this.f7566q;
                    if ((i13 & i14) != 0) {
                        this.f7568s.mo8691h(i13 & i14, pointerId2);
                    }
                } else if (i12 == 2 && (viewM8679t = m8679t((int) x11, (int) y11)) == this.f7569t) {
                    m8673R(viewM8679t, pointerId2);
                }
            } else if (actionMasked == 6) {
                m8650j(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.f7553d != null && this.f7554e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i15 = 0; i15 < pointerCount; i15++) {
                int pointerId3 = motionEvent.getPointerId(i15);
                if (m8640D(pointerId3)) {
                    float x12 = motionEvent.getX(i15);
                    float y12 = motionEvent.getY(i15);
                    float f10 = x12 - this.f7553d[pointerId3];
                    float f11 = y12 - this.f7554e[pointerId3];
                    View viewM8679t3 = m8679t((int) x12, (int) y12);
                    boolean z10 = viewM8679t3 != null && m8646f(viewM8679t3, f10, f11);
                    if (!z10) {
                        m8642H(f10, f11, pointerId3);
                        if (this.f7550a != 1) {
                            break;
                        }
                    } else {
                        int left = viewM8679t3.getLeft();
                        int i16 = (int) f10;
                        int iMo8684a = this.f7568s.mo8684a(viewM8679t3, left + i16, i16);
                        int top = viewM8679t3.getTop();
                        int i17 = (int) f11;
                        int iMo8685b = this.f7568s.mo8685b(viewM8679t3, top + i17, i17);
                        int iMo8687d = this.f7568s.mo8687d(viewM8679t3);
                        int iMo8688e = this.f7568s.mo8688e(viewM8679t3);
                        if ((iMo8687d == 0 || (iMo8687d > 0 && iMo8684a == left)) && (iMo8688e == 0 || (iMo8688e > 0 && iMo8685b == top))) {
                            break;
                        }
                        m8642H(f10, f11, pointerId3);
                        if (this.f7550a != 1 || (z10 && m8673R(viewM8679t3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            m8644J(motionEvent);
        }
        return this.f7550a == 1;
    }

    /* JADX INFO: renamed from: Q */
    public boolean m8672Q(View view, int i10, int i11) {
        this.f7569t = view;
        this.f7552c = -1;
        boolean zM8659u = m8659u(i10, i11, 0, 0);
        if (!zM8659u && this.f7550a == 0 && this.f7569t != null) {
            this.f7569t = null;
        }
        return zM8659u;
    }

    /* JADX INFO: renamed from: R */
    boolean m8673R(View view, int i10) {
        if (view == this.f7569t && this.f7552c == i10) {
            return true;
        }
        if (view == null || !this.f7568s.mo8696m(view, i10)) {
            return false;
        }
        this.f7552c = i10;
        m8675b(view, i10);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m8674a() {
        this.f7552c = -1;
        m8649i();
        VelocityTracker velocityTracker = this.f7561l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f7561l = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m8675b(View view, int i10) {
        if (view.getParent() == this.f7571v) {
            this.f7569t = view;
            this.f7552c = i10;
            this.f7568s.mo8692i(view, i10);
            m8666K(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f7571v + ")");
    }

    /* JADX INFO: renamed from: d */
    public boolean m8676d(int i10) {
        int length = this.f7553d.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (m8677e(i10, i11)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public boolean m8677e(int i10, int i11) {
        if (!m8663C(i11)) {
            return false;
        }
        boolean z10 = (i10 & 1) == 1;
        boolean z11 = (i10 & 2) == 2;
        float f10 = this.f7555f[i11] - this.f7553d[i11];
        float f11 = this.f7556g[i11] - this.f7554e[i11];
        if (z10 && z11) {
            float f12 = (f10 * f10) + (f11 * f11);
            int i12 = this.f7551b;
            return f12 > ((float) (i12 * i12));
        }
        if (z10) {
            return Math.abs(f10) > ((float) this.f7551b);
        }
        return z11 && Math.abs(f11) > ((float) this.f7551b);
    }

    /* JADX INFO: renamed from: m */
    public boolean m8678m(boolean z10) {
        if (this.f7550a == 2) {
            boolean zComputeScrollOffset = this.f7567r.computeScrollOffset();
            int currX = this.f7567r.getCurrX();
            int currY = this.f7567r.getCurrY();
            int left = currX - this.f7569t.getLeft();
            int top = currY - this.f7569t.getTop();
            if (left != 0) {
                AbstractC1618W.m6079S(this.f7569t, left);
            }
            if (top != 0) {
                AbstractC1618W.m6080T(this.f7569t, top);
            }
            if (left != 0 || top != 0) {
                this.f7568s.mo8694k(this.f7569t, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f7567r.getFinalX() && currY == this.f7567r.getFinalY()) {
                this.f7567r.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z10) {
                    this.f7571v.post(this.f7572w);
                } else {
                    m8666K(0);
                }
            }
        }
        return this.f7550a == 2;
    }

    /* JADX INFO: renamed from: t */
    public View m8679t(int i10, int i11) {
        for (int childCount = this.f7571v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f7571v.getChildAt(this.f7568s.m8686c(childCount));
            if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && i11 >= childAt.getTop() && i11 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    public View m8680v() {
        return this.f7569t;
    }

    /* JADX INFO: renamed from: w */
    public int m8681w() {
        return this.f7565p;
    }

    /* JADX INFO: renamed from: x */
    public int m8682x() {
        return this.f7564o;
    }

    /* JADX INFO: renamed from: z */
    public int m8683z() {
        return this.f7551b;
    }

    /* JADX INFO: renamed from: S.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class c {
        /* JADX INFO: renamed from: a */
        public abstract int mo8684a(View view, int i10, int i11);

        /* JADX INFO: renamed from: b */
        public abstract int mo8685b(View view, int i10, int i11);

        /* JADX INFO: renamed from: d */
        public int mo8687d(View view) {
            return 0;
        }

        /* JADX INFO: renamed from: e */
        public int mo8688e(View view) {
            return 0;
        }

        /* JADX INFO: renamed from: g */
        public boolean mo8690g(int i10) {
            return false;
        }

        /* JADX INFO: renamed from: j */
        public abstract void mo8693j(int i10);

        /* JADX INFO: renamed from: k */
        public abstract void mo8694k(View view, int i10, int i11, int i12, int i13);

        /* JADX INFO: renamed from: l */
        public abstract void mo8695l(View view, float f10, float f11);

        /* JADX INFO: renamed from: m */
        public abstract boolean mo8696m(View view, int i10);

        /* JADX INFO: renamed from: f */
        public void mo8689f(int i10, int i11) {
        }

        /* JADX INFO: renamed from: h */
        public void mo8691h(int i10, int i11) {
        }

        /* JADX INFO: renamed from: i */
        public void mo8692i(View view, int i10) {
        }

        /* JADX INFO: renamed from: c */
        public int m8686c(int i10) {
            return i10;
        }
    }
}
