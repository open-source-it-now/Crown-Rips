package io.sentry.android.core;

import android.os.Debug;
import io.sentry.C7528p1;
import io.sentry.InterfaceC7025W;

/* JADX INFO: renamed from: io.sentry.android.core.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7061C implements InterfaceC7025W {
    @Override // io.sentry.InterfaceC7025W
    /* JADX INFO: renamed from: c */
    public void mo30781c(C7528p1 c7528p1) {
        long jFreeMemory = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
        long nativeHeapSize = Debug.getNativeHeapSize() - Debug.getNativeHeapFreeSize();
        c7528p1.m32518f(Long.valueOf(jFreeMemory));
        c7528p1.m32519g(Long.valueOf(nativeHeapSize));
    }

    @Override // io.sentry.InterfaceC7025W
    /* JADX INFO: renamed from: e */
    public void mo30782e() {
    }
}
