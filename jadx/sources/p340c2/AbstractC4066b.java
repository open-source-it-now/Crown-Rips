package p340c2;

import android.content.Context;
import android.graphics.drawable.Animatable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import p098I1.AbstractC0922i;
import p098I1.AbstractC0924k;
import p098I1.InterfaceC0927n;
import p218S1.AbstractC2296d;
import p218S1.C2298f;
import p218S1.C2300h;
import p218S1.InterfaceC2295c;
import p291Y2.C2918b;
import p403h2.C6704a;
import p416i2.InterfaceC6832a;
import p579v2.InterfaceC9214b;

/* JADX INFO: renamed from: c2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4066b {

    /* JADX INFO: renamed from: q */
    private static final InterfaceC4068d f16732q = new a();

    /* JADX INFO: renamed from: r */
    private static final NullPointerException f16733r = new NullPointerException("No image request was specified!");

    /* JADX INFO: renamed from: s */
    private static final AtomicLong f16734s = new AtomicLong();

    /* JADX INFO: renamed from: a */
    private final Context f16735a;

    /* JADX INFO: renamed from: b */
    private final Set f16736b;

    /* JADX INFO: renamed from: c */
    private final Set f16737c;

    /* JADX INFO: renamed from: d */
    private Object f16738d;

    /* JADX INFO: renamed from: e */
    private Object f16739e;

    /* JADX INFO: renamed from: f */
    private Object f16740f;

    /* JADX INFO: renamed from: g */
    private Object[] f16741g;

    /* JADX INFO: renamed from: h */
    private boolean f16742h;

    /* JADX INFO: renamed from: i */
    private InterfaceC0927n f16743i;

    /* JADX INFO: renamed from: j */
    private InterfaceC4068d f16744j;

    /* JADX INFO: renamed from: k */
    private boolean f16745k;

    /* JADX INFO: renamed from: l */
    private boolean f16746l;

    /* JADX INFO: renamed from: m */
    private boolean f16747m;

    /* JADX INFO: renamed from: n */
    private boolean f16748n = false;

    /* JADX INFO: renamed from: o */
    private String f16749o;

    /* JADX INFO: renamed from: p */
    private InterfaceC6832a f16750p;

    /* JADX INFO: renamed from: c2.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends C4067c {
        a() {
        }

        @Override // p340c2.C4067c, p340c2.InterfaceC4068d
        /* JADX INFO: renamed from: f */
        public void mo18453f(String str, Object obj, Animatable animatable) {
            if (animatable != null) {
                animatable.start();
            }
        }
    }

    /* JADX INFO: renamed from: c2.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements InterfaceC0927n {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC6832a f16751a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f16752b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Object f16753c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Object f16754d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ c f16755e;

        b(InterfaceC6832a interfaceC6832a, String str, Object obj, Object obj2, c cVar) {
            this.f16751a = interfaceC6832a;
            this.f16752b = str;
            this.f16753c = obj;
            this.f16754d = obj2;
            this.f16755e = cVar;
        }

        @Override // p098I1.InterfaceC0927n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC2295c get() {
            return AbstractC4066b.this.mo11431g(this.f16751a, this.f16752b, this.f16753c, this.f16754d, this.f16755e);
        }

        public String toString() {
            return AbstractC0922i.m3490b(this).m3494b("request", this.f16753c.toString()).toString();
        }
    }

    /* JADX INFO: renamed from: c2.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum c {
        FULL_FETCH,
        DISK_CACHE,
        BITMAP_MEMORY_CACHE
    }

    protected AbstractC4066b(Context context, Set set, Set set2) {
        this.f16735a = context;
        this.f16736b = set;
        this.f16737c = set2;
        m18425q();
    }

    /* JADX INFO: renamed from: c */
    protected static String m18424c() {
        return String.valueOf(f16734s.getAndIncrement());
    }

    /* JADX INFO: renamed from: q */
    private void m18425q() {
        this.f16738d = null;
        this.f16739e = null;
        this.f16740f = null;
        this.f16741g = null;
        this.f16742h = true;
        this.f16744j = null;
        this.f16745k = false;
        this.f16746l = false;
        this.f16748n = false;
        this.f16750p = null;
        this.f16749o = null;
    }

    /* JADX INFO: renamed from: A */
    public AbstractC4066b m18426A(InterfaceC4068d interfaceC4068d) {
        this.f16744j = interfaceC4068d;
        return m18444p();
    }

    /* JADX INFO: renamed from: B */
    public AbstractC4066b m18427B(Object obj) {
        this.f16739e = obj;
        return m18444p();
    }

    /* JADX INFO: renamed from: C */
    public AbstractC4066b m18428C(Object obj) {
        this.f16740f = obj;
        return m18444p();
    }

    /* JADX INFO: renamed from: D */
    public AbstractC4066b m18429D(InterfaceC6832a interfaceC6832a) {
        this.f16750p = interfaceC6832a;
        return m18444p();
    }

    /* JADX INFO: renamed from: E */
    protected void m18430E() {
        boolean z10 = true;
        AbstractC0924k.m3505j(this.f16741g == null || this.f16739e == null, "Cannot specify both ImageRequest and FirstAvailableImageRequests!");
        if (this.f16743i != null && (this.f16741g != null || this.f16739e != null || this.f16740f != null)) {
            z10 = false;
        }
        AbstractC0924k.m3505j(z10, "Cannot specify DataSourceSupplier with other ImageRequests! Use one or the other.");
    }

    /* JADX INFO: renamed from: a */
    public AbstractC4065a m18431a() {
        Object obj;
        m18430E();
        if (this.f16739e == null && this.f16741g == null && (obj = this.f16740f) != null) {
            this.f16739e = obj;
            this.f16740f = null;
        }
        return m18432b();
    }

    /* JADX INFO: renamed from: b */
    protected AbstractC4065a m18432b() {
        if (C2918b.m11442d()) {
            C2918b.m11439a("AbstractDraweeControllerBuilder#buildController");
        }
        AbstractC4065a abstractC4065aMo11432v = mo11432v();
        abstractC4065aMo11432v.m18407d0(m18445r());
        abstractC4065aMo11432v.m18409e0(m18443o());
        abstractC4065aMo11432v.m18400Z(m18434e());
        m18435f();
        abstractC4065aMo11432v.m18403b0(null);
        m18448u(abstractC4065aMo11432v);
        m18446s(abstractC4065aMo11432v);
        if (C2918b.m11442d()) {
            C2918b.m11440b();
        }
        return abstractC4065aMo11432v;
    }

    /* JADX INFO: renamed from: d */
    public Object m18433d() {
        return this.f16738d;
    }

    /* JADX INFO: renamed from: e */
    public String m18434e() {
        return this.f16749o;
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC4069e m18435f() {
        return null;
    }

    /* JADX INFO: renamed from: g */
    protected abstract InterfaceC2295c mo11431g(InterfaceC6832a interfaceC6832a, String str, Object obj, Object obj2, c cVar);

    /* JADX INFO: renamed from: h */
    protected InterfaceC0927n m18436h(InterfaceC6832a interfaceC6832a, String str, Object obj) {
        return m18437i(interfaceC6832a, str, obj, c.FULL_FETCH);
    }

    /* JADX INFO: renamed from: i */
    protected InterfaceC0927n m18437i(InterfaceC6832a interfaceC6832a, String str, Object obj, c cVar) {
        return new b(interfaceC6832a, str, obj, m18433d(), cVar);
    }

    /* JADX INFO: renamed from: j */
    protected InterfaceC0927n m18438j(InterfaceC6832a interfaceC6832a, String str, Object[] objArr, boolean z10) {
        ArrayList arrayList = new ArrayList(objArr.length * 2);
        if (z10) {
            for (Object obj : objArr) {
                arrayList.add(m18437i(interfaceC6832a, str, obj, c.BITMAP_MEMORY_CACHE));
            }
        }
        for (Object obj2 : objArr) {
            arrayList.add(m18436h(interfaceC6832a, str, obj2));
        }
        return C2298f.m8983b(arrayList);
    }

    /* JADX INFO: renamed from: k */
    public Object[] m18439k() {
        return this.f16741g;
    }

    /* JADX INFO: renamed from: l */
    public Object m18440l() {
        return this.f16739e;
    }

    /* JADX INFO: renamed from: m */
    public Object m18441m() {
        return this.f16740f;
    }

    /* JADX INFO: renamed from: n */
    public InterfaceC6832a m18442n() {
        return this.f16750p;
    }

    /* JADX INFO: renamed from: o */
    public boolean m18443o() {
        return this.f16747m;
    }

    /* JADX INFO: renamed from: r */
    public boolean m18445r() {
        return this.f16748n;
    }

    /* JADX INFO: renamed from: s */
    protected void m18446s(AbstractC4065a abstractC4065a) {
        Set set = this.f16736b;
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                abstractC4065a.m18413j((InterfaceC4068d) it.next());
            }
        }
        Set set2 = this.f16737c;
        if (set2 != null) {
            Iterator it2 = set2.iterator();
            while (it2.hasNext()) {
                abstractC4065a.m18414k((InterfaceC9214b) it2.next());
            }
        }
        InterfaceC4068d interfaceC4068d = this.f16744j;
        if (interfaceC4068d != null) {
            abstractC4065a.m18413j(interfaceC4068d);
        }
        if (this.f16746l) {
            abstractC4065a.m18413j(f16732q);
        }
    }

    /* JADX INFO: renamed from: t */
    protected void m18447t(AbstractC4065a abstractC4065a) {
        if (abstractC4065a.m18420u() == null) {
            abstractC4065a.m18405c0(C6704a.m29449c(this.f16735a));
        }
    }

    /* JADX INFO: renamed from: u */
    protected void m18448u(AbstractC4065a abstractC4065a) {
        if (this.f16745k) {
            abstractC4065a.m18395A().m18191d(this.f16745k);
            m18447t(abstractC4065a);
        }
    }

    /* JADX INFO: renamed from: v */
    protected abstract AbstractC4065a mo11432v();

    /* JADX INFO: renamed from: w */
    protected InterfaceC0927n m18449w(InterfaceC6832a interfaceC6832a, String str) {
        InterfaceC0927n interfaceC0927nM18438j;
        InterfaceC0927n interfaceC0927n = this.f16743i;
        if (interfaceC0927n != null) {
            return interfaceC0927n;
        }
        Object obj = this.f16739e;
        if (obj != null) {
            interfaceC0927nM18438j = m18436h(interfaceC6832a, str, obj);
        } else {
            Object[] objArr = this.f16741g;
            interfaceC0927nM18438j = objArr != null ? m18438j(interfaceC6832a, str, objArr, this.f16742h) : null;
        }
        if (interfaceC0927nM18438j != null && this.f16740f != null) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(interfaceC0927nM18438j);
            arrayList.add(m18436h(interfaceC6832a, str, this.f16740f));
            interfaceC0927nM18438j = C2300h.m8998c(arrayList, false);
        }
        return interfaceC0927nM18438j == null ? AbstractC2296d.m8979a(f16733r) : interfaceC0927nM18438j;
    }

    /* JADX INFO: renamed from: x */
    public AbstractC4066b m18450x() {
        m18425q();
        return m18444p();
    }

    /* JADX INFO: renamed from: y */
    public AbstractC4066b m18451y(boolean z10) {
        this.f16746l = z10;
        return m18444p();
    }

    /* JADX INFO: renamed from: z */
    public AbstractC4066b m18452z(Object obj) {
        this.f16738d = obj;
        return m18444p();
    }

    /* JADX INFO: renamed from: p */
    protected final AbstractC4066b m18444p() {
        return this;
    }
}
