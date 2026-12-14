package io.sentry;

import io.sentry.hints.EnumC7447h;
import io.sentry.protocol.C7569s;
import io.sentry.util.AbstractC7689l;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7500m implements InterfaceC6925C {

    /* JADX INFO: renamed from: a */
    private final Map f29247a = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: b */
    private final C7725w3 f29248b;

    public C7500m(C7725w3 c7725w3) {
        this.f29248b = c7725w3;
    }

    @Override // io.sentry.InterfaceC6925C
    /* JADX INFO: renamed from: g */
    public C7023V2 mo30259g(C7023V2 c7023v2, C6950H c6950h) {
        C7569s c7569sM30775x0;
        String strM32939k;
        Long lM32938j;
        if (!AbstractC7689l.m33397f(c6950h, UncaughtExceptionHandlerIntegration.C7019a.class) || (c7569sM30775x0 = c7023v2.m30775x0()) == null || (strM32939k = c7569sM30775x0.m32939k()) == null || (lM32938j = c7569sM30775x0.m32938j()) == null) {
            return c7023v2;
        }
        Long l10 = (Long) this.f29247a.get(strM32939k);
        if (l10 == null || l10.equals(lM32938j)) {
            this.f29247a.put(strM32939k, lM32938j);
            return c7023v2;
        }
        this.f29248b.getLogger().mo30530c(EnumC7422f3.INFO, "Event %s has been dropped due to multi-threaded deduplication", c7023v2.m32353G());
        AbstractC7689l.m33402k(c6950h, EnumC7447h.MULTITHREADED_DEDUPLICATION);
        return null;
    }
}
