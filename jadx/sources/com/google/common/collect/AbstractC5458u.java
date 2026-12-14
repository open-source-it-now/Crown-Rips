package com.google.common.collect;

import java.util.Comparator;
import p546s5.InterfaceC8976e;

/* JADX INFO: renamed from: com.google.common.collect.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5458u implements Comparator {
    protected AbstractC5458u() {
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC5458u m24035a(Comparator comparator) {
        return comparator instanceof AbstractC5458u ? (AbstractC5458u) comparator : new C5442e(comparator);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC5458u m24036b() {
        return C5456s.f21681a;
    }

    /* JADX INFO: renamed from: c */
    public AbstractC5458u m24037c(InterfaceC8976e interfaceC8976e) {
        return new C5439b(interfaceC8976e, this);
    }

    @Override // java.util.Comparator
    public abstract int compare(Object obj, Object obj2);
}
