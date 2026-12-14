package p314a1;

import java.util.List;
import p217S0.C2250L;
import p217S0.C2277k;
import p241U0.C2454i;
import p241U0.InterfaceC2448c;
import p301Z0.C3102b;
import p301Z0.C3103c;
import p301Z0.C3104d;
import p301Z0.C3106f;
import p328b1.AbstractC3971b;

/* JADX INFO: renamed from: a1.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3184f implements InterfaceC3181c {

    /* JADX INFO: renamed from: a */
    private final String f11334a;

    /* JADX INFO: renamed from: b */
    private final EnumC3185g f11335b;

    /* JADX INFO: renamed from: c */
    private final C3103c f11336c;

    /* JADX INFO: renamed from: d */
    private final C3104d f11337d;

    /* JADX INFO: renamed from: e */
    private final C3106f f11338e;

    /* JADX INFO: renamed from: f */
    private final C3106f f11339f;

    /* JADX INFO: renamed from: g */
    private final C3102b f11340g;

    /* JADX INFO: renamed from: h */
    private final C3197s.b f11341h;

    /* JADX INFO: renamed from: i */
    private final C3197s.c f11342i;

    /* JADX INFO: renamed from: j */
    private final float f11343j;

    /* JADX INFO: renamed from: k */
    private final List f11344k;

    /* JADX INFO: renamed from: l */
    private final C3102b f11345l;

    /* JADX INFO: renamed from: m */
    private final boolean f11346m;

    public C3184f(String str, EnumC3185g enumC3185g, C3103c c3103c, C3104d c3104d, C3106f c3106f, C3106f c3106f2, C3102b c3102b, C3197s.b bVar, C3197s.c cVar, float f10, List list, C3102b c3102b2, boolean z10) {
        this.f11334a = str;
        this.f11335b = enumC3185g;
        this.f11336c = c3103c;
        this.f11337d = c3104d;
        this.f11338e = c3106f;
        this.f11339f = c3106f2;
        this.f11340g = c3102b;
        this.f11341h = bVar;
        this.f11342i = cVar;
        this.f11343j = f10;
        this.f11344k = list;
        this.f11345l = c3102b2;
        this.f11346m = z10;
    }

    @Override // p314a1.InterfaceC3181c
    /* JADX INFO: renamed from: a */
    public InterfaceC2448c mo12131a(C2250L c2250l, C2277k c2277k, AbstractC3971b abstractC3971b) {
        return new C2454i(c2250l, abstractC3971b, this);
    }

    /* JADX INFO: renamed from: b */
    public C3197s.b m12369b() {
        return this.f11341h;
    }

    /* JADX INFO: renamed from: c */
    public C3102b m12370c() {
        return this.f11345l;
    }

    /* JADX INFO: renamed from: d */
    public C3106f m12371d() {
        return this.f11339f;
    }

    /* JADX INFO: renamed from: e */
    public C3103c m12372e() {
        return this.f11336c;
    }

    /* JADX INFO: renamed from: f */
    public EnumC3185g m12373f() {
        return this.f11335b;
    }

    /* JADX INFO: renamed from: g */
    public C3197s.c m12374g() {
        return this.f11342i;
    }

    /* JADX INFO: renamed from: h */
    public List m12375h() {
        return this.f11344k;
    }

    /* JADX INFO: renamed from: i */
    public float m12376i() {
        return this.f11343j;
    }

    /* JADX INFO: renamed from: j */
    public String m12377j() {
        return this.f11334a;
    }

    /* JADX INFO: renamed from: k */
    public C3104d m12378k() {
        return this.f11337d;
    }

    /* JADX INFO: renamed from: l */
    public C3106f m12379l() {
        return this.f11338e;
    }

    /* JADX INFO: renamed from: m */
    public C3102b m12380m() {
        return this.f11340g;
    }

    /* JADX INFO: renamed from: n */
    public boolean m12381n() {
        return this.f11346m;
    }
}
