package io.sentry;

import io.sentry.protocol.C7541E;
import io.sentry.protocol.C7574x;
import io.sentry.transport.C7662z;

/* JADX INFO: renamed from: io.sentry.c0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC7356c0 {
    /* JADX INFO: renamed from: a */
    void mo30806a(boolean z10);

    /* JADX INFO: renamed from: b */
    void mo30807b(long j10);

    /* JADX INFO: renamed from: c */
    void mo30808c(C6974L3 c6974l3, C6950H c6950h);

    /* JADX INFO: renamed from: d */
    C7662z mo30809d();

    /* JADX INFO: renamed from: e */
    default boolean mo31905e() {
        return true;
    }

    /* JADX INFO: renamed from: f */
    void mo30810f(C7480j3 c7480j3);

    /* JADX INFO: renamed from: g */
    C7574x mo30811g(C7580q2 c7580q2, C6950H c6950h);

    /* JADX INFO: renamed from: h */
    C7574x mo30812h(C7730x3 c7730x3, InterfaceC7035Y interfaceC7035Y, C6950H c6950h);

    /* JADX INFO: renamed from: i */
    C7574x mo30813i(C7541E c7541e, C7360c4 c7360c4, InterfaceC7035Y interfaceC7035Y, C6950H c6950h, C7712v1 c7712v1);

    boolean isEnabled();

    /* JADX INFO: renamed from: j */
    void mo30814j(C7517n3 c7517n3);

    /* JADX INFO: renamed from: k */
    C7574x mo30815k(C7584r1 c7584r1, InterfaceC7035Y interfaceC7035Y);

    /* JADX INFO: renamed from: l */
    C7574x mo30816l(C7023V2 c7023v2, InterfaceC7035Y interfaceC7035Y, C6950H c6950h);
}
