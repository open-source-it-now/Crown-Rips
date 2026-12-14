package p314a1;

import p217S0.C2250L;
import p217S0.C2277k;
import p241U0.C2459n;
import p241U0.InterfaceC2448c;
import p301Z0.C3102b;
import p301Z0.InterfaceC3115o;
import p328b1.AbstractC3971b;

/* JADX INFO: renamed from: a1.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3189k implements InterfaceC3181c {

    /* JADX INFO: renamed from: a */
    private final String f11388a;

    /* JADX INFO: renamed from: b */
    private final a f11389b;

    /* JADX INFO: renamed from: c */
    private final C3102b f11390c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC3115o f11391d;

    /* JADX INFO: renamed from: e */
    private final C3102b f11392e;

    /* JADX INFO: renamed from: f */
    private final C3102b f11393f;

    /* JADX INFO: renamed from: g */
    private final C3102b f11394g;

    /* JADX INFO: renamed from: h */
    private final C3102b f11395h;

    /* JADX INFO: renamed from: i */
    private final C3102b f11396i;

    /* JADX INFO: renamed from: j */
    private final boolean f11397j;

    /* JADX INFO: renamed from: k */
    private final boolean f11398k;

    /* JADX INFO: renamed from: a1.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        STAR(1),
        POLYGON(2);


        /* JADX INFO: renamed from: a */
        private final int f11402a;

        a(int i10) {
            this.f11402a = i10;
        }

        /* JADX INFO: renamed from: b */
        public static a m12407b(int i10) {
            for (a aVar : values()) {
                if (aVar.f11402a == i10) {
                    return aVar;
                }
            }
            return null;
        }
    }

    public C3189k(String str, a aVar, C3102b c3102b, InterfaceC3115o interfaceC3115o, C3102b c3102b2, C3102b c3102b3, C3102b c3102b4, C3102b c3102b5, C3102b c3102b6, boolean z10, boolean z11) {
        this.f11388a = str;
        this.f11389b = aVar;
        this.f11390c = c3102b;
        this.f11391d = interfaceC3115o;
        this.f11392e = c3102b2;
        this.f11393f = c3102b3;
        this.f11394g = c3102b4;
        this.f11395h = c3102b5;
        this.f11396i = c3102b6;
        this.f11397j = z10;
        this.f11398k = z11;
    }

    @Override // p314a1.InterfaceC3181c
    /* JADX INFO: renamed from: a */
    public InterfaceC2448c mo12131a(C2250L c2250l, C2277k c2277k, AbstractC3971b abstractC3971b) {
        return new C2459n(c2250l, abstractC3971b, this);
    }

    /* JADX INFO: renamed from: b */
    public C3102b m12395b() {
        return this.f11393f;
    }

    /* JADX INFO: renamed from: c */
    public C3102b m12396c() {
        return this.f11395h;
    }

    /* JADX INFO: renamed from: d */
    public String m12397d() {
        return this.f11388a;
    }

    /* JADX INFO: renamed from: e */
    public C3102b m12398e() {
        return this.f11394g;
    }

    /* JADX INFO: renamed from: f */
    public C3102b m12399f() {
        return this.f11396i;
    }

    /* JADX INFO: renamed from: g */
    public C3102b m12400g() {
        return this.f11390c;
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC3115o m12401h() {
        return this.f11391d;
    }

    /* JADX INFO: renamed from: i */
    public C3102b m12402i() {
        return this.f11392e;
    }

    /* JADX INFO: renamed from: j */
    public a m12403j() {
        return this.f11389b;
    }

    /* JADX INFO: renamed from: k */
    public boolean m12404k() {
        return this.f11397j;
    }

    /* JADX INFO: renamed from: l */
    public boolean m12405l() {
        return this.f11398k;
    }
}
