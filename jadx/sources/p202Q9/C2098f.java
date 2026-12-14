package p202Q9;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p190P9.AbstractC1937E0;
import p190P9.C1957O0;
import p190P9.C1995f0;
import p190P9.InterfaceC1975Y;
import p190P9.InterfaceC2001h0;
import p190P9.InterfaceC2013n;

/* JADX INFO: renamed from: Q9.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2098f extends AbstractC2099g implements InterfaceC1975Y {

    /* JADX INFO: renamed from: c */
    private final Handler f7232c;

    /* JADX INFO: renamed from: d */
    private final String f7233d;

    /* JADX INFO: renamed from: e */
    private final boolean f7234e;

    /* JADX INFO: renamed from: f */
    private final C2098f f7235f;

    private C2098f(Handler handler, String str, boolean z10) {
        super(null);
        this.f7232c = handler;
        this.f7233d = str;
        this.f7234e = z10;
        this.f7235f = z10 ? this : new C2098f(handler, str, true);
    }

    /* JADX INFO: renamed from: I1 */
    private final void m8109I1(CoroutineContext coroutineContext, Runnable runnable) {
        AbstractC1937E0.m7506c(coroutineContext, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        C1995f0.m7739b().mo7640C0(coroutineContext, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K1 */
    public static final void m8110K1(C2098f c2098f, Runnable runnable) {
        c2098f.f7232c.removeCallbacks(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L1 */
    public static final void m8111L1(InterfaceC2013n interfaceC2013n, C2098f c2098f) {
        interfaceC2013n.mo7791e(c2098f, Unit.f30640a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M1 */
    public static final Unit m8112M1(C2098f c2098f, Runnable runnable, Throwable th) {
        c2098f.f7232c.removeCallbacks(runnable);
        return Unit.f30640a;
    }

    @Override // p190P9.AbstractC1948K
    /* JADX INFO: renamed from: C0 */
    public void mo7640C0(CoroutineContext coroutineContext, Runnable runnable) {
        if (this.f7232c.post(runnable)) {
            return;
        }
        m8109I1(coroutineContext, runnable);
    }

    @Override // p190P9.InterfaceC1975Y
    /* JADX INFO: renamed from: F */
    public void mo7686F(long j10, final InterfaceC2013n interfaceC2013n) {
        final Runnable runnable = new Runnable() { // from class: Q9.d
            @Override // java.lang.Runnable
            public final void run() {
                C2098f.m8111L1(interfaceC2013n, this);
            }
        };
        if (this.f7232c.postDelayed(runnable, AbstractC8056f.m34713h(j10, 4611686018427387903L))) {
            interfaceC2013n.mo7792f(new Function1() { // from class: Q9.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C2098f.m8112M1(this.f7230a, runnable, (Throwable) obj);
                }
            });
        } else {
            m8109I1(interfaceC2013n.getContext(), runnable);
        }
    }

    @Override // p190P9.AbstractC1951L0
    /* JADX INFO: renamed from: J1, reason: merged with bridge method [inline-methods] */
    public C2098f mo7648k1() {
        return this.f7235f;
    }

    @Override // p190P9.AbstractC1948K
    /* JADX INFO: renamed from: Y0 */
    public boolean mo7641Y0(CoroutineContext coroutineContext) {
        return (this.f7234e && Intrinsics.m34617b(Looper.myLooper(), this.f7232c.getLooper())) ? false : true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2098f)) {
            return false;
        }
        C2098f c2098f = (C2098f) obj;
        return c2098f.f7232c == this.f7232c && c2098f.f7234e == this.f7234e;
    }

    public int hashCode() {
        return (this.f7234e ? 1231 : 1237) ^ System.identityHashCode(this.f7232c);
    }

    @Override // p190P9.InterfaceC1975Y
    /* JADX INFO: renamed from: i */
    public InterfaceC2001h0 mo7676i(long j10, final Runnable runnable, CoroutineContext coroutineContext) {
        if (this.f7232c.postDelayed(runnable, AbstractC8056f.m34713h(j10, 4611686018427387903L))) {
            return new InterfaceC2001h0() { // from class: Q9.c
                @Override // p190P9.InterfaceC2001h0
                /* JADX INFO: renamed from: a */
                public final void mo7529a() {
                    C2098f.m8110K1(this.f7226a, runnable);
                }
            };
        }
        m8109I1(coroutineContext, runnable);
        return C1957O0.f6934a;
    }

    @Override // p190P9.AbstractC1948K
    public String toString() {
        String strM7649m1 = m7649m1();
        if (strM7649m1 == null) {
            strM7649m1 = this.f7233d;
            if (strM7649m1 == null) {
                strM7649m1 = this.f7232c.toString();
            }
            if (this.f7234e) {
                return strM7649m1 + ".immediate";
            }
        }
        return strM7649m1;
    }

    public /* synthetic */ C2098f(Handler handler, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(handler, (i10 & 2) != 0 ? null : str);
    }

    public C2098f(Handler handler, String str) {
        this(handler, str, false);
    }
}
