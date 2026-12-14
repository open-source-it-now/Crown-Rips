package com.google.common.collect;

import java.io.Serializable;
import p546s5.AbstractC8985n;

/* JADX INFO: renamed from: com.google.common.collect.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5456s extends AbstractC5458u implements Serializable {

    /* JADX INFO: renamed from: a */
    static final C5456s f21681a = new C5456s();
    private static final long serialVersionUID = 0;

    private C5456s() {
    }

    private Object readResolve() {
        return f21681a;
    }

    @Override // com.google.common.collect.AbstractC5458u, java.util.Comparator
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable comparable, Comparable comparable2) {
        AbstractC8985n.m38504j(comparable);
        AbstractC8985n.m38504j(comparable2);
        return comparable.compareTo(comparable2);
    }

    public String toString() {
        return "Ordering.natural()";
    }
}
