package androidx.biometric;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.AbstractC3724F;
import androidx.lifecycle.C3758s;
import androidx.lifecycle.LiveData;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: androidx.biometric.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3462f extends AbstractC3724F {

    /* JADX INFO: renamed from: A */
    private C3758s f12871A;

    /* JADX INFO: renamed from: d */
    private Executor f12872d;

    /* JADX INFO: renamed from: e */
    private BiometricPrompt.AbstractC3453a f12873e;

    /* JADX INFO: renamed from: f */
    private BiometricPrompt.C3456d f12874f;

    /* JADX INFO: renamed from: g */
    private BiometricPrompt.C3455c f12875g;

    /* JADX INFO: renamed from: h */
    private C3457a f12876h;

    /* JADX INFO: renamed from: i */
    private C3463g f12877i;

    /* JADX INFO: renamed from: j */
    private DialogInterface.OnClickListener f12878j;

    /* JADX INFO: renamed from: k */
    private CharSequence f12879k;

    /* JADX INFO: renamed from: m */
    private boolean f12881m;

    /* JADX INFO: renamed from: n */
    private boolean f12882n;

    /* JADX INFO: renamed from: o */
    private boolean f12883o;

    /* JADX INFO: renamed from: p */
    private boolean f12884p;

    /* JADX INFO: renamed from: q */
    private boolean f12885q;

    /* JADX INFO: renamed from: r */
    private C3758s f12886r;

    /* JADX INFO: renamed from: s */
    private C3758s f12887s;

    /* JADX INFO: renamed from: t */
    private C3758s f12888t;

    /* JADX INFO: renamed from: u */
    private C3758s f12889u;

    /* JADX INFO: renamed from: v */
    private C3758s f12890v;

    /* JADX INFO: renamed from: x */
    private C3758s f12892x;

    /* JADX INFO: renamed from: z */
    private C3758s f12894z;

    /* JADX INFO: renamed from: l */
    private int f12880l = 0;

    /* JADX INFO: renamed from: w */
    private boolean f12891w = true;

    /* JADX INFO: renamed from: y */
    private int f12893y = 0;

    /* JADX INFO: renamed from: androidx.biometric.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends BiometricPrompt.AbstractC3453a {
        a() {
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b extends C3457a.d {

        /* JADX INFO: renamed from: a */
        private final WeakReference f12896a;

        b(C3462f c3462f) {
            this.f12896a = new WeakReference(c3462f);
        }

        @Override // androidx.biometric.C3457a.d
        /* JADX INFO: renamed from: a */
        void mo13869a(int i10, CharSequence charSequence) {
            if (this.f12896a.get() == null || ((C3462f) this.f12896a.get()).m13950B() || !((C3462f) this.f12896a.get()).m13999z()) {
                return;
            }
            ((C3462f) this.f12896a.get()).m13958J(new C3459c(i10, charSequence));
        }

        @Override // androidx.biometric.C3457a.d
        /* JADX INFO: renamed from: b */
        void mo13870b() {
            if (this.f12896a.get() == null || !((C3462f) this.f12896a.get()).m13999z()) {
                return;
            }
            ((C3462f) this.f12896a.get()).m13959K(true);
        }

        @Override // androidx.biometric.C3457a.d
        /* JADX INFO: renamed from: c */
        void mo13871c(CharSequence charSequence) {
            if (this.f12896a.get() != null) {
                ((C3462f) this.f12896a.get()).m13960L(charSequence);
            }
        }

        @Override // androidx.biometric.C3457a.d
        /* JADX INFO: renamed from: d */
        void mo13872d(BiometricPrompt.C3454b c3454b) {
            if (this.f12896a.get() == null || !((C3462f) this.f12896a.get()).m13999z()) {
                return;
            }
            if (c3454b.m13849a() == -1) {
                c3454b = new BiometricPrompt.C3454b(c3454b.m13850b(), ((C3462f) this.f12896a.get()).m13993t());
            }
            ((C3462f) this.f12896a.get()).m13961M(c3454b);
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.f$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c implements Executor {

        /* JADX INFO: renamed from: a */
        private final Handler f12897a = new Handler(Looper.getMainLooper());

        c() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f12897a.post(runnable);
        }
    }

    /* JADX INFO: renamed from: androidx.biometric.f$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class d implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a */
        private final WeakReference f12898a;

        d(C3462f c3462f) {
            this.f12898a = new WeakReference(c3462f);
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            if (this.f12898a.get() != null) {
                ((C3462f) this.f12898a.get()).m13975a0(true);
            }
        }
    }

    /* JADX INFO: renamed from: e0 */
    private static void m13948e0(C3758s c3758s, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            c3758s.mo16224n(obj);
        } else {
            c3758s.mo16222l(obj);
        }
    }

    /* JADX INFO: renamed from: A */
    boolean m13949A() {
        BiometricPrompt.C3456d c3456d = this.f12874f;
        return c3456d == null || c3456d.m13860f();
    }

    /* JADX INFO: renamed from: B */
    boolean m13950B() {
        return this.f12883o;
    }

    /* JADX INFO: renamed from: C */
    boolean m13951C() {
        return this.f12884p;
    }

    /* JADX INFO: renamed from: D */
    LiveData m13952D() {
        if (this.f12892x == null) {
            this.f12892x = new C3758s();
        }
        return this.f12892x;
    }

    /* JADX INFO: renamed from: E */
    boolean m13953E() {
        return this.f12891w;
    }

    /* JADX INFO: renamed from: F */
    boolean m13954F() {
        return this.f12885q;
    }

    /* JADX INFO: renamed from: G */
    LiveData m13955G() {
        if (this.f12890v == null) {
            this.f12890v = new C3758s();
        }
        return this.f12890v;
    }

    /* JADX INFO: renamed from: H */
    boolean m13956H() {
        return this.f12881m;
    }

    /* JADX INFO: renamed from: I */
    void m13957I() {
        this.f12873e = null;
    }

    /* JADX INFO: renamed from: J */
    void m13958J(C3459c c3459c) {
        if (this.f12887s == null) {
            this.f12887s = new C3758s();
        }
        m13948e0(this.f12887s, c3459c);
    }

    /* JADX INFO: renamed from: K */
    void m13959K(boolean z10) {
        if (this.f12889u == null) {
            this.f12889u = new C3758s();
        }
        m13948e0(this.f12889u, Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: L */
    void m13960L(CharSequence charSequence) {
        if (this.f12888t == null) {
            this.f12888t = new C3758s();
        }
        m13948e0(this.f12888t, charSequence);
    }

    /* JADX INFO: renamed from: M */
    void m13961M(BiometricPrompt.C3454b c3454b) {
        if (this.f12886r == null) {
            this.f12886r = new C3758s();
        }
        m13948e0(this.f12886r, c3454b);
    }

    /* JADX INFO: renamed from: N */
    void m13962N(boolean z10) {
        this.f12882n = z10;
    }

    /* JADX INFO: renamed from: O */
    void m13963O(int i10) {
        this.f12880l = i10;
    }

    /* JADX INFO: renamed from: P */
    void m13964P(BiometricPrompt.AbstractC3453a abstractC3453a) {
        this.f12873e = abstractC3453a;
    }

    /* JADX INFO: renamed from: Q */
    void m13965Q(Executor executor) {
        this.f12872d = executor;
    }

    /* JADX INFO: renamed from: R */
    void m13966R(boolean z10) {
        this.f12883o = z10;
    }

    /* JADX INFO: renamed from: S */
    void m13967S(BiometricPrompt.C3455c c3455c) {
        this.f12875g = c3455c;
    }

    /* JADX INFO: renamed from: T */
    void m13968T(boolean z10) {
        this.f12884p = z10;
    }

    /* JADX INFO: renamed from: U */
    void m13969U(boolean z10) {
        if (this.f12892x == null) {
            this.f12892x = new C3758s();
        }
        m13948e0(this.f12892x, Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: V */
    void m13970V(boolean z10) {
        this.f12891w = z10;
    }

    /* JADX INFO: renamed from: W */
    void m13971W(CharSequence charSequence) {
        if (this.f12871A == null) {
            this.f12871A = new C3758s();
        }
        m13948e0(this.f12871A, charSequence);
    }

    /* JADX INFO: renamed from: X */
    void m13972X(int i10) {
        this.f12893y = i10;
    }

    /* JADX INFO: renamed from: Y */
    void m13973Y(int i10) {
        if (this.f12894z == null) {
            this.f12894z = new C3758s();
        }
        m13948e0(this.f12894z, Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: Z */
    void m13974Z(boolean z10) {
        this.f12885q = z10;
    }

    /* JADX INFO: renamed from: a0 */
    void m13975a0(boolean z10) {
        if (this.f12890v == null) {
            this.f12890v = new C3758s();
        }
        m13948e0(this.f12890v, Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: b0 */
    void m13976b0(CharSequence charSequence) {
        this.f12879k = charSequence;
    }

    /* JADX INFO: renamed from: c0 */
    void m13977c0(BiometricPrompt.C3456d c3456d) {
        this.f12874f = c3456d;
    }

    /* JADX INFO: renamed from: d0 */
    void m13978d0(boolean z10) {
        this.f12881m = z10;
    }

    /* JADX INFO: renamed from: f */
    int m13979f() {
        BiometricPrompt.C3456d c3456d = this.f12874f;
        if (c3456d != null) {
            return AbstractC3458b.m13874b(c3456d, this.f12875g);
        }
        return 0;
    }

    /* JADX INFO: renamed from: g */
    C3457a m13980g() {
        if (this.f12876h == null) {
            this.f12876h = new C3457a(new b(this));
        }
        return this.f12876h;
    }

    /* JADX INFO: renamed from: h */
    C3758s m13981h() {
        if (this.f12887s == null) {
            this.f12887s = new C3758s();
        }
        return this.f12887s;
    }

    /* JADX INFO: renamed from: i */
    LiveData m13982i() {
        if (this.f12888t == null) {
            this.f12888t = new C3758s();
        }
        return this.f12888t;
    }

    /* JADX INFO: renamed from: j */
    LiveData m13983j() {
        if (this.f12886r == null) {
            this.f12886r = new C3758s();
        }
        return this.f12886r;
    }

    /* JADX INFO: renamed from: k */
    int m13984k() {
        return this.f12880l;
    }

    /* JADX INFO: renamed from: l */
    C3463g m13985l() {
        if (this.f12877i == null) {
            this.f12877i = new C3463g();
        }
        return this.f12877i;
    }

    /* JADX INFO: renamed from: m */
    BiometricPrompt.AbstractC3453a m13986m() {
        if (this.f12873e == null) {
            this.f12873e = new a();
        }
        return this.f12873e;
    }

    /* JADX INFO: renamed from: n */
    Executor m13987n() {
        Executor executor = this.f12872d;
        return executor != null ? executor : new c();
    }

    /* JADX INFO: renamed from: o */
    BiometricPrompt.C3455c m13988o() {
        return this.f12875g;
    }

    /* JADX INFO: renamed from: p */
    CharSequence m13989p() {
        BiometricPrompt.C3456d c3456d = this.f12874f;
        if (c3456d != null) {
            return c3456d.m13856b();
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    LiveData m13990q() {
        if (this.f12871A == null) {
            this.f12871A = new C3758s();
        }
        return this.f12871A;
    }

    /* JADX INFO: renamed from: r */
    int m13991r() {
        return this.f12893y;
    }

    /* JADX INFO: renamed from: s */
    LiveData m13992s() {
        if (this.f12894z == null) {
            this.f12894z = new C3758s();
        }
        return this.f12894z;
    }

    /* JADX INFO: renamed from: t */
    int m13993t() {
        int iM13979f = m13979f();
        return (!AbstractC3458b.m13876d(iM13979f) || AbstractC3458b.m13875c(iM13979f)) ? -1 : 2;
    }

    /* JADX INFO: renamed from: u */
    DialogInterface.OnClickListener m13994u() {
        if (this.f12878j == null) {
            this.f12878j = new d(this);
        }
        return this.f12878j;
    }

    /* JADX INFO: renamed from: v */
    CharSequence m13995v() {
        CharSequence charSequence = this.f12879k;
        if (charSequence != null) {
            return charSequence;
        }
        BiometricPrompt.C3456d c3456d = this.f12874f;
        if (c3456d != null) {
            return c3456d.m13857c();
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    CharSequence m13996w() {
        BiometricPrompt.C3456d c3456d = this.f12874f;
        if (c3456d != null) {
            return c3456d.m13858d();
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    CharSequence m13997x() {
        BiometricPrompt.C3456d c3456d = this.f12874f;
        if (c3456d != null) {
            return c3456d.m13859e();
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    LiveData m13998y() {
        if (this.f12889u == null) {
            this.f12889u = new C3758s();
        }
        return this.f12889u;
    }

    /* JADX INFO: renamed from: z */
    boolean m13999z() {
        return this.f12882n;
    }
}
