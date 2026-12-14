package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.util.AbstractC7706w;

/* JADX INFO: renamed from: io.sentry.rrweb.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7616b {

    /* JADX INFO: renamed from: a */
    private EnumC7617c f29691a;

    /* JADX INFO: renamed from: b */
    private long f29692b = System.currentTimeMillis();

    /* JADX INFO: renamed from: io.sentry.rrweb.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public boolean m33141a(AbstractC7616b abstractC7616b, String str, InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            str.getClass();
            if (str.equals("type")) {
                abstractC7616b.f29691a = (EnumC7617c) AbstractC7706w.m33458c((EnumC7617c) interfaceC7478j1.mo32308d1(iLogger, new EnumC7617c.a()), "");
                return true;
            }
            if (!str.equals("timestamp")) {
                return false;
            }
            abstractC7616b.f29692b = interfaceC7478j1.nextLong();
            return true;
        }
    }

    /* JADX INFO: renamed from: io.sentry.rrweb.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public void m33142a(AbstractC7616b abstractC7616b, InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
            interfaceC7484k1.mo32397l("type").mo32394i(iLogger, abstractC7616b.f29691a);
            interfaceC7484k1.mo32397l("timestamp").mo32386a(abstractC7616b.f29692b);
        }
    }

    protected AbstractC7616b(EnumC7617c enumC7617c) {
        this.f29691a = enumC7617c;
    }

    /* JADX INFO: renamed from: e */
    public long m33139e() {
        return this.f29692b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC7616b)) {
            return false;
        }
        AbstractC7616b abstractC7616b = (AbstractC7616b) obj;
        return this.f29692b == abstractC7616b.f29692b && this.f29691a == abstractC7616b.f29691a;
    }

    /* JADX INFO: renamed from: f */
    public void m33140f(long j10) {
        this.f29692b = j10;
    }

    public int hashCode() {
        return AbstractC7706w.m33457b(this.f29691a, Long.valueOf(this.f29692b));
    }
}
