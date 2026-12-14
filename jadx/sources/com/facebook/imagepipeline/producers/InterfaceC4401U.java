package com.facebook.imagepipeline.producers;

import java.io.InputStream;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.U */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4401U {

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.U$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo19604a();

        /* JADX INFO: renamed from: b */
        void mo19605b(InputStream inputStream, int i10);

        void onFailure(Throwable th);
    }

    /* JADX INFO: renamed from: a */
    void mo3523a(AbstractC4382C abstractC4382C, int i10);

    /* JADX INFO: renamed from: b */
    boolean mo19606b(AbstractC4382C abstractC4382C);

    /* JADX INFO: renamed from: c */
    Map mo3524c(AbstractC4382C abstractC4382C, int i10);

    /* JADX INFO: renamed from: d */
    void mo3525d(AbstractC4382C abstractC4382C, a aVar);

    /* JADX INFO: renamed from: e */
    AbstractC4382C mo3526e(InterfaceC4433n interfaceC4433n, InterfaceC4410b0 interfaceC4410b0);
}
