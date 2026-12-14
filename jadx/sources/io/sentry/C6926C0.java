package io.sentry;

import io.sentry.clientreport.C7387c;
import io.sentry.profilemeasurements.C7531a;
import io.sentry.profilemeasurements.C7532b;
import io.sentry.protocol.C7536A;
import io.sentry.protocol.C7537B;
import io.sentry.protocol.C7538C;
import io.sentry.protocol.C7539D;
import io.sentry.protocol.C7541E;
import io.sentry.protocol.C7545I;
import io.sentry.protocol.C7546J;
import io.sentry.protocol.C7547K;
import io.sentry.protocol.C7548a;
import io.sentry.protocol.C7549b;
import io.sentry.protocol.C7550c;
import io.sentry.protocol.C7551d;
import io.sentry.protocol.C7552e;
import io.sentry.protocol.C7555h;
import io.sentry.protocol.C7556i;
import io.sentry.protocol.C7557j;
import io.sentry.protocol.C7558k;
import io.sentry.protocol.C7559l;
import io.sentry.protocol.C7560m;
import io.sentry.protocol.C7561n;
import io.sentry.protocol.C7562o;
import io.sentry.protocol.C7567q;
import io.sentry.protocol.C7568r;
import io.sentry.protocol.C7569s;
import io.sentry.protocol.C7575y;
import io.sentry.protocol.C7576z;
import io.sentry.protocol.DebugImage;
import io.sentry.rrweb.C7615a;
import io.sentry.rrweb.C7619e;
import io.sentry.rrweb.C7620f;
import io.sentry.rrweb.C7621g;
import io.sentry.rrweb.C7623i;
import io.sentry.rrweb.C7624j;
import io.sentry.rrweb.EnumC7617c;
import io.sentry.util.AbstractC7706w;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.C0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6926C0 implements InterfaceC7419f0 {

    /* JADX INFO: renamed from: c */
    private static final Charset f27497c = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    private final C7725w3 f27498a;

    /* JADX INFO: renamed from: b */
    private final Map f27499b;

    public C6926C0(C7725w3 c7725w3) {
        this.f27498a = c7725w3;
        HashMap map = new HashMap();
        this.f27499b = map;
        map.put(C7548a.class, new C7548a.a());
        map.put(C7410e.class, new C7410e.a());
        map.put(C7549b.class, new C7549b.a());
        map.put(C7550c.class, new C7550c.a());
        map.put(DebugImage.class, new DebugImage.C7540a());
        map.put(C7551d.class, new C7551d.a());
        map.put(C7552e.class, new C7552e.a());
        map.put(C7552e.b.class, new C7552e.b.a());
        map.put(C7555h.class, new C7555h.a());
        map.put(C7557j.class, new C7557j.a());
        map.put(C7538C.b.class, new C7538C.b.a());
        map.put(C7558k.class, new C7558k.a());
        map.put(C7559l.class, new C7559l.a());
        map.put(C7560m.class, new C7560m.a());
        map.put(C7561n.class, new C7561n.a());
        map.put(C7584r1.class, new C7584r1.b());
        map.put(C7627s1.class, new C7627s1.a());
        map.put(C7712v1.class, new C7712v1.b());
        map.put(C7723w1.class, new C7723w1.a());
        map.put(C7531a.class, new C7531a.a());
        map.put(C7532b.class, new C7532b.a());
        map.put(C7562o.class, new C7562o.a());
        map.put(C6917A1.class, new C6917A1.b());
        map.put(C7615a.class, new C7615a.a());
        map.put(EnumC7617c.class, new EnumC7617c.a());
        map.put(C7619e.class, new C7619e.a());
        map.put(C7620f.class, new C7620f.a());
        map.put(C7621g.class, new C7621g.a());
        map.put(C7623i.class, new C7623i.a());
        map.put(C7624j.class, new C7624j.a());
        map.put(C7567q.class, new C7567q.a());
        map.put(C7568r.class, new C7568r.a());
        map.put(C7585r2.class, new C7585r2.a());
        map.put(C7017U2.class, new C7017U2.a());
        map.put(C7023V2.class, new C7023V2.a());
        map.put(C7569s.class, new C7569s.a());
        map.put(EnumC7414e3.class, new EnumC7414e3.a());
        map.put(EnumC7422f3.class, new EnumC7422f3.a());
        map.put(C7432g3.class, new C7432g3.a());
        map.put(C7480j3.class, new C7480j3.a());
        map.put(C7517n3.class, new C7517n3.a());
        map.put(C7575y.class, new C7575y.a());
        map.put(C7576z.class, new C7576z.a());
        map.put(C7730x3.class, new C7730x3.a());
        map.put(C7536A.class, new C7536A.a());
        map.put(C7537B.class, new C7537B.a());
        map.put(C7538C.class, new C7538C.a());
        map.put(C7437h2.class, new C7437h2.a());
        map.put(C7539D.class, new C7539D.a());
        map.put(C7541E.class, new C7541E.a());
        map.put(C6974L3.class, new C6974L3.a());
        map.put(C6999Q3.class, new C6999Q3.a());
        map.put(C7024V3.class, new C7024V3.a());
        map.put(EnumC7034X3.class, new EnumC7034X3.a());
        map.put(C7545I.class, new C7545I.a());
        map.put(C7556i.class, new C7556i.a());
        map.put(C7481j4.class, new C7481j4.a());
        map.put(C7387c.class, new C7387c.a());
        map.put(C7547K.class, new C7547K.a());
        map.put(C7546J.class, new C7546J.a());
    }

    /* JADX INFO: renamed from: g */
    private boolean m30261g(Class cls) {
        return cls.isArray() || Collection.class.isAssignableFrom(cls) || String.class.isAssignableFrom(cls) || Map.class.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: h */
    private String m30262h(Object obj, boolean z10) {
        StringWriter stringWriter = new StringWriter();
        C7737z0 c7737z0 = new C7737z0(stringWriter, this.f27498a.getMaxDepth());
        if (z10) {
            c7737z0.mo32392g("\t");
        }
        c7737z0.mo32394i(this.f27498a.getLogger(), obj);
        return stringWriter.toString();
    }

    @Override // io.sentry.InterfaceC7419f0
    /* JADX INFO: renamed from: a */
    public void mo30263a(Object obj, Writer writer) throws IOException {
        AbstractC7706w.m33458c(obj, "The entity is required.");
        AbstractC7706w.m33458c(writer, "The Writer object is required.");
        ILogger logger = this.f27498a.getLogger();
        EnumC7422f3 enumC7422f3 = EnumC7422f3.DEBUG;
        if (logger.mo30531d(enumC7422f3)) {
            this.f27498a.getLogger().mo30530c(enumC7422f3, "Serializing object: %s", m30262h(obj, this.f27498a.isEnablePrettySerializationOutput()));
        }
        new C7737z0(writer, this.f27498a.getMaxDepth()).mo32394i(this.f27498a.getLogger(), obj);
        writer.flush();
    }

    @Override // io.sentry.InterfaceC7419f0
    /* JADX INFO: renamed from: b */
    public void mo30264b(C7580q2 c7580q2, OutputStream outputStream) throws IOException {
        AbstractC7706w.m33458c(c7580q2, "The SentryEnvelope object is required.");
        AbstractC7706w.m33458c(outputStream, "The Stream object is required.");
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new BufferedOutputStream(outputStream), f27497c));
        try {
            c7580q2.m32968b().serialize(new C7737z0(bufferedWriter, this.f27498a.getMaxDepth()), this.f27498a.getLogger());
            bufferedWriter.write("\n");
            for (C7012T2 c7012t2 : c7580q2.m32969c()) {
                try {
                    byte[] bArrM30725M = c7012t2.m30725M();
                    c7012t2.m30727O().serialize(new C7737z0(bufferedWriter, this.f27498a.getMaxDepth()), this.f27498a.getLogger());
                    bufferedWriter.write("\n");
                    bufferedWriter.flush();
                    outputStream.write(bArrM30725M);
                    bufferedWriter.write("\n");
                } catch (Exception e10) {
                    this.f27498a.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to create envelope item. Dropping it.", e10);
                }
            }
            bufferedWriter.flush();
        } catch (Throwable th) {
            bufferedWriter.flush();
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC7419f0
    /* JADX INFO: renamed from: c */
    public Object mo30265c(Reader reader, Class cls) {
        Object objMo32312n1;
        try {
            C7727x0 c7727x0 = new C7727x0(reader);
            try {
                InterfaceC7583r0 interfaceC7583r0 = (InterfaceC7583r0) this.f27499b.get(cls);
                if (interfaceC7583r0 != null) {
                    objMo32312n1 = cls.cast(interfaceC7583r0.mo30240a(c7727x0, this.f27498a.getLogger()));
                } else {
                    if (!m30261g(cls)) {
                        c7727x0.close();
                        return null;
                    }
                    objMo32312n1 = c7727x0.mo32312n1();
                }
                c7727x0.close();
                return objMo32312n1;
            } catch (Throwable th) {
                try {
                    c7727x0.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e10) {
            this.f27498a.getLogger().mo30529b(EnumC7422f3.ERROR, "Error when deserializing", e10);
            return null;
        }
    }

    @Override // io.sentry.InterfaceC7419f0
    /* JADX INFO: renamed from: d */
    public C7580q2 mo30266d(InputStream inputStream) {
        AbstractC7706w.m33458c(inputStream, "The InputStream object is required.");
        try {
            return this.f27498a.getEnvelopeReader().mo30572a(inputStream);
        } catch (IOException e10) {
            this.f27498a.getLogger().mo30529b(EnumC7422f3.ERROR, "Error deserializing envelope.", e10);
            return null;
        }
    }

    @Override // io.sentry.InterfaceC7419f0
    /* JADX INFO: renamed from: e */
    public Object mo30267e(Reader reader, Class cls, InterfaceC7583r0 interfaceC7583r0) {
        try {
            C7727x0 c7727x0 = new C7727x0(reader);
            try {
                Object objMo32312n1 = (!Collection.class.isAssignableFrom(cls) || interfaceC7583r0 == null) ? c7727x0.mo32312n1() : c7727x0.mo32316u1(this.f27498a.getLogger(), interfaceC7583r0);
                c7727x0.close();
                return objMo32312n1;
            } catch (Throwable th) {
                try {
                    c7727x0.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            this.f27498a.getLogger().mo30529b(EnumC7422f3.ERROR, "Error when deserializing", th3);
            return null;
        }
    }

    @Override // io.sentry.InterfaceC7419f0
    /* JADX INFO: renamed from: f */
    public String mo30268f(Map map) {
        return m30262h(map, false);
    }
}
