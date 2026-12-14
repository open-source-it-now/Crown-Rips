package p246U5;

import android.util.Base64;
import com.optimove.android.optimobile.DeferredDeepLinkHandlerInterface;
import com.optimove.android.optimobile.UrlBuilder;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p258V5.C2662g;
import p383f6.EnumC6480a;
import p407h6.C6736a;

/* JADX INFO: renamed from: U5.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2507f {

    /* JADX INFO: renamed from: w */
    public static final int f8837w = AbstractC2509h.f8893a;

    /* JADX INFO: renamed from: a */
    private String f8838a;

    /* JADX INFO: renamed from: b */
    private String f8839b;

    /* JADX INFO: renamed from: c */
    private String f8840c;

    /* JADX INFO: renamed from: d */
    private String f8841d;

    /* JADX INFO: renamed from: e */
    private String f8842e;

    /* JADX INFO: renamed from: f */
    private int f8843f;

    /* JADX INFO: renamed from: g */
    private Integer f8844g;

    /* JADX INFO: renamed from: h */
    private int f8845h;

    /* JADX INFO: renamed from: i */
    private d f8846i;

    /* JADX INFO: renamed from: j */
    private e f8847j;

    /* JADX INFO: renamed from: k */
    private JSONObject f8848k;

    /* JADX INFO: renamed from: l */
    private JSONObject f8849l;

    /* JADX INFO: renamed from: m */
    private Map f8850m;

    /* JADX INFO: renamed from: n */
    private URL f8851n;

    /* JADX INFO: renamed from: o */
    private DeferredDeepLinkHandlerInterface f8852o;

    /* JADX INFO: renamed from: p */
    private EnumC6480a f8853p;

    /* JADX INFO: renamed from: q */
    private c f8854q;

    /* JADX INFO: renamed from: r */
    private boolean f8855r;

    /* JADX INFO: renamed from: s */
    private C6736a f8856s;

    /* JADX INFO: renamed from: t */
    private C2662g f8857t;

    /* JADX INFO: renamed from: u */
    private boolean f8858u;

    /* JADX INFO: renamed from: v */
    private Integer f8859v;

    /* JADX INFO: renamed from: U5.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private String f8860a;

        /* JADX INFO: renamed from: b */
        private String f8861b;

        /* JADX INFO: renamed from: c */
        private String f8862c;

        /* JADX INFO: renamed from: d */
        private String f8863d;

        /* JADX INFO: renamed from: e */
        private String f8864e;

        /* JADX INFO: renamed from: f */
        private final c f8865f;

        /* JADX INFO: renamed from: m */
        private JSONObject f8872m;

        /* JADX INFO: renamed from: n */
        private JSONObject f8873n;

        /* JADX INFO: renamed from: o */
        private Map f8874o;

        /* JADX INFO: renamed from: p */
        private Map f8875p;

        /* JADX INFO: renamed from: q */
        private URL f8876q;

        /* JADX INFO: renamed from: r */
        private DeferredDeepLinkHandlerInterface f8877r;

        /* JADX INFO: renamed from: s */
        private EnumC6480a f8878s;

        /* JADX INFO: renamed from: t */
        private Integer f8879t;

        /* JADX INFO: renamed from: h */
        private int f8867h = C2507f.f8837w;

        /* JADX INFO: renamed from: i */
        private Integer f8868i = null;

        /* JADX INFO: renamed from: j */
        private int f8869j = 23;

        /* JADX INFO: renamed from: k */
        private d f8870k = null;

        /* JADX INFO: renamed from: l */
        private e f8871l = null;

        /* JADX INFO: renamed from: g */
        private final boolean f8866g = false;

        public b(String str, String str2) {
            this.f8861b = str;
            this.f8862c = str2;
            if (str == null && str2 == null) {
                throw new IllegalArgumentException("Should provide at least optimove or optimobile credentials");
            }
            c cVar = new c();
            this.f8865f = cVar;
            if (str != null) {
                cVar.m9753d();
            }
            if (str2 != null) {
                cVar.m9752c();
            }
        }

        /* JADX INFO: renamed from: a */
        public C2507f m9742a() {
            C2507f c2507f = new C2507f();
            c2507f.m9686V(this.f8865f);
            c2507f.m9685T(this.f8866g);
            if (this.f8866g) {
                c2507f.m9699e0(this.f8860a);
                c2507f.m9682P(this.f8874o);
            } else {
                c2507f.m9727R(this.f8861b, this.f8862c);
            }
            String str = this.f8863d;
            if (str != null) {
                c2507f.m9729d0(str);
            }
            String str2 = this.f8864e;
            if (str2 != null) {
                c2507f.m9728U(str2);
            }
            Map map = this.f8875p;
            if (map != null) {
                c2507f.m9682P(map);
            }
            c2507f.m9692a0(this.f8867h);
            c2507f.m9690Z(this.f8868i);
            c2507f.m9705h0(this.f8869j);
            c2507f.m9701f0(this.f8872m);
            c2507f.m9703g0(this.f8873n);
            c2507f.m9687W(this.f8870k);
            c2507f.m9688X(this.f8871l);
            c2507f.m9683Q(this.f8876q);
            c2507f.m9684S(this.f8877r);
            c2507f.m9689Y(this.f8878s);
            c2507f.f8858u = this.f8879t != null;
            c2507f.f8859v = this.f8879t;
            return c2507f;
        }

        /* JADX INFO: renamed from: b */
        public b m9743b(DeferredDeepLinkHandlerInterface deferredDeepLinkHandlerInterface) {
            this.f8877r = deferredDeepLinkHandlerInterface;
            this.f8876q = null;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m9744c(String str) {
            this.f8864e = str;
            this.f8865f.m9751b();
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m9745d(d dVar) {
            return m9746e(dVar, e.AUTOMATIC);
        }

        /* JADX INFO: renamed from: e */
        public b m9746e(d dVar, e eVar) {
            this.f8870k = dVar;
            this.f8871l = eVar;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m9747f(int i10) {
            this.f8867h = i10;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m9748g(JSONObject jSONObject) {
            this.f8872m = jSONObject;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public b m9749h(JSONObject jSONObject) {
            this.f8873n = jSONObject;
            return this;
        }
    }

    /* JADX INFO: renamed from: U5.f$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c {

        /* JADX INFO: renamed from: a */
        Set f8880a = new HashSet();

        /* JADX INFO: renamed from: U5.f$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private enum a {
            OPTIMOVE,
            OPTIMOBILE,
            PREFERENCE_CENTER,
            EMBEDDED_MESSAGING
        }

        /* JADX INFO: renamed from: a */
        boolean m9750a(a aVar) {
            return this.f8880a.contains(aVar);
        }

        /* JADX INFO: renamed from: b */
        public c m9751b() {
            this.f8880a.add(a.EMBEDDED_MESSAGING);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public c m9752c() {
            this.f8880a.add(a.OPTIMOBILE);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public c m9753d() {
            this.f8880a.add(a.OPTIMOVE);
            return this;
        }
    }

    /* JADX INFO: renamed from: U5.f$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum d {
        AUTO_ENROLL,
        EXPLICIT_BY_USER
    }

    /* JADX INFO: renamed from: U5.f$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum e {
        AUTOMATIC,
        PAUSED
    }

    /* JADX INFO: renamed from: I */
    private boolean m9680I() {
        boolean z10 = (this.f8841d == null || this.f8842e == null) ? false : true;
        boolean z11 = (this.f8839b == null || this.f8840c == null) ? false : true;
        boolean z12 = this.f8856s != null;
        boolean z13 = this.f8857t != null;
        if (!z10 && this.f8854q.m9750a(c.a.OPTIMOVE)) {
            return false;
        }
        if (!z11 && this.f8854q.m9750a(c.a.OPTIMOBILE)) {
            return false;
        }
        if (z12 || !this.f8854q.m9750a(c.a.PREFERENCE_CENTER)) {
            return z13 || !m9722J();
        }
        return false;
    }

    /* JADX INFO: renamed from: O */
    private JSONArray m9681O(String str) {
        return new JSONArray(new String(Base64.decode(str, 0), StandardCharsets.UTF_8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public void m9682P(Map map) {
        this.f8850m = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public void m9683Q(URL url) {
        this.f8851n = url;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public void m9684S(DeferredDeepLinkHandlerInterface deferredDeepLinkHandlerInterface) {
        this.f8852o = deferredDeepLinkHandlerInterface;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public void m9685T(boolean z10) {
        this.f8855r = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public void m9686V(c cVar) {
        this.f8854q = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public void m9687W(d dVar) {
        this.f8846i = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public void m9688X(e eVar) {
        this.f8847j = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public void m9689Y(EnumC6480a enumC6480a) {
        this.f8853p = enumC6480a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public void m9690Z(Integer num) {
        this.f8844g = num;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public void m9692a0(int i10) {
        this.f8843f = i10;
    }

    /* JADX INFO: renamed from: b0 */
    private void m9694b0(String str) {
        if (str == null) {
            return;
        }
        if (!this.f8854q.m9750a(c.a.OPTIMOBILE)) {
            throw new IllegalArgumentException("Cannot set credentials for optimobile as it is not in the desired feature set");
        }
        try {
            JSONArray jSONArrayM9681O = m9681O(str);
            String string = jSONArrayM9681O.getString(1);
            this.f8838a = string;
            this.f8839b = jSONArrayM9681O.getString(2);
            this.f8840c = jSONArrayM9681O.getString(3);
            this.f8850m = UrlBuilder.defaultMapping(string);
        } catch (IllegalArgumentException | NullPointerException | JSONException unused) {
            throw new IllegalArgumentException("Optimobile credentials are not correct");
        }
    }

    /* JADX INFO: renamed from: c0 */
    private void m9696c0(String str) {
        if (str == null) {
            return;
        }
        if (!this.f8854q.m9750a(c.a.OPTIMOVE)) {
            throw new IllegalArgumentException("Cannot set credentials for optimove as it is not in the desired feature set");
        }
        try {
            JSONArray jSONArrayM9681O = m9681O(str);
            this.f8841d = jSONArrayM9681O.getString(1);
            this.f8842e = jSONArrayM9681O.getString(2);
        } catch (IllegalArgumentException | NullPointerException | JSONException unused) {
            throw new IllegalArgumentException("Optimove credentials are not correct");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public void m9699e0(String str) {
        this.f8838a = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public void m9701f0(JSONObject jSONObject) {
        this.f8848k = jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public void m9703g0(JSONObject jSONObject) {
        this.f8849l = jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public void m9705h0(int i10) {
        this.f8845h = i10;
    }

    /* JADX INFO: renamed from: A */
    public int m9714A() {
        return this.f8843f;
    }

    /* JADX INFO: renamed from: B */
    public String m9715B() {
        return this.f8841d;
    }

    /* JADX INFO: renamed from: C */
    public int m9716C() {
        return this.f8859v.intValue();
    }

    /* JADX INFO: renamed from: D */
    public String m9717D() {
        return this.f8838a;
    }

    /* JADX INFO: renamed from: E */
    public JSONObject m9718E() {
        return this.f8848k;
    }

    /* JADX INFO: renamed from: F */
    public JSONObject m9719F() {
        return this.f8849l;
    }

    /* JADX INFO: renamed from: G */
    public String m9720G() {
        return this.f8840c;
    }

    /* JADX INFO: renamed from: H */
    public int m9721H() {
        return this.f8845h;
    }

    /* JADX INFO: renamed from: J */
    public boolean m9722J() {
        return this.f8854q.m9750a(c.a.EMBEDDED_MESSAGING);
    }

    /* JADX INFO: renamed from: K */
    public boolean m9723K() {
        return this.f8854q.m9750a(c.a.OPTIMOBILE);
    }

    /* JADX INFO: renamed from: L */
    public boolean m9724L() {
        return this.f8854q.m9750a(c.a.OPTIMOVE);
    }

    /* JADX INFO: renamed from: M */
    public boolean m9725M() {
        return this.f8858u;
    }

    /* JADX INFO: renamed from: N */
    public boolean m9726N() {
        return this.f8854q.m9750a(c.a.PREFERENCE_CENTER);
    }

    /* JADX INFO: renamed from: R */
    void m9727R(String str, String str2) {
        if (str == null && str2 == null) {
            throw new IllegalArgumentException("Should provide at least optimove or optimobile credentials");
        }
        if (m9680I()) {
            throw new IllegalStateException("OptimoveConfig: credentials are already set");
        }
        m9696c0(str);
        m9694b0(str2);
    }

    /* JADX INFO: renamed from: U */
    void m9728U(String str) {
        if (!m9722J()) {
            throw new IllegalArgumentException("Cannot set configuration for embedded messaging as it is not in the desired feature set");
        }
        try {
            JSONArray jSONArrayM9681O = m9681O(str);
            this.f8857t = new C2662g(jSONArrayM9681O.getString(0), jSONArrayM9681O.getInt(1), jSONArrayM9681O.getString(2));
        } catch (JSONException unused) {
            throw new IllegalArgumentException("Embedded Messaging Config is not correct");
        }
    }

    /* JADX INFO: renamed from: d0 */
    void m9729d0(String str) {
        if (!m9726N()) {
            throw new IllegalArgumentException("Cannot set credentials for preference center as it is not in the desired feature set");
        }
        try {
            JSONArray jSONArrayM9681O = m9681O(str);
            this.f8856s = new C6736a(jSONArrayM9681O.getString(1), jSONArrayM9681O.getInt(2), jSONArrayM9681O.getString(3));
        } catch (JSONException unused) {
            throw new IllegalArgumentException("Preference center credentials are not correct");
        }
    }

    /* JADX INFO: renamed from: i0 */
    public boolean m9730i0() {
        return this.f8855r;
    }

    /* JADX INFO: renamed from: j0 */
    public boolean m9731j0() {
        return this.f8855r && this.f8854q.m9750a(c.a.OPTIMOBILE);
    }

    /* JADX INFO: renamed from: q */
    public String m9732q() {
        return this.f8839b;
    }

    /* JADX INFO: renamed from: r */
    public Map m9733r() {
        return this.f8850m;
    }

    /* JADX INFO: renamed from: s */
    public String m9734s() {
        return this.f8842e;
    }

    /* JADX INFO: renamed from: t */
    public EnumC6480a m9735t() {
        return this.f8853p;
    }

    /* JADX INFO: renamed from: u */
    public URL m9736u() {
        return this.f8851n;
    }

    /* JADX INFO: renamed from: v */
    public DeferredDeepLinkHandlerInterface m9737v() {
        return this.f8852o;
    }

    /* JADX INFO: renamed from: w */
    public C2662g m9738w() {
        return this.f8857t;
    }

    /* JADX INFO: renamed from: x */
    public d m9739x() {
        return this.f8846i;
    }

    /* JADX INFO: renamed from: y */
    public e m9740y() {
        return this.f8847j;
    }

    /* JADX INFO: renamed from: z */
    public Integer m9741z() {
        return this.f8844g;
    }

    private C2507f() {
    }
}
