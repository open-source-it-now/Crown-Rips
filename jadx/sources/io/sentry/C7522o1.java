package io.sentry;

import io.sentry.hints.InterfaceC7448i;
import io.sentry.hints.InterfaceC7450k;
import io.sentry.hints.InterfaceC7451l;
import io.sentry.hints.InterfaceC7456q;
import io.sentry.protocol.C7541E;
import io.sentry.protocol.C7574x;
import io.sentry.util.AbstractC7668A;
import io.sentry.util.AbstractC7680c;
import io.sentry.util.AbstractC7689l;
import io.sentry.util.AbstractC7700t;
import io.sentry.util.AbstractC7706w;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: io.sentry.o1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7522o1 extends AbstractC7630t implements InterfaceC6995Q {

    /* JADX INFO: renamed from: i */
    private static final Charset f29303i = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: e */
    private final InterfaceC7046a0 f29304e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC6990P f29305f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC7419f0 f29306g;

    /* JADX INFO: renamed from: h */
    private final ILogger f29307h;

    public C7522o1(InterfaceC7046a0 interfaceC7046a0, InterfaceC6990P interfaceC6990P, InterfaceC7419f0 interfaceC7419f0, ILogger iLogger, long j10, int i10) {
        super(interfaceC7046a0, iLogger, j10, i10);
        this.f29304e = (InterfaceC7046a0) AbstractC7706w.m33458c(interfaceC7046a0, "Scopes are required.");
        this.f29305f = (InterfaceC6990P) AbstractC7706w.m33458c(interfaceC6990P, "Envelope reader is required.");
        this.f29306g = (InterfaceC7419f0) AbstractC7706w.m33458c(interfaceC7419f0, "Serializer is required.");
        this.f29307h = (ILogger) AbstractC7706w.m33458c(iLogger, "Logger is required.");
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m32495f(C7522o1 c7522o1, File file, InterfaceC7451l interfaceC7451l) {
        c7522o1.getClass();
        if (interfaceC7451l.mo31481a()) {
            return;
        }
        try {
            if (file.delete()) {
                return;
            }
            c7522o1.f29307h.mo30530c(EnumC7422f3.ERROR, "Failed to delete: %s", file.getAbsolutePath());
        } catch (RuntimeException e10) {
            c7522o1.f29307h.mo30528a(EnumC7422f3.ERROR, e10, "Failed to delete: %s", file.getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: h */
    private C7415e4 m32497h(C7360c4 c7360c4) {
        String strM31908b;
        if (c7360c4 != null && (strM31908b = c7360c4.m31908b()) != null) {
            try {
                Double dValueOf = Double.valueOf(Double.parseDouble(strM31908b));
                if (AbstractC7668A.m33334h(dValueOf, false)) {
                    String strM31907a = c7360c4.m31907a();
                    if (strM31907a != null) {
                        Double dValueOf2 = Double.valueOf(Double.parseDouble(strM31907a));
                        if (AbstractC7668A.m33334h(dValueOf2, false)) {
                            return new C7415e4(Boolean.TRUE, dValueOf, dValueOf2);
                        }
                    }
                    return AbstractC7668A.m33327a(new C7415e4(Boolean.TRUE, dValueOf));
                }
                this.f29307h.mo30530c(EnumC7422f3.ERROR, "Invalid sample rate parsed from TraceContext: %s", strM31908b);
            } catch (Exception unused) {
                this.f29307h.mo30530c(EnumC7422f3.ERROR, "Unable to parse sample rate from TraceContext: %s", strM31908b);
            }
        }
        return new C7415e4(Boolean.TRUE);
    }

    /* JADX INFO: renamed from: i */
    private void m32498i(C7012T2 c7012t2, int i10) {
        this.f29307h.mo30530c(EnumC7422f3.ERROR, "Item %d of type %s returned null by the parser.", Integer.valueOf(i10), c7012t2.m30727O().m30737b());
    }

    /* JADX INFO: renamed from: j */
    private void m32499j(int i10) {
        this.f29307h.mo30530c(EnumC7422f3.DEBUG, "Item %d is being captured.", Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: k */
    private void m32500k(C7574x c7574x) {
        this.f29307h.mo30530c(EnumC7422f3.WARNING, "Timed out waiting for event id submission: %s", c7574x);
    }

    /* JADX INFO: renamed from: l */
    private void m32501l(C7580q2 c7580q2, C7574x c7574x, int i10) {
        this.f29307h.mo30530c(EnumC7422f3.ERROR, "Item %d of has a different event id (%s) to the envelope header (%s)", Integer.valueOf(i10), c7580q2.m32968b().m32993a(), c7574x);
    }

    /* JADX INFO: renamed from: m */
    private void m32502m(C7580q2 c7580q2, C6950H c6950h) {
        Object objM33396e;
        this.f29307h.mo30530c(EnumC7422f3.DEBUG, "Processing Envelope with %d item(s)", Integer.valueOf(AbstractC7680c.m33366e(c7580q2.m32969c())));
        int i10 = 0;
        for (C7012T2 c7012t2 : c7580q2.m32969c()) {
            i10++;
            if (c7012t2.m30727O() == null) {
                this.f29307h.mo30530c(EnumC7422f3.ERROR, "Item %d has no header", Integer.valueOf(i10));
            } else if (EnumC7414e3.Event.equals(c7012t2.m30727O().m30737b())) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(c7012t2.m30725M()), f29303i));
                    try {
                        C7023V2 c7023v2 = (C7023V2) this.f29306g.mo30265c(bufferedReader, C7023V2.class);
                        if (c7023v2 == null) {
                            m32498i(c7012t2, i10);
                        } else {
                            if (c7023v2.m32358L() != null) {
                                AbstractC7689l.m33403l(c6950h, c7023v2.m32358L().m32922f());
                            }
                            if (c7580q2.m32968b().m32993a() == null || c7580q2.m32968b().m32993a().equals(c7023v2.m32353G())) {
                                this.f29304e.mo30570y(c7023v2, c6950h);
                                m32499j(i10);
                                if (!m32503n(c6950h)) {
                                    m32500k(c7023v2.m32353G());
                                    bufferedReader.close();
                                    return;
                                }
                            } else {
                                m32501l(c7580q2, c7023v2.m32353G(), i10);
                                bufferedReader.close();
                            }
                        }
                        bufferedReader.close();
                        objM33396e = AbstractC7689l.m33396e(c6950h);
                        if (!(objM33396e instanceof InterfaceC7456q) && !((InterfaceC7456q) objM33396e).mo31485f()) {
                            this.f29307h.mo30530c(EnumC7422f3.WARNING, "Envelope had a failed capture at item %d. No more items will be sent.", Integer.valueOf(i10));
                            return;
                        }
                        AbstractC7689l.m33399h(c6950h, InterfaceC7450k.class, new AbstractC7689l.a() { // from class: io.sentry.n1
                            @Override // io.sentry.util.AbstractC7689l.a
                            public final void accept(Object obj) {
                                ((InterfaceC7450k) obj).reset();
                            }
                        });
                    } catch (Throwable th) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    this.f29307h.mo30529b(EnumC7422f3.ERROR, "Item failed to process.", th3);
                }
            } else {
                if (EnumC7414e3.Transaction.equals(c7012t2.m30727O().m30737b())) {
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(c7012t2.m30725M()), f29303i));
                        try {
                            C7541E c7541e = (C7541E) this.f29306g.mo30265c(bufferedReader2, C7541E.class);
                            if (c7541e == null) {
                                m32498i(c7012t2, i10);
                            } else if (c7580q2.m32968b().m32993a() == null || c7580q2.m32968b().m32993a().equals(c7541e.m32353G())) {
                                C7360c4 c7360c4M32995c = c7580q2.m32968b().m32995c();
                                if (c7541e.m32349C().mo32167j() != null) {
                                    c7541e.m32349C().mo32167j().m30657u(m32497h(c7360c4M32995c));
                                }
                                this.f29304e.m30829k(c7541e, c7360c4M32995c, c6950h);
                                m32499j(i10);
                                if (!m32503n(c6950h)) {
                                    m32500k(c7541e.m32353G());
                                    bufferedReader2.close();
                                    return;
                                }
                            } else {
                                m32501l(c7580q2, c7541e.m32353G(), i10);
                                bufferedReader2.close();
                            }
                            bufferedReader2.close();
                        } catch (Throwable th4) {
                            try {
                                bufferedReader2.close();
                            } catch (Throwable th5) {
                                th4.addSuppressed(th5);
                            }
                            throw th4;
                        }
                    } catch (Throwable th6) {
                        this.f29307h.mo30529b(EnumC7422f3.ERROR, "Item failed to process.", th6);
                    }
                } else {
                    this.f29304e.mo30556g(new C7580q2(c7580q2.m32968b().m32993a(), c7580q2.m32968b().m32994b(), c7012t2), c6950h);
                    this.f29307h.mo30530c(EnumC7422f3.DEBUG, "%s item %d is being captured.", c7012t2.m30727O().m30737b().getItemType(), Integer.valueOf(i10));
                    if (!m32503n(c6950h)) {
                        this.f29307h.mo30530c(EnumC7422f3.WARNING, "Timed out waiting for item type submission: %s", c7012t2.m30727O().m30737b().getItemType());
                        return;
                    }
                }
                objM33396e = AbstractC7689l.m33396e(c6950h);
                if (!(objM33396e instanceof InterfaceC7456q)) {
                }
                AbstractC7689l.m33399h(c6950h, InterfaceC7450k.class, new AbstractC7689l.a() { // from class: io.sentry.n1
                    @Override // io.sentry.util.AbstractC7689l.a
                    public final void accept(Object obj) {
                        ((InterfaceC7450k) obj).reset();
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: n */
    private boolean m32503n(C6950H c6950h) {
        Object objM33396e = AbstractC7689l.m33396e(c6950h);
        if (objM33396e instanceof InterfaceC7448i) {
            return ((InterfaceC7448i) objM33396e).mo31484e();
        }
        AbstractC7700t.m33429a(InterfaceC7448i.class, objM33396e, this.f29307h);
        return true;
    }

    @Override // io.sentry.InterfaceC6995Q
    /* JADX INFO: renamed from: a */
    public void mo30248a(String str, C6950H c6950h) {
        AbstractC7706w.m33458c(str, "Path is required.");
        mo30251e(new File(str), c6950h);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.sentry.AbstractC7630t
    /* JADX INFO: renamed from: c */
    public boolean mo30249c(String str) {
        return (str == null || str.startsWith("session") || str.startsWith("previous_session") || str.startsWith("startup_crash")) ? false : true;
    }

    @Override // io.sentry.AbstractC7630t
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ void mo30250d(File file) {
        super.mo30250d(file);
    }

    @Override // io.sentry.AbstractC7630t
    /* JADX INFO: renamed from: e */
    protected void mo30251e(final File file, C6950H c6950h) {
        AbstractC7706w.m33458c(file, "File is required.");
        try {
            if (!mo30249c(file.getName())) {
                this.f29307h.mo30530c(EnumC7422f3.DEBUG, "File '%s' should be ignored.", file.getAbsolutePath());
                return;
            }
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    C7580q2 c7580q2Mo30572a = this.f29305f.mo30572a(bufferedInputStream);
                    if (c7580q2Mo30572a == null) {
                        this.f29307h.mo30530c(EnumC7422f3.ERROR, "Stream from path %s resulted in a null envelope.", file.getAbsolutePath());
                    } else {
                        m32502m(c7580q2Mo30572a, c6950h);
                        this.f29307h.mo30530c(EnumC7422f3.DEBUG, "File '%s' is done.", file.getAbsolutePath());
                    }
                    bufferedInputStream.close();
                    AbstractC7689l.m33401j(c6950h, InterfaceC7451l.class, this.f29307h, new AbstractC7689l.a() { // from class: io.sentry.m1
                        @Override // io.sentry.util.AbstractC7689l.a
                        public final void accept(Object obj) {
                            C7522o1.m32495f(this.f29249a, file, (InterfaceC7451l) obj);
                        }
                    });
                } catch (Throwable th) {
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e10) {
                this.f29307h.mo30529b(EnumC7422f3.ERROR, "Error processing envelope.", e10);
                AbstractC7689l.m33401j(c6950h, InterfaceC7451l.class, this.f29307h, new AbstractC7689l.a() { // from class: io.sentry.m1
                    @Override // io.sentry.util.AbstractC7689l.a
                    public final void accept(Object obj) {
                        C7522o1.m32495f(this.f29249a, file, (InterfaceC7451l) obj);
                    }
                });
            }
        } catch (Throwable th3) {
            AbstractC7689l.m33401j(c6950h, InterfaceC7451l.class, this.f29307h, new AbstractC7689l.a() { // from class: io.sentry.m1
                @Override // io.sentry.util.AbstractC7689l.a
                public final void accept(Object obj) {
                    C7522o1.m32495f(this.f29249a, file, (InterfaceC7451l) obj);
                }
            });
            throw th3;
        }
    }
}
