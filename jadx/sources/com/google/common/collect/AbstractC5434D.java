package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;
import p546s5.AbstractC8985n;

/* JADX INFO: renamed from: com.google.common.collect.D */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5434D {
    /* JADX INFO: renamed from: a */
    public static Comparator m23900a(SortedSet sortedSet) {
        Comparator comparator = sortedSet.comparator();
        return comparator == null ? AbstractC5458u.m24036b() : comparator;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m23901b(Comparator comparator, Iterable iterable) {
        Comparator comparator2;
        AbstractC8985n.m38504j(comparator);
        AbstractC8985n.m38504j(iterable);
        if (iterable instanceof SortedSet) {
            comparator2 = m23900a((SortedSet) iterable);
        } else {
            if (!(iterable instanceof InterfaceC5433C)) {
                return false;
            }
            comparator2 = ((InterfaceC5433C) iterable).comparator();
        }
        return comparator.equals(comparator2);
    }
}
