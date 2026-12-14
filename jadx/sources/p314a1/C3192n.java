package p314a1;

import p217S0.C2250L;
import p217S0.C2277k;
import p241U0.C2462q;
import p241U0.InterfaceC2448c;
import p301Z0.InterfaceC3115o;
import p328b1.AbstractC3971b;

/* JADX INFO: renamed from: a1.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3192n implements InterfaceC3181c {

    /* JADX INFO: renamed from: a */
    private final String f11413a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC3115o f11414b;

    public C3192n(String str, InterfaceC3115o interfaceC3115o) {
        this.f11413a = str;
        this.f11414b = interfaceC3115o;
    }

    @Override // p314a1.InterfaceC3181c
    /* JADX INFO: renamed from: a */
    public InterfaceC2448c mo12131a(C2250L c2250l, C2277k c2277k, AbstractC3971b abstractC3971b) {
        return new C2462q(c2250l, abstractC3971b, this);
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC3115o m12418b() {
        return this.f11414b;
    }

    /* JADX INFO: renamed from: c */
    public String m12419c() {
        return this.f11413a;
    }
}
