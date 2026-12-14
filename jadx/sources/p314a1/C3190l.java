package p314a1;

import p217S0.C2250L;
import p217S0.C2277k;
import p241U0.C2460o;
import p241U0.InterfaceC2448c;
import p301Z0.C3102b;
import p301Z0.InterfaceC3115o;
import p328b1.AbstractC3971b;

/* JADX INFO: renamed from: a1.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3190l implements InterfaceC3181c {

    /* JADX INFO: renamed from: a */
    private final String f11403a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC3115o f11404b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC3115o f11405c;

    /* JADX INFO: renamed from: d */
    private final C3102b f11406d;

    /* JADX INFO: renamed from: e */
    private final boolean f11407e;

    public C3190l(String str, InterfaceC3115o interfaceC3115o, InterfaceC3115o interfaceC3115o2, C3102b c3102b, boolean z10) {
        this.f11403a = str;
        this.f11404b = interfaceC3115o;
        this.f11405c = interfaceC3115o2;
        this.f11406d = c3102b;
        this.f11407e = z10;
    }

    @Override // p314a1.InterfaceC3181c
    /* JADX INFO: renamed from: a */
    public InterfaceC2448c mo12131a(C2250L c2250l, C2277k c2277k, AbstractC3971b abstractC3971b) {
        return new C2460o(c2250l, abstractC3971b, this);
    }

    /* JADX INFO: renamed from: b */
    public C3102b m12408b() {
        return this.f11406d;
    }

    /* JADX INFO: renamed from: c */
    public String m12409c() {
        return this.f11403a;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC3115o m12410d() {
        return this.f11404b;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC3115o m12411e() {
        return this.f11405c;
    }

    /* JADX INFO: renamed from: f */
    public boolean m12412f() {
        return this.f11407e;
    }

    public String toString() {
        return "RectangleShape{position=" + this.f11404b + ", size=" + this.f11405c + '}';
    }
}
