package p564u;

import p527r.C8846d;

/* JADX INFO: renamed from: u.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9084k {

    /* JADX INFO: renamed from: a */
    static boolean[] f34179a = new boolean[3];

    /* JADX INFO: renamed from: a */
    static void m39082a(C9079f c9079f, C8846d c8846d, C9078e c9078e) {
        c9078e.f34073s = -1;
        c9078e.f34075t = -1;
        C9078e.b bVar = c9079f.f34035Y[0];
        C9078e.b bVar2 = C9078e.b.WRAP_CONTENT;
        if (bVar != bVar2 && c9078e.f34035Y[0] == C9078e.b.MATCH_PARENT) {
            int i10 = c9078e.f34024N.f33988g;
            int iM38911T = c9079f.m38911T() - c9078e.f34026P.f33988g;
            C9077d c9077d = c9078e.f34024N;
            c9077d.f33990i = c8846d.m37831q(c9077d);
            C9077d c9077d2 = c9078e.f34026P;
            c9077d2.f33990i = c8846d.m37831q(c9077d2);
            c8846d.m37822f(c9078e.f34024N.f33990i, i10);
            c8846d.m37822f(c9078e.f34026P.f33990i, iM38911T);
            c9078e.f34073s = 2;
            c9078e.m38890I0(i10, iM38911T);
        }
        if (c9079f.f34035Y[1] == bVar2 || c9078e.f34035Y[1] != C9078e.b.MATCH_PARENT) {
            return;
        }
        int i11 = c9078e.f34025O.f33988g;
        int iM38972x = c9079f.m38972x() - c9078e.f34027Q.f33988g;
        C9077d c9077d3 = c9078e.f34025O;
        c9077d3.f33990i = c8846d.m37831q(c9077d3);
        C9077d c9077d4 = c9078e.f34027Q;
        c9077d4.f33990i = c8846d.m37831q(c9077d4);
        c8846d.m37822f(c9078e.f34025O.f33990i, i11);
        c8846d.m37822f(c9078e.f34027Q.f33990i, iM38972x);
        if (c9078e.f34058k0 > 0 || c9078e.m38909S() == 8) {
            C9077d c9077d5 = c9078e.f34028R;
            c9077d5.f33990i = c8846d.m37831q(c9077d5);
            c8846d.m37822f(c9078e.f34028R.f33990i, c9078e.f34058k0 + i11);
        }
        c9078e.f34075t = 2;
        c9078e.m38924Z0(i11, iM38972x);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m39083b(int i10, int i11) {
        return (i10 & i11) == i11;
    }
}
