package p051E2;

import java.util.List;
import p146M1.AbstractC1460a;
import p316a3.InterfaceC3202a;

/* JADX INFO: renamed from: E2.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0515f {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0512c f1684a;

    /* JADX INFO: renamed from: b */
    private AbstractC1460a f1685b;

    /* JADX INFO: renamed from: c */
    private List f1686c;

    /* JADX INFO: renamed from: d */
    private int f1687d;

    /* JADX INFO: renamed from: e */
    private String f1688e;

    C0515f(InterfaceC0512c interfaceC0512c) {
        this.f1684a = interfaceC0512c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public C0514e m2063a() {
        try {
            return new C0514e(this);
        } finally {
            AbstractC1460a.m5390v(this.f1685b);
            this.f1685b = null;
            AbstractC1460a.m5381A(this.f1686c);
            this.f1686c = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC3202a m2064b() {
        return null;
    }

    /* JADX INFO: renamed from: c */
    public List m2065c() {
        return AbstractC1460a.m5389p(this.f1686c);
    }

    /* JADX INFO: renamed from: d */
    public int m2066d() {
        return this.f1687d;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC0512c m2067e() {
        return this.f1684a;
    }

    /* JADX INFO: renamed from: f */
    public AbstractC1460a m2068f() {
        return AbstractC1460a.m5388o(this.f1685b);
    }

    /* JADX INFO: renamed from: g */
    public String m2069g() {
        return this.f1688e;
    }

    /* JADX INFO: renamed from: i */
    public C0515f m2071i(List list) {
        this.f1686c = AbstractC1460a.m5389p(list);
        return this;
    }

    /* JADX INFO: renamed from: j */
    public C0515f m2072j(int i10) {
        this.f1687d = i10;
        return this;
    }

    /* JADX INFO: renamed from: k */
    public C0515f m2073k(AbstractC1460a abstractC1460a) {
        this.f1685b = AbstractC1460a.m5388o(abstractC1460a);
        return this;
    }

    /* JADX INFO: renamed from: l */
    public C0515f m2074l(String str) {
        this.f1688e = str;
        return this;
    }

    /* JADX INFO: renamed from: h */
    public C0515f m2070h(InterfaceC3202a interfaceC3202a) {
        return this;
    }
}
