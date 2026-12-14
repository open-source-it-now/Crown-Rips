package io.sentry;

import io.sentry.protocol.C7541E;
import io.sentry.protocol.C7576z;

/* JADX INFO: renamed from: io.sentry.z3 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7740z3 implements InterfaceC6925C {

    /* JADX INFO: renamed from: a */
    private final String f30031a;

    /* JADX INFO: renamed from: b */
    private final String f30032b;

    public C7740z3(String str, String str2) {
        this.f30031a = str;
        this.f30032b = str2;
    }

    /* JADX INFO: renamed from: a */
    private AbstractC7479j2 m33717a(AbstractC7479j2 abstractC7479j2) {
        if (abstractC7479j2.m32349C().mo32166i() == null) {
            abstractC7479j2.m32349C().mo32179x(new C7576z());
        }
        C7576z c7576zMo32166i = abstractC7479j2.m32349C().mo32166i();
        if (c7576zMo32166i != null && c7576zMo32166i.m32960d() == null && c7576zMo32166i.m32961e() == null) {
            c7576zMo32166i.m32962f(this.f30032b);
            c7576zMo32166i.m32964h(this.f30031a);
        }
        return abstractC7479j2;
    }

    @Override // io.sentry.InterfaceC6925C
    /* JADX INFO: renamed from: g */
    public C7023V2 mo30259g(C7023V2 c7023v2, C6950H c6950h) {
        return (C7023V2) m33717a(c7023v2);
    }

    @Override // io.sentry.InterfaceC6925C
    /* JADX INFO: renamed from: h */
    public C7541E mo30260h(C7541E c7541e, C6950H c6950h) {
        return (C7541E) m33717a(c7541e);
    }

    public C7740z3() {
        this(System.getProperty("java.version"), System.getProperty("java.vendor"));
    }
}
