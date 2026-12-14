package io.sentry;

import io.sentry.clientreport.C7387c;
import io.sentry.exception.C7417b;
import io.sentry.protocol.C7541E;
import io.sentry.util.AbstractC7686i;
import io.sentry.util.AbstractC7693o;
import io.sentry.util.AbstractC7706w;
import io.sentry.vendor.AbstractC7715a;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: io.sentry.T2 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7012T2 {

    /* JADX INFO: renamed from: d */
    private static final Charset f27749d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    private final C7017U2 f27750a;

    /* JADX INFO: renamed from: b */
    private final Callable f27751b;

    /* JADX INFO: renamed from: c */
    private byte[] f27752c;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: io.sentry.T2$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {

        /* JADX INFO: renamed from: a */
        private byte[] f27753a;

        /* JADX INFO: renamed from: b */
        private final Callable f27754b;

        public a(Callable callable) {
            this.f27754b = callable;
        }

        /* JADX INFO: renamed from: b */
        private static byte[] m30731b(byte[] bArr) {
            return bArr != null ? bArr : new byte[0];
        }

        /* JADX INFO: renamed from: a */
        public byte[] m30732a() {
            Callable callable;
            if (this.f27753a == null && (callable = this.f27754b) != null) {
                this.f27753a = (byte[]) callable.call();
            }
            return m30731b(this.f27753a);
        }
    }

    C7012T2(C7017U2 c7017u2, byte[] bArr) {
        this.f27750a = (C7017U2) AbstractC7706w.m33458c(c7017u2, "SentryEnvelopeItemHeader is required.");
        this.f27752c = bArr;
        this.f27751b = null;
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ byte[] m30686A(C7346b c7346b, long j10, InterfaceC7419f0 interfaceC7419f0, ILogger iLogger) throws C7417b {
        byte[] bArr;
        if (c7346b.m31891f() != null) {
            byte[] bArrM31891f = c7346b.m31891f();
            m30687B(bArrM31891f.length, j10, c7346b.m31893h());
            return bArrM31891f;
        }
        if (c7346b.m31895j() != null) {
            byte[] bArrM33415c = AbstractC7693o.m33415c(interfaceC7419f0, iLogger, c7346b.m31895j());
            if (bArrM33415c != null) {
                m30687B(bArrM33415c.length, j10, c7346b.m31893h());
                return bArrM33415c;
            }
        } else {
            if (c7346b.m31894i() != null) {
                return AbstractC7686i.m33390b(c7346b.m31894i(), j10);
            }
            if (c7346b.m31890e() != null && (bArr = (byte[]) c7346b.m31890e().call()) != null) {
                m30687B(bArr.length, j10, c7346b.m31893h());
                return bArr;
            }
        }
        throw new C7417b(String.format("Couldn't attach the attachment %s.\nPlease check that either bytes, serializable, path or provider is set.", c7346b.m31893h()));
    }

    /* JADX INFO: renamed from: B */
    private static void m30687B(long j10, long j11, String str) throws C7417b {
        if (j10 > j11) {
            throw new C7417b(String.format("Dropping attachment with filename '%s', because the size of the passed bytes with %d bytes is bigger than the maximum allowed attachment size of %d bytes.", str, Long.valueOf(j10), Long.valueOf(j11)));
        }
    }

    /* JADX INFO: renamed from: C */
    public static C7012T2 m30688C(final InterfaceC7419f0 interfaceC7419f0, final ILogger iLogger, final C7346b c7346b, final long j10) {
        final a aVar = new a(new Callable() { // from class: io.sentry.v2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C7012T2.m30686A(c7346b, j10, interfaceC7419f0, iLogger);
            }
        });
        return new C7012T2(new C7017U2(EnumC7414e3.Attachment, new Callable() { // from class: io.sentry.w2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Integer.valueOf(aVar.m30732a().length);
            }
        }, c7346b.m31892g(), c7346b.m31893h(), c7346b.m31889d()), new Callable() { // from class: io.sentry.x2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.m30732a();
            }
        });
    }

    /* JADX INFO: renamed from: D */
    public static C7012T2 m30689D(final InterfaceC7419f0 interfaceC7419f0, final C7387c c7387c) {
        AbstractC7706w.m33458c(interfaceC7419f0, "ISerializer is required.");
        AbstractC7706w.m33458c(c7387c, "ClientReport is required.");
        final a aVar = new a(new Callable() { // from class: io.sentry.F2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C7012T2.m30701d(interfaceC7419f0, c7387c);
            }
        });
        return new C7012T2(new C7017U2(EnumC7414e3.resolve(c7387c), new Callable() { // from class: io.sentry.G2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Integer.valueOf(aVar.m30732a().length);
            }
        }, "application/json", null), new Callable() { // from class: io.sentry.H2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.m30732a();
            }
        });
    }

    /* JADX INFO: renamed from: E */
    public static C7012T2 m30690E(final InterfaceC7419f0 interfaceC7419f0, final AbstractC7479j2 abstractC7479j2) {
        AbstractC7706w.m33458c(interfaceC7419f0, "ISerializer is required.");
        AbstractC7706w.m33458c(abstractC7479j2, "SentryEvent is required.");
        final a aVar = new a(new Callable() { // from class: io.sentry.B2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C7012T2.m30712o(interfaceC7419f0, abstractC7479j2);
            }
        });
        return new C7012T2(new C7017U2(EnumC7414e3.resolve(abstractC7479j2), new Callable() { // from class: io.sentry.C2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Integer.valueOf(aVar.m30732a().length);
            }
        }, "application/json", null), new Callable() { // from class: io.sentry.E2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.m30732a();
            }
        });
    }

    /* JADX INFO: renamed from: F */
    public static C7012T2 m30691F(final InterfaceC7419f0 interfaceC7419f0, final C7480j3 c7480j3) {
        AbstractC7706w.m33458c(interfaceC7419f0, "ISerializer is required.");
        AbstractC7706w.m33458c(c7480j3, "SentryLogEvents is required.");
        final a aVar = new a(new Callable() { // from class: io.sentry.S2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C7012T2.m30719v(interfaceC7419f0, c7480j3);
            }
        });
        return new C7012T2(new C7017U2(EnumC7414e3.Log, new Callable() { // from class: io.sentry.t2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Integer.valueOf(aVar.m30732a().length);
            }
        }, "application/vnd.sentry.items.log+json", (String) null, (String) null, (String) null, Integer.valueOf(c7480j3.m32381a().size())), new Callable() { // from class: io.sentry.u2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.m30732a();
            }
        });
    }

    /* JADX INFO: renamed from: G */
    public static C7012T2 m30692G(final InterfaceC7419f0 interfaceC7419f0, final C7517n3 c7517n3) {
        AbstractC7706w.m33458c(interfaceC7419f0, "ISerializer is required.");
        AbstractC7706w.m33458c(c7517n3, "SentryMetricsEvents is required.");
        final a aVar = new a(new Callable() { // from class: io.sentry.M2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C7012T2.m30717t(interfaceC7419f0, c7517n3);
            }
        });
        return new C7012T2(new C7017U2(EnumC7414e3.TraceMetric, new Callable() { // from class: io.sentry.N2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Integer.valueOf(aVar.m30732a().length);
            }
        }, "application/vnd.sentry.items.trace-metric+json", (String) null, (String) null, (String) null, Integer.valueOf(c7517n3.m32483a().size())), new Callable() { // from class: io.sentry.O2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.m30732a();
            }
        });
    }

    /* JADX INFO: renamed from: H */
    public static C7012T2 m30693H(final C7584r1 c7584r1, final InterfaceC7419f0 interfaceC7419f0, final InterfaceC7030X interfaceC7030X) {
        final File fileM32986q = c7584r1.m32986q();
        final a aVar = new a(new Callable() { // from class: io.sentry.P2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C7012T2.m30721x(fileM32986q, c7584r1, interfaceC7030X, interfaceC7419f0);
            }
        });
        return new C7012T2(new C7017U2(EnumC7414e3.ProfileChunk, new Callable() { // from class: io.sentry.Q2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Integer.valueOf(aVar.m30732a().length);
            }
        }, "application-json", fileM32986q.getName(), (String) null, c7584r1.m32985p(), (Integer) null), new Callable() { // from class: io.sentry.R2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.m30732a();
            }
        });
    }

    /* JADX INFO: renamed from: I */
    public static C7012T2 m30694I(final C7712v1 c7712v1, final long j10, final InterfaceC7419f0 interfaceC7419f0) {
        final File fileM33500C = c7712v1.m33500C();
        final a aVar = new a(new Callable() { // from class: io.sentry.y2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C7012T2.m30713p(fileM33500C, j10, c7712v1, interfaceC7419f0);
            }
        });
        return new C7012T2(new C7017U2(EnumC7414e3.Profile, new Callable() { // from class: io.sentry.z2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Integer.valueOf(aVar.m30732a().length);
            }
        }, "application-json", fileM33500C.getName()), new Callable() { // from class: io.sentry.A2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.m30732a();
            }
        });
    }

    /* JADX INFO: renamed from: J */
    public static C7012T2 m30695J(final InterfaceC7419f0 interfaceC7419f0, final ILogger iLogger, final C7730x3 c7730x3, final C6917A1 c6917a1, final boolean z10) {
        final File fileM33644h0 = c7730x3.m33644h0();
        final a aVar = new a(new Callable() { // from class: io.sentry.I2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C7012T2.m30700c(interfaceC7419f0, c7730x3, c6917a1, fileM33644h0, iLogger, z10);
            }
        });
        return new C7012T2(new C7017U2(EnumC7414e3.ReplayVideo, new Callable() { // from class: io.sentry.J2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Integer.valueOf(aVar.m30732a().length);
            }
        }, null, null), new Callable() { // from class: io.sentry.K2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.m30732a();
            }
        });
    }

    /* JADX INFO: renamed from: K */
    public static C7012T2 m30696K(final InterfaceC7419f0 interfaceC7419f0, final C6974L3 c6974l3) {
        AbstractC7706w.m33458c(interfaceC7419f0, "ISerializer is required.");
        AbstractC7706w.m33458c(c6974l3, "Session is required.");
        final a aVar = new a(new Callable() { // from class: io.sentry.s2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C7012T2.m30720w(interfaceC7419f0, c6974l3);
            }
        });
        return new C7012T2(new C7017U2(EnumC7414e3.Session, new Callable() { // from class: io.sentry.D2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Integer.valueOf(aVar.m30732a().length);
            }
        }, "application/json", null), new Callable() { // from class: io.sentry.L2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.m30732a();
            }
        });
    }

    /* JADX INFO: renamed from: S */
    private static byte[] m30697S(Map map) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write((byte) (map.size() | 128));
            for (Map.Entry entry : map.entrySet()) {
                byte[] bytes = ((String) entry.getKey()).getBytes(f27749d);
                int length = bytes.length;
                byteArrayOutputStream.write(-39);
                byteArrayOutputStream.write((byte) length);
                byteArrayOutputStream.write(bytes);
                byte[] bArr = (byte[]) entry.getValue();
                int length2 = bArr.length;
                byteArrayOutputStream.write(-58);
                byteArrayOutputStream.write(ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN).putInt(length2).array());
                byteArrayOutputStream.write(bArr);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ byte[] m30700c(InterfaceC7419f0 interfaceC7419f0, C7730x3 c7730x3, C6917A1 c6917a1, File file, ILogger iLogger, boolean z10) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, f27749d));
                try {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    interfaceC7419f0.mo30263a(c7730x3, bufferedWriter);
                    linkedHashMap.put(EnumC7414e3.ReplayEvent.getItemType(), byteArrayOutputStream.toByteArray());
                    byteArrayOutputStream.reset();
                    if (c6917a1 != null) {
                        interfaceC7419f0.mo30263a(c6917a1, bufferedWriter);
                        linkedHashMap.put(EnumC7414e3.ReplayRecording.getItemType(), byteArrayOutputStream.toByteArray());
                        byteArrayOutputStream.reset();
                    }
                    if (file != null && file.exists()) {
                        byte[] bArrM33390b = AbstractC7686i.m33390b(file.getPath(), 10485760L);
                        if (bArrM33390b.length > 0) {
                            linkedHashMap.put(EnumC7414e3.ReplayVideo.getItemType(), bArrM33390b);
                        }
                    }
                    byte[] bArrM30697S = m30697S(linkedHashMap);
                    bufferedWriter.close();
                    byteArrayOutputStream.close();
                    if (file != null) {
                        if (z10) {
                            AbstractC7686i.m33389a(file.getParentFile());
                            return bArrM30697S;
                        }
                        file.delete();
                    }
                    return bArrM30697S;
                } catch (Throwable th) {
                    try {
                        bufferedWriter.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Throwable th5) {
            try {
                iLogger.mo30529b(EnumC7422f3.ERROR, "Could not serialize replay recording", th5);
                return null;
            } finally {
                if (file != null) {
                    if (z10) {
                        AbstractC7686i.m33389a(file.getParentFile());
                    } else {
                        file.delete();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ byte[] m30701d(InterfaceC7419f0 interfaceC7419f0, C7387c c7387c) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, f27749d));
            try {
                interfaceC7419f0.mo30263a(c7387c, bufferedWriter);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                bufferedWriter.close();
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                try {
                    bufferedWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ byte[] m30712o(InterfaceC7419f0 interfaceC7419f0, AbstractC7479j2 abstractC7479j2) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, f27749d));
            try {
                interfaceC7419f0.mo30263a(abstractC7479j2, bufferedWriter);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                bufferedWriter.close();
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                try {
                    bufferedWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ byte[] m30713p(File file, long j10, C7712v1 c7712v1, InterfaceC7419f0 interfaceC7419f0) throws C7417b {
        if (!file.exists()) {
            throw new C7417b(String.format("Dropping profiling trace data, because the file '%s' doesn't exists", file.getName()));
        }
        String strM33510f = AbstractC7715a.m33510f(AbstractC7686i.m33390b(file.getPath(), j10), 3);
        if (strM33510f.isEmpty()) {
            throw new C7417b("Profiling trace file is empty");
        }
        c7712v1.m33502F(strM33510f);
        c7712v1.m33501E();
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, f27749d));
                    try {
                        interfaceC7419f0.mo30263a(c7712v1, bufferedWriter);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        bufferedWriter.close();
                        byteArrayOutputStream.close();
                        file.delete();
                        return byteArray;
                    } catch (Throwable th) {
                        try {
                            bufferedWriter.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                file.delete();
                throw th5;
            }
        } catch (IOException e10) {
            throw new C7417b(String.format("Failed to serialize profiling trace data\n%s", e10.getMessage()));
        }
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ byte[] m30717t(InterfaceC7419f0 interfaceC7419f0, C7517n3 c7517n3) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, f27749d));
            try {
                interfaceC7419f0.mo30263a(c7517n3, bufferedWriter);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                bufferedWriter.close();
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                try {
                    bufferedWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ byte[] m30719v(InterfaceC7419f0 interfaceC7419f0, C7480j3 c7480j3) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, f27749d));
            try {
                interfaceC7419f0.mo30263a(c7480j3, bufferedWriter);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                bufferedWriter.close();
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                try {
                    bufferedWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ byte[] m30720w(InterfaceC7419f0 interfaceC7419f0, C6974L3 c6974l3) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, f27749d));
            try {
                interfaceC7419f0.mo30263a(c6974l3, bufferedWriter);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                bufferedWriter.close();
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                try {
                    bufferedWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: x */
    public static /* synthetic */ byte[] m30721x(File file, C7584r1 c7584r1, InterfaceC7030X interfaceC7030X, InterfaceC7419f0 interfaceC7419f0) throws C7417b {
        if (!file.exists()) {
            throw new C7417b(String.format("Dropping profile chunk, because the file '%s' doesn't exists", file.getName()));
        }
        if (!"java".equals(c7584r1.m32985p())) {
            String strM33510f = AbstractC7715a.m33510f(AbstractC7686i.m33390b(file.getPath(), 52428800L), 3);
            if (strM33510f.isEmpty()) {
                throw new C7417b("Profiling trace file is empty");
            }
            c7584r1.m32988s(strM33510f);
        } else {
            if (C6986O0.m30596b().equals(interfaceC7030X)) {
                throw new C7417b("No ProfileConverter available, dropping chunk.");
            }
            try {
                c7584r1.m32989t(interfaceC7030X.mo30597a(file.getAbsolutePath()));
            } catch (Exception e10) {
                throw new C7417b("Profile conversion failed", e10);
            }
        }
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, f27749d));
                    try {
                        interfaceC7419f0.mo30263a(c7584r1, bufferedWriter);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        bufferedWriter.close();
                        byteArrayOutputStream.close();
                        file.delete();
                        return byteArray;
                    } catch (Throwable th) {
                        try {
                            bufferedWriter.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (IOException e11) {
                throw new C7417b(String.format("Failed to serialize profile chunk\n%s", e11.getMessage()));
            }
        } catch (Throwable th5) {
            file.delete();
            throw th5;
        }
    }

    /* JADX INFO: renamed from: L */
    public C7387c m30724L(InterfaceC7419f0 interfaceC7419f0) throws IOException {
        C7017U2 c7017u2 = this.f27750a;
        if (c7017u2 == null || c7017u2.m30737b() != EnumC7414e3.ClientReport) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(m30725M()), f27749d));
        try {
            C7387c c7387c = (C7387c) interfaceC7419f0.mo30265c(bufferedReader, C7387c.class);
            bufferedReader.close();
            return c7387c;
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: M */
    public byte[] m30725M() {
        Callable callable;
        if (this.f27752c == null && (callable = this.f27751b) != null) {
            this.f27752c = (byte[]) callable.call();
        }
        return this.f27752c;
    }

    /* JADX INFO: renamed from: N */
    public C7023V2 m30726N(InterfaceC7419f0 interfaceC7419f0) throws IOException {
        C7017U2 c7017u2 = this.f27750a;
        if (c7017u2 == null || c7017u2.m30737b() != EnumC7414e3.Event) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(m30725M()), f27749d));
        try {
            C7023V2 c7023v2 = (C7023V2) interfaceC7419f0.mo30265c(bufferedReader, C7023V2.class);
            bufferedReader.close();
            return c7023v2;
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: O */
    public C7017U2 m30727O() {
        return this.f27750a;
    }

    /* JADX INFO: renamed from: P */
    public C7480j3 m30728P(InterfaceC7419f0 interfaceC7419f0) throws IOException {
        C7017U2 c7017u2 = this.f27750a;
        if (c7017u2 == null || c7017u2.m30737b() != EnumC7414e3.Log) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(m30725M()), f27749d));
        try {
            C7480j3 c7480j3 = (C7480j3) interfaceC7419f0.mo30265c(bufferedReader, C7480j3.class);
            bufferedReader.close();
            return c7480j3;
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: Q */
    public C7517n3 m30729Q(InterfaceC7419f0 interfaceC7419f0) throws IOException {
        C7017U2 c7017u2 = this.f27750a;
        if (c7017u2 == null || c7017u2.m30737b() != EnumC7414e3.TraceMetric) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(m30725M()), f27749d));
        try {
            C7517n3 c7517n3 = (C7517n3) interfaceC7419f0.mo30265c(bufferedReader, C7517n3.class);
            bufferedReader.close();
            return c7517n3;
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: R */
    public C7541E m30730R(InterfaceC7419f0 interfaceC7419f0) throws IOException {
        C7017U2 c7017u2 = this.f27750a;
        if (c7017u2 == null || c7017u2.m30737b() != EnumC7414e3.Transaction) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(m30725M()), f27749d));
        try {
            C7541E c7541e = (C7541E) interfaceC7419f0.mo30265c(bufferedReader, C7541E.class);
            bufferedReader.close();
            return c7541e;
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    C7012T2(C7017U2 c7017u2, Callable callable) {
        this.f27750a = (C7017U2) AbstractC7706w.m33458c(c7017u2, "SentryEnvelopeItemHeader is required.");
        this.f27751b = (Callable) AbstractC7706w.m33458c(callable, "DataFactory is required.");
        this.f27752c = null;
    }
}
