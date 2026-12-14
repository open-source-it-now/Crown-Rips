package io.sentry;

import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7678a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: io.sentry.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7513n implements InterfaceC7458i {

    /* JADX INFO: renamed from: f */
    private final boolean f29284f;

    /* JADX INFO: renamed from: g */
    private final C7725w3 f29285g;

    /* JADX INFO: renamed from: a */
    private final C7678a f29279a = new C7678a();

    /* JADX INFO: renamed from: b */
    private volatile Timer f29280b = null;

    /* JADX INFO: renamed from: c */
    private final Map f29281c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: h */
    private final AtomicBoolean f29286h = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i */
    private long f29287i = 0;

    /* JADX INFO: renamed from: d */
    private final List f29282d = new ArrayList();

    /* JADX INFO: renamed from: e */
    private final List f29283e = new ArrayList();

    /* JADX INFO: renamed from: io.sentry.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Iterator it = C7513n.this.f29282d.iterator();
            while (it.hasNext()) {
                ((InterfaceC7025W) it.next()).mo30782e();
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.n$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends TimerTask {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ List f29289a;

        b(List list) {
            this.f29289a = list;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - C7513n.this.f29287i <= 10) {
                return;
            }
            this.f29289a.clear();
            C7513n.this.f29287i = jCurrentTimeMillis;
            C7528p1 c7528p1 = new C7528p1(C7513n.this.f29285g.getDateProvider().now().mo31898f());
            Iterator it = C7513n.this.f29282d.iterator();
            while (it.hasNext()) {
                ((InterfaceC7025W) it.next()).mo30781c(c7528p1);
            }
            for (c cVar : C7513n.this.f29281c.values()) {
                if (cVar.m32478c(c7528p1) && cVar.f29292b != null) {
                    this.f29289a.add(cVar.f29292b);
                }
            }
            Iterator it2 = this.f29289a.iterator();
            while (it2.hasNext()) {
                C7513n.this.mo30457e((InterfaceC7477j0) it2.next());
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.n$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class c {

        /* JADX INFO: renamed from: a */
        private final List f29291a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC7477j0 f29292b;

        /* JADX INFO: renamed from: c */
        private final long f29293c;

        /* synthetic */ c(C7513n c7513n, InterfaceC7477j0 interfaceC7477j0, a aVar) {
            this(interfaceC7477j0);
        }

        /* JADX INFO: renamed from: c */
        boolean m32478c(C7528p1 c7528p1) {
            this.f29291a.add(c7528p1);
            return this.f29292b != null && C7513n.this.f29285g.getDateProvider().now().mo31898f() > this.f29293c + TimeUnit.MILLISECONDS.toNanos(30000L);
        }

        private c(InterfaceC7477j0 interfaceC7477j0) {
            this.f29291a = new ArrayList();
            this.f29292b = interfaceC7477j0;
            this.f29293c = C7513n.this.f29285g.getDateProvider().now().mo31898f();
        }
    }

    public C7513n(C7725w3 c7725w3) {
        boolean z10 = false;
        this.f29285g = (C7725w3) AbstractC7706w.m33458c(c7725w3, "The options object is required.");
        for (InterfaceC7014U interfaceC7014U : c7725w3.getPerformanceCollectors()) {
            if (interfaceC7014U instanceof InterfaceC7025W) {
                this.f29282d.add((InterfaceC7025W) interfaceC7014U);
            }
            if (interfaceC7014U instanceof InterfaceC7020V) {
                this.f29283e.add((InterfaceC7020V) interfaceC7014U);
            }
        }
        if (this.f29282d.isEmpty() && this.f29283e.isEmpty()) {
            z10 = true;
        }
        this.f29284f = z10;
    }

    @Override // io.sentry.InterfaceC7458i
    /* JADX INFO: renamed from: a */
    public void mo30453a(InterfaceC7435h0 interfaceC7435h0) {
        Iterator it = this.f29283e.iterator();
        while (it.hasNext()) {
            ((InterfaceC7020V) it.next()).mo30746a(interfaceC7435h0);
        }
    }

    @Override // io.sentry.InterfaceC7458i
    /* JADX INFO: renamed from: b */
    public void mo30454b(InterfaceC7435h0 interfaceC7435h0) {
        Iterator it = this.f29283e.iterator();
        while (it.hasNext()) {
            ((InterfaceC7020V) it.next()).mo30747b(interfaceC7435h0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.sentry.InterfaceC7458i
    /* JADX INFO: renamed from: c */
    public void mo30455c(String str) {
        if (this.f29284f) {
            this.f29285g.getLogger().mo30530c(EnumC7422f3.INFO, "No collector found. Performance stats will not be captured during transactions.", new Object[0]);
            return;
        }
        if (!this.f29281c.containsKey(str)) {
            this.f29281c.put(str, new c(this, null, 0 == true ? 1 : 0));
        }
        if (this.f29286h.getAndSet(true)) {
            return;
        }
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f29279a.m33360a();
        try {
            if (this.f29280b == null) {
                this.f29280b = new Timer(true);
            }
            this.f29280b.schedule(new a(), 0L);
            this.f29280b.scheduleAtFixedRate(new b(new ArrayList()), 100L, 100L);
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

    @Override // io.sentry.InterfaceC7458i
    public void close() {
        this.f29285g.getLogger().mo30530c(EnumC7422f3.DEBUG, "stop collecting all performance info for transactions", new Object[0]);
        this.f29281c.clear();
        Iterator it = this.f29283e.iterator();
        while (it.hasNext()) {
            ((InterfaceC7020V) it.next()).clear();
        }
        if (this.f29286h.getAndSet(false)) {
            InterfaceC7411e0 interfaceC7411e0M33360a = this.f29279a.m33360a();
            try {
                if (this.f29280b != null) {
                    this.f29280b.cancel();
                    this.f29280b = null;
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
    }

    @Override // io.sentry.InterfaceC7458i
    /* JADX INFO: renamed from: d */
    public List mo30456d(String str) {
        c cVar = (c) this.f29281c.remove(str);
        this.f29285g.getLogger().mo30530c(EnumC7422f3.DEBUG, "stop collecting performance info for " + str, new Object[0]);
        if (this.f29281c.isEmpty()) {
            close();
        }
        if (cVar != null) {
            return cVar.f29291a;
        }
        return null;
    }

    @Override // io.sentry.InterfaceC7458i
    /* JADX INFO: renamed from: e */
    public List mo30457e(InterfaceC7477j0 interfaceC7477j0) {
        this.f29285g.getLogger().mo30530c(EnumC7422f3.DEBUG, "stop collecting performance info for transactions %s (%s)", interfaceC7477j0.getName(), interfaceC7477j0.mo30519p().m30652p().toString());
        Iterator it = this.f29283e.iterator();
        while (it.hasNext()) {
            ((InterfaceC7020V) it.next()).mo30746a(interfaceC7477j0);
        }
        return mo30456d(interfaceC7477j0.mo30517n().toString());
    }

    @Override // io.sentry.InterfaceC7458i
    /* JADX INFO: renamed from: f */
    public void mo30458f(InterfaceC7477j0 interfaceC7477j0) {
        if (this.f29284f) {
            this.f29285g.getLogger().mo30530c(EnumC7422f3.INFO, "No collector found. Performance stats will not be captured during transactions.", new Object[0]);
            return;
        }
        Iterator it = this.f29283e.iterator();
        while (it.hasNext()) {
            ((InterfaceC7020V) it.next()).mo30747b(interfaceC7477j0);
        }
        String string = interfaceC7477j0.mo30517n().toString();
        if (!this.f29281c.containsKey(string)) {
            this.f29281c.put(string, new c(this, interfaceC7477j0, null));
        }
        mo30455c(string);
    }
}
