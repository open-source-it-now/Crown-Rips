package p034C9;

import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import p082G9.InterfaceC0830i;
import p082G9.InterfaceC0832k;
import p082G9.InterfaceC0837p;
import p082G9.InterfaceC0838q;

/* JADX INFO: renamed from: C9.H */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0349H {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC0830i m1320a(InterfaceC0350H0 interfaceC0350H0, InterfaceC0830i inlineClassType) {
        Intrinsics.checkNotNullParameter(interfaceC0350H0, "<this>");
        Intrinsics.checkNotNullParameter(inlineClassType, "inlineClassType");
        return m1321b(interfaceC0350H0, inlineClassType, new HashSet());
    }

    /* JADX INFO: renamed from: b */
    private static final InterfaceC0830i m1321b(InterfaceC0350H0 interfaceC0350H0, InterfaceC0830i interfaceC0830i, HashSet hashSet) {
        InterfaceC0830i interfaceC0830iM1321b;
        InterfaceC0837p interfaceC0837pMo1972u0 = interfaceC0350H0.mo1972u0(interfaceC0830i);
        if (!hashSet.add(interfaceC0837pMo1972u0)) {
            return null;
        }
        InterfaceC0838q interfaceC0838qMo1976y0 = interfaceC0350H0.mo1976y0(interfaceC0837pMo1972u0);
        if (interfaceC0838qMo1976y0 != null) {
            InterfaceC0830i interfaceC0830iMo1329w = interfaceC0350H0.mo1329w(interfaceC0838qMo1976y0);
            InterfaceC0830i interfaceC0830iM1321b2 = m1321b(interfaceC0350H0, interfaceC0830iMo1329w, hashSet);
            if (interfaceC0830iM1321b2 == null) {
                return null;
            }
            boolean z10 = interfaceC0350H0.mo1327v(interfaceC0350H0.mo1972u0(interfaceC0830iMo1329w)) || ((interfaceC0830iMo1329w instanceof InterfaceC0832k) && interfaceC0350H0.mo1959m((InterfaceC0832k) interfaceC0830iMo1329w));
            if ((interfaceC0830iM1321b2 instanceof InterfaceC0832k) && interfaceC0350H0.mo1959m((InterfaceC0832k) interfaceC0830iM1321b2) && interfaceC0350H0.mo1970t0(interfaceC0830i) && z10) {
                return interfaceC0350H0.mo1325p(interfaceC0830iMo1329w);
            }
            return (interfaceC0350H0.mo1970t0(interfaceC0830iM1321b2) || !interfaceC0350H0.mo1963o0(interfaceC0830i)) ? interfaceC0830iM1321b2 : interfaceC0350H0.mo1325p(interfaceC0830iM1321b2);
        }
        if (interfaceC0350H0.mo1327v(interfaceC0837pMo1972u0)) {
            InterfaceC0830i interfaceC0830iMo1326q = interfaceC0350H0.mo1326q(interfaceC0830i);
            if (interfaceC0830iMo1326q == null || (interfaceC0830iM1321b = m1321b(interfaceC0350H0, interfaceC0830iMo1326q, hashSet)) == null) {
                return null;
            }
            if (!interfaceC0350H0.mo1970t0(interfaceC0830i)) {
                return interfaceC0830iM1321b;
            }
            if (!interfaceC0350H0.mo1970t0(interfaceC0830iM1321b) && (!(interfaceC0830iM1321b instanceof InterfaceC0832k) || !interfaceC0350H0.mo1959m((InterfaceC0832k) interfaceC0830iM1321b))) {
                return interfaceC0350H0.mo1325p(interfaceC0830iM1321b);
            }
        }
        return interfaceC0830i;
    }
}
