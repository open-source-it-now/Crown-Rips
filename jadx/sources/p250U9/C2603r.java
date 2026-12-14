package p250U9;

import androidx.concurrent.futures.AbstractC3507b;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: U9.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2603r {

    /* JADX INFO: renamed from: e */
    public static final a f9190e = new a(null);

    /* JADX INFO: renamed from: f */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f9191f = AtomicReferenceFieldUpdater.newUpdater(C2603r.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: g */
    private static final /* synthetic */ AtomicLongFieldUpdater f9192g = AtomicLongFieldUpdater.newUpdater(C2603r.class, "_state$volatile");

    /* JADX INFO: renamed from: h */
    public static final C2571E f9193h = new C2571E("REMOVE_FROZEN");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* JADX INFO: renamed from: a */
    private final int f9194a;

    /* JADX INFO: renamed from: b */
    private final boolean f9195b;

    /* JADX INFO: renamed from: c */
    private final int f9196c;

    /* JADX INFO: renamed from: d */
    private final /* synthetic */ AtomicReferenceArray f9197d;

    /* JADX INFO: renamed from: U9.r$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final int m10126a(long j10) {
            return (j10 & 2305843009213693952L) != 0 ? 2 : 1;
        }

        /* JADX INFO: renamed from: b */
        public final long m10127b(long j10, int i10) {
            return m10129d(j10, 1073741823L) | ((long) i10);
        }

        /* JADX INFO: renamed from: c */
        public final long m10128c(long j10, int i10) {
            return m10129d(j10, 1152921503533105152L) | (((long) i10) << 30);
        }

        /* JADX INFO: renamed from: d */
        public final long m10129d(long j10, long j11) {
            return j10 & (~j11);
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: U9.r$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f9198a;

        public b(int i10) {
            this.f9198a = i10;
        }
    }

    public C2603r(int i10, boolean z10) {
        this.f9194a = i10;
        this.f9195b = z10;
        int i11 = i10 - 1;
        this.f9196c = i11;
        this.f9197d = new AtomicReferenceArray(i10);
        if (i11 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i10 & i11) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* JADX INFO: renamed from: b */
    private final C2603r m10112b(long j10) {
        C2603r c2603r = new C2603r(this.f9194a * 2, this.f9195b);
        int i10 = (int) (1073741823 & j10);
        int i11 = (int) ((1152921503533105152L & j10) >> 30);
        while (true) {
            int i12 = this.f9196c;
            if ((i10 & i12) == (i12 & i11)) {
                f9192g.set(c2603r, f9190e.m10129d(j10, 1152921504606846976L));
                return c2603r;
            }
            Object bVar = m10115f().get(this.f9196c & i10);
            if (bVar == null) {
                bVar = new b(i10);
            }
            c2603r.m10115f().set(c2603r.f9196c & i10, bVar);
            i10++;
        }
    }

    /* JADX INFO: renamed from: c */
    private final C2603r m10113c(long j10) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9191f;
        while (true) {
            C2603r c2603r = (C2603r) atomicReferenceFieldUpdater.get(this);
            if (c2603r != null) {
                return c2603r;
            }
            AbstractC3507b.m14233a(f9191f, this, null, m10112b(j10));
        }
    }

    /* JADX INFO: renamed from: e */
    private final C2603r m10114e(int i10, Object obj) {
        Object obj2 = m10115f().get(this.f9196c & i10);
        if (!(obj2 instanceof b) || ((b) obj2).f9198a != i10) {
            return null;
        }
        m10115f().set(i10 & this.f9196c, obj);
        return this;
    }

    /* JADX INFO: renamed from: f */
    private final /* synthetic */ AtomicReferenceArray m10115f() {
        return this.f9197d;
    }

    /* JADX INFO: renamed from: k */
    private final long m10118k() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f9192g;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 1152921504606846976L) != 0) {
                return j10;
            }
            long j11 = 1152921504606846976L | j10;
            C2603r c2603r = this;
            if (atomicLongFieldUpdater.compareAndSet(c2603r, j10, j11)) {
                return j11;
            }
            this = c2603r;
        }
    }

    /* JADX INFO: renamed from: n */
    private final C2603r m10119n(int i10, int i11) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f9192g;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            int i12 = (int) (1073741823 & j10);
            if ((1152921504606846976L & j10) != 0) {
                return this.m10124l();
            }
            C2603r c2603r = this;
            if (f9192g.compareAndSet(c2603r, j10, f9190e.m10127b(j10, i11))) {
                c2603r.m10115f().set(c2603r.f9196c & i12, null);
                return null;
            }
            this = c2603r;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m10120a(Object obj) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f9192g;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j10) != 0) {
                return f9190e.m10126a(j10);
            }
            int i10 = (int) (1073741823 & j10);
            int i11 = (int) ((1152921503533105152L & j10) >> 30);
            int i12 = this.f9196c;
            if (((i11 + 2) & i12) == (i10 & i12)) {
                return 1;
            }
            if (this.f9195b || this.m10115f().get(i11 & i12) == null) {
                C2603r c2603r = this;
                if (f9192g.compareAndSet(c2603r, j10, f9190e.m10128c(j10, (i11 + 1) & 1073741823))) {
                    c2603r.m10115f().set(i11 & i12, obj);
                    C2603r c2603rM10114e = c2603r;
                    while ((f9192g.get(c2603rM10114e) & 1152921504606846976L) != 0 && (c2603rM10114e = c2603rM10114e.m10124l().m10114e(i11, obj)) != null) {
                    }
                    return 0;
                }
                this = c2603r;
            } else {
                int i13 = this.f9194a;
                if (i13 < 1024 || ((i11 - i10) & 1073741823) > (i13 >> 1)) {
                    return 1;
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m10121d() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f9192g;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j10) != 0) {
                return false;
            }
            C2603r c2603r = this;
            if (atomicLongFieldUpdater.compareAndSet(c2603r, j10, 2305843009213693952L | j10)) {
                return true;
            }
            this = c2603r;
        }
    }

    /* JADX INFO: renamed from: g */
    public final int m10122g() {
        long j10 = f9192g.get(this);
        return 1073741823 & (((int) ((j10 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j10)));
    }

    /* JADX INFO: renamed from: j */
    public final boolean m10123j() {
        long j10 = f9192g.get(this);
        return ((int) (1073741823 & j10)) == ((int) ((j10 & 1152921503533105152L) >> 30));
    }

    /* JADX INFO: renamed from: l */
    public final C2603r m10124l() {
        return m10113c(m10118k());
    }

    /* JADX INFO: renamed from: m */
    public final Object m10125m() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f9192g;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if ((1152921504606846976L & j10) != 0) {
                return f9193h;
            }
            int i10 = (int) (1073741823 & j10);
            int i11 = this.f9196c;
            if ((((int) ((1152921503533105152L & j10) >> 30)) & i11) == (i11 & i10)) {
                return null;
            }
            Object obj = this.m10115f().get(this.f9196c & i10);
            if (obj == null) {
                if (this.f9195b) {
                    return null;
                }
            } else {
                if (obj instanceof b) {
                    return null;
                }
                int i12 = (i10 + 1) & 1073741823;
                C2603r c2603r = this;
                if (f9192g.compareAndSet(c2603r, j10, f9190e.m10127b(j10, i12))) {
                    c2603r.m10115f().set(c2603r.f9196c & i10, null);
                    return obj;
                }
                if (c2603r.f9195b) {
                    C2603r c2603rM10119n = c2603r;
                    do {
                        c2603rM10119n = c2603rM10119n.m10119n(i10, i12);
                    } while (c2603rM10119n != null);
                    return obj;
                }
                this = c2603r;
            }
        }
    }
}
