package io.sentry.util;

import com.google.firebase.messaging.ServiceStarter;
import io.sentry.C6950H;
import io.sentry.C7023V2;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.protocol.C7538C;
import io.sentry.protocol.C7539D;
import io.sentry.protocol.C7569s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: io.sentry.util.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7684g {
    /* JADX INFO: renamed from: a */
    private static boolean m33382a(C7023V2 c7023v2, C7725w3 c7725w3) {
        return AbstractC7693o.m33414b(c7725w3.getSerializer(), c7725w3.getLogger(), c7023v2) <= C7725w3.MAX_EVENT_SIZE_BYTES;
    }

    /* JADX INFO: renamed from: b */
    public static C7023V2 m33383b(C7023V2 c7023v2, C6950H c6950h, C7725w3 c7725w3) {
        try {
            if (c7725w3.isEnableEventSizeLimiting() && !m33382a(c7023v2, c7725w3)) {
                c7725w3.getLogger().mo30530c(EnumC7422f3.INFO, "Event %s exceeds %d bytes limit. Reducing size by dropping fields.", c7023v2.m32353G(), Long.valueOf(C7725w3.MAX_EVENT_SIZE_BYTES));
                c7725w3.getOnOversizedEvent();
                C7023V2 c7023v2M33384c = m33384c(c7023v2, c7725w3);
                if (m33382a(c7023v2M33384c, c7725w3)) {
                    return c7023v2M33384c;
                }
                C7023V2 c7023v2M33385d = m33385d(c7023v2M33384c, c7725w3);
                if (m33382a(c7023v2M33385d, c7725w3)) {
                    return c7023v2M33385d;
                }
                c7725w3.getLogger().mo30530c(EnumC7422f3.WARNING, "Event %s still exceeds size limit after reducing all fields. Event may be rejected by server.", c7023v2.m32353G());
                return c7023v2M33385d;
            }
            return c7023v2;
        } catch (Throwable th) {
            c7725w3.getLogger().mo30529b(EnumC7422f3.ERROR, "An error occurred while limiting event size. Event will be sent as-is.", th);
            return c7023v2;
        }
    }

    /* JADX INFO: renamed from: c */
    private static C7023V2 m33384c(C7023V2 c7023v2, C7725w3 c7725w3) {
        List listM32348B = c7023v2.m32348B();
        if (listM32348B != null && !listM32348B.isEmpty()) {
            c7023v2.m32365S(null);
            c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, "Removed breadcrumbs to reduce size of event %s", c7023v2.m32353G());
        }
        return c7023v2;
    }

    /* JADX INFO: renamed from: d */
    private static C7023V2 m33385d(C7023V2 c7023v2, C7725w3 c7725w3) {
        List listM30767p0 = c7023v2.m30767p0();
        if (listM30767p0 != null) {
            Iterator it = listM30767p0.iterator();
            while (it.hasNext()) {
                C7538C c7538cM32937i = ((C7569s) it.next()).m32937i();
                if (c7538cM32937i != null) {
                    m33386e(c7538cM32937i, c7023v2, c7725w3, "Truncated exception stack frames of event %s");
                }
            }
        }
        List listM30772u0 = c7023v2.m30772u0();
        if (listM30772u0 != null) {
            Iterator it2 = listM30772u0.iterator();
            while (it2.hasNext()) {
                C7538C c7538cM32605n = ((C7539D) it2.next()).m32605n();
                if (c7538cM32605n != null) {
                    m33386e(c7538cM32605n, c7023v2, c7725w3, "Truncated thread stack frames for event %s");
                }
            }
        }
        return c7023v2;
    }

    /* JADX INFO: renamed from: e */
    private static void m33386e(C7538C c7538c, C7023V2 c7023v2, C7725w3 c7725w3, String str) {
        List listM32583e = c7538c.m32583e();
        if (listM32583e == null || listM32583e.size() <= 500) {
            return;
        }
        ArrayList arrayList = new ArrayList(ServiceStarter.ERROR_UNKNOWN);
        arrayList.addAll(listM32583e.subList(0, 250));
        arrayList.addAll(listM32583e.subList(listM32583e.size() - 250, listM32583e.size()));
        c7538c.m32584f(arrayList);
        c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, str, c7023v2.m32353G());
    }
}
