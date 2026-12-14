package p314a1;

import android.graphics.Path;
import p217S0.C2250L;
import p217S0.C2277k;
import p241U0.C2453h;
import p241U0.InterfaceC2448c;
import p301Z0.C3102b;
import p301Z0.C3103c;
import p301Z0.C3104d;
import p301Z0.C3106f;
import p328b1.AbstractC3971b;

/* JADX INFO: renamed from: a1.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3183e implements InterfaceC3181c {

    /* JADX INFO: renamed from: a */
    private final EnumC3185g f11324a;

    /* JADX INFO: renamed from: b */
    private final Path.FillType f11325b;

    /* JADX INFO: renamed from: c */
    private final C3103c f11326c;

    /* JADX INFO: renamed from: d */
    private final C3104d f11327d;

    /* JADX INFO: renamed from: e */
    private final C3106f f11328e;

    /* JADX INFO: renamed from: f */
    private final C3106f f11329f;

    /* JADX INFO: renamed from: g */
    private final String f11330g;

    /* JADX INFO: renamed from: h */
    private final C3102b f11331h;

    /* JADX INFO: renamed from: i */
    private final C3102b f11332i;

    /* JADX INFO: renamed from: j */
    private final boolean f11333j;

    public C3183e(String str, EnumC3185g enumC3185g, Path.FillType fillType, C3103c c3103c, C3104d c3104d, C3106f c3106f, C3106f c3106f2, C3102b c3102b, C3102b c3102b2, boolean z10) {
        this.f11324a = enumC3185g;
        this.f11325b = fillType;
        this.f11326c = c3103c;
        this.f11327d = c3104d;
        this.f11328e = c3106f;
        this.f11329f = c3106f2;
        this.f11330g = str;
        this.f11331h = c3102b;
        this.f11332i = c3102b2;
        this.f11333j = z10;
    }

    @Override // p314a1.InterfaceC3181c
    /* JADX INFO: renamed from: a */
    public InterfaceC2448c mo12131a(C2250L c2250l, C2277k c2277k, AbstractC3971b abstractC3971b) {
        return new C2453h(c2250l, c2277k, abstractC3971b, this);
    }

    /* JADX INFO: renamed from: b */
    public C3106f m12361b() {
        return this.f11329f;
    }

    /* JADX INFO: renamed from: c */
    public Path.FillType m12362c() {
        return this.f11325b;
    }

    /* JADX INFO: renamed from: d */
    public C3103c m12363d() {
        return this.f11326c;
    }

    /* JADX INFO: renamed from: e */
    public EnumC3185g m12364e() {
        return this.f11324a;
    }

    /* JADX INFO: renamed from: f */
    public String m12365f() {
        return this.f11330g;
    }

    /* JADX INFO: renamed from: g */
    public C3104d m12366g() {
        return this.f11327d;
    }

    /* JADX INFO: renamed from: h */
    public C3106f m12367h() {
        return this.f11328e;
    }

    /* JADX INFO: renamed from: i */
    public boolean m12368i() {
        return this.f11333j;
    }
}
