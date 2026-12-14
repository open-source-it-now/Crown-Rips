package p017B4;

import android.content.Context;
import javax.inject.Provider;
import p029C4.C0308j;
import p029C4.C0310l;
import p041D4.AbstractC0442d;
import p041D4.C0439a;
import p041D4.C0441c;
import p041D4.InterfaceC0440b;
import p089H4.C0859d;
import p089H4.C0862g;
import p089H4.C0864i;
import p101I4.C0953s;
import p101I4.C0957w;
import p113J4.C1051N;
import p113J4.C1058V;
import p113J4.C1065g;
import p113J4.C1066h;
import p113J4.C1067i;
import p113J4.C1068j;
import p113J4.InterfaceC1062d;
import p137L4.C1312c;
import p137L4.C1313d;

/* JADX INFO: renamed from: B4.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C0155e extends AbstractC0171u {

    /* JADX INFO: renamed from: a */
    private Provider f591a;

    /* JADX INFO: renamed from: b */
    private Provider f592b;

    /* JADX INFO: renamed from: c */
    private Provider f593c;

    /* JADX INFO: renamed from: d */
    private Provider f594d;

    /* JADX INFO: renamed from: e */
    private Provider f595e;

    /* JADX INFO: renamed from: f */
    private Provider f596f;

    /* JADX INFO: renamed from: i */
    private Provider f597i;

    /* JADX INFO: renamed from: n */
    private Provider f598n;

    /* JADX INFO: renamed from: o */
    private Provider f599o;

    /* JADX INFO: renamed from: p */
    private Provider f600p;

    /* JADX INFO: renamed from: q */
    private Provider f601q;

    /* JADX INFO: renamed from: r */
    private Provider f602r;

    /* JADX INFO: renamed from: s */
    private Provider f603s;

    /* JADX INFO: renamed from: B4.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b implements AbstractC0171u.a {

        /* JADX INFO: renamed from: a */
        private Context f604a;

        private b() {
        }

        @Override // p017B4.AbstractC0171u.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b mo661a(Context context) {
            this.f604a = (Context) AbstractC0442d.m1705b(context);
            return this;
        }

        @Override // p017B4.AbstractC0171u.a
        public AbstractC0171u build() {
            AbstractC0442d.m1704a(this.f604a, Context.class);
            return new C0155e(this.f604a);
        }
    }

    /* JADX INFO: renamed from: h */
    public static AbstractC0171u.a m657h() {
        return new b();
    }

    /* JADX INFO: renamed from: i */
    private void m658i(Context context) {
        this.f591a = C0439a.m1701a(C0161k.m676a());
        InterfaceC0440b interfaceC0440bM1703a = C0441c.m1703a(context);
        this.f592b = interfaceC0440bM1703a;
        C0308j c0308jM1156a = C0308j.m1156a(interfaceC0440bM1703a, C1312c.m4914a(), C1313d.m4918a());
        this.f593c = c0308jM1156a;
        this.f594d = C0439a.m1701a(C0310l.m1163a(this.f592b, c0308jM1156a));
        this.f595e = C1058V.m4082a(this.f592b, C1065g.m4104a(), C1067i.m4111a());
        this.f596f = C0439a.m1701a(C1066h.m4108a(this.f592b));
        this.f597i = C0439a.m1701a(C1051N.m4070a(C1312c.m4914a(), C1313d.m4918a(), C1068j.m4115a(), this.f595e, this.f596f));
        C0862g c0862gM3315b = C0862g.m3315b(C1312c.m4914a());
        this.f598n = c0862gM3315b;
        C0864i c0864iM3318a = C0864i.m3318a(this.f592b, this.f597i, c0862gM3315b, C1313d.m4918a());
        this.f599o = c0864iM3318a;
        Provider provider = this.f591a;
        Provider provider2 = this.f594d;
        Provider provider3 = this.f597i;
        this.f600p = C0859d.m3310a(provider, provider2, c0864iM3318a, provider3, provider3);
        Provider provider4 = this.f592b;
        Provider provider5 = this.f594d;
        Provider provider6 = this.f597i;
        this.f601q = C0953s.m3575a(provider4, provider5, provider6, this.f599o, this.f591a, provider6, C1312c.m4914a(), C1313d.m4918a(), this.f597i);
        Provider provider7 = this.f591a;
        Provider provider8 = this.f597i;
        this.f602r = C0957w.m3581a(provider7, provider8, this.f599o, provider8);
        this.f603s = C0439a.m1701a(C0172v.m698a(C1312c.m4914a(), C1313d.m4918a(), this.f600p, this.f601q, this.f602r));
    }

    @Override // p017B4.AbstractC0171u
    /* JADX INFO: renamed from: c */
    InterfaceC1062d mo659c() {
        return (InterfaceC1062d) this.f597i.get();
    }

    @Override // p017B4.AbstractC0171u
    /* JADX INFO: renamed from: g */
    C0170t mo660g() {
        return (C0170t) this.f603s.get();
    }

    private C0155e(Context context) {
        m658i(context);
    }
}
