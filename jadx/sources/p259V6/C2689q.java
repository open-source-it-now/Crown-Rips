package p259V6;

import expo.modules.kotlin.views.C6321t;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p190P9.AbstractC1958P;
import p190P9.AbstractC1972W0;
import p190P9.C1954N;
import p190P9.C1995f0;
import p190P9.InterfaceC1956O;
import p345c7.EnumC4082e;
import p408h7.AbstractC6740c;
import p462l8.AbstractC8202g;
import p623y8.InterfaceC9409a;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: V6.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2689q implements Iterable, InterfaceC9409a {

    /* JADX INFO: renamed from: a */
    private final WeakReference f9499a;

    /* JADX INFO: renamed from: b */
    private final Map f9500b;

    /* JADX INFO: renamed from: c */
    private final List f9501c;

    /* JADX INFO: renamed from: d */
    private boolean f9502d;

    /* JADX INFO: renamed from: V6.q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final EnumC4082e f9503a;

        /* JADX INFO: renamed from: b */
        private final Object f9504b;

        /* JADX INFO: renamed from: c */
        private final Object f9505c;

        public a(EnumC4082e eventName, Object obj, Object obj2) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            this.f9503a = eventName;
            this.f9504b = obj;
            this.f9505c = obj2;
        }

        /* JADX INFO: renamed from: a */
        public final void m10438a(C2688p moduleHolder) {
            Object obj;
            Intrinsics.checkNotNullParameter(moduleHolder, "moduleHolder");
            Object obj2 = this.f9504b;
            if (obj2 != null && (obj = this.f9505c) != null) {
                moduleHolder.m10417m(this.f9503a, obj2, obj);
            } else if (obj2 != null) {
                moduleHolder.m10416l(this.f9503a, obj2);
            } else {
                moduleHolder.m10415k(this.f9503a);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f9503a == aVar.f9503a && Intrinsics.m34617b(this.f9504b, aVar.f9504b) && Intrinsics.m34617b(this.f9505c, aVar.f9505c);
        }

        public int hashCode() {
            int iHashCode = this.f9503a.hashCode() * 31;
            Object obj = this.f9504b;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f9505c;
            return iHashCode2 + (obj2 != null ? obj2.hashCode() : 0);
        }

        public String toString() {
            return "PostponedEvent(eventName=" + this.f9503a + ", sender=" + this.f9504b + ", payload=" + this.f9505c + ")";
        }
    }

    /* JADX INFO: renamed from: V6.q$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b implements Function0 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C2688p f9506a;

        b(C2688p c2688p) {
            this.f9506a = c2688p;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1956O invoke() {
            return AbstractC1958P.m7654a(C1995f0.m7738a().plus(AbstractC1972W0.m7680b(null, 1, null)).plus(new C1954N(this.f9506a.m10413h())));
        }
    }

    public C2689q(WeakReference appContextHolder) {
        Intrinsics.checkNotNullParameter(appContextHolder, "appContextHolder");
        this.f9499a = appContextHolder;
        this.f9500b = new LinkedHashMap();
        this.f9501c = new ArrayList();
    }

    /* JADX INFO: renamed from: d */
    private final boolean m10420d(EnumC4082e enumC4082e, Object obj, Object obj2) {
        synchronized (this) {
            if (this.f9502d) {
                return false;
            }
            this.f9501c.add(new a(enumC4082e, obj, obj2));
            return true;
        }
    }

    /* JADX INFO: renamed from: e */
    static /* synthetic */ boolean m10421e(C2689q c2689q, EnumC4082e enumC4082e, Object obj, Object obj2, int i10, Object obj3) {
        if ((i10 & 2) != 0) {
            obj = null;
        }
        if ((i10 & 4) != 0) {
            obj2 = null;
        }
        return c2689q.m10420d(enumC4082e, obj, obj2);
    }

    /* JADX INFO: renamed from: g */
    private final void m10422g() {
        synchronized (this) {
            try {
                for (a aVar : this.f9501c) {
                    Iterator it = iterator();
                    while (it.hasNext()) {
                        aVar.m10438a((C2688p) it.next());
                    }
                }
                this.f9501c.clear();
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    private final void m10423w() {
        synchronized (this) {
            this.f9502d = true;
            Unit unit = Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m10424f() {
        this.f9500b.clear();
        AbstractC2678f.m10379a().m2550d("✅ ModuleRegistry was destroyed");
    }

    /* JADX INFO: renamed from: i */
    public final C2688p m10425i(AbstractC6740c module) {
        Object next;
        Intrinsics.checkNotNullParameter(module, "module");
        Iterator it = this.f9500b.values().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((C2688p) next).m10412g() != module);
        if (next instanceof C2688p) {
            return (C2688p) next;
        }
        return null;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f9500b.values().iterator();
    }

    /* JADX INFO: renamed from: k */
    public final C2688p m10426k(Class viewClass) {
        C2688p c2688p;
        Intrinsics.checkNotNullParameter(viewClass, "viewClass");
        Iterator it = this.f9500b.entrySet().iterator();
        do {
            c2688p = null;
            if (!it.hasNext()) {
                break;
            }
            C2688p c2688p2 = (C2688p) ((Map.Entry) it.next()).getValue();
            if (m10429n(c2688p2, viewClass) != null) {
                c2688p = c2688p2;
            }
        } while (c2688p == null);
        return c2688p;
    }

    /* JADX INFO: renamed from: l */
    public final C2688p m10427l(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return (C2688p) this.f9500b.get(name);
    }

    /* JADX INFO: renamed from: m */
    public final Map m10428m() {
        return this.f9500b;
    }

    /* JADX INFO: renamed from: n */
    public final C6321t m10429n(C2688p holder, Class viewClass) {
        Object next;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(viewClass, "viewClass");
        Iterator it = holder.m10410e().m29586h().values().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.m34617b(((C6321t) next).m27015k(), viewClass)) {
                return (C6321t) next;
            }
        }
        next = null;
        return (C6321t) next;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m10430q(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f9500b.containsKey(name);
    }

    /* JADX INFO: renamed from: r */
    public final void m10431r(EnumC4082e eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (m10421e(this, eventName, null, null, 6, null)) {
            return;
        }
        Iterator it = iterator();
        while (it.hasNext()) {
            ((C2688p) it.next()).m10415k(eventName);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m10432s(EnumC4082e eventName, Object obj) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (m10421e(this, eventName, obj, null, 4, null)) {
            return;
        }
        Iterator it = iterator();
        while (it.hasNext()) {
            ((C2688p) it.next()).m10416l(eventName, obj);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m10433t(EnumC4082e eventName, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (m10420d(eventName, obj, obj2)) {
            return;
        }
        Iterator it = iterator();
        while (it.hasNext()) {
            ((C2688p) it.next()).m10417m(eventName, obj, obj2);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m10434u() {
        Iterator it = iterator();
        while (it.hasNext()) {
            ((C2688p) it.next()).m10415k(EnumC4082e.MODULE_CREATE);
        }
        m10437z();
        m10423w();
        m10422g();
    }

    /* JADX INFO: renamed from: x */
    public final C2689q m10435x(InterfaceC2690r provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        for (Map.Entry entry : provider.getModulesMap().entrySet()) {
            Class cls = (Class) entry.getKey();
            String str = (String) entry.getValue();
            AbstractC6740c abstractC6740c = (AbstractC6740c) cls.getDeclaredConstructor(null).newInstance(null);
            Intrinsics.m34619d(abstractC6740c);
            m10436y(abstractC6740c, str);
        }
        return this;
    }

    /* JADX INFO: renamed from: y */
    public final void m10436y(AbstractC6740c module, String str) {
        Intrinsics.checkNotNullParameter(module, "module");
        AbstractC9476a.m40298b("[ExpoModulesCore] " + ("ModuleRegistry.register(" + module.getClass() + ")"));
        try {
            if (this.f9499a.get() == null) {
                throw new IllegalArgumentException("Cannot register a module to an invalid app context.");
            }
            module.m29578l(this.f9499a);
            C2688p c2688p = new C2688p(module, str);
            module.m29577k(AbstractC8202g.m35228a(new b(c2688p)));
            m10428m().put(c2688p.m10413h(), c2688p);
            Unit unit = Unit.f30640a;
            AbstractC9476a.m40300d();
        } catch (Throwable th) {
            AbstractC9476a.m40300d();
            throw th;
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m10437z() {
        Iterator it = iterator();
        while (it.hasNext()) {
            ((C2688p) it.next()).m10418n();
        }
    }
}
