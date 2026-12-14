package io.sentry;

import io.sentry.util.AbstractC7706w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: io.sentry.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7721w implements InterfaceC6925C {

    /* JADX INFO: renamed from: a */
    private final Map f29943a = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: b */
    private final C7725w3 f29944b;

    public C7721w(C7725w3 c7725w3) {
        this.f29944b = (C7725w3) AbstractC7706w.m33458c(c7725w3, "options are required");
    }

    /* JADX INFO: renamed from: a */
    private static List m33575a(Throwable th) {
        ArrayList arrayList = new ArrayList();
        while (th.getCause() != null) {
            arrayList.add(th.getCause());
            th = th.getCause();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m33576b(Map map, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (map.containsKey(it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // io.sentry.InterfaceC6925C
    /* JADX INFO: renamed from: g */
    public C7023V2 mo30259g(C7023V2 c7023v2, C6950H c6950h) {
        if (!this.f29944b.isEnableDeduplication()) {
            this.f29944b.getLogger().mo30530c(EnumC7422f3.DEBUG, "Event deduplication is disabled.", new Object[0]);
            return c7023v2;
        }
        Throwable thM32361O = c7023v2.m32361O();
        if (thM32361O == null) {
            return c7023v2;
        }
        if (this.f29943a.containsKey(thM32361O) || m33576b(this.f29943a, m33575a(thM32361O))) {
            this.f29944b.getLogger().mo30530c(EnumC7422f3.DEBUG, "Duplicate Exception detected. Event %s will be discarded.", c7023v2.m32353G());
            return null;
        }
        this.f29943a.put(thM32361O, null);
        return c7023v2;
    }
}
