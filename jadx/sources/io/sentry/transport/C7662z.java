package io.sentry.transport;

import io.sentry.C6950H;
import io.sentry.C7012T2;
import io.sentry.C7580q2;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.EnumC7482k;
import io.sentry.InterfaceC7411e0;
import io.sentry.clientreport.EnumC7390f;
import io.sentry.hints.InterfaceC7445f;
import io.sentry.hints.InterfaceC7451l;
import io.sentry.hints.InterfaceC7456q;
import io.sentry.util.AbstractC7671D;
import io.sentry.util.AbstractC7689l;
import io.sentry.util.C7678a;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: io.sentry.transport.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7662z implements Closeable {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7651o f29815a;

    /* JADX INFO: renamed from: b */
    private final C7725w3 f29816b;

    /* JADX INFO: renamed from: c */
    private final Map f29817c;

    /* JADX INFO: renamed from: d */
    private final List f29818d;

    /* JADX INFO: renamed from: e */
    private Timer f29819e;

    /* JADX INFO: renamed from: f */
    private final C7678a f29820f;

    /* JADX INFO: renamed from: io.sentry.transport.z$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C7662z.this.m33320x0();
        }
    }

    /* JADX INFO: renamed from: io.sentry.transport.z$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: o */
        void mo31479o(C7662z c7662z);
    }

    public C7662z(InterfaceC7651o interfaceC7651o, C7725w3 c7725w3) {
        this.f29817c = new ConcurrentHashMap();
        this.f29818d = new CopyOnWriteArrayList();
        this.f29819e = null;
        this.f29820f = new C7678a();
        this.f29815a = interfaceC7651o;
        this.f29816b = c7725w3;
    }

    /* JADX INFO: renamed from: C0 */
    private long m33311C0(String str) {
        if (str == null) {
            return 60000L;
        }
        try {
            return (long) (Double.parseDouble(str) * 1000.0d);
        } catch (NumberFormatException unused) {
            return 60000L;
        }
    }

    /* JADX INFO: renamed from: F */
    private boolean m33312F(String str) {
        Iterator it = m33319v(str).iterator();
        while (it.hasNext()) {
            if (m33321A((EnumC7482k) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: U */
    private void m33313U(C6950H c6950h, final boolean z10) {
        AbstractC7689l.m33399h(c6950h, InterfaceC7456q.class, new AbstractC7689l.a() { // from class: io.sentry.transport.w
            @Override // io.sentry.util.AbstractC7689l.a
            public final void accept(Object obj) {
                ((InterfaceC7456q) obj).mo31482b(false);
            }
        });
        AbstractC7689l.m33399h(c6950h, InterfaceC7451l.class, new AbstractC7689l.a() { // from class: io.sentry.transport.x
            @Override // io.sentry.util.AbstractC7689l.a
            public final void accept(Object obj) {
                ((InterfaceC7451l) obj).mo31483c(z10);
            }
        });
        AbstractC7689l.m33399h(c6950h, InterfaceC7445f.class, new AbstractC7689l.a() { // from class: io.sentry.transport.y
            @Override // io.sentry.util.AbstractC7689l.a
            public final void accept(Object obj) {
                C7662z.m33316h(this.f29814a, (InterfaceC7445f) obj);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m33316h(C7662z c7662z, InterfaceC7445f interfaceC7445f) {
        c7662z.getClass();
        interfaceC7445f.mo32271c();
        c7662z.f29816b.getLogger().mo30530c(EnumC7422f3.DEBUG, "Disk flush envelope fired due to rate limit", new Object[0]);
    }

    /* JADX INFO: renamed from: o */
    private void m33318o(EnumC7482k enumC7482k, Date date) {
        Date date2 = (Date) this.f29817c.get(enumC7482k);
        if (date2 == null || date.after(date2)) {
            this.f29817c.put(enumC7482k, date);
            m33320x0();
            InterfaceC7411e0 interfaceC7411e0M33360a = this.f29820f.m33360a();
            try {
                if (this.f29819e == null) {
                    this.f29819e = new Timer(true);
                }
                this.f29819e.schedule(new a(), date);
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

    /* JADX INFO: renamed from: v */
    private List m33319v(String str) {
        str.getClass();
        switch (str) {
            case "attachment":
                return Collections.singletonList(EnumC7482k.Attachment);
            case "replay_video":
                return Collections.singletonList(EnumC7482k.Replay);
            case "profile_chunk":
                return Arrays.asList(EnumC7482k.ProfileChunkUi, EnumC7482k.ProfileChunk);
            case "profile":
                return Collections.singletonList(EnumC7482k.Profile);
            case "feedback":
                return Collections.singletonList(EnumC7482k.Feedback);
            case "log":
                return Collections.singletonList(EnumC7482k.LogItem);
            case "span":
                return Collections.singletonList(EnumC7482k.Span);
            case "event":
                return Collections.singletonList(EnumC7482k.Error);
            case "trace_metric":
                return Collections.singletonList(EnumC7482k.TraceMetric);
            case "check_in":
                return Collections.singletonList(EnumC7482k.Monitor);
            case "session":
                return Collections.singletonList(EnumC7482k.Session);
            case "transaction":
                return Collections.singletonList(EnumC7482k.Transaction);
            default:
                return Collections.singletonList(EnumC7482k.Unknown);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x0 */
    public void m33320x0() {
        Iterator it = this.f29818d.iterator();
        while (it.hasNext()) {
            ((b) it.next()).mo31479o(this);
        }
    }

    /* JADX INFO: renamed from: A */
    public boolean m33321A(EnumC7482k enumC7482k) {
        Date date;
        Date date2 = new Date(this.f29815a.mo31068a());
        Date date3 = (Date) this.f29817c.get(EnumC7482k.All);
        if (date3 != null && !date2.after(date3)) {
            return true;
        }
        if (EnumC7482k.Unknown.equals(enumC7482k) || (date = (Date) this.f29817c.get(enumC7482k)) == null) {
            return false;
        }
        return !date2.after(date);
    }

    /* JADX INFO: renamed from: B */
    public boolean m33322B() {
        Date date = new Date(this.f29815a.mo31068a());
        Iterator it = this.f29817c.keySet().iterator();
        while (it.hasNext()) {
            Date date2 = (Date) this.f29817c.get((EnumC7482k) it.next());
            if (date2 != null && !date.after(date2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Y0 */
    public void m33323Y0(b bVar) {
        this.f29818d.remove(bVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f29820f.m33360a();
        try {
            Timer timer = this.f29819e;
            if (timer != null) {
                timer.cancel();
                this.f29819e = null;
            }
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            this.f29818d.clear();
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

    /* JADX INFO: renamed from: f1 */
    public void m33324f1(String str, String str2, int i10) {
        if (str == null) {
            if (i10 == 429) {
                m33318o(EnumC7482k.All, new Date(this.f29815a.mo31068a() + m33311C0(str2)));
                return;
            }
            return;
        }
        for (String str3 : str.split(",", -1)) {
            String[] strArrSplit = str3.replace(" ", "").split(":", -1);
            if (strArrSplit.length > 0) {
                long jM33311C0 = m33311C0(strArrSplit[0]);
                if (strArrSplit.length > 1) {
                    String str4 = strArrSplit[1];
                    Date date = new Date(this.f29815a.mo31068a() + jM33311C0);
                    if (str4 == null || str4.isEmpty()) {
                        m33318o(EnumC7482k.All, date);
                    } else {
                        for (String str5 : str4.split(";", -1)) {
                            EnumC7482k enumC7482kValueOf = EnumC7482k.Unknown;
                            try {
                                String strM33340b = AbstractC7671D.m33340b(str5);
                                if (strM33340b != null) {
                                    enumC7482kValueOf = EnumC7482k.valueOf(strM33340b);
                                } else {
                                    this.f29816b.getLogger().mo30530c(EnumC7422f3.ERROR, "Couldn't capitalize: %s", str5);
                                }
                            } catch (IllegalArgumentException e10) {
                                this.f29816b.getLogger().mo30528a(EnumC7422f3.INFO, e10, "Unknown category: %s", str5);
                            }
                            if (!EnumC7482k.Unknown.equals(enumC7482kValueOf)) {
                                m33318o(enumC7482kValueOf, date);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public void m33325j(b bVar) {
        this.f29818d.add(bVar);
    }

    /* JADX INFO: renamed from: p */
    public C7580q2 m33326p(C7580q2 c7580q2, C6950H c6950h) {
        ArrayList arrayList = null;
        for (C7012T2 c7012t2 : c7580q2.m32969c()) {
            if (m33312F(c7012t2.m30727O().m30737b().getItemType())) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(c7012t2);
                this.f29816b.getClientReportRecorder().mo32026e(EnumC7390f.RATELIMIT_BACKOFF, c7012t2);
            }
        }
        if (arrayList == null) {
            return c7580q2;
        }
        this.f29816b.getLogger().mo30530c(EnumC7422f3.WARNING, "%d envelope items will be dropped due rate limiting.", Integer.valueOf(arrayList.size()));
        ArrayList arrayList2 = new ArrayList();
        for (C7012T2 c7012t3 : c7580q2.m32969c()) {
            if (!arrayList.contains(c7012t3)) {
                arrayList2.add(c7012t3);
            }
        }
        if (!arrayList2.isEmpty()) {
            return new C7580q2(c7580q2.m32968b(), arrayList2);
        }
        this.f29816b.getLogger().mo30530c(EnumC7422f3.WARNING, "Envelope discarded due all items rate limited.", new Object[0]);
        m33313U(c6950h, false);
        return null;
    }

    public C7662z(C7725w3 c7725w3) {
        this(C7649m.m33294b(), c7725w3);
    }
}
