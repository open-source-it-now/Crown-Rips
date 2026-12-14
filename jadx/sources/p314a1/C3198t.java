package p314a1;

import p217S0.C2250L;
import p217S0.C2277k;
import p241U0.C2466u;
import p241U0.InterfaceC2448c;
import p301Z0.C3102b;
import p328b1.AbstractC3971b;

/* JADX INFO: renamed from: a1.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3198t implements InterfaceC3181c {

    /* JADX INFO: renamed from: a */
    private final String f11451a;

    /* JADX INFO: renamed from: b */
    private final a f11452b;

    /* JADX INFO: renamed from: c */
    private final C3102b f11453c;

    /* JADX INFO: renamed from: d */
    private final C3102b f11454d;

    /* JADX INFO: renamed from: e */
    private final C3102b f11455e;

    /* JADX INFO: renamed from: f */
    private final boolean f11456f;

    /* JADX INFO: renamed from: a1.t$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        /* JADX INFO: renamed from: b */
        public static a m12458b(int i10) {
            if (i10 == 1) {
                return SIMULTANEOUSLY;
            }
            if (i10 == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i10);
        }
    }

    public C3198t(String str, a aVar, C3102b c3102b, C3102b c3102b2, C3102b c3102b3, boolean z10) {
        this.f11451a = str;
        this.f11452b = aVar;
        this.f11453c = c3102b;
        this.f11454d = c3102b2;
        this.f11455e = c3102b3;
        this.f11456f = z10;
    }

    @Override // p314a1.InterfaceC3181c
    /* JADX INFO: renamed from: a */
    public InterfaceC2448c mo12131a(C2250L c2250l, C2277k c2277k, AbstractC3971b abstractC3971b) {
        return new C2466u(abstractC3971b, this);
    }

    /* JADX INFO: renamed from: b */
    public C3102b m12451b() {
        return this.f11454d;
    }

    /* JADX INFO: renamed from: c */
    public String m12452c() {
        return this.f11451a;
    }

    /* JADX INFO: renamed from: d */
    public C3102b m12453d() {
        return this.f11455e;
    }

    /* JADX INFO: renamed from: e */
    public C3102b m12454e() {
        return this.f11453c;
    }

    /* JADX INFO: renamed from: f */
    public a m12455f() {
        return this.f11452b;
    }

    /* JADX INFO: renamed from: g */
    public boolean m12456g() {
        return this.f11456f;
    }

    public String toString() {
        return "Trim Path: {start: " + this.f11453c + ", end: " + this.f11454d + ", offset: " + this.f11455e + "}";
    }
}
