package androidx.appcompat.app;

import java.util.LinkedHashSet;
import java.util.Locale;
import p096I.C0903h;

/* JADX INFO: renamed from: androidx.appcompat.app.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3342t {
    /* JADX INFO: renamed from: a */
    private static C0903h m13003a(C0903h c0903h, C0903h c0903h2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i10 = 0;
        while (i10 < c0903h.m3454f() + c0903h2.m3454f()) {
            Locale localeM3452c = i10 < c0903h.m3454f() ? c0903h.m3452c(i10) : c0903h2.m3452c(i10 - c0903h.m3454f());
            if (localeM3452c != null) {
                linkedHashSet.add(localeM3452c);
            }
            i10++;
        }
        return C0903h.m3448a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    /* JADX INFO: renamed from: b */
    static C0903h m13004b(C0903h c0903h, C0903h c0903h2) {
        return (c0903h == null || c0903h.m3453e()) ? C0903h.m3450d() : m13003a(c0903h, c0903h2);
    }
}
