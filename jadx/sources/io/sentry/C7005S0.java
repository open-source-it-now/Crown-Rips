package io.sentry;

import io.sentry.featureflags.C7426c;
import io.sentry.featureflags.InterfaceC7425b;
import io.sentry.protocol.C7545I;
import io.sentry.protocol.C7550c;
import io.sentry.protocol.C7554g;
import io.sentry.protocol.C7562o;
import io.sentry.protocol.C7574x;
import io.sentry.util.C7694p;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: renamed from: io.sentry.S0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7005S0 implements InterfaceC7035Y {

    /* JADX INFO: renamed from: b */
    private static final C7005S0 f27740b = new C7005S0();

    /* JADX INFO: renamed from: a */
    private final C7694p f27741a = new C7694p(new C7694p.a() { // from class: io.sentry.R0
        @Override // io.sentry.util.C7694p.a
        /* JADX INFO: renamed from: a */
        public final Object mo30661a() {
            return C7725w3.empty();
        }
    });

    private C7005S0() {
    }

    /* JADX INFO: renamed from: e */
    public static C7005S0 m30666e() {
        return f27740b;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: B */
    public InterfaceC7356c0 mo30380B() {
        return C7031X0.m30805m();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: C */
    public Map mo30381C() {
        return new HashMap();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: E */
    public List mo30383E() {
        return new ArrayList();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: F */
    public List mo30384F() {
        return new ArrayList();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: H */
    public C7550c mo30386H() {
        return new C7550c();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: K */
    public C7728x1 mo30389K(C6937E1.a aVar) {
        return new C7728x1();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: L */
    public String mo30390L() {
        return null;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: P */
    public List mo30394P() {
        return new ArrayList();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: Q */
    public C7545I mo30395Q() {
        return null;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: R */
    public C7562o mo30396R() {
        return null;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: S */
    public List mo30397S() {
        return new ArrayList();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: T */
    public String mo30398T() {
        return null;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: g */
    public C7554g mo30408g() {
        return null;
    }

    @Override // io.sentry.InterfaceC7035Y
    public Map getExtras() {
        return new HashMap();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: j */
    public C7725w3 mo30411j() {
        return (C7725w3) this.f27741a.m33419a();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: l */
    public InterfaceC7477j0 mo30413l() {
        return null;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: m */
    public C6974L3 mo30414m() {
        return null;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: n */
    public C6937E1.d mo30415n() {
        return null;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: q */
    public InterfaceC7425b mo30418q() {
        return C7426c.m32155a();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: s */
    public InterfaceC7435h0 mo30420s() {
        return null;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: u */
    public C6974L3 mo30422u() {
        return null;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: v */
    public Queue mo30423v() {
        return new ArrayDeque();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: w */
    public EnumC7422f3 mo30424w() {
        return null;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: x */
    public C7574x mo30425x() {
        return C7574x.f29569b;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: y */
    public C7728x1 mo30426y() {
        return new C7728x1();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: z */
    public C6974L3 mo30427z(C6937E1.b bVar) {
        return null;
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public InterfaceC7035Y m40413clone() {
        return m30666e();
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: h */
    public void mo30409h(Throwable th, InterfaceC7435h0 interfaceC7435h0, String str) {
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: I */
    public void mo30387I(String str, Object obj) {
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: a */
    public void mo30403a(String str, String str2) {
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: d */
    public void mo30406d(String str, String str2) {
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: f */
    public void mo30407f(C7410e c7410e, C6950H c6950h) {
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: A */
    public void mo30379A(String str) {
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: G */
    public void mo30385G(C7023V2 c7023v2) {
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: M */
    public void mo30391M(C6937E1.c cVar) {
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: N */
    public void mo30392N(C7574x c7574x) {
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: O */
    public void mo30393O(InterfaceC7477j0 interfaceC7477j0) {
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: U */
    public void mo30399U(C7728x1 c7728x1) {
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: c */
    public void mo30405c(C7410e c7410e) {
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: i */
    public void mo30410i(C7574x c7574x) {
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: k */
    public void mo30412k(C7545I c7545i) {
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: o */
    public void mo30416o(C7725w3 c7725w3) {
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: r */
    public void mo30419r(InterfaceC7356c0 interfaceC7356c0) {
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: t */
    public void mo30421t(String str) {
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: D */
    public void mo30382D() {
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: J */
    public void mo30388J() {
    }

    @Override // io.sentry.InterfaceC7035Y
    public void clear() {
    }

    @Override // io.sentry.InterfaceC7035Y
    /* JADX INFO: renamed from: p */
    public void mo30417p() {
    }
}
