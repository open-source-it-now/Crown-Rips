package p147M2;

import android.content.Context;
import com.facebook.imagepipeline.producers.C4381B;
import com.facebook.imagepipeline.producers.C4434n0;
import com.facebook.imagepipeline.producers.InterfaceC4432m0;
import java.util.Set;
import p039D2.C0436e;
import p063F2.C0598b;
import p063F2.InterfaceC0597a;
import p098I1.AbstractC0924k;
import p098I1.InterfaceC0927n;
import p110J1.AbstractC1026a;
import p111J2.AbstractC1032d;
import p111J2.C1033e;
import p123K2.AbstractC1202r;
import p123K2.AbstractC1203s;
import p123K2.AbstractC1206v;
import p123K2.C1205u;
import p123K2.InterfaceC1195k;
import p123K2.InterfaceC1198n;
import p183P2.C1901b;
import p183P2.InterfaceC1902c;
import p195Q2.InterfaceC2065a;
import p255V2.C2641d;
import p255V2.InterfaceC2640c;
import p291Y2.C2918b;
import p303Z2.C3123f;
import p303Z2.C3125h;
import p303Z2.InterfaceC3121d;
import p330b3.C3983a;
import p330b3.C3984b;

/* JADX INFO: renamed from: M2.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1515y {

    /* JADX INFO: renamed from: p */
    private static final Class f5030p = C1515y.class;

    /* JADX INFO: renamed from: q */
    private static C1515y f5031q;

    /* JADX INFO: renamed from: r */
    private static C1510t f5032r;

    /* JADX INFO: renamed from: s */
    private static boolean f5033s;

    /* JADX INFO: renamed from: a */
    private final InterfaceC4432m0 f5034a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1512v f5035b;

    /* JADX INFO: renamed from: c */
    private final C1491a f5036c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0927n f5037d;

    /* JADX INFO: renamed from: e */
    private InterfaceC1198n f5038e;

    /* JADX INFO: renamed from: f */
    private C1205u f5039f;

    /* JADX INFO: renamed from: g */
    private InterfaceC1198n f5040g;

    /* JADX INFO: renamed from: h */
    private C1205u f5041h;

    /* JADX INFO: renamed from: i */
    private InterfaceC1902c f5042i;

    /* JADX INFO: renamed from: j */
    private InterfaceC3121d f5043j;

    /* JADX INFO: renamed from: k */
    private C1471C f5044k;

    /* JADX INFO: renamed from: l */
    private C1490W f5045l;

    /* JADX INFO: renamed from: m */
    private AbstractC1032d f5046m;

    /* JADX INFO: renamed from: n */
    private InterfaceC2640c f5047n;

    /* JADX INFO: renamed from: o */
    private InterfaceC0597a f5048o;

    public C1515y(InterfaceC1512v interfaceC1512v) {
        if (C2918b.m11442d()) {
            C2918b.m11439a("ImagePipelineConfig()");
        }
        InterfaceC1512v interfaceC1512v2 = (InterfaceC1512v) AbstractC0924k.m3502g(interfaceC1512v);
        this.f5035b = interfaceC1512v2;
        this.f5034a = interfaceC1512v2.mo5604F().m5696G() ? new C4381B(interfaceC1512v.mo5606H().mo5526b()) : new C4434n0(interfaceC1512v.mo5606H().mo5526b());
        this.f5036c = new C1491a(interfaceC1512v.mo5611e());
        if (C2918b.m11442d()) {
            C2918b.m11440b();
        }
        this.f5037d = interfaceC1512v2.mo5610d();
        if (interfaceC1512v2.mo5604F().m5690A()) {
            C0436e.m1686e().m1690g(true);
        }
    }

    /* JADX INFO: renamed from: a */
    private C1510t m5734a() {
        C1490W c1490wM5740p = m5740p();
        Set setMo5616j = this.f5035b.mo5616j();
        Set setMo5608b = this.f5035b.mo5608b();
        InterfaceC0927n interfaceC0927nMo5627u = this.f5035b.mo5627u();
        C1205u c1205uM5745e = m5745e();
        C1205u c1205uM5748h = m5748h();
        InterfaceC0927n interfaceC0927n = this.f5037d;
        InterfaceC1195k interfaceC1195kMo5618l = this.f5035b.mo5618l();
        InterfaceC4432m0 interfaceC4432m0 = this.f5034a;
        InterfaceC0927n interfaceC0927nM5721t = this.f5035b.mo5604F().m5721t();
        InterfaceC0927n interfaceC0927nM5698I = this.f5035b.mo5604F().m5698I();
        this.f5035b.mo5601C();
        return new C1510t(c1490wM5740p, setMo5616j, setMo5608b, interfaceC0927nMo5627u, c1205uM5745e, c1205uM5748h, interfaceC0927n, interfaceC1195kMo5618l, interfaceC4432m0, interfaceC0927nM5721t, interfaceC0927nM5698I, null, this.f5035b);
    }

    /* JADX INFO: renamed from: c */
    private InterfaceC0597a m5735c() {
        if (this.f5048o == null) {
            this.f5048o = C0598b.m2375a(m5750m(), this.f5035b.mo5606H(), m5744d(), this.f5035b.mo5604F().m5711j(), this.f5035b.mo5604F().m5723v(), this.f5035b.mo5604F().m5704c(), this.f5035b.mo5604F().m5705d(), this.f5035b.mo5628v());
        }
        return this.f5048o;
    }

    /* JADX INFO: renamed from: i */
    private InterfaceC1902c m5736i() {
        InterfaceC1902c interfaceC1902cMo2373b;
        InterfaceC1902c interfaceC1902cMo2374c;
        if (this.f5042i == null) {
            if (this.f5035b.mo5603E() != null) {
                this.f5042i = this.f5035b.mo5603E();
            } else {
                InterfaceC0597a interfaceC0597aM5735c = m5735c();
                if (interfaceC0597aM5735c != null) {
                    interfaceC1902cMo2373b = interfaceC0597aM5735c.mo2373b();
                    interfaceC1902cMo2374c = interfaceC0597aM5735c.mo2374c();
                } else {
                    interfaceC1902cMo2373b = null;
                    interfaceC1902cMo2374c = null;
                }
                InterfaceC1902c interfaceC1902cM5753r = m5753r();
                this.f5035b.mo5632z();
                this.f5042i = new C1901b(interfaceC1902cMo2373b, interfaceC1902cMo2374c, interfaceC1902cM5753r, m5751n());
            }
        }
        return this.f5042i;
    }

    /* JADX INFO: renamed from: k */
    private InterfaceC3121d m5737k() {
        if (this.f5043j == null) {
            if (this.f5035b.mo5630x() == null && this.f5035b.mo5629w() == null && this.f5035b.mo5604F().m5699J()) {
                this.f5043j = new C3125h(this.f5035b.mo5604F().m5714m());
            } else {
                this.f5043j = new C3123f(this.f5035b.mo5604F().m5714m(), this.f5035b.mo5604F().m5725x(), this.f5035b.mo5630x(), this.f5035b.mo5629w(), this.f5035b.mo5604F().m5695F());
            }
        }
        return this.f5043j;
    }

    /* JADX INFO: renamed from: l */
    public static C1515y m5738l() {
        return (C1515y) AbstractC0924k.m3503h(f5031q, "ImagePipelineFactory was not initialized!");
    }

    /* JADX INFO: renamed from: o */
    private C1471C m5739o() {
        if (this.f5044k == null) {
            this.f5044k = this.f5035b.mo5604F().m5717p().mo5733a(this.f5035b.getContext(), this.f5035b.mo5607a().m9625k(), m5736i(), this.f5035b.mo5622p(), this.f5035b.mo5600B(), this.f5035b.mo5619m(), this.f5035b.mo5604F().m5691B(), this.f5035b.mo5606H(), this.f5035b.mo5607a().m9623i(this.f5035b.mo5609c()), this.f5035b.mo5607a().m9624j(), m5745e(), m5748h(), this.f5037d, this.f5035b.mo5618l(), m5750m(), this.f5035b.mo5604F().m5708g(), this.f5035b.mo5604F().m5707f(), this.f5035b.mo5604F().m5706e(), this.f5035b.mo5604F().m5714m(), m5746f(), this.f5035b.mo5604F().m5713l(), this.f5035b.mo5604F().m5722u());
        }
        return this.f5044k;
    }

    /* JADX INFO: renamed from: p */
    private C1490W m5740p() {
        boolean zM5724w = this.f5035b.mo5604F().m5724w();
        if (this.f5045l == null) {
            this.f5045l = new C1490W(this.f5035b.getContext().getApplicationContext().getContentResolver(), m5739o(), this.f5035b.mo5613g(), this.f5035b.mo5619m(), this.f5035b.mo5604F().m5701L(), this.f5034a, this.f5035b.mo5600B(), zM5724w, this.f5035b.mo5604F().m5700K(), this.f5035b.mo5599A(), m5737k(), this.f5035b.mo5604F().m5694E(), this.f5035b.mo5604F().m5692C(), this.f5035b.mo5604F().m5702a(), this.f5035b.mo5621o());
        }
        return this.f5045l;
    }

    /* JADX INFO: renamed from: s */
    public static synchronized void m5741s(InterfaceC1512v interfaceC1512v) {
        if (f5031q != null) {
            AbstractC1026a.m3940B(f5030p, "ImagePipelineFactory has already been initialized! `ImagePipelineFactory.initialize(...)` should only be called once to avoid unexpected behavior.");
            if (f5033s) {
                return;
            }
        }
        f5031q = new C1515y(interfaceC1512v);
    }

    /* JADX INFO: renamed from: t */
    public static synchronized void m5742t(Context context) {
        try {
            if (C2918b.m11442d()) {
                C2918b.m11439a("ImagePipelineFactory#initialize");
            }
            m5741s(C1511u.m5598K(context).m5653a());
            if (C2918b.m11442d()) {
                C2918b.m11440b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC2065a m5743b(Context context) {
        InterfaceC0597a interfaceC0597aM5735c = m5735c();
        if (interfaceC0597aM5735c == null) {
            return null;
        }
        return interfaceC0597aM5735c.mo2372a(context);
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC1198n m5744d() {
        if (this.f5038e == null) {
            this.f5038e = this.f5035b.mo5612f().mo4435a(this.f5035b.mo5602D(), this.f5035b.mo5631y(), this.f5035b.mo5620n(), this.f5035b.mo5604F().m5719r(), this.f5035b.mo5604F().m5718q(), this.f5035b.mo5626t());
        }
        return this.f5038e;
    }

    /* JADX INFO: renamed from: e */
    public C1205u m5745e() {
        if (this.f5039f == null) {
            this.f5039f = AbstractC1206v.m4500a(m5744d(), this.f5035b.mo5625s());
        }
        return this.f5039f;
    }

    /* JADX INFO: renamed from: f */
    public C1491a m5746f() {
        return this.f5036c;
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC1198n m5747g() {
        if (this.f5040g == null) {
            this.f5040g = AbstractC1202r.m4487a(this.f5035b.mo5605G(), this.f5035b.mo5631y(), this.f5035b.mo5617k());
        }
        return this.f5040g;
    }

    /* JADX INFO: renamed from: h */
    public C1205u m5748h() {
        if (this.f5041h == null) {
            this.f5041h = AbstractC1203s.m4489a(this.f5035b.mo5614h() != null ? this.f5035b.mo5614h() : m5747g(), this.f5035b.mo5625s());
        }
        return this.f5041h;
    }

    /* JADX INFO: renamed from: j */
    public C1510t m5749j() {
        if (f5032r == null) {
            f5032r = m5734a();
        }
        return f5032r;
    }

    /* JADX INFO: renamed from: m */
    public AbstractC1032d m5750m() {
        if (this.f5046m == null) {
            this.f5046m = C1033e.m4001a(this.f5035b.mo5607a(), m5751n(), m5746f());
        }
        return this.f5046m;
    }

    /* JADX INFO: renamed from: n */
    public InterfaceC2640c m5751n() {
        if (this.f5047n == null) {
            this.f5047n = C2641d.m10223a(this.f5035b.mo5607a(), this.f5035b.mo5604F().m5697H(), this.f5035b.mo5604F().m5720s(), this.f5035b.mo5604F().m5716o());
        }
        return this.f5047n;
    }

    /* JADX INFO: renamed from: q */
    public InterfaceC2065a m5752q() {
        if (this.f5035b.mo5604F().m5690A()) {
            return new C3983a();
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public InterfaceC1902c m5753r() {
        if (this.f5035b.mo5604F().m5690A()) {
            return new C3984b(this.f5035b.getContext().getApplicationContext().getResources());
        }
        return null;
    }
}
