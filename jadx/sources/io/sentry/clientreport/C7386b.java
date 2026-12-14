package io.sentry.clientreport;

import io.sentry.EnumC7482k;
import io.sentry.util.C7694p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: io.sentry.clientreport.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7386b implements InterfaceC7393i {

    /* JADX INFO: renamed from: a */
    private final C7694p f29035a = new C7694p(new C7694p.a() { // from class: io.sentry.clientreport.a
        @Override // io.sentry.util.C7694p.a
        /* JADX INFO: renamed from: a */
        public final Object mo30661a() {
            return C7386b.m32009c();
        }
    });

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Map m32009c() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (EnumC7390f enumC7390f : EnumC7390f.values()) {
            for (EnumC7482k enumC7482k : EnumC7482k.values()) {
                concurrentHashMap.put(new C7388d(enumC7390f.getReason(), enumC7482k.getCategory()), new AtomicLong(0L));
            }
        }
        return Collections.unmodifiableMap(concurrentHashMap);
    }

    @Override // io.sentry.clientreport.InterfaceC7393i
    /* JADX INFO: renamed from: a */
    public List mo32010a() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((Map) this.f29035a.m33419a()).entrySet()) {
            long andSet = ((AtomicLong) entry.getValue()).getAndSet(0L);
            Long lValueOf = Long.valueOf(andSet);
            if (andSet > 0) {
                arrayList.add(new C7391g(((C7388d) entry.getKey()).m32017b(), ((C7388d) entry.getKey()).m32016a(), lValueOf));
            }
        }
        return arrayList;
    }

    @Override // io.sentry.clientreport.InterfaceC7393i
    /* JADX INFO: renamed from: b */
    public void mo32011b(C7388d c7388d, Long l10) {
        AtomicLong atomicLong = (AtomicLong) ((Map) this.f29035a.m33419a()).get(c7388d);
        if (atomicLong != null) {
            atomicLong.addAndGet(l10.longValue());
        }
    }
}
