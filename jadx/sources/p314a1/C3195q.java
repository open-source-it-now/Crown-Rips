package p314a1;

import java.util.Arrays;
import java.util.List;
import p217S0.C2250L;
import p217S0.C2277k;
import p241U0.C2449d;
import p241U0.InterfaceC2448c;
import p328b1.AbstractC3971b;

/* JADX INFO: renamed from: a1.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3195q implements InterfaceC3181c {

    /* JADX INFO: renamed from: a */
    private final String f11424a;

    /* JADX INFO: renamed from: b */
    private final List f11425b;

    /* JADX INFO: renamed from: c */
    private final boolean f11426c;

    public C3195q(String str, List list, boolean z10) {
        this.f11424a = str;
        this.f11425b = list;
        this.f11426c = z10;
    }

    @Override // p314a1.InterfaceC3181c
    /* JADX INFO: renamed from: a */
    public InterfaceC2448c mo12131a(C2250L c2250l, C2277k c2277k, AbstractC3971b abstractC3971b) {
        return new C2449d(c2250l, abstractC3971b, this, c2277k);
    }

    /* JADX INFO: renamed from: b */
    public List m12431b() {
        return this.f11425b;
    }

    /* JADX INFO: renamed from: c */
    public String m12432c() {
        return this.f11424a;
    }

    /* JADX INFO: renamed from: d */
    public boolean m12433d() {
        return this.f11426c;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.f11424a + "' Shapes: " + Arrays.toString(this.f11425b.toArray()) + '}';
    }
}
