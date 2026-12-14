package p314a1;

import p217S0.C2250L;
import p217S0.C2277k;
import p241U0.C2451f;
import p241U0.InterfaceC2448c;
import p301Z0.C3106f;
import p301Z0.InterfaceC3115o;
import p328b1.AbstractC3971b;

/* JADX INFO: renamed from: a1.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3180b implements InterfaceC3181c {

    /* JADX INFO: renamed from: a */
    private final String f11317a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC3115o f11318b;

    /* JADX INFO: renamed from: c */
    private final C3106f f11319c;

    /* JADX INFO: renamed from: d */
    private final boolean f11320d;

    /* JADX INFO: renamed from: e */
    private final boolean f11321e;

    public C3180b(String str, InterfaceC3115o interfaceC3115o, C3106f c3106f, boolean z10, boolean z11) {
        this.f11317a = str;
        this.f11318b = interfaceC3115o;
        this.f11319c = c3106f;
        this.f11320d = z10;
        this.f11321e = z11;
    }

    @Override // p314a1.InterfaceC3181c
    /* JADX INFO: renamed from: a */
    public InterfaceC2448c mo12131a(C2250L c2250l, C2277k c2277k, AbstractC3971b abstractC3971b) {
        return new C2451f(c2250l, abstractC3971b, this);
    }

    /* JADX INFO: renamed from: b */
    public String m12349b() {
        return this.f11317a;
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC3115o m12350c() {
        return this.f11318b;
    }

    /* JADX INFO: renamed from: d */
    public C3106f m12351d() {
        return this.f11319c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m12352e() {
        return this.f11321e;
    }

    /* JADX INFO: renamed from: f */
    public boolean m12353f() {
        return this.f11320d;
    }
}
