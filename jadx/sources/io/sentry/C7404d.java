package io.sentry;

import io.sentry.protocol.C7574x;
import io.sentry.protocol.EnumC7544H;
import io.sentry.util.AbstractC7668A;
import io.sentry.util.AbstractC7671D;
import io.sentry.util.C7678a;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7404d {

    /* JADX INFO: renamed from: i */
    static final Integer f29056i = 8192;

    /* JADX INFO: renamed from: j */
    static final Integer f29057j = 64;

    /* JADX INFO: renamed from: k */
    private static final c f29058k = new c();

    /* JADX INFO: renamed from: a */
    private final ConcurrentHashMap f29059a;

    /* JADX INFO: renamed from: b */
    private final C7678a f29060b;

    /* JADX INFO: renamed from: c */
    private Double f29061c;

    /* JADX INFO: renamed from: d */
    private Double f29062d;

    /* JADX INFO: renamed from: e */
    private final String f29063e;

    /* JADX INFO: renamed from: f */
    private boolean f29064f;

    /* JADX INFO: renamed from: g */
    private final boolean f29065g;

    /* JADX INFO: renamed from: h */
    final ILogger f29066h;

    /* JADX INFO: renamed from: io.sentry.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final List f29067a = Arrays.asList("sentry-trace_id", "sentry-public_key", "sentry-release", "sentry-user_id", "sentry-environment", "sentry-transaction", "sentry-sample_rate", "sentry-sample_rand", "sentry-sampled", "sentry-replay_id");
    }

    /* JADX INFO: renamed from: io.sentry.d$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c extends ThreadLocal {
        private c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public DecimalFormat initialValue() {
            return new DecimalFormat("#.################", DecimalFormatSymbols.getInstance(Locale.ROOT));
        }
    }

    public C7404d(ILogger iLogger) {
        this(new ConcurrentHashMap(), null, null, null, true, false, iLogger);
    }

    /* JADX INFO: renamed from: c */
    public static C7404d m32044c(AbstractC7479j2 abstractC7479j2, String str, C7725w3 c7725w3) {
        C7404d c7404d = new C7404d(c7725w3.getLogger());
        C6999Q3 c6999q3Mo32167j = abstractC7479j2.m32349C().mo32167j();
        c7404d.m32054E(c6999q3Mo32167j != null ? c6999q3Mo32167j.m30652p().toString() : null);
        c7404d.m32078y(c7725w3.retrieveParsedDsn().m33468a());
        c7404d.m32079z(abstractC7479j2.m32356J());
        c7404d.m32077x(abstractC7479j2.m32352F());
        c7404d.m32055F(str);
        c7404d.m32052C(null);
        c7404d.m32053D(null);
        c7404d.m32051B(null);
        Object objMo32161c = abstractC7479j2.m32349C().mo32161c("replay_id");
        if (objMo32161c != null && !objMo32161c.toString().equals(C7574x.f29569b.toString())) {
            c7404d.m32050A(objMo32161c.toString());
            abstractC7479j2.m32349C().mo32171n("replay_id");
        }
        c7404d.m32061b();
        return c7404d;
    }

    /* JADX INFO: renamed from: p */
    private static boolean m32045p(EnumC7544H enumC7544H) {
        return (enumC7544H == null || EnumC7544H.URL.equals(enumC7544H)) ? false : true;
    }

    /* JADX INFO: renamed from: s */
    private static Double m32046s(C7415e4 c7415e4) {
        if (c7415e4 == null) {
            return null;
        }
        return c7415e4.m32125c();
    }

    /* JADX INFO: renamed from: t */
    private static Double m32047t(C7415e4 c7415e4) {
        if (c7415e4 == null) {
            return null;
        }
        return c7415e4.m32126d();
    }

    /* JADX INFO: renamed from: u */
    private static String m32048u(Double d10) {
        if (AbstractC7668A.m33334h(d10, false)) {
            return ((DecimalFormat) f29058k.get()).format(d10);
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    private static Boolean m32049v(C7415e4 c7415e4) {
        if (c7415e4 == null) {
            return null;
        }
        return c7415e4.m32127e();
    }

    /* JADX INFO: renamed from: A */
    public void m32050A(String str) {
        m32076w("sentry-replay_id", str);
    }

    /* JADX INFO: renamed from: B */
    public void m32051B(Double d10) {
        if (m32074q()) {
            this.f29062d = d10;
        }
    }

    /* JADX INFO: renamed from: C */
    public void m32052C(Double d10) {
        if (m32074q()) {
            this.f29061c = d10;
        }
    }

    /* JADX INFO: renamed from: D */
    public void m32053D(String str) {
        m32076w("sentry-sampled", str);
    }

    /* JADX INFO: renamed from: E */
    public void m32054E(String str) {
        m32076w("sentry-trace_id", str);
    }

    /* JADX INFO: renamed from: F */
    public void m32055F(String str) {
        m32076w("sentry-transaction", str);
    }

    /* JADX INFO: renamed from: G */
    public void m32056G(C7415e4 c7415e4) {
        if (c7415e4 == null) {
            return;
        }
        m32053D(AbstractC7671D.m33345g(m32049v(c7415e4)));
        if (c7415e4.m32125c() != null) {
            m32051B(m32046s(c7415e4));
        }
        if (c7415e4.m32126d() != null) {
            m32060a(m32047t(c7415e4));
        }
    }

    /* JADX INFO: renamed from: H */
    public void m32057H(InterfaceC7035Y interfaceC7035Y, C7725w3 c7725w3) {
        C7728x1 c7728x1Mo30426y = interfaceC7035Y.mo30426y();
        C7574x c7574xMo30425x = interfaceC7035Y.mo30425x();
        m32054E(c7728x1Mo30426y.m33639e().toString());
        m32078y(c7725w3.retrieveParsedDsn().m33468a());
        m32079z(c7725w3.getRelease());
        m32077x(c7725w3.getEnvironment());
        if (!C7574x.f29569b.equals(c7574xMo30425x)) {
            m32050A(c7574xMo30425x.toString());
        }
        m32055F(null);
        m32052C(null);
        m32053D(null);
    }

    /* JADX INFO: renamed from: I */
    public void m32058I(C7574x c7574x, C7574x c7574x2, C7725w3 c7725w3, C7415e4 c7415e4, String str, EnumC7544H enumC7544H) {
        m32054E(c7574x.toString());
        m32078y(c7725w3.retrieveParsedDsn().m33468a());
        m32079z(c7725w3.getRelease());
        m32077x(c7725w3.getEnvironment());
        if (!m32045p(enumC7544H)) {
            str = null;
        }
        m32055F(str);
        if (c7574x2 != null && !C7574x.f29569b.equals(c7574x2)) {
            m32050A(c7574x2.toString());
        }
        m32052C(m32047t(c7415e4));
        m32053D(AbstractC7671D.m33345g(m32049v(c7415e4)));
        m32051B(m32046s(c7415e4));
    }

    /* JADX INFO: renamed from: J */
    public C7360c4 m32059J() {
        String strM32070l = m32070l();
        String strM32066h = m32066h();
        String strM32064f = m32064f();
        if (strM32070l == null || strM32064f == null) {
            return null;
        }
        C7574x c7574x = new C7574x(strM32070l);
        C7574x c7574x2 = null;
        String strM32065g = m32065g();
        String strM32063e = m32063e();
        String strM32073o = m32073o();
        String strM32071m = m32071m();
        String strM32048u = m32048u(m32068j());
        String strM32069k = m32069k();
        if (strM32066h != null) {
            c7574x2 = new C7574x(strM32066h);
        }
        C7360c4 c7360c4 = new C7360c4(c7574x, strM32064f, strM32065g, strM32063e, strM32073o, strM32071m, strM32048u, strM32069k, c7574x2, m32048u(m32067i()));
        c7360c4.m31909c(m32072n());
        return c7360c4;
    }

    /* JADX INFO: renamed from: a */
    public void m32060a(Double d10) {
        this.f29061c = d10;
    }

    /* JADX INFO: renamed from: b */
    public void m32061b() {
        this.f29064f = false;
    }

    /* JADX INFO: renamed from: d */
    public String m32062d(String str) {
        if (str == null) {
            return null;
        }
        return (String) this.f29059a.get(str);
    }

    /* JADX INFO: renamed from: e */
    public String m32063e() {
        return m32062d("sentry-environment");
    }

    /* JADX INFO: renamed from: f */
    public String m32064f() {
        return m32062d("sentry-public_key");
    }

    /* JADX INFO: renamed from: g */
    public String m32065g() {
        return m32062d("sentry-release");
    }

    /* JADX INFO: renamed from: h */
    public String m32066h() {
        return m32062d("sentry-replay_id");
    }

    /* JADX INFO: renamed from: i */
    public Double m32067i() {
        return this.f29062d;
    }

    /* JADX INFO: renamed from: j */
    public Double m32068j() {
        return this.f29061c;
    }

    /* JADX INFO: renamed from: k */
    public String m32069k() {
        return m32062d("sentry-sampled");
    }

    /* JADX INFO: renamed from: l */
    public String m32070l() {
        return m32062d("sentry-trace_id");
    }

    /* JADX INFO: renamed from: m */
    public String m32071m() {
        return m32062d("sentry-transaction");
    }

    /* JADX INFO: renamed from: n */
    public Map m32072n() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f29060b.m33360a();
        try {
            for (Map.Entry entry : this.f29059a.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (!b.f29067a.contains(str) && str2 != null) {
                    concurrentHashMap.put(str.replaceFirst("sentry-", ""), str2);
                }
            }
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return concurrentHashMap;
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: o */
    public String m32073o() {
        return m32062d("sentry-user_id");
    }

    /* JADX INFO: renamed from: q */
    public boolean m32074q() {
        return this.f29064f;
    }

    /* JADX INFO: renamed from: r */
    public boolean m32075r() {
        return this.f29065g;
    }

    /* JADX INFO: renamed from: w */
    public void m32076w(String str, String str2) {
        if (this.f29064f) {
            if (str2 == null) {
                this.f29059a.remove(str);
            } else {
                this.f29059a.put(str, str2);
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public void m32077x(String str) {
        m32076w("sentry-environment", str);
    }

    /* JADX INFO: renamed from: y */
    public void m32078y(String str) {
        m32076w("sentry-public_key", str);
    }

    /* JADX INFO: renamed from: z */
    public void m32079z(String str) {
        m32076w("sentry-release", str);
    }

    public C7404d(ConcurrentHashMap concurrentHashMap, Double d10, Double d11, String str, boolean z10, boolean z11, ILogger iLogger) {
        this.f29060b = new C7678a();
        this.f29059a = concurrentHashMap;
        this.f29061c = d10;
        this.f29062d = d11;
        this.f29066h = iLogger;
        this.f29063e = str;
        this.f29064f = z10;
        this.f29065g = z11;
    }
}
