package p314a1;

import p217S0.C2250L;
import p217S0.C2277k;
import p241U0.C2463r;
import p241U0.InterfaceC2448c;
import p301Z0.C3108h;
import p328b1.AbstractC3971b;

/* JADX INFO: renamed from: a1.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3196r implements InterfaceC3181c {

    /* JADX INFO: renamed from: a */
    private final String f11427a;

    /* JADX INFO: renamed from: b */
    private final int f11428b;

    /* JADX INFO: renamed from: c */
    private final C3108h f11429c;

    /* JADX INFO: renamed from: d */
    private final boolean f11430d;

    public C3196r(String str, int i10, C3108h c3108h, boolean z10) {
        this.f11427a = str;
        this.f11428b = i10;
        this.f11429c = c3108h;
        this.f11430d = z10;
    }

    @Override // p314a1.InterfaceC3181c
    /* JADX INFO: renamed from: a */
    public InterfaceC2448c mo12131a(C2250L c2250l, C2277k c2277k, AbstractC3971b abstractC3971b) {
        return new C2463r(c2250l, abstractC3971b, this);
    }

    /* JADX INFO: renamed from: b */
    public String m12434b() {
        return this.f11427a;
    }

    /* JADX INFO: renamed from: c */
    public C3108h m12435c() {
        return this.f11429c;
    }

    /* JADX INFO: renamed from: d */
    public boolean m12436d() {
        return this.f11430d;
    }

    public String toString() {
        return "ShapePath{name=" + this.f11427a + ", index=" + this.f11428b + '}';
    }
}
