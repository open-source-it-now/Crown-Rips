package com.google.common.collect;

/* JADX INFO: renamed from: com.google.common.collect.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5444g {
    /* JADX INFO: renamed from: a */
    static int m23908a(int i10) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i10) * (-862048943)), 15)) * 461845907);
    }

    /* JADX INFO: renamed from: b */
    static int m23909b(Object obj) {
        return m23908a(obj == null ? 0 : obj.hashCode());
    }
}
