package androidx.lifecycle;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p453l.C8140c;
import p464m.C8243a;
import p464m.C8244b;

/* JADX INFO: renamed from: androidx.lifecycle.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3754o extends AbstractC3745f {

    /* JADX INFO: renamed from: j */
    public static final a f14940j = new a(null);

    /* JADX INFO: renamed from: b */
    private final boolean f14941b;

    /* JADX INFO: renamed from: c */
    private C8243a f14942c;

    /* JADX INFO: renamed from: d */
    private AbstractC3745f.b f14943d;

    /* JADX INFO: renamed from: e */
    private final WeakReference f14944e;

    /* JADX INFO: renamed from: f */
    private int f14945f;

    /* JADX INFO: renamed from: g */
    private boolean f14946g;

    /* JADX INFO: renamed from: h */
    private boolean f14947h;

    /* JADX INFO: renamed from: i */
    private ArrayList f14948i;

    /* JADX INFO: renamed from: androidx.lifecycle.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC3745f.b m16286a(AbstractC3745f.b state1, AbstractC3745f.b bVar) {
            Intrinsics.checkNotNullParameter(state1, "state1");
            return (bVar == null || bVar.compareTo(state1) >= 0) ? state1 : bVar;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.o$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private AbstractC3745f.b f14949a;

        /* JADX INFO: renamed from: b */
        private InterfaceC3748i f14950b;

        public b(InterfaceC3751l interfaceC3751l, AbstractC3745f.b initialState) {
            Intrinsics.checkNotNullParameter(initialState, "initialState");
            Intrinsics.m34619d(interfaceC3751l);
            this.f14950b = C3756q.m16294f(interfaceC3751l);
            this.f14949a = initialState;
        }

        /* JADX INFO: renamed from: a */
        public final void m16287a(InterfaceC3752m interfaceC3752m, AbstractC3745f.a event) {
            Intrinsics.checkNotNullParameter(event, "event");
            AbstractC3745f.b bVarM16265c = event.m16265c();
            this.f14949a = C3754o.f14940j.m16286a(this.f14949a, bVarM16265c);
            InterfaceC3748i interfaceC3748i = this.f14950b;
            Intrinsics.m34619d(interfaceC3752m);
            interfaceC3748i.mo6378a(interfaceC3752m, event);
            this.f14949a = bVarM16265c;
        }

        /* JADX INFO: renamed from: b */
        public final AbstractC3745f.b m16288b() {
            return this.f14949a;
        }
    }

    private C3754o(InterfaceC3752m interfaceC3752m, boolean z10) {
        this.f14941b = z10;
        this.f14942c = new C8243a();
        this.f14943d = AbstractC3745f.b.INITIALIZED;
        this.f14948i = new ArrayList();
        this.f14944e = new WeakReference(interfaceC3752m);
    }

    /* JADX INFO: renamed from: e */
    private final void m16275e(InterfaceC3752m interfaceC3752m) {
        Iterator itDescendingIterator = this.f14942c.descendingIterator();
        Intrinsics.checkNotNullExpressionValue(itDescendingIterator, "observerMap.descendingIterator()");
        while (itDescendingIterator.hasNext() && !this.f14947h) {
            Map.Entry entry = (Map.Entry) itDescendingIterator.next();
            Intrinsics.checkNotNullExpressionValue(entry, "next()");
            InterfaceC3751l interfaceC3751l = (InterfaceC3751l) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.m16288b().compareTo(this.f14943d) > 0 && !this.f14947h && this.f14942c.contains(interfaceC3751l)) {
                AbstractC3745f.a aVarM16266a = AbstractC3745f.a.Companion.m16266a(bVar.m16288b());
                if (aVarM16266a == null) {
                    throw new IllegalStateException("no event down from " + bVar.m16288b());
                }
                m16282m(aVarM16266a.m16265c());
                bVar.m16287a(interfaceC3752m, aVarM16266a);
                m16281l();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private final AbstractC3745f.b m16276f(InterfaceC3751l interfaceC3751l) {
        b bVar;
        Map.Entry entryM35289k = this.f14942c.m35289k(interfaceC3751l);
        AbstractC3745f.b bVar2 = null;
        AbstractC3745f.b bVarM16288b = (entryM35289k == null || (bVar = (b) entryM35289k.getValue()) == null) ? null : bVar.m16288b();
        if (!this.f14948i.isEmpty()) {
            ArrayList arrayList = this.f14948i;
            bVar2 = (AbstractC3745f.b) arrayList.get(arrayList.size() - 1);
        }
        a aVar = f14940j;
        return aVar.m16286a(aVar.m16286a(this.f14943d, bVarM16288b), bVar2);
    }

    /* JADX INFO: renamed from: g */
    private final void m16277g(String str) {
        if (!this.f14941b || C8140c.m35077g().mo35079b()) {
            return;
        }
        throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
    }

    /* JADX INFO: renamed from: h */
    private final void m16278h(InterfaceC3752m interfaceC3752m) {
        C8244b.d dVarM35291d = this.f14942c.m35291d();
        Intrinsics.checkNotNullExpressionValue(dVarM35291d, "observerMap.iteratorWithAdditions()");
        while (dVarM35291d.hasNext() && !this.f14947h) {
            Map.Entry entry = (Map.Entry) dVarM35291d.next();
            InterfaceC3751l interfaceC3751l = (InterfaceC3751l) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.m16288b().compareTo(this.f14943d) < 0 && !this.f14947h && this.f14942c.contains(interfaceC3751l)) {
                m16282m(bVar.m16288b());
                AbstractC3745f.a aVarM16267b = AbstractC3745f.a.Companion.m16267b(bVar.m16288b());
                if (aVarM16267b == null) {
                    throw new IllegalStateException("no event up from " + bVar.m16288b());
                }
                bVar.m16287a(interfaceC3752m, aVarM16267b);
                m16281l();
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private final boolean m16279j() {
        if (this.f14942c.size() == 0) {
            return true;
        }
        Map.Entry entryM35290a = this.f14942c.m35290a();
        Intrinsics.m34619d(entryM35290a);
        AbstractC3745f.b bVarM16288b = ((b) entryM35290a.getValue()).m16288b();
        Map.Entry entryM35292e = this.f14942c.m35292e();
        Intrinsics.m34619d(entryM35292e);
        AbstractC3745f.b bVarM16288b2 = ((b) entryM35292e.getValue()).m16288b();
        return bVarM16288b == bVarM16288b2 && this.f14943d == bVarM16288b2;
    }

    /* JADX INFO: renamed from: k */
    private final void m16280k(AbstractC3745f.b bVar) {
        AbstractC3745f.b bVar2 = this.f14943d;
        if (bVar2 == bVar) {
            return;
        }
        if (bVar2 == AbstractC3745f.b.INITIALIZED && bVar == AbstractC3745f.b.DESTROYED) {
            throw new IllegalStateException(("no event down from " + this.f14943d + " in component " + this.f14944e.get()).toString());
        }
        this.f14943d = bVar;
        if (this.f14946g || this.f14945f != 0) {
            this.f14947h = true;
            return;
        }
        this.f14946g = true;
        m16283o();
        this.f14946g = false;
        if (this.f14943d == AbstractC3745f.b.DESTROYED) {
            this.f14942c = new C8243a();
        }
    }

    /* JADX INFO: renamed from: l */
    private final void m16281l() {
        ArrayList arrayList = this.f14948i;
        arrayList.remove(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: m */
    private final void m16282m(AbstractC3745f.b bVar) {
        this.f14948i.add(bVar);
    }

    /* JADX INFO: renamed from: o */
    private final void m16283o() {
        InterfaceC3752m interfaceC3752m = (InterfaceC3752m) this.f14944e.get();
        if (interfaceC3752m == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!m16279j()) {
            this.f14947h = false;
            AbstractC3745f.b bVar = this.f14943d;
            Map.Entry entryM35290a = this.f14942c.m35290a();
            Intrinsics.m34619d(entryM35290a);
            if (bVar.compareTo(((b) entryM35290a.getValue()).m16288b()) < 0) {
                m16275e(interfaceC3752m);
            }
            Map.Entry entryM35292e = this.f14942c.m35292e();
            if (!this.f14947h && entryM35292e != null && this.f14943d.compareTo(((b) entryM35292e.getValue()).m16288b()) > 0) {
                m16278h(interfaceC3752m);
            }
        }
        this.f14947h = false;
    }

    @Override // androidx.lifecycle.AbstractC3745f
    /* JADX INFO: renamed from: a */
    public void mo16258a(InterfaceC3751l observer) {
        InterfaceC3752m interfaceC3752m;
        Intrinsics.checkNotNullParameter(observer, "observer");
        m16277g("addObserver");
        AbstractC3745f.b bVar = this.f14943d;
        AbstractC3745f.b bVar2 = AbstractC3745f.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = AbstractC3745f.b.INITIALIZED;
        }
        b bVar3 = new b(observer, bVar2);
        if (((b) this.f14942c.mo35287g(observer, bVar3)) == null && (interfaceC3752m = (InterfaceC3752m) this.f14944e.get()) != null) {
            boolean z10 = this.f14945f != 0 || this.f14946g;
            AbstractC3745f.b bVarM16276f = m16276f(observer);
            this.f14945f++;
            while (bVar3.m16288b().compareTo(bVarM16276f) < 0 && this.f14942c.contains(observer)) {
                m16282m(bVar3.m16288b());
                AbstractC3745f.a aVarM16267b = AbstractC3745f.a.Companion.m16267b(bVar3.m16288b());
                if (aVarM16267b == null) {
                    throw new IllegalStateException("no event up from " + bVar3.m16288b());
                }
                bVar3.m16287a(interfaceC3752m, aVarM16267b);
                m16281l();
                bVarM16276f = m16276f(observer);
            }
            if (!z10) {
                m16283o();
            }
            this.f14945f--;
        }
    }

    @Override // androidx.lifecycle.AbstractC3745f
    /* JADX INFO: renamed from: b */
    public AbstractC3745f.b mo16259b() {
        return this.f14943d;
    }

    @Override // androidx.lifecycle.AbstractC3745f
    /* JADX INFO: renamed from: d */
    public void mo16261d(InterfaceC3751l observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        m16277g("removeObserver");
        this.f14942c.mo35288i(observer);
    }

    /* JADX INFO: renamed from: i */
    public void m16284i(AbstractC3745f.a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        m16277g("handleLifecycleEvent");
        m16280k(event.m16265c());
    }

    /* JADX INFO: renamed from: n */
    public void m16285n(AbstractC3745f.b state) {
        Intrinsics.checkNotNullParameter(state, "state");
        m16277g("setCurrentState");
        m16280k(state);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3754o(InterfaceC3752m provider) {
        this(provider, true);
        Intrinsics.checkNotNullParameter(provider, "provider");
    }
}
