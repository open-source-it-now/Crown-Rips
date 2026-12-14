package p415i1;

import android.content.Context;
import com.facebook.C4322M;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import p366e3.C6132b;

/* JADX INFO: renamed from: i1.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6811f {

    /* JADX INFO: renamed from: a */
    private final HashMap f27040a = new HashMap();

    /* JADX INFO: renamed from: e */
    private final synchronized C6802V m29790e(C6806a c6806a) {
        Context contextM19014m;
        C6132b c6132bM26229e;
        C6802V c6802v = (C6802V) this.f27040a.get(c6806a);
        if (c6802v == null && (c6132bM26229e = C6132b.f23234f.m26229e((contextM19014m = C4322M.m19014m()))) != null) {
            c6802v = new C6802V(c6132bM26229e, C6821p.f27062b.m29837c(contextM19014m));
        }
        if (c6802v == null) {
            return null;
        }
        this.f27040a.put(c6806a, c6802v);
        return c6802v;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m29791a(C6806a accessTokenAppIdPair, C6810e appEvent) {
        Intrinsics.checkNotNullParameter(accessTokenAppIdPair, "accessTokenAppIdPair");
        Intrinsics.checkNotNullParameter(appEvent, "appEvent");
        C6802V c6802vM29790e = m29790e(accessTokenAppIdPair);
        if (c6802vM29790e != null) {
            c6802vM29790e.m29748a(appEvent);
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m29792b(C6801U c6801u) {
        if (c6801u == null) {
            return;
        }
        for (Map.Entry entry : c6801u.m29746b()) {
            C6802V c6802vM29790e = m29790e((C6806a) entry.getKey());
            if (c6802vM29790e != null) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    c6802vM29790e.m29748a((C6810e) it.next());
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized C6802V m29793c(C6806a accessTokenAppIdPair) {
        Intrinsics.checkNotNullParameter(accessTokenAppIdPair, "accessTokenAppIdPair");
        return (C6802V) this.f27040a.get(accessTokenAppIdPair);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized int m29794d() {
        int iM29750c;
        Iterator it = this.f27040a.values().iterator();
        iM29750c = 0;
        while (it.hasNext()) {
            iM29750c += ((C6802V) it.next()).m29750c();
        }
        return iM29750c;
    }

    /* JADX INFO: renamed from: f */
    public final synchronized Set m29795f() {
        Set setKeySet;
        setKeySet = this.f27040a.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "stateMap.keys");
        return setKeySet;
    }
}
