package io.sentry.util;

import io.sentry.C6940F;
import io.sentry.C7023V2;
import io.sentry.protocol.C7560m;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: io.sentry.util.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7682e {
    /* JADX INFO: renamed from: a */
    public static boolean m33380a(List list, C7023V2 c7023v2) {
        if (c7023v2 != null && list != null && !list.isEmpty()) {
            HashSet hashSet = new HashSet();
            C7560m c7560mM30770s0 = c7023v2.m30770s0();
            if (c7560mM30770s0 != null) {
                String strM32854e = c7560mM30770s0.m32854e();
                if (strM32854e != null) {
                    hashSet.add(strM32854e);
                }
                String strM32853d = c7560mM30770s0.m32853d();
                if (strM32853d != null) {
                    hashSet.add(strM32853d);
                }
            }
            Throwable thM32361O = c7023v2.m32361O();
            if (thM32361O != null) {
                hashSet.add(thM32361O.toString());
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (hashSet.contains(((C6940F) it.next()).m30433a())) {
                    return true;
                }
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                C6940F c6940f = (C6940F) it2.next();
                Iterator it3 = hashSet.iterator();
                while (it3.hasNext()) {
                    if (c6940f.m30434b((String) it3.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
