package com.google.common.util.concurrent;

import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.common.util.concurrent.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5490m {
    /* JADX INFO: renamed from: b */
    public static Callable m24151b(final Object obj) {
        return new Callable() { // from class: com.google.common.util.concurrent.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return AbstractC5490m.m24150a(obj);
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m24150a(Object obj) {
        return obj;
    }
}
