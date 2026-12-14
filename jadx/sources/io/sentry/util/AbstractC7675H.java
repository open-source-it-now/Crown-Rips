package io.sentry.util;

import io.sentry.C6937E1;
import io.sentry.C6940F;
import io.sentry.C6981N0;
import io.sentry.C7404d;
import io.sentry.C7415e4;
import io.sentry.C7725w3;
import io.sentry.C7728x1;
import io.sentry.InterfaceC6947G1;
import io.sentry.InterfaceC7035Y;
import io.sentry.InterfaceC7046a0;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: io.sentry.util.H */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7675H {
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m33347b(InterfaceC7035Y interfaceC7035Y, C7725w3 c7725w3, C7728x1 c7728x1) {
        C7404d c7404dM33635a = c7728x1.m33635a();
        if (c7404dM33635a.m32074q()) {
            c7404dM33635a.m32057H(interfaceC7035Y, c7725w3);
            c7404dM33635a.m32061b();
        }
    }

    /* JADX INFO: renamed from: d */
    public static C7404d m33349d(C7404d c7404d, C7415e4 c7415e4) {
        return m33350e(c7404d, c7415e4 == null ? null : c7415e4.m32127e(), c7415e4 == null ? null : c7415e4.m32126d(), c7415e4 != null ? c7415e4.m32125c() : null);
    }

    /* JADX INFO: renamed from: e */
    public static C7404d m33350e(C7404d c7404d, Boolean bool, Double d10, Double d11) {
        if (c7404d == null) {
            c7404d = new C7404d(C6981N0.m30595e());
        }
        if (c7404d.m32067i() == null) {
            Double dM32068j = c7404d.m32068j();
            if (dM32068j != null) {
                d10 = dM32068j;
            }
            c7404d.m32051B(AbstractC7668A.m33328b(d11, d10, bool));
        }
        if (c7404d.m32074q() && c7404d.m32075r()) {
            c7404d.m32061b();
        }
        return c7404d;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m33351f(List list, String str) {
        if (str != null && list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C6940F) it.next()).m30433a().equalsIgnoreCase(str)) {
                    return true;
                }
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                try {
                    if (((C6940F) it2.next()).m30434b(str)) {
                        return true;
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static C7728x1 m33352g(final InterfaceC7035Y interfaceC7035Y, final C7725w3 c7725w3) {
        return interfaceC7035Y.mo30389K(new C6937E1.a() { // from class: io.sentry.util.E
            @Override // io.sentry.C6937E1.a
            /* JADX INFO: renamed from: a */
            public final void mo30428a(C7728x1 c7728x1) {
                AbstractC7675H.m33347b(interfaceC7035Y, c7725w3, c7728x1);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public static void m33353h(InterfaceC7046a0 interfaceC7046a0) {
        interfaceC7046a0.m30830o(new InterfaceC6947G1() { // from class: io.sentry.util.F
            @Override // io.sentry.InterfaceC6947G1
            /* JADX INFO: renamed from: a */
            public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                interfaceC7035Y.mo30389K(new C6937E1.a() { // from class: io.sentry.util.G
                    @Override // io.sentry.C6937E1.a
                    /* JADX INFO: renamed from: a */
                    public final void mo30428a(C7728x1 c7728x1) {
                        interfaceC7035Y.mo30399U(new C7728x1());
                    }
                });
            }
        });
    }
}
