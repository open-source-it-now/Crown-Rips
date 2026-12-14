package io.sentry.android.core;

import io.sentry.AbstractC7487l;
import io.sentry.AbstractC7523o2;
import io.sentry.C7406d1;
import io.sentry.C7420f1;
import io.sentry.C7524o3;
import io.sentry.InterfaceC7020V;
import io.sentry.InterfaceC7411e0;
import io.sentry.InterfaceC7435h0;
import io.sentry.InterfaceC7477j0;
import io.sentry.android.core.internal.util.C7175E;
import io.sentry.util.C7678a;
import java.util.Comparator;
import java.util.Date;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.android.core.X0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7112X0 implements InterfaceC7020V, C7175E.b {

    /* JADX INFO: renamed from: h */
    private static final long f28069h = TimeUnit.SECONDS.toNanos(1);

    /* JADX INFO: renamed from: i */
    private static final C7524o3 f28070i = new C7524o3(new Date(0), 0);

    /* JADX INFO: renamed from: a */
    private final boolean f28071a;

    /* JADX INFO: renamed from: c */
    private final C7175E f28073c;

    /* JADX INFO: renamed from: d */
    private volatile String f28074d;

    /* JADX INFO: renamed from: b */
    protected final C7678a f28072b = new C7678a();

    /* JADX INFO: renamed from: e */
    private final SortedSet f28075e = new TreeSet(new Comparator() { // from class: io.sentry.android.core.W0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C7112X0.m31055f((InterfaceC7435h0) obj, (InterfaceC7435h0) obj2);
        }
    });

    /* JADX INFO: renamed from: f */
    private final ConcurrentSkipListSet f28076f = new ConcurrentSkipListSet();

    /* JADX INFO: renamed from: g */
    private long f28077g = 16666666;

    /* JADX INFO: renamed from: io.sentry.android.core.X0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a implements Comparable {

        /* JADX INFO: renamed from: a */
        private final long f28078a;

        /* JADX INFO: renamed from: b */
        private final long f28079b;

        /* JADX INFO: renamed from: c */
        private final long f28080c;

        /* JADX INFO: renamed from: d */
        private final long f28081d;

        /* JADX INFO: renamed from: e */
        private final boolean f28082e;

        /* JADX INFO: renamed from: f */
        private final boolean f28083f;

        /* JADX INFO: renamed from: i */
        private final long f28084i;

        a(long j10) {
            this(j10, j10, 0L, 0L, false, false, 0L);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return Long.compare(this.f28079b, aVar.f28079b);
        }

        a(long j10, long j11, long j12, long j13, boolean z10, boolean z11, long j14) {
            this.f28078a = j10;
            this.f28079b = j11;
            this.f28080c = j12;
            this.f28081d = j13;
            this.f28082e = z10;
            this.f28083f = z11;
            this.f28084i = j14;
        }
    }

    public C7112X0(SentryAndroidOptions sentryAndroidOptions, C7175E c7175e) {
        this.f28073c = c7175e;
        this.f28071a = sentryAndroidOptions.isEnablePerformanceV2() && sentryAndroidOptions.isEnableFramesTracking();
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ int m31055f(InterfaceC7435h0 interfaceC7435h0, InterfaceC7435h0 interfaceC7435h1) {
        if (interfaceC7435h0 == interfaceC7435h1) {
            return 0;
        }
        int iCompareTo = interfaceC7435h0.mo30523t().compareTo(interfaceC7435h1.mo30523t());
        return iCompareTo != 0 ? iCompareTo : interfaceC7435h0.mo30519p().m30649m().toString().compareTo(interfaceC7435h1.mo30519p().m30649m().toString());
    }

    /* JADX INFO: renamed from: g */
    private static int m31056g(C7106U0 c7106u0, long j10, long j11, long j12) {
        long jMax = Math.max(0L, j11 - j12);
        if (!C7175E.m31253j(jMax, j10)) {
            return 0;
        }
        c7106u0.m31038a(jMax, Math.max(0L, jMax - j10), true, C7175E.m31252i(jMax));
        return 1;
    }

    /* JADX INFO: renamed from: h */
    private void m31057h(InterfaceC7435h0 interfaceC7435h0) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28072b.m33360a();
        try {
            if (!this.f28075e.remove(interfaceC7435h0)) {
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                    return;
                }
                return;
            }
            AbstractC7523o2 abstractC7523o2Mo30520q = interfaceC7435h0.mo30520q();
            if (abstractC7523o2Mo30520q == null) {
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                    return;
                }
                return;
            }
            long jM31059j = m31059j(interfaceC7435h0.mo30523t());
            long jM31059j2 = m31059j(abstractC7523o2Mo30520q);
            long j10 = jM31059j2 - jM31059j;
            long j11 = 0;
            if (j10 <= 0) {
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                    return;
                }
                return;
            }
            C7106U0 c7106u0 = new C7106U0();
            long j12 = this.f28077g;
            if (!this.f28076f.isEmpty()) {
                for (a aVar : this.f28076f.tailSet(new a(jM31059j))) {
                    if (aVar.f28078a > jM31059j2) {
                        break;
                    }
                    if (aVar.f28078a >= jM31059j && aVar.f28079b <= jM31059j2) {
                        c7106u0.m31038a(aVar.f28080c, aVar.f28081d, aVar.f28082e, aVar.f28083f);
                    } else if ((jM31059j > aVar.f28078a && jM31059j < aVar.f28079b) || (jM31059j2 > aVar.f28078a && jM31059j2 < aVar.f28079b)) {
                        long jMin = Math.min(aVar.f28081d - Math.max(j11, Math.max(j11, jM31059j - aVar.f28078a) - aVar.f28084i), j10);
                        long jMin2 = Math.min(jM31059j2, aVar.f28079b) - Math.max(jM31059j, aVar.f28078a);
                        c7106u0.m31038a(jMin2, jMin, C7175E.m31253j(jMin2, aVar.f28084i), C7175E.m31252i(jMin2));
                    }
                    j12 = aVar.f28084i;
                    j11 = 0;
                }
            }
            long j13 = j12;
            int iM31043f = c7106u0.m31043f();
            long jM31257h = this.f28073c.m31257h();
            if (jM31257h != -1) {
                iM31043f = iM31043f + m31056g(c7106u0, j13, jM31059j2, jM31257h) + m31058i(c7106u0, j13, j10);
            }
            double dM31042e = (c7106u0.m31042e() + c7106u0.m31040c()) / 1.0E9d;
            interfaceC7435h0.mo30506c("frames.total", Integer.valueOf(iM31043f));
            interfaceC7435h0.mo30506c("frames.slow", Integer.valueOf(c7106u0.m31041d()));
            interfaceC7435h0.mo30506c("frames.frozen", Integer.valueOf(c7106u0.m31039b()));
            interfaceC7435h0.mo30506c("frames.delay", Double.valueOf(dM31042e));
            if (interfaceC7435h0 instanceof InterfaceC7477j0) {
                interfaceC7435h0.mo30521r("frames_total", Integer.valueOf(iM31043f));
                interfaceC7435h0.mo30521r("frames_slow", Integer.valueOf(c7106u0.m31041d()));
                interfaceC7435h0.mo30521r("frames_frozen", Integer.valueOf(c7106u0.m31039b()));
                interfaceC7435h0.mo30521r("frames_delay", Double.valueOf(dM31042e));
            }
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a == null) {
                throw th;
            }
            try {
                interfaceC7411e0M33360a.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private static int m31058i(C7106U0 c7106u0, long j10, long j11) {
        long jM31044g = j11 - c7106u0.m31044g();
        if (jM31044g > 0) {
            return (int) Math.ceil(jM31044g / j10);
        }
        return 0;
    }

    /* JADX INFO: renamed from: j */
    private static long m31059j(AbstractC7523o2 abstractC7523o2) {
        if (abstractC7523o2 instanceof C7524o3) {
            return abstractC7523o2.mo32505b(f28070i);
        }
        return System.nanoTime() - (AbstractC7487l.m32412i(System.currentTimeMillis()) - abstractC7523o2.mo31898f());
    }

    @Override // io.sentry.InterfaceC7020V
    /* JADX INFO: renamed from: a */
    public void mo30746a(InterfaceC7435h0 interfaceC7435h0) {
        if (!this.f28071a || (interfaceC7435h0 instanceof C7406d1) || (interfaceC7435h0 instanceof C7420f1)) {
            return;
        }
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28072b.m33360a();
        try {
            if (!this.f28075e.contains(interfaceC7435h0)) {
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                    return;
                }
                return;
            }
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            m31057h(interfaceC7435h0);
            InterfaceC7411e0 interfaceC7411e0M33360a2 = this.f28072b.m33360a();
            try {
                if (this.f28075e.isEmpty()) {
                    clear();
                } else {
                    this.f28076f.headSet(new a(m31059j(((InterfaceC7435h0) this.f28075e.first()).mo30523t()))).clear();
                }
                if (interfaceC7411e0M33360a2 != null) {
                    interfaceC7411e0M33360a2.close();
                }
            } catch (Throwable th) {
                if (interfaceC7411e0M33360a2 != null) {
                    try {
                        interfaceC7411e0M33360a2.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    @Override // io.sentry.InterfaceC7020V
    /* JADX INFO: renamed from: b */
    public void mo30747b(InterfaceC7435h0 interfaceC7435h0) {
        if (!this.f28071a || (interfaceC7435h0 instanceof C7406d1) || (interfaceC7435h0 instanceof C7420f1)) {
            return;
        }
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28072b.m33360a();
        try {
            this.f28075e.add(interfaceC7435h0);
            if (this.f28074d == null) {
                this.f28074d = this.f28073c.m31258l(this);
            }
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC7020V
    public void clear() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28072b.m33360a();
        try {
            if (this.f28074d != null) {
                this.f28073c.m31259m(this.f28074d);
                this.f28074d = null;
            }
            this.f28076f.clear();
            this.f28075e.clear();
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // io.sentry.android.core.internal.util.C7175E.b
    /* JADX INFO: renamed from: d */
    public void mo30987d(long j10, long j11, long j12, long j13, boolean z10, boolean z11, float f10) {
        if (this.f28076f.size() > 3600) {
            return;
        }
        long j14 = (long) (f28069h / ((double) f10));
        this.f28077g = j14;
        if (z10 || z11) {
            this.f28076f.add(new a(j10, j11, j12, j13, z10, z11, j14));
        }
    }
}
