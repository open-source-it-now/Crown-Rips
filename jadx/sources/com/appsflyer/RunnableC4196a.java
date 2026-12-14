package com.appsflyer;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.appsflyer.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC4196a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Function1 f17041a;

    public /* synthetic */ RunnableC4196a(Function1 function1) {
        this.f17041a = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AFLogger.getMediationNetwork(this.f17041a);
    }
}
