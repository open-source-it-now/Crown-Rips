package p290Y1;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import p014B1.InterfaceC0123d;
import p098I1.AbstractC0922i;
import p098I1.AbstractC0924k;
import p098I1.C0919f;
import p098I1.InterfaceC0927n;
import p110J1.AbstractC1026a;
import p123K2.InterfaceC1208x;
import p146M1.AbstractC1460a;
import p195Q2.InterfaceC2065a;
import p207R2.InterfaceC2135e;
import p207R2.InterfaceC2143m;
import p218S1.InterfaceC2295c;
import p231T2.C2359c;
import p231T2.InterfaceC2361e;
import p278X1.InterfaceC2805a;
import p279X2.C2807b;
import p291Y2.C2918b;
import p302Z1.C3117a;
import p329b2.AbstractC3979a;
import p340c2.AbstractC4065a;
import p340c2.AbstractC4066b;
import p352d2.C6006a;
import p365e2.C6103a;
import p379f2.AbstractC6425a;
import p379f2.C6439o;
import p379f2.InterfaceC6427c;
import p379f2.InterfaceC6441q;
import p416i2.InterfaceC6833b;
import p579v2.C9224l;
import p579v2.InterfaceC9219g;

/* JADX INFO: renamed from: Y1.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2913e extends AbstractC4065a {

    /* JADX INFO: renamed from: M */
    private static final Class f10440M = C2913e.class;

    /* JADX INFO: renamed from: A */
    private final InterfaceC2065a f10441A;

    /* JADX INFO: renamed from: B */
    private final C0919f f10442B;

    /* JADX INFO: renamed from: C */
    private final InterfaceC1208x f10443C;

    /* JADX INFO: renamed from: D */
    private InterfaceC0123d f10444D;

    /* JADX INFO: renamed from: E */
    private InterfaceC0927n f10445E;

    /* JADX INFO: renamed from: F */
    private boolean f10446F;

    /* JADX INFO: renamed from: G */
    private C0919f f10447G;

    /* JADX INFO: renamed from: H */
    private C3117a f10448H;

    /* JADX INFO: renamed from: I */
    private Set f10449I;

    /* JADX INFO: renamed from: J */
    private C2807b f10450J;

    /* JADX INFO: renamed from: K */
    private C2807b[] f10451K;

    /* JADX INFO: renamed from: L */
    private C2807b f10452L;

    /* JADX INFO: renamed from: z */
    private final Resources f10453z;

    public C2913e(Resources resources, AbstractC3979a abstractC3979a, InterfaceC2065a interfaceC2065a, InterfaceC2065a interfaceC2065a2, Executor executor, InterfaceC1208x interfaceC1208x, C0919f c0919f) {
        super(abstractC3979a, executor, null, null);
        this.f10453z = resources;
        this.f10441A = new C2909a(resources, interfaceC2065a, interfaceC2065a2);
        this.f10442B = c0919f;
        this.f10443C = interfaceC1208x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k0 */
    public static C6439o m11394k0(Drawable drawable) {
        if (drawable == 0) {
            return null;
        }
        if (drawable instanceof C6439o) {
            return (C6439o) drawable;
        }
        if (drawable instanceof InterfaceC6427c) {
            return m11394k0(((InterfaceC6427c) drawable).mo27400s());
        }
        if (drawable instanceof AbstractC6425a) {
            AbstractC6425a abstractC6425a = (AbstractC6425a) drawable;
            int iM27397e = abstractC6425a.m27397e();
            for (int i10 = 0; i10 < iM27397e; i10++) {
                C6439o c6439oM11394k0 = m11394k0(abstractC6425a.m27395b(i10));
                if (c6439oM11394k0 != null) {
                    return c6439oM11394k0;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: q0 */
    private void m11395q0(InterfaceC0927n interfaceC0927n) {
        this.f10445E = interfaceC0927n;
        m11397u0(null);
    }

    /* JADX INFO: renamed from: t0 */
    private Drawable m11396t0(C0919f c0919f, InterfaceC2135e interfaceC2135e) {
        Drawable drawableMo7948a;
        if (c0919f == null) {
            return null;
        }
        Iterator<E> it = c0919f.iterator();
        while (it.hasNext()) {
            InterfaceC2065a interfaceC2065a = (InterfaceC2065a) it.next();
            if (interfaceC2065a.mo7949b(interfaceC2135e) && (drawableMo7948a = interfaceC2065a.mo7948a(interfaceC2135e)) != null) {
                return drawableMo7948a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: u0 */
    private void m11397u0(InterfaceC2135e interfaceC2135e) {
        if (this.f10446F) {
            if (m18419r() == null) {
                C6006a c6006a = new C6006a();
                m18413j(new C6103a(c6006a));
                m18402a0(c6006a);
            }
            if (m18419r() instanceof C6006a) {
                m11399B0(interfaceC2135e, (C6006a) m18419r());
            }
        }
    }

    /* JADX INFO: renamed from: A0 */
    public void m11398A0(boolean z10) {
        this.f10446F = z10;
    }

    /* JADX INFO: renamed from: B0 */
    protected void m11399B0(InterfaceC2135e interfaceC2135e, C6006a c6006a) {
        C6439o c6439oM11394k0;
        c6006a.m25531j(m18421v());
        InterfaceC6833b interfaceC6833bMo18408e = mo18408e();
        InterfaceC6441q interfaceC6441qM27454A = null;
        if (interfaceC6833bMo18408e != null && (c6439oM11394k0 = m11394k0(interfaceC6833bMo18408e.mo29084e())) != null) {
            interfaceC6441qM27454A = c6439oM11394k0.m27454A();
        }
        c6006a.m25534m(interfaceC6441qM27454A);
        String strM11409m0 = m11409m0();
        if (strM11409m0 != null) {
            c6006a.m25528b("cc", strM11409m0);
        }
        if (interfaceC2135e == null) {
            c6006a.m25530i();
        } else {
            c6006a.m25532k(interfaceC2135e.getWidth(), interfaceC2135e.getHeight());
            c6006a.m25533l(interfaceC2135e.mo8176y());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p340c2.AbstractC4065a
    /* JADX INFO: renamed from: P */
    protected void mo11402P(Drawable drawable) {
        if (drawable instanceof InterfaceC2805a) {
            ((InterfaceC2805a) drawable).mo10910a();
        }
    }

    @Override // p340c2.AbstractC4065a, p416i2.InterfaceC6832a
    /* JADX INFO: renamed from: f */
    public void mo11404f(InterfaceC6833b interfaceC6833b) {
        super.mo11404f(interfaceC6833b);
        m11397u0(null);
    }

    /* JADX INFO: renamed from: i0 */
    public synchronized void m11405i0(InterfaceC2361e interfaceC2361e) {
        try {
            if (this.f10449I == null) {
                this.f10449I = new HashSet();
            }
            this.f10449I.add(interfaceC2361e);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p340c2.AbstractC4065a
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public Drawable mo11407l(AbstractC1460a abstractC1460a) {
        try {
            if (C2918b.m11442d()) {
                C2918b.m11439a("PipelineDraweeController#createDrawable");
            }
            AbstractC0924k.m3504i(AbstractC1460a.m5391x0(abstractC1460a));
            InterfaceC2135e interfaceC2135e = (InterfaceC2135e) abstractC1460a.m5392B();
            m11397u0(interfaceC2135e);
            Drawable drawableM11396t0 = m11396t0(this.f10447G, interfaceC2135e);
            if (drawableM11396t0 != null) {
                if (C2918b.m11442d()) {
                    C2918b.m11440b();
                }
                return drawableM11396t0;
            }
            Drawable drawableM11396t1 = m11396t0(this.f10442B, interfaceC2135e);
            if (drawableM11396t1 != null) {
                if (C2918b.m11442d()) {
                    C2918b.m11440b();
                }
                return drawableM11396t1;
            }
            Drawable drawableMo7948a = this.f10441A.mo7948a(interfaceC2135e);
            if (drawableMo7948a != null) {
                if (C2918b.m11442d()) {
                    C2918b.m11440b();
                }
                return drawableMo7948a;
            }
            throw new UnsupportedOperationException("Unrecognized image class: " + interfaceC2135e);
        } catch (Throwable th) {
            if (C2918b.m11442d()) {
                C2918b.m11440b();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p340c2.AbstractC4065a
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public AbstractC1460a mo11410n() {
        InterfaceC0123d interfaceC0123d;
        if (C2918b.m11442d()) {
            C2918b.m11439a("PipelineDraweeController#getCachedImage");
        }
        try {
            InterfaceC1208x interfaceC1208x = this.f10443C;
            if (interfaceC1208x != null && (interfaceC0123d = this.f10444D) != null) {
                AbstractC1460a abstractC1460a = interfaceC1208x.get(interfaceC0123d);
                if (abstractC1460a == null || ((InterfaceC2135e) abstractC1460a.m5392B()).mo8165K0().mo8219a()) {
                    return abstractC1460a;
                }
                abstractC1460a.close();
                return null;
            }
            return null;
        } finally {
            if (C2918b.m11442d()) {
                C2918b.m11440b();
            }
        }
    }

    /* JADX INFO: renamed from: m0 */
    protected String m11409m0() {
        Object objM18416o = m18416o();
        if (objM18416o == null) {
            return null;
        }
        return objM18416o.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p340c2.AbstractC4065a
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public int mo11419x(AbstractC1460a abstractC1460a) {
        if (abstractC1460a != null) {
            return abstractC1460a.m5393F();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p340c2.AbstractC4065a
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public InterfaceC2143m mo11421y(AbstractC1460a abstractC1460a) {
        AbstractC0924k.m3504i(AbstractC1460a.m5391x0(abstractC1460a));
        return ((InterfaceC2135e) abstractC1460a.m5392B()).mo8166S0();
    }

    /* JADX INFO: renamed from: p0 */
    public synchronized InterfaceC2361e m11413p0() {
        Set set = this.f10449I;
        if (set == null) {
            return null;
        }
        return new C2359c(set);
    }

    /* JADX INFO: renamed from: r0 */
    public void m11414r0(InterfaceC0927n interfaceC0927n, String str, InterfaceC0123d interfaceC0123d, Object obj, C0919f c0919f) {
        if (C2918b.m11442d()) {
            C2918b.m11439a("PipelineDraweeController#initialize");
        }
        super.m18396D(str, obj);
        m11395q0(interfaceC0927n);
        this.f10444D = interfaceC0123d;
        m11424z0(c0919f);
        m11397u0(null);
        if (C2918b.m11442d()) {
            C2918b.m11440b();
        }
    }

    @Override // p340c2.AbstractC4065a
    /* JADX INFO: renamed from: s */
    protected InterfaceC2295c mo11415s() {
        if (C2918b.m11442d()) {
            C2918b.m11439a("PipelineDraweeController#getDataSource");
        }
        if (AbstractC1026a.m3969t(2)) {
            AbstractC1026a.m3971v(f10440M, "controller %x: getDataSource", Integer.valueOf(System.identityHashCode(this)));
        }
        InterfaceC2295c interfaceC2295c = (InterfaceC2295c) this.f10445E.get();
        if (C2918b.m11442d()) {
            C2918b.m11440b();
        }
        return interfaceC2295c;
    }

    /* JADX INFO: renamed from: s0 */
    protected synchronized void m11416s0(InterfaceC9219g interfaceC9219g, AbstractC4066b abstractC4066b) {
        try {
            C3117a c3117a = this.f10448H;
            if (c3117a != null) {
                c3117a.m12153f();
            }
            if (interfaceC9219g != null) {
                if (this.f10448H == null) {
                    this.f10448H = new C3117a(AwakeTimeSinceBootClock.get(), this);
                }
                this.f10448H.m12150c(interfaceC9219g);
                this.f10448H.m12154g(true);
            }
            this.f10450J = (C2807b) abstractC4066b.m18440l();
            this.f10451K = (C2807b[]) abstractC4066b.m18439k();
            this.f10452L = (C2807b) abstractC4066b.m18441m();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p340c2.AbstractC4065a
    public String toString() {
        return AbstractC0922i.m3490b(this).m3494b("super", super.toString()).m3494b("dataSourceSupplier", this.f10445E).toString();
    }

    @Override // p340c2.AbstractC4065a
    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public Map mo11400K(InterfaceC2143m interfaceC2143m) {
        if (interfaceC2143m == null) {
            return null;
        }
        return interfaceC2143m.getExtras();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p340c2.AbstractC4065a
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public void mo11401M(String str, AbstractC1460a abstractC1460a) {
        super.mo11401M(str, abstractC1460a);
        synchronized (this) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p340c2.AbstractC4065a
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public void mo11403R(AbstractC1460a abstractC1460a) {
        AbstractC1460a.m5390v(abstractC1460a);
    }

    /* JADX INFO: renamed from: y0 */
    public synchronized void m11422y0(InterfaceC2361e interfaceC2361e) {
        Set set = this.f10449I;
        if (set == null) {
            return;
        }
        set.remove(interfaceC2361e);
    }

    @Override // p340c2.AbstractC4065a
    /* JADX INFO: renamed from: z */
    protected Uri mo11423z() {
        return C9224l.m39632a(this.f10450J, this.f10452L, this.f10451K, C2807b.f10018A);
    }

    /* JADX INFO: renamed from: z0 */
    public void m11424z0(C0919f c0919f) {
        this.f10447G = c0919f;
    }
}
