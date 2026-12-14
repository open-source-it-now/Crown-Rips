package com.facebook.imagepipeline.producers;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.n0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4434n0 implements InterfaceC4432m0 {

    /* JADX INFO: renamed from: a */
    private final Executor f17938a;

    /* JADX INFO: renamed from: b */
    private boolean f17939b;

    /* JADX INFO: renamed from: c */
    private final Deque f17940c;

    public C4434n0(Executor executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.f17938a = executor;
        this.f17940c = new ArrayDeque();
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4432m0
    /* JADX INFO: renamed from: a */
    public synchronized void mo19470a(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.f17940c.remove(runnable);
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4432m0
    /* JADX INFO: renamed from: b */
    public synchronized void mo19471b(Runnable runnable) {
        try {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            if (this.f17939b) {
                this.f17940c.add(runnable);
            } else {
                this.f17938a.execute(runnable);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
