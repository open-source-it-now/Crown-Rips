package p226S9;

import java.util.Arrays;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.jvm.internal.Intrinsics;
import p190P9.AbstractC1937E0;
import p190P9.AbstractC2021r;
import p190P9.C2017p;
import p190P9.InterfaceC1931B0;
import p190P9.InterfaceC2001h0;
import p214R9.EnumC2203a;
import p238T9.AbstractC2382b;
import p238T9.AbstractC2383c;
import p238T9.AbstractC2384d;
import p238T9.InterfaceC2391k;
import p250U9.C2571E;
import p462l8.AbstractC8209n;
import p462l8.C8206k;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: S9.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2338r extends AbstractC2382b implements InterfaceC2333m, InterfaceC2322b, InterfaceC2391k {

    /* JADX INFO: renamed from: d */
    private final int f8022d;

    /* JADX INFO: renamed from: e */
    private final int f8023e;

    /* JADX INFO: renamed from: f */
    private final EnumC2203a f8024f;

    /* JADX INFO: renamed from: i */
    private Object[] f8025i;

    /* JADX INFO: renamed from: n */
    private long f8026n;

    /* JADX INFO: renamed from: o */
    private long f8027o;

    /* JADX INFO: renamed from: p */
    private int f8028p;

    /* JADX INFO: renamed from: q */
    private int f8029q;

    /* JADX INFO: renamed from: S9.r$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a implements InterfaceC2001h0 {

        /* JADX INFO: renamed from: a */
        public final C2338r f8030a;

        /* JADX INFO: renamed from: b */
        public long f8031b;

        /* JADX INFO: renamed from: c */
        public final Object f8032c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC8486c f8033d;

        public a(C2338r c2338r, long j10, Object obj, InterfaceC8486c interfaceC8486c) {
            this.f8030a = c2338r;
            this.f8031b = j10;
            this.f8032c = obj;
            this.f8033d = interfaceC8486c;
        }

        @Override // p190P9.InterfaceC2001h0
        /* JADX INFO: renamed from: a */
        public void mo7529a() {
            this.f8030a.m9167x(this);
        }
    }

    /* JADX INFO: renamed from: S9.r$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f8034a;

        static {
            int[] iArr = new int[EnumC2203a.values().length];
            try {
                iArr[EnumC2203a.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2203a.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2203a.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f8034a = iArr;
        }
    }

    /* JADX INFO: renamed from: S9.r$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f8035a;

        /* JADX INFO: renamed from: b */
        Object f8036b;

        /* JADX INFO: renamed from: c */
        Object f8037c;

        /* JADX INFO: renamed from: d */
        Object f8038d;

        /* JADX INFO: renamed from: e */
        /* synthetic */ Object f8039e;

        /* JADX INFO: renamed from: i */
        int f8041i;

        c(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f8039e = obj;
            this.f8041i |= Integer.MIN_VALUE;
            return C2338r.m9169z(C2338r.this, null, this);
        }
    }

    public C2338r(int i10, int i11, EnumC2203a enumC2203a) {
        this.f8022d = i10;
        this.f8023e = i11;
        this.f8024f = enumC2203a;
    }

    /* JADX INFO: renamed from: A */
    private final void m9138A(long j10) {
        AbstractC2384d[] abstractC2384dArr;
        if (((AbstractC2382b) this).f8187b != 0 && (abstractC2384dArr = ((AbstractC2382b) this).f8186a) != null) {
            for (AbstractC2384d abstractC2384d : abstractC2384dArr) {
                if (abstractC2384d != null) {
                    C2340t c2340t = (C2340t) abstractC2384d;
                    long j11 = c2340t.f8043a;
                    if (j11 >= 0 && j11 < j10) {
                        c2340t.f8043a = j10;
                    }
                }
            }
        }
        this.f8027o = j10;
    }

    /* JADX INFO: renamed from: D */
    private final void m9139D() {
        Object[] objArr = this.f8025i;
        Intrinsics.m34619d(objArr);
        AbstractC2339s.m9183g(objArr, m9145J(), null);
        this.f8028p--;
        long jM9145J = m9145J() + 1;
        if (this.f8026n < jM9145J) {
            this.f8026n = jM9145J;
        }
        if (this.f8027o < jM9145J) {
            m9138A(jM9145J);
        }
    }

    /* JADX INFO: renamed from: E */
    static /* synthetic */ Object m9140E(C2338r c2338r, Object obj, InterfaceC8486c interfaceC8486c) throws Throwable {
        if (c2338r.m9172P(obj)) {
            return Unit.f30640a;
        }
        Object objM9141F = c2338r.m9141F(obj, interfaceC8486c);
        return objM9141F == AbstractC8638b.m37196e() ? objM9141F : Unit.f30640a;
    }

    /* JADX INFO: renamed from: F */
    private final Object m9141F(Object obj, InterfaceC8486c interfaceC8486c) throws Throwable {
        C2338r c2338r;
        Throwable th;
        InterfaceC8486c[] interfaceC8486cArrM9143H;
        a aVar;
        C2017p c2017p = new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1);
        c2017p.m7819E();
        InterfaceC8486c[] interfaceC8486cArrM9143H2 = AbstractC2383c.f8189a;
        synchronized (this) {
            try {
                if (m9151Q(obj)) {
                    try {
                        C8208m.a aVar2 = C8208m.f31136b;
                        c2017p.resumeWith(C8208m.m35233b(Unit.f30640a));
                        interfaceC8486cArrM9143H = m9143H(interfaceC8486cArrM9143H2);
                        aVar = null;
                        c2338r = this;
                    } catch (Throwable th2) {
                        th = th2;
                        c2338r = this;
                        throw th;
                    }
                } else {
                    c2338r = this;
                    try {
                        aVar = new a(c2338r, m9145J() + ((long) m9149N()), obj, c2017p);
                        c2338r.m9142G(aVar);
                        c2338r.f8029q++;
                        if (c2338r.f8023e == 0) {
                            interfaceC8486cArrM9143H2 = c2338r.m9143H(interfaceC8486cArrM9143H2);
                        }
                        interfaceC8486cArrM9143H = interfaceC8486cArrM9143H2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
                if (aVar != null) {
                    AbstractC2021r.m7835a(c2017p, aVar);
                }
                for (InterfaceC8486c interfaceC8486c2 : interfaceC8486cArrM9143H) {
                    if (interfaceC8486c2 != null) {
                        C8208m.a aVar3 = C8208m.f31136b;
                        interfaceC8486c2.resumeWith(C8208m.m35233b(Unit.f30640a));
                    }
                }
                Object objM7829y = c2017p.m7829y();
                if (objM7829y == AbstractC8638b.m37196e()) {
                    AbstractC7999h.m34593c(interfaceC8486c);
                }
                return objM7829y == AbstractC8638b.m37196e() ? objM7829y : Unit.f30640a;
            } catch (Throwable th4) {
                th = th4;
                c2338r = this;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public final void m9142G(Object obj) {
        int iM9149N = m9149N();
        Object[] objArrM9150O = this.f8025i;
        if (objArrM9150O == null) {
            objArrM9150O = m9150O(null, 0, 2);
        } else if (iM9149N >= objArrM9150O.length) {
            objArrM9150O = m9150O(objArrM9150O, iM9149N, objArrM9150O.length * 2);
        }
        AbstractC2339s.m9183g(objArrM9150O, m9145J() + ((long) iM9149N), obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [o8.c[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX INFO: renamed from: H */
    public final InterfaceC8486c[] m9143H(InterfaceC8486c[] interfaceC8486cArr) {
        AbstractC2384d[] abstractC2384dArr;
        C2340t c2340t;
        InterfaceC8486c interfaceC8486c;
        int length = interfaceC8486cArr.length;
        if (((AbstractC2382b) this).f8187b != 0 && (abstractC2384dArr = ((AbstractC2382b) this).f8186a) != null) {
            int length2 = abstractC2384dArr.length;
            int i10 = 0;
            interfaceC8486cArr = interfaceC8486cArr;
            while (i10 < length2) {
                AbstractC2384d abstractC2384d = abstractC2384dArr[i10];
                if (abstractC2384d != null && (interfaceC8486c = (c2340t = (C2340t) abstractC2384d).f8044b) != null && m9153S(c2340t) >= 0) {
                    int length3 = interfaceC8486cArr.length;
                    interfaceC8486cArr = interfaceC8486cArr;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) interfaceC8486cArr, Math.max(2, interfaceC8486cArr.length * 2));
                        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                        interfaceC8486cArr = objArrCopyOf;
                    }
                    ((InterfaceC8486c[]) interfaceC8486cArr)[length] = interfaceC8486c;
                    c2340t.f8044b = null;
                    length++;
                }
                i10++;
                interfaceC8486cArr = interfaceC8486cArr;
            }
        }
        return (InterfaceC8486c[]) interfaceC8486cArr;
    }

    /* JADX INFO: renamed from: I */
    private final long m9144I() {
        return m9145J() + ((long) this.f8028p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public final long m9145J() {
        return Math.min(this.f8027o, this.f8026n);
    }

    /* JADX INFO: renamed from: K */
    private final Object m9146K(long j10) {
        Object[] objArr = this.f8025i;
        Intrinsics.m34619d(objArr);
        Object objM9182f = AbstractC2339s.m9182f(objArr, j10);
        return objM9182f instanceof a ? ((a) objM9182f).f8032c : objM9182f;
    }

    /* JADX INFO: renamed from: L */
    private final long m9147L() {
        return m9145J() + ((long) this.f8028p) + ((long) this.f8029q);
    }

    /* JADX INFO: renamed from: M */
    private final int m9148M() {
        return (int) ((m9145J() + ((long) this.f8028p)) - this.f8026n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public final int m9149N() {
        return this.f8028p + this.f8029q;
    }

    /* JADX INFO: renamed from: O */
    private final Object[] m9150O(Object[] objArr, int i10, int i11) {
        if (i11 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i11];
        this.f8025i = objArr2;
        if (objArr != null) {
            long jM9145J = m9145J();
            for (int i12 = 0; i12 < i10; i12++) {
                long j10 = ((long) i12) + jM9145J;
                AbstractC2339s.m9183g(objArr2, j10, AbstractC2339s.m9182f(objArr, j10));
            }
        }
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public final boolean m9151Q(Object obj) {
        if (m9315k() == 0) {
            return m9152R(obj);
        }
        if (this.f8028p >= this.f8023e && this.f8027o <= this.f8026n) {
            int i10 = b.f8034a[this.f8024f.ordinal()];
            if (i10 == 1) {
                return false;
            }
            if (i10 == 2) {
                return true;
            }
            if (i10 != 3) {
                throw new C8206k();
            }
        }
        m9142G(obj);
        int i11 = this.f8028p + 1;
        this.f8028p = i11;
        if (i11 > this.f8023e) {
            m9139D();
        }
        if (m9148M() > this.f8022d) {
            m9155U(this.f8026n + 1, this.f8027o, m9144I(), m9147L());
        }
        return true;
    }

    /* JADX INFO: renamed from: R */
    private final boolean m9152R(Object obj) {
        if (this.f8022d == 0) {
            return true;
        }
        m9142G(obj);
        int i10 = this.f8028p + 1;
        this.f8028p = i10;
        if (i10 > this.f8022d) {
            m9139D();
        }
        this.f8027o = m9145J() + ((long) this.f8028p);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public final long m9153S(C2340t c2340t) {
        long j10 = c2340t.f8043a;
        if (j10 >= m9144I() && (this.f8023e > 0 || j10 > m9145J() || this.f8029q == 0)) {
            return -1L;
        }
        return j10;
    }

    /* JADX INFO: renamed from: T */
    private final Object m9154T(C2340t c2340t) {
        Object obj;
        InterfaceC8486c[] interfaceC8486cArrM9173V = AbstractC2383c.f8189a;
        synchronized (this) {
            try {
                long jM9153S = m9153S(c2340t);
                if (jM9153S < 0) {
                    obj = AbstractC2339s.f8042a;
                } else {
                    long j10 = c2340t.f8043a;
                    Object objM9146K = m9146K(jM9153S);
                    c2340t.f8043a = jM9153S + 1;
                    interfaceC8486cArrM9173V = m9173V(j10);
                    obj = objM9146K;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (InterfaceC8486c interfaceC8486c : interfaceC8486cArrM9173V) {
            if (interfaceC8486c != null) {
                C8208m.a aVar = C8208m.f31136b;
                interfaceC8486c.resumeWith(C8208m.m35233b(Unit.f30640a));
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: U */
    private final void m9155U(long j10, long j11, long j12, long j13) {
        long jMin = Math.min(j11, j10);
        for (long jM9145J = m9145J(); jM9145J < jMin; jM9145J++) {
            Object[] objArr = this.f8025i;
            Intrinsics.m34619d(objArr);
            AbstractC2339s.m9183g(objArr, jM9145J, null);
        }
        this.f8026n = j10;
        this.f8027o = j11;
        this.f8028p = (int) (j12 - jMin);
        this.f8029q = (int) (j13 - j12);
    }

    /* JADX INFO: renamed from: w */
    private final Object m9166w(C2340t c2340t, InterfaceC8486c interfaceC8486c) {
        C2017p c2017p = new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1);
        c2017p.m7819E();
        synchronized (this) {
            try {
                if (m9153S(c2340t) < 0) {
                    c2340t.f8044b = c2017p;
                } else {
                    C8208m.a aVar = C8208m.f31136b;
                    c2017p.resumeWith(C8208m.m35233b(Unit.f30640a));
                }
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objM7829y = c2017p.m7829y();
        if (objM7829y == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM7829y == AbstractC8638b.m37196e() ? objM7829y : Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public final void m9167x(a aVar) {
        synchronized (this) {
            if (aVar.f8031b < m9145J()) {
                return;
            }
            Object[] objArr = this.f8025i;
            Intrinsics.m34619d(objArr);
            if (AbstractC2339s.m9182f(objArr, aVar.f8031b) != aVar) {
                return;
            }
            AbstractC2339s.m9183g(objArr, aVar.f8031b, AbstractC2339s.f8042a);
            m9168y();
            Unit unit = Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: y */
    private final void m9168y() {
        if (this.f8023e != 0 || this.f8029q > 1) {
            Object[] objArr = this.f8025i;
            Intrinsics.m34619d(objArr);
            while (this.f8029q > 0 && AbstractC2339s.m9182f(objArr, (m9145J() + ((long) m9149N())) - 1) == AbstractC2339s.f8042a) {
                this.f8029q--;
                AbstractC2339s.m9183g(objArr, m9145J() + ((long) m9149N()), null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009a A[Catch: all -> 0x0042, TryCatch #1 {all -> 0x0042, blocks: (B:15:0x003b, B:32:0x0092, B:34:0x009a, B:38:0x00ad, B:39:0x00b0, B:22:0x005d), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad A[Catch: all -> 0x0042, TryCatch #1 {all -> 0x0042, blocks: (B:15:0x003b, B:32:0x0092, B:34:0x009a, B:38:0x00ad, B:39:0x00b0, B:22:0x005d), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00be, code lost:
    
        if (r10 == r1) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v4, types: [S9.c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v1, types: [T9.b] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [S9.r, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [S9.c] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2, types: [T9.d] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [S9.t, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9, types: [S9.t] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00be -> B:16:0x003e). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object m9169z(C2338r c2338r, InterfaceC2323c interfaceC2323c, InterfaceC8486c interfaceC8486c) throws Throwable {
        c cVar;
        ?? r10;
        ?? r11;
        C2338r c2338r2;
        InterfaceC1931B0 interfaceC1931B0;
        InterfaceC1931B0 interfaceC1931B1;
        ?? r12;
        Object objM9154T;
        ?? r13;
        ?? r14;
        ?? r15;
        ?? r16;
        ?? r17;
        ?? r18;
        if (interfaceC8486c instanceof c) {
            cVar = (c) interfaceC8486c;
            int i10 = cVar.f8041i;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f8041i = i10 - Integer.MIN_VALUE;
            } else {
                cVar = c2338r.new c(interfaceC8486c);
            }
        } else {
            cVar = c2338r.new c(interfaceC8486c);
        }
        Object obj = cVar.f8039e;
        Object objE = AbstractC8638b.m37196e();
        int i11 = cVar.f8041i;
        try {
            try {
                if (i11 != 0) {
                    if (i11 == 1) {
                        interfaceC2323c = (C2340t) cVar.f8037c;
                        InterfaceC2323c interfaceC2323c2 = (InterfaceC2323c) cVar.f8036b;
                        C2338r c2338r3 = (C2338r) cVar.f8035a;
                        try {
                            AbstractC8209n.m35242b(obj);
                            r11 = interfaceC2323c2;
                            c2338r2 = c2338r3;
                            interfaceC2323c = interfaceC2323c;
                        } catch (Throwable th) {
                            th = th;
                            r10 = c2338r3;
                            r10.m9314j(interfaceC2323c);
                            throw th;
                        }
                    } else {
                        if (i11 == 2) {
                            interfaceC1931B1 = (InterfaceC1931B0) cVar.f8038d;
                            C2340t c2340t = (C2340t) cVar.f8037c;
                            InterfaceC2323c interfaceC2323c3 = (InterfaceC2323c) cVar.f8036b;
                            C2338r c2338r4 = (C2338r) cVar.f8035a;
                            AbstractC8209n.m35242b(obj);
                            r12 = interfaceC2323c3;
                            r10 = c2338r4;
                            interfaceC2323c = c2340t;
                            do {
                                objM9154T = r10.m9154T(interfaceC2323c);
                                if (objM9154T != AbstractC2339s.f8042a) {
                                    if (interfaceC1931B1 != null) {
                                        AbstractC1937E0.m7511h(interfaceC1931B1);
                                    }
                                    cVar.f8035a = r10;
                                    cVar.f8036b = r12;
                                    cVar.f8037c = interfaceC2323c;
                                    cVar.f8038d = interfaceC1931B1;
                                    cVar.f8041i = 3;
                                    Object objMo9105b = r12.mo9105b(objM9154T, cVar);
                                    r18 = r12;
                                    r17 = r10;
                                    r16 = interfaceC2323c;
                                } else {
                                    cVar.f8035a = r10;
                                    cVar.f8036b = r12;
                                    cVar.f8037c = interfaceC2323c;
                                    cVar.f8038d = interfaceC1931B1;
                                    cVar.f8041i = 2;
                                }
                            } while (r10.m9166w(interfaceC2323c, cVar) != objE);
                            return objE;
                        }
                        if (i11 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC1931B1 = (InterfaceC1931B0) cVar.f8038d;
                        C2340t c2340t2 = (C2340t) cVar.f8037c;
                        InterfaceC2323c interfaceC2323c4 = (InterfaceC2323c) cVar.f8036b;
                        C2338r c2338r5 = (C2338r) cVar.f8035a;
                        AbstractC8209n.m35242b(obj);
                        r18 = interfaceC2323c4;
                        r17 = c2338r5;
                        r16 = c2340t2;
                    }
                    r13 = r18;
                    interfaceC1931B0 = interfaceC1931B1;
                    r15 = r17;
                    r14 = r16;
                    r10 = r15;
                    interfaceC1931B1 = interfaceC1931B0;
                    r12 = r13;
                    interfaceC2323c = r14;
                    do {
                        objM9154T = r10.m9154T(interfaceC2323c);
                        if (objM9154T != AbstractC2339s.f8042a) {
                            if (interfaceC1931B1 != null) {
                                AbstractC1937E0.m7511h(interfaceC1931B1);
                            }
                            cVar.f8035a = r10;
                            cVar.f8036b = r12;
                            cVar.f8037c = interfaceC2323c;
                            cVar.f8038d = interfaceC1931B1;
                            cVar.f8041i = 3;
                            Object objMo9105b2 = r12.mo9105b(objM9154T, cVar);
                            r18 = r12;
                            r17 = r10;
                            r16 = interfaceC2323c;
                        } else {
                            cVar.f8035a = r10;
                            cVar.f8036b = r12;
                            cVar.f8037c = interfaceC2323c;
                            cVar.f8038d = interfaceC1931B1;
                            cVar.f8041i = 2;
                        }
                    } while (r10.m9166w(interfaceC2323c, cVar) != objE);
                    return objE;
                }
                AbstractC8209n.m35242b(obj);
                r11 = interfaceC2323c;
                interfaceC2323c = (C2340t) c2338r.m9313g();
                c2338r2 = c2338r;
                interfaceC1931B0 = (InterfaceC1931B0) cVar.getContext().get(InterfaceC1931B0.f6889j);
                r15 = c2338r2;
                r14 = interfaceC2323c;
                r13 = r11;
                r10 = r15;
                interfaceC1931B1 = interfaceC1931B0;
                r12 = r13;
                interfaceC2323c = r14;
                do {
                    objM9154T = r10.m9154T(interfaceC2323c);
                    if (objM9154T != AbstractC2339s.f8042a) {
                        if (interfaceC1931B1 != null) {
                            AbstractC1937E0.m7511h(interfaceC1931B1);
                        }
                        cVar.f8035a = r10;
                        cVar.f8036b = r12;
                        cVar.f8037c = interfaceC2323c;
                        cVar.f8038d = interfaceC1931B1;
                        cVar.f8041i = 3;
                        Object objMo9105b3 = r12.mo9105b(objM9154T, cVar);
                        r18 = r12;
                        r17 = r10;
                        r16 = interfaceC2323c;
                    } else {
                        cVar.f8035a = r10;
                        cVar.f8036b = r12;
                        cVar.f8037c = interfaceC2323c;
                        cVar.f8038d = interfaceC1931B1;
                        cVar.f8041i = 2;
                    }
                } while (r10.m9166w(interfaceC2323c, cVar) != objE);
                return objE;
            } catch (Throwable th2) {
                r10 = c2338r2;
                th = th2;
                r10.m9314j(interfaceC2323c);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p238T9.AbstractC2382b
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public C2340t mo9175h() {
        return new C2340t();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p238T9.AbstractC2382b
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public C2340t[] mo9176i(int i10) {
        return new C2340t[i10];
    }

    /* JADX INFO: renamed from: P */
    public boolean m9172P(Object obj) {
        int i10;
        boolean z10;
        InterfaceC8486c[] interfaceC8486cArrM9143H = AbstractC2383c.f8189a;
        synchronized (this) {
            if (m9151Q(obj)) {
                interfaceC8486cArrM9143H = m9143H(interfaceC8486cArrM9143H);
                z10 = true;
            } else {
                z10 = false;
            }
        }
        for (InterfaceC8486c interfaceC8486c : interfaceC8486cArrM9143H) {
            if (interfaceC8486c != null) {
                C8208m.a aVar = C8208m.f31136b;
                interfaceC8486c.resumeWith(C8208m.m35233b(Unit.f30640a));
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: V */
    public final InterfaceC8486c[] m9173V(long j10) {
        long j11;
        long j12;
        long j13;
        AbstractC2384d[] abstractC2384dArr;
        if (j10 > this.f8027o) {
            return AbstractC2383c.f8189a;
        }
        long jM9145J = m9145J();
        long j14 = ((long) this.f8028p) + jM9145J;
        if (this.f8023e == 0 && this.f8029q > 0) {
            j14++;
        }
        if (((AbstractC2382b) this).f8187b != 0 && (abstractC2384dArr = ((AbstractC2382b) this).f8186a) != null) {
            for (AbstractC2384d abstractC2384d : abstractC2384dArr) {
                if (abstractC2384d != null) {
                    long j15 = ((C2340t) abstractC2384d).f8043a;
                    if (j15 >= 0 && j15 < j14) {
                        j14 = j15;
                    }
                }
            }
        }
        if (j14 <= this.f8027o) {
            return AbstractC2383c.f8189a;
        }
        long jM9144I = m9144I();
        int iMin = m9315k() > 0 ? Math.min(this.f8029q, this.f8023e - ((int) (jM9144I - j14))) : this.f8029q;
        InterfaceC8486c[] interfaceC8486cArr = AbstractC2383c.f8189a;
        long j16 = ((long) this.f8029q) + jM9144I;
        if (iMin > 0) {
            interfaceC8486cArr = new InterfaceC8486c[iMin];
            Object[] objArr = this.f8025i;
            Intrinsics.m34619d(objArr);
            j13 = 1;
            long j17 = jM9144I;
            int i10 = 0;
            while (true) {
                if (jM9144I >= j16) {
                    j11 = jM9145J;
                    j12 = j14;
                    jM9144I = j17;
                    break;
                }
                Object objM9182f = AbstractC2339s.m9182f(objArr, jM9144I);
                j11 = jM9145J;
                C2571E c2571e = AbstractC2339s.f8042a;
                if (objM9182f != c2571e) {
                    Intrinsics.m34620e(objM9182f, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    a aVar = (a) objM9182f;
                    int i11 = i10 + 1;
                    j12 = j14;
                    interfaceC8486cArr[i10] = aVar.f8033d;
                    AbstractC2339s.m9183g(objArr, jM9144I, c2571e);
                    AbstractC2339s.m9183g(objArr, j17, aVar.f8032c);
                    long j18 = j17 + 1;
                    if (i11 >= iMin) {
                        jM9144I = j18;
                        break;
                    }
                    i10 = i11;
                    j17 = j18;
                } else {
                    j12 = j14;
                }
                jM9144I++;
                jM9145J = j11;
                j14 = j12;
            }
        } else {
            j11 = jM9145J;
            j12 = j14;
            j13 = 1;
        }
        InterfaceC8486c[] interfaceC8486cArr2 = interfaceC8486cArr;
        int i12 = (int) (jM9144I - j11);
        long j19 = m9315k() == 0 ? jM9144I : j12;
        long jMax = Math.max(this.f8026n, jM9144I - ((long) Math.min(this.f8022d, i12)));
        if (this.f8023e == 0 && jMax < j16) {
            Object[] objArr2 = this.f8025i;
            Intrinsics.m34619d(objArr2);
            if (Intrinsics.m34617b(AbstractC2339s.m9182f(objArr2, jMax), AbstractC2339s.f8042a)) {
                jM9144I += j13;
                jMax += j13;
            }
        }
        m9155U(jMax, j19, jM9144I, j16);
        m9168y();
        return !(interfaceC8486cArr2.length == 0) ? m9143H(interfaceC8486cArr2) : interfaceC8486cArr2;
    }

    /* JADX INFO: renamed from: W */
    public final long m9174W() {
        long j10 = this.f8026n;
        if (j10 < this.f8027o) {
            this.f8027o = j10;
        }
        return j10;
    }

    @Override // p226S9.InterfaceC2337q, p226S9.InterfaceC2322b
    /* JADX INFO: renamed from: a */
    public Object mo9103a(InterfaceC2323c interfaceC2323c, InterfaceC8486c interfaceC8486c) {
        return m9169z(this, interfaceC2323c, interfaceC8486c);
    }

    @Override // p226S9.InterfaceC2333m, p226S9.InterfaceC2323c
    /* JADX INFO: renamed from: b */
    public Object mo9105b(Object obj, InterfaceC8486c interfaceC8486c) {
        return m9140E(this, obj, interfaceC8486c);
    }

    @Override // p238T9.InterfaceC2391k
    /* JADX INFO: renamed from: d */
    public InterfaceC2322b mo9137d(CoroutineContext coroutineContext, int i10, EnumC2203a enumC2203a) {
        return AbstractC2339s.m9181e(this, coroutineContext, i10, enumC2203a);
    }
}
