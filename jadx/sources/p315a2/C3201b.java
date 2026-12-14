package p315a2;

import java.io.Closeable;
import p182P1.InterfaceC1897b;
import p207R2.InterfaceC2143m;
import p379f2.InterfaceC6424F;
import p579v2.C9213a;
import p579v2.C9222j;
import p579v2.EnumC9217e;
import p579v2.EnumC9226n;
import p579v2.InterfaceC9214b;
import p579v2.InterfaceC9221i;

/* JADX INFO: renamed from: a2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3201b extends C9213a implements Closeable, InterfaceC6424F {

    /* JADX INFO: renamed from: c */
    private final InterfaceC1897b f11465c;

    /* JADX INFO: renamed from: d */
    private final C9222j f11466d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC9221i f11467e;

    /* JADX INFO: renamed from: f */
    private InterfaceC9221i f11468f;

    /* JADX INFO: renamed from: i */
    private final boolean f11469i;

    public C3201b(InterfaceC1897b interfaceC1897b, C9222j c9222j, InterfaceC9221i interfaceC9221i) {
        this(interfaceC1897b, c9222j, interfaceC9221i, true);
    }

    /* JADX INFO: renamed from: B */
    private void m12460B(C9222j c9222j, long j10) {
        c9222j.m39625R(false);
        c9222j.m39619L(j10);
        m12461C0(c9222j, EnumC9226n.INVISIBLE);
    }

    /* JADX INFO: renamed from: C0 */
    private void m12461C0(C9222j c9222j, EnumC9226n enumC9226n) {
        this.f11467e.mo12148a(c9222j, enumC9226n);
        InterfaceC9221i interfaceC9221i = this.f11468f;
        if (interfaceC9221i != null) {
            interfaceC9221i.mo12148a(c9222j, enumC9226n);
        }
    }

    /* JADX INFO: renamed from: x0 */
    private void m12462x0(C9222j c9222j, EnumC9217e enumC9217e) {
        c9222j.m39615H(enumC9217e);
        this.f11467e.mo12149b(c9222j, enumC9217e);
        InterfaceC9221i interfaceC9221i = this.f11468f;
        if (interfaceC9221i != null) {
            interfaceC9221i.mo12149b(c9222j, enumC9217e);
        }
    }

    @Override // p579v2.C9213a, p579v2.InterfaceC9214b
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void mo12466c(String str, InterfaceC2143m interfaceC2143m) {
        long jNow = this.f11465c.now();
        C9222j c9222j = this.f11466d;
        c9222j.m39610C(jNow);
        c9222j.m39609B(str);
        c9222j.m39614G(interfaceC2143m);
        m12462x0(c9222j, EnumC9217e.INTERMEDIATE_AVAILABLE);
    }

    /* JADX INFO: renamed from: F */
    public void m12464F(C9222j c9222j, long j10) {
        c9222j.m39625R(true);
        c9222j.m39624Q(j10);
        m12461C0(c9222j, EnumC9226n.VISIBLE);
    }

    /* JADX INFO: renamed from: U */
    public void m12465U() {
        this.f11466d.m39627w();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m12465U();
    }

    @Override // p379f2.InterfaceC6424F
    /* JADX INFO: renamed from: g */
    public void mo12467g(boolean z10) {
        if (z10) {
            m12464F(this.f11466d, this.f11465c.now());
        } else {
            m12460B(this.f11466d, this.f11465c.now());
        }
    }

    @Override // p579v2.C9213a, p579v2.InterfaceC9214b
    /* JADX INFO: renamed from: h */
    public void mo12468h(String str, Object obj, InterfaceC9214b.a aVar) {
        long jNow = this.f11465c.now();
        C9222j c9222j = this.f11466d;
        c9222j.m39628x();
        c9222j.m39611D(jNow);
        c9222j.m39609B(str);
        c9222j.m39629y(obj);
        c9222j.m39613F(aVar);
        m12462x0(c9222j, EnumC9217e.REQUESTED);
        if (this.f11469i) {
            m12464F(c9222j, jNow);
        }
    }

    @Override // p579v2.C9213a, p579v2.InterfaceC9214b
    /* JADX INFO: renamed from: o */
    public void mo12470o(String str, InterfaceC9214b.a aVar) {
        long jNow = this.f11465c.now();
        C9222j c9222j = this.f11466d;
        c9222j.m39613F(aVar);
        c9222j.m39609B(str);
        m12462x0(c9222j, EnumC9217e.RELEASED);
        if (this.f11469i) {
            m12460B(c9222j, jNow);
        }
    }

    @Override // p579v2.C9213a, p579v2.InterfaceC9214b
    /* JADX INFO: renamed from: p */
    public void mo12471p(String str, Throwable th, InterfaceC9214b.a aVar) {
        long jNow = this.f11465c.now();
        C9222j c9222j = this.f11466d;
        c9222j.m39613F(aVar);
        c9222j.m39630z(jNow);
        c9222j.m39609B(str);
        c9222j.m39612E(th);
        m12462x0(c9222j, EnumC9217e.ERROR);
        m12460B(c9222j, jNow);
    }

    @Override // p579v2.C9213a, p579v2.InterfaceC9214b
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void mo12469j(String str, InterfaceC2143m interfaceC2143m, InterfaceC9214b.a aVar) {
        long jNow = this.f11465c.now();
        C9222j c9222j = this.f11466d;
        c9222j.m39613F(aVar);
        c9222j.m39608A(jNow);
        c9222j.m39617J(jNow);
        c9222j.m39609B(str);
        c9222j.m39614G(interfaceC2143m);
        m12462x0(c9222j, EnumC9217e.SUCCESS);
    }

    public C3201b(InterfaceC1897b interfaceC1897b, C9222j c9222j, InterfaceC9221i interfaceC9221i, boolean z10) {
        this.f11468f = null;
        this.f11465c = interfaceC1897b;
        this.f11466d = c9222j;
        this.f11467e = interfaceC9221i;
        this.f11469i = z10;
    }

    @Override // p379f2.InterfaceC6424F
    public void onDraw() {
    }
}
