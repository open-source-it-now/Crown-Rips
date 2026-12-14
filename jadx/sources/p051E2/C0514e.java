package p051E2;

import java.util.List;
import p098I1.AbstractC0924k;
import p146M1.AbstractC1460a;
import p316a3.InterfaceC3202a;

/* JADX INFO: renamed from: E2.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0514e {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0512c f1679a;

    /* JADX INFO: renamed from: b */
    private final int f1680b;

    /* JADX INFO: renamed from: c */
    private String f1681c;

    /* JADX INFO: renamed from: d */
    private AbstractC1460a f1682d;

    /* JADX INFO: renamed from: e */
    private List f1683e;

    C0514e(C0515f c0515f) {
        this.f1679a = (InterfaceC0512c) AbstractC0924k.m3502g(c0515f.m2067e());
        this.f1680b = c0515f.m2066d();
        this.f1682d = c0515f.m2068f();
        this.f1683e = c0515f.m2065c();
        c0515f.m2064b();
        this.f1681c = c0515f.m2069g();
    }

    /* JADX INFO: renamed from: b */
    public static C0514e m2057b(InterfaceC0512c interfaceC0512c) {
        return new C0514e(interfaceC0512c);
    }

    /* JADX INFO: renamed from: f */
    public static C0515f m2058f(InterfaceC0512c interfaceC0512c) {
        return new C0515f(interfaceC0512c);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m2059a() {
        AbstractC1460a.m5390v(this.f1682d);
        this.f1682d = null;
        AbstractC1460a.m5381A(this.f1683e);
        this.f1683e = null;
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC3202a m2060c() {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC0512c m2061d() {
        return this.f1679a;
    }

    /* JADX INFO: renamed from: e */
    public String m2062e() {
        return this.f1681c;
    }

    private C0514e(InterfaceC0512c interfaceC0512c) {
        this.f1679a = (InterfaceC0512c) AbstractC0924k.m3502g(interfaceC0512c);
        this.f1680b = 0;
    }
}
