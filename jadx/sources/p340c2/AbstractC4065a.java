package p340c2;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MotionEvent;
import java.util.Map;
import java.util.concurrent.Executor;
import p098I1.AbstractC0922i;
import p098I1.AbstractC0924k;
import p098I1.C0920g;
import p110J1.AbstractC1026a;
import p218S1.AbstractC2294b;
import p218S1.InterfaceC2295c;
import p291Y2.C2918b;
import p329b2.AbstractC3979a;
import p329b2.C3981c;
import p329b2.C3982d;
import p392g2.C6647a;
import p403h2.C6704a;
import p416i2.InterfaceC6832a;
import p416i2.InterfaceC6833b;
import p416i2.InterfaceC6834c;
import p567u2.C9115b;
import p579v2.C9216d;
import p579v2.InterfaceC9214b;

/* JADX INFO: renamed from: c2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4065a implements InterfaceC6832a, AbstractC3979a.a, C6704a.a {

    /* JADX INFO: renamed from: w */
    private static final Map f16704w = C0920g.m3486of("component_tag", "drawee");

    /* JADX INFO: renamed from: x */
    private static final Map f16705x = C0920g.m3487of("origin", "memory_bitmap", "origin_sub", "shortcut");

    /* JADX INFO: renamed from: y */
    private static final Class f16706y = AbstractC4065a.class;

    /* JADX INFO: renamed from: b */
    private final AbstractC3979a f16708b;

    /* JADX INFO: renamed from: c */
    private final Executor f16709c;

    /* JADX INFO: renamed from: d */
    private C3982d f16710d;

    /* JADX INFO: renamed from: e */
    private C6704a f16711e;

    /* JADX INFO: renamed from: f */
    protected InterfaceC4068d f16712f;

    /* JADX INFO: renamed from: h */
    private InterfaceC6834c f16714h;

    /* JADX INFO: renamed from: i */
    private Drawable f16715i;

    /* JADX INFO: renamed from: j */
    private String f16716j;

    /* JADX INFO: renamed from: k */
    private Object f16717k;

    /* JADX INFO: renamed from: l */
    private boolean f16718l;

    /* JADX INFO: renamed from: m */
    private boolean f16719m;

    /* JADX INFO: renamed from: n */
    private boolean f16720n;

    /* JADX INFO: renamed from: o */
    private boolean f16721o;

    /* JADX INFO: renamed from: p */
    private boolean f16722p;

    /* JADX INFO: renamed from: q */
    private String f16723q;

    /* JADX INFO: renamed from: r */
    private InterfaceC2295c f16724r;

    /* JADX INFO: renamed from: s */
    private Object f16725s;

    /* JADX INFO: renamed from: v */
    protected Drawable f16728v;

    /* JADX INFO: renamed from: a */
    private final C3981c f16707a = C3981c.m18186a();

    /* JADX INFO: renamed from: g */
    protected C9216d f16713g = new C9216d();

    /* JADX INFO: renamed from: t */
    private boolean f16726t = true;

    /* JADX INFO: renamed from: u */
    private boolean f16727u = false;

    /* JADX INFO: renamed from: c2.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC2294b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f16729a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f16730b;

        a(String str, boolean z10) {
            this.f16729a = str;
            this.f16730b = z10;
        }

        @Override // p218S1.AbstractC2294b, p218S1.InterfaceC2297e
        /* JADX INFO: renamed from: d */
        public void mo8976d(InterfaceC2295c interfaceC2295c) {
            boolean zMo8958a = interfaceC2295c.mo8958a();
            AbstractC4065a.this.m18383O(this.f16729a, interfaceC2295c, interfaceC2295c.mo8961d(), zMo8958a);
        }

        @Override // p218S1.AbstractC2294b
        /* JADX INFO: renamed from: e */
        public void mo8977e(InterfaceC2295c interfaceC2295c) {
            AbstractC4065a.this.m18381L(this.f16729a, interfaceC2295c, interfaceC2295c.mo8960c(), true);
        }

        @Override // p218S1.AbstractC2294b
        /* JADX INFO: renamed from: f */
        public void mo8978f(InterfaceC2295c interfaceC2295c) {
            boolean zMo8958a = interfaceC2295c.mo8958a();
            boolean zMo8963f = interfaceC2295c.mo8963f();
            float fMo8961d = interfaceC2295c.mo8961d();
            Object result = interfaceC2295c.getResult();
            if (result != null) {
                AbstractC4065a.this.m18382N(this.f16729a, interfaceC2295c, result, fMo8961d, zMo8958a, this.f16730b, zMo8963f);
            } else if (zMo8958a) {
                AbstractC4065a.this.m18381L(this.f16729a, interfaceC2295c, new NullPointerException(), true);
            }
        }
    }

    /* JADX INFO: renamed from: c2.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b extends C4070f {
        private b() {
        }

        /* JADX INFO: renamed from: e */
        public static b m18423e(InterfaceC4068d interfaceC4068d, InterfaceC4068d interfaceC4068d2) {
            if (C2918b.m11442d()) {
                C2918b.m11439a("AbstractDraweeController#createInternal");
            }
            b bVar = new b();
            bVar.m18462a(interfaceC4068d);
            bVar.m18462a(interfaceC4068d2);
            if (C2918b.m11442d()) {
                C2918b.m11440b();
            }
            return bVar;
        }
    }

    public AbstractC4065a(AbstractC3979a abstractC3979a, Executor executor, String str, Object obj) {
        this.f16708b = abstractC3979a;
        this.f16709c = executor;
        m18375C(str, obj);
    }

    /* JADX INFO: renamed from: B */
    private InterfaceC6834c m18374B() {
        InterfaceC6834c interfaceC6834c = this.f16714h;
        if (interfaceC6834c != null) {
            return interfaceC6834c;
        }
        throw new IllegalStateException("mSettableDraweeHierarchy is null; Caller context: " + this.f16717k);
    }

    /* JADX INFO: renamed from: C */
    private synchronized void m18375C(String str, Object obj) {
        AbstractC3979a abstractC3979a;
        try {
            if (C2918b.m11442d()) {
                C2918b.m11439a("AbstractDraweeController#init");
            }
            this.f16707a.m18187b(C3981c.a.ON_INIT_CONTROLLER);
            if (!this.f16726t && (abstractC3979a = this.f16708b) != null) {
                abstractC3979a.mo18179a(this);
            }
            this.f16718l = false;
            this.f16720n = false;
            m18384Q();
            this.f16722p = false;
            C3982d c3982d = this.f16710d;
            if (c3982d != null) {
                c3982d.m18188a();
            }
            C6704a c6704a = this.f16711e;
            if (c6704a != null) {
                c6704a.m29450a();
                this.f16711e.m29454f(this);
            }
            InterfaceC4068d interfaceC4068d = this.f16712f;
            if (interfaceC4068d instanceof b) {
                ((b) interfaceC4068d).m18463b();
            } else {
                this.f16712f = null;
            }
            InterfaceC6834c interfaceC6834c = this.f16714h;
            if (interfaceC6834c != null) {
                interfaceC6834c.reset();
                this.f16714h.mo29080a(null);
                this.f16714h = null;
            }
            this.f16715i = null;
            if (AbstractC1026a.m3969t(2)) {
                AbstractC1026a.m3973x(f16706y, "controller %x %s -> %s: initialize", Integer.valueOf(System.identityHashCode(this)), this.f16716j, str);
            }
            this.f16716j = str;
            this.f16717k = obj;
            if (C2918b.m11442d()) {
                C2918b.m11440b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: E */
    private boolean m18376E(String str, InterfaceC2295c interfaceC2295c) {
        if (interfaceC2295c == null && this.f16724r == null) {
            return true;
        }
        return str.equals(this.f16716j) && interfaceC2295c == this.f16724r && this.f16719m;
    }

    /* JADX INFO: renamed from: G */
    private void m18377G(String str, Throwable th) {
        if (AbstractC1026a.m3969t(2)) {
            AbstractC1026a.m3974y(f16706y, "controller %x %s: %s: failure: %s", Integer.valueOf(System.identityHashCode(this)), this.f16716j, str, th);
        }
    }

    /* JADX INFO: renamed from: H */
    private void m18378H(String str, Object obj) {
        if (AbstractC1026a.m3969t(2)) {
            AbstractC1026a.m3975z(f16706y, "controller %x %s: %s: image: %s %x", Integer.valueOf(System.identityHashCode(this)), this.f16716j, str, m18422w(obj), Integer.valueOf(mo11419x(obj)));
        }
    }

    /* JADX INFO: renamed from: I */
    private InterfaceC9214b.a m18379I(InterfaceC2295c interfaceC2295c, Object obj, Uri uri) {
        return m18380J(interfaceC2295c == null ? null : interfaceC2295c.getExtras(), mo11400K(obj), uri);
    }

    /* JADX INFO: renamed from: J */
    private InterfaceC9214b.a m18380J(Map map, Map map2, Uri uri) {
        String str;
        PointF pointFM29086l;
        InterfaceC6834c interfaceC6834c = this.f16714h;
        if (interfaceC6834c instanceof C6647a) {
            C6647a c6647a = (C6647a) interfaceC6834c;
            String strValueOf = String.valueOf(c6647a.m29087m());
            pointFM29086l = c6647a.m29086l();
            str = strValueOf;
        } else {
            str = null;
            pointFM29086l = null;
        }
        return C9115b.m39217a(f16704w, f16705x, map, null, m18394t(), str, pointFM29086l, map2, m18416o(), m18397F(), uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public void m18381L(String str, InterfaceC2295c interfaceC2295c, Throwable th, boolean z10) {
        Drawable drawable;
        if (C2918b.m11442d()) {
            C2918b.m11439a("AbstractDraweeController#onFailureInternal");
        }
        if (!m18376E(str, interfaceC2295c)) {
            m18377G("ignore_old_datasource @ onFailure", th);
            interfaceC2295c.close();
            if (C2918b.m11442d()) {
                C2918b.m11440b();
                return;
            }
            return;
        }
        this.f16707a.m18187b(z10 ? C3981c.a.ON_DATASOURCE_FAILURE : C3981c.a.ON_DATASOURCE_FAILURE_INT);
        if (z10) {
            m18377G("final_failed @ onFailure", th);
            this.f16724r = null;
            this.f16721o = true;
            InterfaceC6834c interfaceC6834c = this.f16714h;
            if (interfaceC6834c != null) {
                if (this.f16722p && (drawable = this.f16728v) != null) {
                    interfaceC6834c.mo29085f(drawable, 1.0f, true);
                } else if (m18391g0()) {
                    interfaceC6834c.mo29081b(th);
                } else {
                    interfaceC6834c.mo29082c(th);
                }
            }
            m18385T(th, interfaceC2295c);
        } else {
            m18377G("intermediate_failed @ onFailure", th);
            m18386U(th);
        }
        if (C2918b.m11442d()) {
            C2918b.m11440b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public void m18382N(String str, InterfaceC2295c interfaceC2295c, Object obj, float f10, boolean z10, boolean z11, boolean z12) {
        try {
            if (C2918b.m11442d()) {
                C2918b.m11439a("AbstractDraweeController#onNewResultInternal");
            }
            if (!m18376E(str, interfaceC2295c)) {
                m18378H("ignore_old_datasource @ onNewResult", obj);
                mo11403R(obj);
                interfaceC2295c.close();
                if (C2918b.m11442d()) {
                    C2918b.m11440b();
                    return;
                }
                return;
            }
            this.f16707a.m18187b(z10 ? C3981c.a.ON_DATASOURCE_RESULT : C3981c.a.ON_DATASOURCE_RESULT_INT);
            try {
                Drawable drawableMo11407l = mo11407l(obj);
                Object obj2 = this.f16725s;
                Drawable drawable = this.f16728v;
                this.f16725s = obj;
                this.f16728v = drawableMo11407l;
                try {
                    if (z10) {
                        m18378H("set_final_result @ onNewResult", obj);
                        this.f16724r = null;
                        m18374B().mo29085f(drawableMo11407l, 1.0f, z11);
                        m18389Y(str, obj, interfaceC2295c);
                    } else if (z12) {
                        m18378H("set_temporary_result @ onNewResult", obj);
                        m18374B().mo29085f(drawableMo11407l, 1.0f, z11);
                        m18389Y(str, obj, interfaceC2295c);
                    } else {
                        m18378H("set_intermediate_result @ onNewResult", obj);
                        m18374B().mo29085f(drawableMo11407l, f10, z11);
                        m18387V(str, obj);
                    }
                    if (drawable != null && drawable != drawableMo11407l) {
                        mo11402P(drawable);
                    }
                    if (obj2 != null && obj2 != obj) {
                        m18378H("release_previous_result @ onNewResult", obj2);
                        mo11403R(obj2);
                    }
                    if (C2918b.m11442d()) {
                        C2918b.m11440b();
                    }
                } catch (Throwable th) {
                    if (drawable != null && drawable != drawableMo11407l) {
                        mo11402P(drawable);
                    }
                    if (obj2 != null && obj2 != obj) {
                        m18378H("release_previous_result @ onNewResult", obj2);
                        mo11403R(obj2);
                    }
                    throw th;
                }
            } catch (Exception e10) {
                m18378H("drawable_failed @ onNewResult", obj);
                mo11403R(obj);
                m18381L(str, interfaceC2295c, e10, z10);
                if (C2918b.m11442d()) {
                    C2918b.m11440b();
                }
            }
        } catch (Throwable th2) {
            if (C2918b.m11442d()) {
                C2918b.m11440b();
            }
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public void m18383O(String str, InterfaceC2295c interfaceC2295c, float f10, boolean z10) {
        if (!m18376E(str, interfaceC2295c)) {
            m18377G("ignore_old_datasource @ onProgress", null);
            interfaceC2295c.close();
        } else {
            if (z10) {
                return;
            }
            this.f16714h.mo29083d(f10, false);
        }
    }

    /* JADX INFO: renamed from: Q */
    private void m18384Q() {
        Map extras;
        boolean z10 = this.f16719m;
        this.f16719m = false;
        this.f16721o = false;
        InterfaceC2295c interfaceC2295c = this.f16724r;
        Map map = null;
        if (interfaceC2295c != null) {
            extras = interfaceC2295c.getExtras();
            this.f16724r.close();
            this.f16724r = null;
        } else {
            extras = null;
        }
        Drawable drawable = this.f16728v;
        if (drawable != null) {
            mo11402P(drawable);
        }
        if (this.f16723q != null) {
            this.f16723q = null;
        }
        this.f16728v = null;
        Object obj = this.f16725s;
        if (obj != null) {
            Map mapMo11400K = mo11400K(mo11421y(obj));
            m18378H("release", this.f16725s);
            mo11403R(this.f16725s);
            this.f16725s = null;
            map = mapMo11400K;
        }
        if (z10) {
            m18388W(extras, map);
        }
    }

    /* JADX INFO: renamed from: T */
    private void m18385T(Throwable th, InterfaceC2295c interfaceC2295c) {
        InterfaceC9214b.a aVarM18379I = m18379I(interfaceC2295c, null, null);
        m18417p().mo18457i(this.f16716j, th);
        m18418q().mo12471p(this.f16716j, th, aVarM18379I);
    }

    /* JADX INFO: renamed from: U */
    private void m18386U(Throwable th) {
        m18417p().mo18460q(this.f16716j, th);
        m18418q().mo39582i(this.f16716j);
    }

    /* JADX INFO: renamed from: V */
    private void m18387V(String str, Object obj) {
        Object objMo11421y = mo11421y(obj);
        m18417p().mo18456c(str, objMo11421y);
        m18418q().mo12466c(str, objMo11421y);
    }

    /* JADX INFO: renamed from: W */
    private void m18388W(Map map, Map map2) {
        m18417p().mo18458k(this.f16716j);
        m18418q().mo12470o(this.f16716j, m18380J(map, map2, null));
    }

    /* JADX INFO: renamed from: Y */
    private void m18389Y(String str, Object obj, InterfaceC2295c interfaceC2295c) {
        Object objMo11421y = mo11421y(obj);
        m18417p().mo18453f(str, objMo11421y, m18415m());
        m18418q().mo12469j(str, objMo11421y, m18379I(interfaceC2295c, objMo11421y, null));
    }

    /* JADX INFO: renamed from: g0 */
    private boolean m18391g0() {
        C3982d c3982d;
        return this.f16721o && (c3982d = this.f16710d) != null && c3982d.m18192e();
    }

    /* JADX INFO: renamed from: t */
    private Rect m18394t() {
        InterfaceC6834c interfaceC6834c = this.f16714h;
        if (interfaceC6834c == null) {
            return null;
        }
        return interfaceC6834c.getBounds();
    }

    /* JADX INFO: renamed from: A */
    protected C3982d m18395A() {
        if (this.f16710d == null) {
            this.f16710d = new C3982d();
        }
        return this.f16710d;
    }

    /* JADX INFO: renamed from: D */
    protected void m18396D(String str, Object obj) {
        m18375C(str, obj);
        this.f16726t = false;
        this.f16727u = false;
    }

    /* JADX INFO: renamed from: F */
    protected boolean m18397F() {
        return this.f16727u;
    }

    /* JADX INFO: renamed from: K */
    public abstract Map mo11400K(Object obj);

    /* JADX INFO: renamed from: P */
    protected abstract void mo11402P(Drawable drawable);

    /* JADX INFO: renamed from: R */
    protected abstract void mo11403R(Object obj);

    /* JADX INFO: renamed from: S */
    public void m18398S(InterfaceC9214b interfaceC9214b) {
        this.f16713g.m39583A(interfaceC9214b);
    }

    /* JADX INFO: renamed from: X */
    protected void m18399X(InterfaceC2295c interfaceC2295c, Object obj) {
        m18417p().mo18459p(this.f16716j, this.f16717k);
        m18418q().mo12468h(this.f16716j, this.f16717k, m18379I(interfaceC2295c, obj, mo11423z()));
    }

    /* JADX INFO: renamed from: Z */
    public void m18400Z(String str) {
        this.f16723q = str;
    }

    @Override // p403h2.C6704a.a
    /* JADX INFO: renamed from: a */
    public boolean mo18401a() {
        if (AbstractC1026a.m3969t(2)) {
            AbstractC1026a.m3972w(f16706y, "controller %x %s: onClick", Integer.valueOf(System.identityHashCode(this)), this.f16716j);
        }
        if (!m18391g0()) {
            return false;
        }
        this.f16710d.m18189b();
        this.f16714h.reset();
        m18412h0();
        return true;
    }

    /* JADX INFO: renamed from: a0 */
    protected void m18402a0(Drawable drawable) {
        this.f16715i = drawable;
        InterfaceC6834c interfaceC6834c = this.f16714h;
        if (interfaceC6834c != null) {
            interfaceC6834c.mo29080a(drawable);
        }
    }

    @Override // p416i2.InterfaceC6832a
    /* JADX INFO: renamed from: c */
    public boolean mo18404c(MotionEvent motionEvent) {
        if (AbstractC1026a.m3969t(2)) {
            AbstractC1026a.m3973x(f16706y, "controller %x %s: onTouchEvent %s", Integer.valueOf(System.identityHashCode(this)), this.f16716j, motionEvent);
        }
        C6704a c6704a = this.f16711e;
        if (c6704a == null) {
            return false;
        }
        if (!c6704a.m29451b() && !m18410f0()) {
            return false;
        }
        this.f16711e.m29452d(motionEvent);
        return true;
    }

    /* JADX INFO: renamed from: c0 */
    protected void m18405c0(C6704a c6704a) {
        this.f16711e = c6704a;
        if (c6704a != null) {
            c6704a.m29454f(this);
        }
    }

    @Override // p416i2.InterfaceC6832a
    /* JADX INFO: renamed from: d */
    public void mo18406d() {
        if (C2918b.m11442d()) {
            C2918b.m11439a("AbstractDraweeController#onDetach");
        }
        if (AbstractC1026a.m3969t(2)) {
            AbstractC1026a.m3972w(f16706y, "controller %x %s: onDetach", Integer.valueOf(System.identityHashCode(this)), this.f16716j);
        }
        this.f16707a.m18187b(C3981c.a.ON_DETACH_CONTROLLER);
        this.f16718l = false;
        this.f16708b.mo18180d(this);
        if (C2918b.m11442d()) {
            C2918b.m11440b();
        }
    }

    /* JADX INFO: renamed from: d0 */
    protected void m18407d0(boolean z10) {
        this.f16727u = z10;
    }

    @Override // p416i2.InterfaceC6832a
    /* JADX INFO: renamed from: e */
    public InterfaceC6833b mo18408e() {
        return this.f16714h;
    }

    /* JADX INFO: renamed from: e0 */
    protected void m18409e0(boolean z10) {
        this.f16722p = z10;
    }

    @Override // p416i2.InterfaceC6832a
    /* JADX INFO: renamed from: f */
    public void mo11404f(InterfaceC6833b interfaceC6833b) {
        if (AbstractC1026a.m3969t(2)) {
            AbstractC1026a.m3973x(f16706y, "controller %x %s: setHierarchy: %s", Integer.valueOf(System.identityHashCode(this)), this.f16716j, interfaceC6833b);
        }
        this.f16707a.m18187b(interfaceC6833b != null ? C3981c.a.ON_SET_HIERARCHY : C3981c.a.ON_CLEAR_HIERARCHY);
        if (this.f16719m) {
            this.f16708b.mo18179a(this);
            release();
        }
        InterfaceC6834c interfaceC6834c = this.f16714h;
        if (interfaceC6834c != null) {
            interfaceC6834c.mo29080a(null);
            this.f16714h = null;
        }
        if (interfaceC6833b != null) {
            AbstractC0924k.m3497b(Boolean.valueOf(interfaceC6833b instanceof InterfaceC6834c));
            InterfaceC6834c interfaceC6834c2 = (InterfaceC6834c) interfaceC6833b;
            this.f16714h = interfaceC6834c2;
            interfaceC6834c2.mo29080a(this.f16715i);
        }
    }

    /* JADX INFO: renamed from: f0 */
    protected boolean m18410f0() {
        return m18391g0();
    }

    @Override // p416i2.InterfaceC6832a
    /* JADX INFO: renamed from: g */
    public void mo18411g() {
        if (C2918b.m11442d()) {
            C2918b.m11439a("AbstractDraweeController#onAttach");
        }
        if (AbstractC1026a.m3969t(2)) {
            AbstractC1026a.m3973x(f16706y, "controller %x %s: onAttach: %s", Integer.valueOf(System.identityHashCode(this)), this.f16716j, this.f16719m ? "request already submitted" : "request needs submit");
        }
        this.f16707a.m18187b(C3981c.a.ON_ATTACH_CONTROLLER);
        AbstractC0924k.m3502g(this.f16714h);
        this.f16708b.mo18179a(this);
        this.f16718l = true;
        if (!this.f16719m) {
            m18412h0();
        }
        if (C2918b.m11442d()) {
            C2918b.m11440b();
        }
    }

    /* JADX INFO: renamed from: h0 */
    protected void m18412h0() {
        if (C2918b.m11442d()) {
            C2918b.m11439a("AbstractDraweeController#submitRequest");
        }
        Object objMo11410n = mo11410n();
        if (objMo11410n != null) {
            if (C2918b.m11442d()) {
                C2918b.m11439a("AbstractDraweeController#submitRequest->cache");
            }
            this.f16724r = null;
            this.f16719m = true;
            this.f16721o = false;
            this.f16707a.m18187b(C3981c.a.ON_SUBMIT_CACHE_HIT);
            m18399X(this.f16724r, mo11421y(objMo11410n));
            mo11401M(this.f16716j, objMo11410n);
            m18382N(this.f16716j, this.f16724r, objMo11410n, 1.0f, true, true, true);
            if (C2918b.m11442d()) {
                C2918b.m11440b();
            }
            if (C2918b.m11442d()) {
                C2918b.m11440b();
                return;
            }
            return;
        }
        this.f16707a.m18187b(C3981c.a.ON_DATASOURCE_SUBMIT);
        this.f16714h.mo29083d(0.0f, true);
        this.f16719m = true;
        this.f16721o = false;
        InterfaceC2295c interfaceC2295cMo11415s = mo11415s();
        this.f16724r = interfaceC2295cMo11415s;
        m18399X(interfaceC2295cMo11415s, null);
        if (AbstractC1026a.m3969t(2)) {
            AbstractC1026a.m3973x(f16706y, "controller %x %s: submitRequest: dataSource: %x", Integer.valueOf(System.identityHashCode(this)), this.f16716j, Integer.valueOf(System.identityHashCode(this.f16724r)));
        }
        this.f16724r.mo8962e(new a(this.f16716j, this.f16724r.mo8959b()), this.f16709c);
        if (C2918b.m11442d()) {
            C2918b.m11440b();
        }
    }

    /* JADX INFO: renamed from: j */
    public void m18413j(InterfaceC4068d interfaceC4068d) {
        AbstractC0924k.m3502g(interfaceC4068d);
        InterfaceC4068d interfaceC4068d2 = this.f16712f;
        if (interfaceC4068d2 instanceof b) {
            ((b) interfaceC4068d2).m18462a(interfaceC4068d);
        } else if (interfaceC4068d2 != null) {
            this.f16712f = b.m18423e(interfaceC4068d2, interfaceC4068d);
        } else {
            this.f16712f = interfaceC4068d;
        }
    }

    /* JADX INFO: renamed from: k */
    public void m18414k(InterfaceC9214b interfaceC9214b) {
        this.f16713g.m39584v(interfaceC9214b);
    }

    /* JADX INFO: renamed from: l */
    protected abstract Drawable mo11407l(Object obj);

    /* JADX INFO: renamed from: m */
    public Animatable m18415m() {
        Object obj = this.f16728v;
        if (obj instanceof Animatable) {
            return (Animatable) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    protected abstract Object mo11410n();

    /* JADX INFO: renamed from: o */
    public Object m18416o() {
        return this.f16717k;
    }

    /* JADX INFO: renamed from: p */
    protected InterfaceC4068d m18417p() {
        InterfaceC4068d interfaceC4068d = this.f16712f;
        return interfaceC4068d == null ? C4067c.m18455a() : interfaceC4068d;
    }

    /* JADX INFO: renamed from: q */
    protected InterfaceC9214b m18418q() {
        return this.f16713g;
    }

    /* JADX INFO: renamed from: r */
    protected Drawable m18419r() {
        return this.f16715i;
    }

    @Override // p329b2.AbstractC3979a.a
    public void release() {
        this.f16707a.m18187b(C3981c.a.ON_RELEASE_CONTROLLER);
        C3982d c3982d = this.f16710d;
        if (c3982d != null) {
            c3982d.m18190c();
        }
        C6704a c6704a = this.f16711e;
        if (c6704a != null) {
            c6704a.m29453e();
        }
        InterfaceC6834c interfaceC6834c = this.f16714h;
        if (interfaceC6834c != null) {
            interfaceC6834c.reset();
        }
        m18384Q();
    }

    /* JADX INFO: renamed from: s */
    protected abstract InterfaceC2295c mo11415s();

    public String toString() {
        return AbstractC0922i.m3490b(this).m3495c("isAttached", this.f16718l).m3495c("isRequestSubmitted", this.f16719m).m3495c("hasFetchFailed", this.f16721o).m3493a("fetchedImage", mo11419x(this.f16725s)).m3494b("events", this.f16707a.toString()).toString();
    }

    /* JADX INFO: renamed from: u */
    protected C6704a m18420u() {
        return this.f16711e;
    }

    /* JADX INFO: renamed from: v */
    public String m18421v() {
        return this.f16716j;
    }

    /* JADX INFO: renamed from: w */
    protected String m18422w(Object obj) {
        return obj != null ? obj.getClass().getSimpleName() : "<null>";
    }

    /* JADX INFO: renamed from: x */
    protected abstract int mo11419x(Object obj);

    /* JADX INFO: renamed from: y */
    protected abstract Object mo11421y(Object obj);

    /* JADX INFO: renamed from: z */
    protected abstract Uri mo11423z();

    /* JADX INFO: renamed from: M */
    protected void mo11401M(String str, Object obj) {
    }

    /* JADX INFO: renamed from: b0 */
    public void m18403b0(InterfaceC4069e interfaceC4069e) {
    }
}
