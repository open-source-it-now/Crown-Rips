package io.sentry.cache;

import io.sentry.AbstractC6952H1;
import io.sentry.C6999Q3;
import io.sentry.C7410e;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC7035Y;
import io.sentry.cache.tape.AbstractC7383c;
import io.sentry.cache.tape.C7384d;
import io.sentry.protocol.C7545I;
import io.sentry.protocol.C7550c;
import io.sentry.protocol.C7574x;
import io.sentry.util.C7694p;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.cache.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7380t extends AbstractC6952H1 {

    /* JADX INFO: renamed from: c */
    private static final Charset f29003c = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    private C7725w3 f29004a;

    /* JADX INFO: renamed from: b */
    private final C7694p f29005b = new C7694p(new C7694p.a() { // from class: io.sentry.cache.k
        @Override // io.sentry.util.C7694p.a
        /* JADX INFO: renamed from: a */
        public final Object mo30661a() {
            return C7380t.m31961u(this.f28987a);
        }
    });

    /* JADX INFO: renamed from: io.sentry.cache.t$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements AbstractC7383c.a {
        a() {
        }

        @Override // io.sentry.cache.tape.AbstractC7383c.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public C7410e mo31970b(byte[] bArr) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr), C7380t.f29003c));
                try {
                    C7410e c7410e = (C7410e) C7380t.this.f29004a.getSerializer().mo30265c(bufferedReader, C7410e.class);
                    bufferedReader.close();
                    return c7410e;
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                C7380t.this.f29004a.getLogger().mo30528a(EnumC7422f3.ERROR, th3, "Error reading entity from scope cache", new Object[0]);
                return null;
            }
        }

        @Override // io.sentry.cache.tape.AbstractC7383c.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo31969a(C7410e c7410e, OutputStream outputStream) throws IOException {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, C7380t.f29003c));
            try {
                C7380t.this.f29004a.getSerializer().mo30263a(c7410e, bufferedWriter);
                bufferedWriter.close();
            } catch (Throwable th) {
                try {
                    bufferedWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public C7380t(C7725w3 c7725w3) {
        this.f29004a = c7725w3;
    }

    /* JADX INFO: renamed from: A */
    private void m31950A(String str) {
        AbstractC7364d.m31926a(this.f29004a, ".scope-cache", str);
    }

    /* JADX INFO: renamed from: D */
    private void m31951D(final Runnable runnable) {
        if (this.f29004a.isEnableScopePersistence()) {
            if (Thread.currentThread().getName().contains("SentryExecutor")) {
                try {
                    runnable.run();
                    return;
                } catch (Throwable th) {
                    this.f29004a.getLogger().mo30529b(EnumC7422f3.ERROR, "Serialization task failed", th);
                    return;
                }
            }
            try {
                this.f29004a.getExecutorService().submit(new Runnable() { // from class: io.sentry.cache.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        C7380t.m31962v(this.f28988a, runnable);
                    }
                });
            } catch (Throwable th2) {
                this.f29004a.getLogger().mo30529b(EnumC7422f3.ERROR, "Serialization task could not be scheduled", th2);
            }
        }
    }

    /* JADX INFO: renamed from: E */
    public static void m31952E(C7725w3 c7725w3, Object obj, String str) {
        AbstractC7364d.m31929d(c7725w3, obj, ".scope-cache", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public void m31953F(Object obj, String str) {
        m31952E(this.f29004a, obj, str);
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m31955o(C7380t c7380t, C6999Q3 c6999q3, InterfaceC7035Y interfaceC7035Y) {
        if (c6999q3 != null) {
            c7380t.m31953F(c6999q3, "trace.json");
        } else {
            c7380t.getClass();
            c7380t.m31953F(interfaceC7035Y.mo30426y().m33641g(), "trace.json");
        }
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m31956p(C7380t c7380t, C7545I c7545i) {
        if (c7545i == null) {
            c7380t.m31950A("user.json");
        } else {
            c7380t.m31953F(c7545i, "user.json");
        }
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ void m31959s(C7380t c7380t) {
        c7380t.getClass();
        try {
            ((AbstractC7383c) c7380t.f29005b.m33419a()).clear();
        } catch (IOException e10) {
            c7380t.f29004a.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to clear breadcrumbs from file queue", e10);
        }
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ void m31960t(C7380t c7380t, String str) {
        if (str == null) {
            c7380t.m31950A("transaction.json");
        } else {
            c7380t.m31953F(str, "transaction.json");
        }
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ AbstractC7383c m31961u(C7380t c7380t) {
        C7384d c7384dM32005a;
        File fileM31927b = AbstractC7364d.m31927b(c7380t.f29004a, ".scope-cache");
        if (fileM31927b == null) {
            c7380t.f29004a.getLogger().mo30530c(EnumC7422f3.INFO, "Cache dir is not set, cannot store in scope cache", new Object[0]);
            return AbstractC7383c.m31977Y0();
        }
        File file = new File(fileM31927b, "breadcrumbs.json");
        try {
            try {
                c7384dM32005a = new C7384d.a(file).m32006b(c7380t.f29004a.getMaxBreadcrumbs()).m32005a();
            } catch (IOException e10) {
                c7380t.f29004a.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to create breadcrumbs queue", e10);
                return AbstractC7383c.m31977Y0();
            }
        } catch (IOException unused) {
            file.delete();
            c7384dM32005a = new C7384d.a(file).m32006b(c7380t.f29004a.getMaxBreadcrumbs()).m32005a();
        }
        return AbstractC7383c.m31976A(c7384dM32005a, c7380t.new a());
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m31962v(C7380t c7380t, Runnable runnable) {
        c7380t.getClass();
        try {
            runnable.run();
        } catch (Throwable th) {
            c7380t.f29004a.getLogger().mo30529b(EnumC7422f3.ERROR, "Serialization task failed", th);
        }
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ void m31964x(C7380t c7380t, C7410e c7410e) {
        c7380t.getClass();
        try {
            ((AbstractC7383c) c7380t.f29005b.m33419a()).mo31973g(c7410e);
        } catch (IOException e10) {
            c7380t.f29004a.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to add breadcrumb to file queue", e10);
        }
    }

    /* JADX INFO: renamed from: B */
    public Object m31967B(C7725w3 c7725w3, String str, Class cls) {
        if (!str.equals("breadcrumbs.json")) {
            return AbstractC7364d.m31928c(c7725w3, ".scope-cache", str, cls, null);
        }
        try {
            return cls.cast(((AbstractC7383c) this.f29005b.m33419a()).m31978i());
        } catch (IOException unused) {
            c7725w3.getLogger().mo30530c(EnumC7422f3.ERROR, "Unable to read serialized breadcrumbs from QueueFile", new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: C */
    public void m31968C() {
        try {
            ((AbstractC7383c) this.f29005b.m33419a()).clear();
        } catch (IOException e10) {
            this.f29004a.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to clear breadcrumbs from file queue", e10);
        }
        m31950A("user.json");
        m31950A("level.json");
        m31950A("request.json");
        m31950A("fingerprint.json");
        m31950A("contexts.json");
        m31950A("extras.json");
        m31950A("tags.json");
        m31950A("trace.json");
        m31950A("transaction.json");
    }

    @Override // io.sentry.InterfaceC7040Z
    /* JADX INFO: renamed from: c */
    public void mo30818c(final C7410e c7410e) {
        m31951D(new Runnable() { // from class: io.sentry.cache.n
            @Override // java.lang.Runnable
            public final void run() {
                C7380t.m31964x(this.f28992a, c7410e);
            }
        });
    }

    @Override // io.sentry.AbstractC6952H1, io.sentry.InterfaceC7040Z
    /* JADX INFO: renamed from: e */
    public void mo30462e(final Map map) {
        m31951D(new Runnable() { // from class: io.sentry.cache.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f28990a.m31953F(map, "tags.json");
            }
        });
    }

    @Override // io.sentry.AbstractC6952H1, io.sentry.InterfaceC7040Z
    /* JADX INFO: renamed from: g */
    public void mo30464g(Collection collection) {
        if (collection.isEmpty()) {
            m31951D(new Runnable() { // from class: io.sentry.cache.q
                @Override // java.lang.Runnable
                public final void run() {
                    C7380t.m31959s(this.f28998a);
                }
            });
        }
    }

    @Override // io.sentry.AbstractC6952H1, io.sentry.InterfaceC7040Z
    /* JADX INFO: renamed from: h */
    public void mo30465h(final Map map) {
        m31951D(new Runnable() { // from class: io.sentry.cache.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f28996a.m31953F(map, "extras.json");
            }
        });
    }

    @Override // io.sentry.AbstractC6952H1, io.sentry.InterfaceC7040Z
    /* JADX INFO: renamed from: i */
    public void mo30466i(final C7574x c7574x) {
        m31951D(new Runnable() { // from class: io.sentry.cache.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f28999a.m31953F(c7574x, "replay.json");
            }
        });
    }

    @Override // io.sentry.InterfaceC7040Z
    /* JADX INFO: renamed from: j */
    public void mo30819j(final C6999Q3 c6999q3, final InterfaceC7035Y interfaceC7035Y) {
        m31951D(new Runnable() { // from class: io.sentry.cache.j
            @Override // java.lang.Runnable
            public final void run() {
                C7380t.m31955o(this.f28984a, c6999q3, interfaceC7035Y);
            }
        });
    }

    @Override // io.sentry.InterfaceC7040Z
    /* JADX INFO: renamed from: k */
    public void mo30820k(final C7545I c7545i) {
        m31951D(new Runnable() { // from class: io.sentry.cache.i
            @Override // java.lang.Runnable
            public final void run() {
                C7380t.m31956p(this.f28982a, c7545i);
            }
        });
    }

    @Override // io.sentry.AbstractC6952H1, io.sentry.InterfaceC7040Z
    /* JADX INFO: renamed from: l */
    public void mo30467l(final C7550c c7550c) {
        m31951D(new Runnable() { // from class: io.sentry.cache.o
            @Override // java.lang.Runnable
            public final void run() {
                this.f28994a.m31953F(c7550c, "contexts.json");
            }
        });
    }

    @Override // io.sentry.AbstractC6952H1, io.sentry.InterfaceC7040Z
    /* JADX INFO: renamed from: m */
    public void mo30468m(final String str) {
        m31951D(new Runnable() { // from class: io.sentry.cache.s
            @Override // java.lang.Runnable
            public final void run() {
                C7380t.m31960t(this.f29001a, str);
            }
        });
    }
}
