package io.sentry;

import io.sentry.protocol.C7541E;
import io.sentry.protocol.C7574x;
import io.sentry.transport.C7662z;

/* JADX INFO: renamed from: io.sentry.a0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC7046a0 {
    /* JADX INFO: renamed from: a */
    void mo30550a(boolean z10);

    /* JADX INFO: renamed from: b */
    void mo30551b(long j10);

    /* JADX INFO: renamed from: c */
    void mo30552c(C7410e c7410e);

    InterfaceC7004S clone();

    /* JADX INFO: renamed from: d */
    C7662z mo30553d();

    /* JADX INFO: renamed from: e */
    boolean mo30554e();

    /* JADX INFO: renamed from: f */
    void mo30555f(C7410e c7410e, C6950H c6950h);

    /* JADX INFO: renamed from: g */
    C7574x mo30556g(C7580q2 c7580q2, C6950H c6950h);

    /* JADX INFO: renamed from: h */
    void mo30557h(Throwable th, InterfaceC7435h0 interfaceC7435h0, String str);

    /* JADX INFO: renamed from: i */
    InterfaceC7477j0 mo30558i(C7423f4 c7423f4, C7439h4 c7439h4);

    boolean isEnabled();

    /* JADX INFO: renamed from: j */
    C7725w3 mo30559j();

    /* JADX INFO: renamed from: k */
    default C7574x m30829k(C7541E c7541e, C7360c4 c7360c4, C6950H c6950h) {
        return mo30567u(c7541e, c7360c4, c6950h, null);
    }

    /* JADX INFO: renamed from: l */
    InterfaceC7477j0 mo30560l();

    /* JADX INFO: renamed from: m */
    void mo30561m();

    /* JADX INFO: renamed from: n */
    void mo30562n();

    /* JADX INFO: renamed from: o */
    default void m30830o(InterfaceC6947G1 interfaceC6947G1) {
        mo30564r(null, interfaceC6947G1);
    }

    /* JADX INFO: renamed from: p */
    Boolean mo30563p();

    /* JADX INFO: renamed from: q */
    default boolean mo30594q() {
        return false;
    }

    /* JADX INFO: renamed from: r */
    void mo30564r(EnumC6957I1 enumC6957I1, InterfaceC6947G1 interfaceC6947G1);

    /* JADX INFO: renamed from: s */
    C7574x mo30565s(C7730x3 c7730x3, C6950H c6950h);

    /* JADX INFO: renamed from: t */
    InterfaceC7035Y mo30566t();

    /* JADX INFO: renamed from: u */
    C7574x mo30567u(C7541E c7541e, C7360c4 c7360c4, C6950H c6950h, C7712v1 c7712v1);

    /* JADX INFO: renamed from: v */
    C7574x mo30568v(C7584r1 c7584r1);

    /* JADX INFO: renamed from: w */
    default C7574x m30831w(C7580q2 c7580q2) {
        return mo30556g(c7580q2, new C6950H());
    }

    /* JADX INFO: renamed from: x */
    InterfaceC7046a0 mo30569x(String str);

    /* JADX INFO: renamed from: y */
    C7574x mo30570y(C7023V2 c7023v2, C6950H c6950h);
}
