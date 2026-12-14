package io.sentry;

import io.sentry.protocol.C7542F;
import io.sentry.protocol.C7548a;
import io.sentry.protocol.C7549b;
import io.sentry.protocol.C7550c;
import io.sentry.protocol.C7552e;
import io.sentry.protocol.C7554g;
import io.sentry.protocol.C7557j;
import io.sentry.protocol.C7561n;
import io.sentry.protocol.C7563p;
import io.sentry.protocol.C7576z;
import java.util.Enumeration;
import java.util.Set;

/* JADX INFO: renamed from: io.sentry.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7428g extends C7550c {

    /* JADX INFO: renamed from: c */
    private final C7550c f29120c;

    /* JADX INFO: renamed from: d */
    private final C7550c f29121d;

    /* JADX INFO: renamed from: e */
    private final C7550c f29122e;

    /* JADX INFO: renamed from: f */
    private final EnumC6957I1 f29123f;

    /* JADX INFO: renamed from: io.sentry.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f29124a;

        static {
            int[] iArr = new int[EnumC6957I1.values().length];
            f29124a = iArr;
            try {
                iArr[EnumC6957I1.CURRENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29124a[EnumC6957I1.ISOLATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29124a[EnumC6957I1.GLOBAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C7428g(C7550c c7550c, C7550c c7550c2, C7550c c7550c3, EnumC6957I1 enumC6957I1) {
        this.f29120c = c7550c;
        this.f29121d = c7550c2;
        this.f29122e = c7550c3;
        this.f29123f = enumC6957I1;
    }

    /* JADX INFO: renamed from: B */
    private C7550c m32157B() {
        int i10 = a.f29124a[this.f29123f.ordinal()];
        if (i10 == 1) {
            return this.f29122e;
        }
        if (i10 != 2) {
            return i10 != 3 ? this.f29122e : this.f29120c;
        }
        return this.f29121d;
    }

    /* JADX INFO: renamed from: C */
    private C7550c m32158C() {
        C7550c c7550c = new C7550c();
        c7550c.mo32170m(this.f29120c);
        c7550c.mo32170m(this.f29121d);
        c7550c.mo32170m(this.f29122e);
        return c7550c;
    }

    @Override // io.sentry.protocol.C7550c
    /* JADX INFO: renamed from: a */
    public boolean mo32159a(Object obj) {
        return this.f29120c.mo32159a(obj) || this.f29121d.mo32159a(obj) || this.f29122e.mo32159a(obj);
    }

    @Override // io.sentry.protocol.C7550c
    /* JADX INFO: renamed from: b */
    public Set mo32160b() {
        return m32158C().mo32160b();
    }

    @Override // io.sentry.protocol.C7550c
    /* JADX INFO: renamed from: c */
    public Object mo32161c(Object obj) {
        Object objMo32161c = this.f29122e.mo32161c(obj);
        if (objMo32161c != null) {
            return objMo32161c;
        }
        Object objMo32161c2 = this.f29121d.mo32161c(obj);
        return objMo32161c2 != null ? objMo32161c2 : this.f29120c.mo32161c(obj);
    }

    @Override // io.sentry.protocol.C7550c
    /* JADX INFO: renamed from: d */
    public C7548a mo32162d() {
        C7548a c7548aMo32162d = this.f29122e.mo32162d();
        if (c7548aMo32162d != null) {
            return c7548aMo32162d;
        }
        C7548a c7548aMo32162d2 = this.f29121d.mo32162d();
        return c7548aMo32162d2 != null ? c7548aMo32162d2 : this.f29120c.mo32162d();
    }

    @Override // io.sentry.protocol.C7550c
    /* JADX INFO: renamed from: e */
    public C7552e mo32163e() {
        C7552e c7552eMo32163e = this.f29122e.mo32163e();
        if (c7552eMo32163e != null) {
            return c7552eMo32163e;
        }
        C7552e c7552eMo32163e2 = this.f29121d.mo32163e();
        return c7552eMo32163e2 != null ? c7552eMo32163e2 : this.f29120c.mo32163e();
    }

    @Override // io.sentry.protocol.C7550c
    /* JADX INFO: renamed from: f */
    public C7554g mo32164f() {
        C7554g c7554gMo32164f = this.f29122e.mo32164f();
        if (c7554gMo32164f != null) {
            return c7554gMo32164f;
        }
        C7554g c7554gMo32164f2 = this.f29121d.mo32164f();
        return c7554gMo32164f2 != null ? c7554gMo32164f2 : this.f29120c.mo32164f();
    }

    @Override // io.sentry.protocol.C7550c
    /* JADX INFO: renamed from: h */
    public C7561n mo32165h() {
        C7561n c7561nMo32165h = this.f29122e.mo32165h();
        if (c7561nMo32165h != null) {
            return c7561nMo32165h;
        }
        C7561n c7561nMo32165h2 = this.f29121d.mo32165h();
        return c7561nMo32165h2 != null ? c7561nMo32165h2 : this.f29120c.mo32165h();
    }

    @Override // io.sentry.protocol.C7550c
    /* JADX INFO: renamed from: i */
    public C7576z mo32166i() {
        C7576z c7576zMo32166i = this.f29122e.mo32166i();
        if (c7576zMo32166i != null) {
            return c7576zMo32166i;
        }
        C7576z c7576zMo32166i2 = this.f29121d.mo32166i();
        return c7576zMo32166i2 != null ? c7576zMo32166i2 : this.f29120c.mo32166i();
    }

    @Override // io.sentry.protocol.C7550c
    /* JADX INFO: renamed from: j */
    public C6999Q3 mo32167j() {
        C6999Q3 c6999q3Mo32167j = this.f29122e.mo32167j();
        if (c6999q3Mo32167j != null) {
            return c6999q3Mo32167j;
        }
        C6999Q3 c6999q3Mo32167j2 = this.f29121d.mo32167j();
        return c6999q3Mo32167j2 != null ? c6999q3Mo32167j2 : this.f29120c.mo32167j();
    }

    @Override // io.sentry.protocol.C7550c
    /* JADX INFO: renamed from: k */
    public Enumeration mo32168k() {
        return m32158C().mo32168k();
    }

    @Override // io.sentry.protocol.C7550c
    /* JADX INFO: renamed from: l */
    public Object mo32169l(String str, Object obj) {
        return m32157B().mo32169l(str, obj);
    }

    @Override // io.sentry.protocol.C7550c
    /* JADX INFO: renamed from: m */
    public void mo32170m(C7550c c7550c) {
        m32157B().mo32170m(c7550c);
    }

    @Override // io.sentry.protocol.C7550c
    /* JADX INFO: renamed from: n */
    public Object mo32171n(Object obj) {
        return m32157B().mo32171n(obj);
    }

    @Override // io.sentry.protocol.C7550c
    /* JADX INFO: renamed from: o */
    public void mo32172o(C7548a c7548a) {
        m32157B().mo32172o(c7548a);
    }

    @Override // io.sentry.protocol.C7550c
    /* JADX INFO: renamed from: p */
    public void mo32173p(C7549b c7549b) {
        m32157B().mo32173p(c7549b);
    }

    @Override // io.sentry.protocol.C7550c
    /* JADX INFO: renamed from: q */
    public void mo32174q(C7552e c7552e) {
        m32157B().mo32174q(c7552e);
    }

    @Override // io.sentry.protocol.C7550c
    /* JADX INFO: renamed from: r */
    public void mo32175r(C7554g c7554g) {
        m32157B().mo32175r(c7554g);
    }

    @Override // io.sentry.protocol.C7550c, io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        m32158C().serialize(interfaceC7484k1, iLogger);
    }

    @Override // io.sentry.protocol.C7550c
    /* JADX INFO: renamed from: t */
    public void mo32176t(C7557j c7557j) {
        m32157B().mo32176t(c7557j);
    }

    @Override // io.sentry.protocol.C7550c
    /* JADX INFO: renamed from: u */
    public void mo32177u(C7561n c7561n) {
        m32157B().mo32177u(c7561n);
    }

    @Override // io.sentry.protocol.C7550c
    /* JADX INFO: renamed from: w */
    public void mo32178w(C7563p c7563p) {
        m32157B().mo32178w(c7563p);
    }

    @Override // io.sentry.protocol.C7550c
    /* JADX INFO: renamed from: x */
    public void mo32179x(C7576z c7576z) {
        m32157B().mo32179x(c7576z);
    }

    @Override // io.sentry.protocol.C7550c
    /* JADX INFO: renamed from: y */
    public void mo32180y(C7542F c7542f) {
        m32157B().mo32180y(c7542f);
    }

    @Override // io.sentry.protocol.C7550c
    /* JADX INFO: renamed from: z */
    public void mo32181z(C6999Q3 c6999q3) {
        m32157B().mo32181z(c6999q3);
    }
}
