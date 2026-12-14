package io.sentry;

import io.sentry.vendor.gson.stream.C7719c;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: renamed from: io.sentry.z0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7737z0 implements InterfaceC7484k1 {

    /* JADX INFO: renamed from: a */
    private final C7719c f30028a;

    /* JADX INFO: renamed from: b */
    private final C7732y0 f30029b;

    public C7737z0(Writer writer, int i10) {
        this.f30028a = new C7719c(writer);
        this.f30029b = new C7732y0(i10);
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public C7737z0 mo32395j(Boolean bool) throws IOException {
        this.f30028a.m33574v1(bool);
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public C7737z0 mo32393h(Number number) throws IOException {
        this.f30028a.m33561H1(number);
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public C7737z0 mo32388c(String str) throws IOException {
        this.f30028a.m33562I1(str);
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public C7737z0 mo32390e(boolean z10) throws IOException {
        this.f30028a.m33563J1(z10);
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: d */
    public String mo32389d() {
        return this.f30028a.m33573v();
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: f */
    public InterfaceC7484k1 mo32391f(String str) throws IOException {
        this.f30028a.m33559A(str);
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: g */
    public void mo32392g(String str) {
        this.f30028a.m33565g1(str);
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: m */
    public void mo32398m(boolean z10) {
        this.f30028a.m33568m(z10);
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public C7737z0 mo32402z() throws IOException {
        this.f30028a.m33566h();
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public C7737z0 mo32400u() throws IOException {
        this.f30028a.m33567i();
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public C7737z0 mo32401w() {
        this.f30028a.m33570o();
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public C7737z0 mo32399q() {
        this.f30028a.m33571p();
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public C7737z0 mo32397l(String str) {
        this.f30028a.m33560B(str);
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public C7737z0 mo32396k() throws IOException {
        this.f30028a.m33564U();
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public C7737z0 mo32387b(double d10) throws IOException {
        this.f30028a.m33569m1(d10);
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public C7737z0 mo32386a(long j10) throws IOException {
        this.f30028a.m33572q1(j10);
        return this;
    }

    @Override // io.sentry.InterfaceC7484k1
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public C7737z0 mo32394i(ILogger iLogger, Object obj) {
        this.f30029b.m33662a(this, iLogger, obj);
        return this;
    }
}
