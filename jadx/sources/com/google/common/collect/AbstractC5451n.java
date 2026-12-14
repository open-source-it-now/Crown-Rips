package com.google.common.collect;

import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.common.collect.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5451n {
    /* JADX INFO: renamed from: a */
    public static Object m24007a(Iterable iterable) {
        if (!(iterable instanceof List)) {
            return AbstractC5452o.m24010b(iterable.iterator());
        }
        List list = (List) iterable;
        if (list.isEmpty()) {
            throw new NoSuchElementException();
        }
        return m24008b(list);
    }

    /* JADX INFO: renamed from: b */
    private static Object m24008b(List list) {
        return list.get(list.size() - 1);
    }
}
