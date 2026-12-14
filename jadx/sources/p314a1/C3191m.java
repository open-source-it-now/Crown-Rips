package p314a1;

import p217S0.C2250L;
import p217S0.C2277k;
import p241U0.C2461p;
import p241U0.InterfaceC2448c;
import p301Z0.C3102b;
import p301Z0.C3114n;
import p328b1.AbstractC3971b;

/* JADX INFO: renamed from: a1.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3191m implements InterfaceC3181c {

    /* JADX INFO: renamed from: a */
    private final String f11408a;

    /* JADX INFO: renamed from: b */
    private final C3102b f11409b;

    /* JADX INFO: renamed from: c */
    private final C3102b f11410c;

    /* JADX INFO: renamed from: d */
    private final C3114n f11411d;

    /* JADX INFO: renamed from: e */
    private final boolean f11412e;

    public C3191m(String str, C3102b c3102b, C3102b c3102b2, C3114n c3114n, boolean z10) {
        this.f11408a = str;
        this.f11409b = c3102b;
        this.f11410c = c3102b2;
        this.f11411d = c3114n;
        this.f11412e = z10;
    }

    @Override // p314a1.InterfaceC3181c
    /* JADX INFO: renamed from: a */
    public InterfaceC2448c mo12131a(C2250L c2250l, C2277k c2277k, AbstractC3971b abstractC3971b) {
        return new C2461p(c2250l, abstractC3971b, this);
    }

    /* JADX INFO: renamed from: b */
    public C3102b m12413b() {
        return this.f11409b;
    }

    /* JADX INFO: renamed from: c */
    public String m12414c() {
        return this.f11408a;
    }

    /* JADX INFO: renamed from: d */
    public C3102b m12415d() {
        return this.f11410c;
    }

    /* JADX INFO: renamed from: e */
    public C3114n m12416e() {
        return this.f11411d;
    }

    /* JADX INFO: renamed from: f */
    public boolean m12417f() {
        return this.f11412e;
    }
}
