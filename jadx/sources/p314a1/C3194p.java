package p314a1;

import android.graphics.Path;
import p217S0.C2250L;
import p217S0.C2277k;
import p241U0.C2452g;
import p241U0.InterfaceC2448c;
import p301Z0.C3101a;
import p301Z0.C3104d;
import p328b1.AbstractC3971b;

/* JADX INFO: renamed from: a1.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3194p implements InterfaceC3181c {

    /* JADX INFO: renamed from: a */
    private final boolean f11418a;

    /* JADX INFO: renamed from: b */
    private final Path.FillType f11419b;

    /* JADX INFO: renamed from: c */
    private final String f11420c;

    /* JADX INFO: renamed from: d */
    private final C3101a f11421d;

    /* JADX INFO: renamed from: e */
    private final C3104d f11422e;

    /* JADX INFO: renamed from: f */
    private final boolean f11423f;

    public C3194p(String str, boolean z10, Path.FillType fillType, C3101a c3101a, C3104d c3104d, boolean z11) {
        this.f11420c = str;
        this.f11418a = z10;
        this.f11419b = fillType;
        this.f11421d = c3101a;
        this.f11422e = c3104d;
        this.f11423f = z11;
    }

    @Override // p314a1.InterfaceC3181c
    /* JADX INFO: renamed from: a */
    public InterfaceC2448c mo12131a(C2250L c2250l, C2277k c2277k, AbstractC3971b abstractC3971b) {
        return new C2452g(c2250l, abstractC3971b, this);
    }

    /* JADX INFO: renamed from: b */
    public C3101a m12426b() {
        return this.f11421d;
    }

    /* JADX INFO: renamed from: c */
    public Path.FillType m12427c() {
        return this.f11419b;
    }

    /* JADX INFO: renamed from: d */
    public String m12428d() {
        return this.f11420c;
    }

    /* JADX INFO: renamed from: e */
    public C3104d m12429e() {
        return this.f11422e;
    }

    /* JADX INFO: renamed from: f */
    public boolean m12430f() {
        return this.f11423f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f11418a + '}';
    }
}
