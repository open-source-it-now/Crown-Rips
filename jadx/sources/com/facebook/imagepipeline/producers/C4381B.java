package com.facebook.imagepipeline.producers;

import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4381B implements InterfaceC4432m0 {

    /* JADX INFO: renamed from: a */
    private final Executor f17704a;

    public C4381B(Executor executor) {
        if (executor == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f17704a = executor;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4432m0
    /* JADX INFO: renamed from: a */
    public void mo19470a(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4432m0
    /* JADX INFO: renamed from: b */
    public void mo19471b(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.f17704a.execute(runnable);
    }
}
