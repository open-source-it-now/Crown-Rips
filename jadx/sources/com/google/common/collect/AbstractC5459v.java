package com.google.common.collect;

import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.common.collect.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5459v {
    /* JADX INFO: renamed from: a */
    static Object[] m24038a(Object[] objArr, int i10, int i11, Object[] objArr2) {
        return Arrays.copyOfRange(objArr, i10, i11, objArr2.getClass());
    }

    /* JADX INFO: renamed from: b */
    static Object[] m24039b(Object[] objArr, int i10) {
        return (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i10);
    }
}
