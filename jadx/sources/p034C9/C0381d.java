package p034C9;

import kotlin.jvm.internal.Intrinsics;
import p082G9.InterfaceC0828g;
import p082G9.InterfaceC0830i;
import p082G9.InterfaceC0831j;
import p082G9.InterfaceC0834m;
import p082G9.InterfaceC0839r;

/* JADX INFO: renamed from: C9.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0381d {

    /* JADX INFO: renamed from: a */
    public static final C0381d f1375a = new C0381d();

    private C0381d() {
    }

    /* JADX INFO: renamed from: a */
    private final boolean m1441a(InterfaceC0839r interfaceC0839r, InterfaceC0831j interfaceC0831j, InterfaceC0831j interfaceC0831j2) {
        if (interfaceC0839r.mo1916E0(interfaceC0831j) != interfaceC0839r.mo1916E0(interfaceC0831j2) || interfaceC0839r.mo1963o0(interfaceC0831j) != interfaceC0839r.mo1963o0(interfaceC0831j2) || interfaceC0839r.mo1978z0(interfaceC0831j) != interfaceC0839r.mo1978z0(interfaceC0831j2) || !interfaceC0839r.mo1934P(interfaceC0839r.mo1781b(interfaceC0831j), interfaceC0839r.mo1781b(interfaceC0831j2))) {
            return false;
        }
        if (interfaceC0839r.mo1918F0(interfaceC0831j, interfaceC0831j2)) {
            return true;
        }
        int iMo1916E0 = interfaceC0839r.mo1916E0(interfaceC0831j);
        for (int i10 = 0; i10 < iMo1916E0; i10++) {
            InterfaceC0834m interfaceC0834mMo1931M = interfaceC0839r.mo1931M(interfaceC0831j, i10);
            InterfaceC0834m interfaceC0834mMo1931M2 = interfaceC0839r.mo1931M(interfaceC0831j2, i10);
            if (interfaceC0839r.mo1783d(interfaceC0834mMo1931M) != interfaceC0839r.mo1783d(interfaceC0834mMo1931M2)) {
                return false;
            }
            if (!interfaceC0839r.mo1783d(interfaceC0834mMo1931M)) {
                if (interfaceC0839r.mo1926J0(interfaceC0834mMo1931M) != interfaceC0839r.mo1926J0(interfaceC0834mMo1931M2)) {
                    return false;
                }
                InterfaceC0830i interfaceC0830iMo1928K0 = interfaceC0839r.mo1928K0(interfaceC0834mMo1931M);
                Intrinsics.m34619d(interfaceC0830iMo1928K0);
                InterfaceC0830i interfaceC0830iMo1928K1 = interfaceC0839r.mo1928K0(interfaceC0834mMo1931M2);
                Intrinsics.m34619d(interfaceC0830iMo1928K1);
                if (!m1442c(interfaceC0839r, interfaceC0830iMo1928K0, interfaceC0830iMo1928K1)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private final boolean m1442c(InterfaceC0839r interfaceC0839r, InterfaceC0830i interfaceC0830i, InterfaceC0830i interfaceC0830i2) {
        if (interfaceC0830i == interfaceC0830i2) {
            return true;
        }
        InterfaceC0831j interfaceC0831jMo1785f = interfaceC0839r.mo1785f(interfaceC0830i);
        InterfaceC0831j interfaceC0831jMo1785f2 = interfaceC0839r.mo1785f(interfaceC0830i2);
        if (interfaceC0831jMo1785f != null && interfaceC0831jMo1785f2 != null) {
            return m1441a(interfaceC0839r, interfaceC0831jMo1785f, interfaceC0831jMo1785f2);
        }
        InterfaceC0828g interfaceC0828gMo1966r = interfaceC0839r.mo1966r(interfaceC0830i);
        InterfaceC0828g interfaceC0828gMo1966r2 = interfaceC0839r.mo1966r(interfaceC0830i2);
        return interfaceC0828gMo1966r != null && interfaceC0828gMo1966r2 != null && m1441a(interfaceC0839r, interfaceC0839r.mo1786g(interfaceC0828gMo1966r), interfaceC0839r.mo1786g(interfaceC0828gMo1966r2)) && m1441a(interfaceC0839r, interfaceC0839r.mo1787h(interfaceC0828gMo1966r), interfaceC0839r.mo1787h(interfaceC0828gMo1966r2));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1443b(InterfaceC0839r context, InterfaceC0830i a10, InterfaceC0830i b10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(a10, "a");
        Intrinsics.checkNotNullParameter(b10, "b");
        return m1442c(context, a10, b10);
    }
}
