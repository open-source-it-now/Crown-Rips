package p532r4;

import p366e3.C6125V;
import p545s4.C8960c;

/* JADX INFO: renamed from: r4.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8864c {
    /* JADX INFO: renamed from: a */
    public static void m37888a(C8960c c8960c) {
        C6125V.m26149m(c8960c.m38322e(), "message");
        if ((c8960c.m38323f() != null) ^ (c8960c.m38318a() == C8960c.a.ASKFOR || c8960c.m38318a() == C8960c.a.SEND)) {
            throw new IllegalArgumentException("Object id should be provided if and only if action type is send or askfor");
        }
        int i10 = c8960c.m38324g() != null ? 1 : 0;
        if (c8960c.m38325h() != null) {
            i10++;
        }
        if (c8960c.m38321d() != null) {
            i10++;
        }
        if (i10 > 1) {
            throw new IllegalArgumentException("Parameters to, filters and suggestions are mutually exclusive");
        }
    }
}
