package io.sentry;

import io.sentry.protocol.C7541E;
import io.sentry.protocol.C7574x;
import io.sentry.transport.C7662z;
import io.sentry.util.C7694p;

/* JADX INFO: renamed from: io.sentry.U0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7015U0 implements InterfaceC7046a0 {

    /* JADX INFO: renamed from: b */
    private static final C7015U0 f27755b = new C7015U0();

    /* JADX INFO: renamed from: a */
    private final C7694p f27756a = new C7694p(new C7694p.a() { // from class: io.sentry.T0
        @Override // io.sentry.util.C7694p.a
        /* JADX INFO: renamed from: a */
        public final Object mo30661a() {
            return C7725w3.empty();
        }
    });

    private C7015U0() {
    }

    /* JADX INFO: renamed from: A */
    public static C7015U0 m30733A() {
        return f27755b;
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: d */
    public C7662z mo30553d() {
        return null;
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: e */
    public boolean mo30554e() {
        return true;
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: g */
    public C7574x mo30556g(C7580q2 c7580q2, C6950H c6950h) {
        return C7574x.f29569b;
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: i */
    public InterfaceC7477j0 mo30558i(C7423f4 c7423f4, C7439h4 c7439h4) {
        return C7420f1.m32144u();
    }

    @Override // io.sentry.InterfaceC7046a0
    public boolean isEnabled() {
        return false;
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: j */
    public C7725w3 mo30559j() {
        return (C7725w3) this.f27756a.m33419a();
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: l */
    public InterfaceC7477j0 mo30560l() {
        return null;
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: p */
    public Boolean mo30563p() {
        return null;
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: q */
    public boolean mo30594q() {
        return true;
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: s */
    public C7574x mo30565s(C7730x3 c7730x3, C6950H c6950h) {
        return C7574x.f29569b;
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: t */
    public InterfaceC7035Y mo30566t() {
        return C7005S0.m30666e();
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: u */
    public C7574x mo30567u(C7541E c7541e, C7360c4 c7360c4, C6950H c6950h, C7712v1 c7712v1) {
        return C7574x.f29569b;
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: v */
    public C7574x mo30568v(C7584r1 c7584r1) {
        return C7574x.f29569b;
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: x */
    public InterfaceC7046a0 mo30569x(String str) {
        return m30733A();
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: y */
    public C7574x mo30570y(C7023V2 c7023v2, C6950H c6950h) {
        return C7574x.f29569b;
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public InterfaceC7004S m40414clone() {
        return C6976M0.m30593z();
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: h */
    public void mo30557h(Throwable th, InterfaceC7435h0 interfaceC7435h0, String str) {
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: f */
    public void mo30555f(C7410e c7410e, C6950H c6950h) {
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: r */
    public void mo30564r(EnumC6957I1 enumC6957I1, InterfaceC6947G1 interfaceC6947G1) {
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: a */
    public void mo30550a(boolean z10) {
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: b */
    public void mo30551b(long j10) {
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: c */
    public void mo30552c(C7410e c7410e) {
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: m */
    public void mo30561m() {
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: n */
    public void mo30562n() {
    }
}
