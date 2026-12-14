package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5457t {
    /* JADX INFO: renamed from: a */
    static Object m24031a(Object obj, int i10) {
        if (obj != null) {
            return obj;
        }
        StringBuilder sb2 = new StringBuilder(20);
        sb2.append("at index ");
        sb2.append(i10);
        throw new NullPointerException(sb2.toString());
    }

    /* JADX INFO: renamed from: b */
    static Object[] m24032b(Object... objArr) {
        m24033c(objArr, objArr.length);
        return objArr;
    }

    /* JADX INFO: renamed from: c */
    static Object[] m24033c(Object[] objArr, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            m24031a(objArr[i11], i11);
        }
        return objArr;
    }

    /* JADX INFO: renamed from: d */
    public static Object[] m24034d(Object[] objArr, int i10) {
        return AbstractC5459v.m24039b(objArr, i10);
    }
}
