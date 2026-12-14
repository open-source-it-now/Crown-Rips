package io.sentry;

import io.sentry.protocol.C7541E;
import io.sentry.protocol.C7574x;
import io.sentry.transport.C7662z;

/* JADX INFO: renamed from: io.sentry.L */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6970L implements InterfaceC7004S {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7046a0 f27656a;

    public C6970L(InterfaceC7046a0 interfaceC7046a0) {
        this.f27656a = interfaceC7046a0;
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: a */
    public void mo30550a(boolean z10) {
        this.f27656a.mo30550a(z10);
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: b */
    public void mo30551b(long j10) {
        this.f27656a.mo30551b(j10);
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: c */
    public void mo30552c(C7410e c7410e) {
        this.f27656a.mo30552c(c7410e);
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: d */
    public C7662z mo30553d() {
        return this.f27656a.mo30553d();
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: e */
    public boolean mo30554e() {
        return this.f27656a.mo30554e();
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: f */
    public void mo30555f(C7410e c7410e, C6950H c6950h) {
        this.f27656a.mo30555f(c7410e, c6950h);
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: g */
    public C7574x mo30556g(C7580q2 c7580q2, C6950H c6950h) {
        return this.f27656a.mo30556g(c7580q2, c6950h);
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: h */
    public void mo30557h(Throwable th, InterfaceC7435h0 interfaceC7435h0, String str) {
        this.f27656a.mo30557h(th, interfaceC7435h0, str);
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: i */
    public InterfaceC7477j0 mo30558i(C7423f4 c7423f4, C7439h4 c7439h4) {
        return this.f27656a.mo30558i(c7423f4, c7439h4);
    }

    @Override // io.sentry.InterfaceC7046a0
    public boolean isEnabled() {
        return this.f27656a.isEnabled();
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: j */
    public C7725w3 mo30559j() {
        return this.f27656a.mo30559j();
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: l */
    public InterfaceC7477j0 mo30560l() {
        return this.f27656a.mo30560l();
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: m */
    public void mo30561m() {
        this.f27656a.mo30561m();
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: n */
    public void mo30562n() {
        this.f27656a.mo30562n();
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: p */
    public Boolean mo30563p() {
        return this.f27656a.mo30563p();
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: r */
    public void mo30564r(EnumC6957I1 enumC6957I1, InterfaceC6947G1 interfaceC6947G1) {
        this.f27656a.mo30564r(enumC6957I1, interfaceC6947G1);
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: s */
    public C7574x mo30565s(C7730x3 c7730x3, C6950H c6950h) {
        return this.f27656a.mo30565s(c7730x3, c6950h);
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: t */
    public InterfaceC7035Y mo30566t() {
        return AbstractC7431g2.m32215t();
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: u */
    public C7574x mo30567u(C7541E c7541e, C7360c4 c7360c4, C6950H c6950h, C7712v1 c7712v1) {
        return this.f27656a.mo30567u(c7541e, c7360c4, c6950h, c7712v1);
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: v */
    public C7574x mo30568v(C7584r1 c7584r1) {
        return this.f27656a.mo30568v(c7584r1);
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: x */
    public InterfaceC7046a0 mo30569x(String str) {
        return this.f27656a.mo30569x(str);
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: y */
    public C7574x mo30570y(C7023V2 c7023v2, C6950H c6950h) {
        return this.f27656a.mo30570y(c7023v2, c6950h);
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public InterfaceC7004S m40409clone() {
        return this.f27656a.m40412clone();
    }
}
