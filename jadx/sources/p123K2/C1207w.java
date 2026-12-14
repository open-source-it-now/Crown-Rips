package p123K2;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import p098I1.AbstractC0924k;
import p098I1.InterfaceC0925l;
import p098I1.InterfaceC0927n;
import p146M1.AbstractC1460a;
import p146M1.InterfaceC1467h;

/* JADX INFO: renamed from: K2.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1207w implements InterfaceC1198n, InterfaceC1208x {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1198n.b f3879a;

    /* JADX INFO: renamed from: b */
    final C1197m f3880b;

    /* JADX INFO: renamed from: c */
    final C1197m f3881c;

    /* JADX INFO: renamed from: e */
    private final InterfaceC1184D f3883e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC1208x.a f3884f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC0927n f3885g;

    /* JADX INFO: renamed from: h */
    protected C1209y f3886h;

    /* JADX INFO: renamed from: j */
    private final boolean f3888j;

    /* JADX INFO: renamed from: k */
    private final boolean f3889k;

    /* JADX INFO: renamed from: d */
    final Map f3882d = new WeakHashMap();

    /* JADX INFO: renamed from: i */
    private long f3887i = SystemClock.uptimeMillis();

    /* JADX INFO: renamed from: K2.w$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC1184D {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC1184D f3890a;

        a(InterfaceC1184D interfaceC1184D) {
            this.f3890a = interfaceC1184D;
        }

        @Override // p123K2.InterfaceC1184D
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int mo4434a(InterfaceC1198n.a aVar) {
            return C1207w.this.f3888j ? aVar.f3869g : this.f3890a.mo4434a(aVar.f3864b.m5392B());
        }
    }

    /* JADX INFO: renamed from: K2.w$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements InterfaceC1467h {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC1198n.a f3892a;

        b(InterfaceC1198n.a aVar) {
            this.f3892a = aVar;
        }

        @Override // p146M1.InterfaceC1467h
        /* JADX INFO: renamed from: a */
        public void mo4003a(Object obj) {
            C1207w.this.m4521z(this.f3892a);
        }
    }

    public C1207w(InterfaceC1184D interfaceC1184D, InterfaceC1208x.a aVar, InterfaceC0927n interfaceC0927n, InterfaceC1198n.b bVar, boolean z10, boolean z11) {
        this.f3883e = interfaceC1184D;
        this.f3880b = new C1197m(m4505B(interfaceC1184D));
        this.f3881c = new C1197m(m4505B(interfaceC1184D));
        this.f3884f = aVar;
        this.f3885g = interfaceC0927n;
        this.f3886h = (C1209y) AbstractC0924k.m3503h((C1209y) interfaceC0927n.get(), "mMemoryCacheParamsSupplier returned null");
        this.f3879a = bVar;
        this.f3888j = z10;
        this.f3889k = z11;
    }

    /* JADX INFO: renamed from: A */
    private synchronized ArrayList m4504A(int i10, int i11) {
        int iMax = Math.max(i10, 0);
        int iMax2 = Math.max(i11, 0);
        if (this.f3880b.m4469c() <= iMax && this.f3880b.m4472f() <= iMax2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (this.f3880b.m4469c() <= iMax && this.f3880b.m4472f() <= iMax2) {
                break;
            }
            Object objM4470d = this.f3880b.m4470d();
            if (objM4470d == null) {
                if (!this.f3889k) {
                    throw new IllegalStateException(String.format("key is null, but exclusiveEntries count: %d, size: %d", Integer.valueOf(this.f3880b.m4469c()), Integer.valueOf(this.f3880b.m4472f())));
                }
                this.f3880b.m4476k();
                break;
            }
            this.f3880b.m4474i(objM4470d);
            arrayList.add((InterfaceC1198n.a) this.f3881c.m4474i(objM4470d));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: B */
    private InterfaceC1184D m4505B(InterfaceC1184D interfaceC1184D) {
        return new a(interfaceC1184D);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021  */
    /* JADX INFO: renamed from: j */
    private synchronized boolean m4508j(int i10) {
        boolean z10;
        if (i10 <= this.f3886h.f3898e) {
            z10 = m4522l() <= this.f3886h.f3895b - 1 && m4523m() <= this.f3886h.f3894a - i10;
        }
        return z10;
    }

    /* JADX INFO: renamed from: k */
    private synchronized void m4509k(InterfaceC1198n.a aVar) {
        AbstractC0924k.m3502g(aVar);
        AbstractC0924k.m3504i(aVar.f3865c > 0);
        aVar.f3865c--;
    }

    /* JADX INFO: renamed from: n */
    private synchronized void m4510n(InterfaceC1198n.a aVar) {
        AbstractC0924k.m3502g(aVar);
        AbstractC0924k.m3504i(!aVar.f3866d);
        aVar.f3865c++;
    }

    /* JADX INFO: renamed from: o */
    private synchronized void m4511o(InterfaceC1198n.a aVar) {
        AbstractC0924k.m3502g(aVar);
        AbstractC0924k.m3504i(!aVar.f3866d);
        aVar.f3866d = true;
    }

    /* JADX INFO: renamed from: p */
    private synchronized void m4512p(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m4511o((InterfaceC1198n.a) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: q */
    private synchronized boolean m4513q(InterfaceC1198n.a aVar) {
        if (aVar.f3866d || aVar.f3865c != 0) {
            return false;
        }
        this.f3880b.m4473h(aVar.f3863a, aVar);
        return true;
    }

    /* JADX INFO: renamed from: r */
    private void m4514r(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AbstractC1460a.m5390v(m4520y((InterfaceC1198n.a) it.next()));
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private static void m4515t(InterfaceC1198n.a aVar) {
        InterfaceC1198n.b bVar;
        if (aVar == null || (bVar = aVar.f3867e) == null) {
            return;
        }
        bVar.mo3120a(aVar.f3863a, true);
    }

    /* JADX INFO: renamed from: u */
    private static void m4516u(InterfaceC1198n.a aVar) {
        InterfaceC1198n.b bVar;
        if (aVar == null || (bVar = aVar.f3867e) == null) {
            return;
        }
        bVar.mo3120a(aVar.f3863a, false);
    }

    /* JADX INFO: renamed from: v */
    private void m4517v(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m4516u((InterfaceC1198n.a) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: w */
    private synchronized void m4518w() {
        if (this.f3887i + this.f3886h.f3899f > SystemClock.uptimeMillis()) {
            return;
        }
        this.f3887i = SystemClock.uptimeMillis();
        this.f3886h = (C1209y) AbstractC0924k.m3503h((C1209y) this.f3885g.get(), "mMemoryCacheParamsSupplier returned null");
    }

    /* JADX INFO: renamed from: x */
    private synchronized AbstractC1460a m4519x(InterfaceC1198n.a aVar) {
        m4510n(aVar);
        return AbstractC1460a.m5385f1(aVar.f3864b.m5392B(), new b(aVar));
    }

    /* JADX INFO: renamed from: y */
    private synchronized AbstractC1460a m4520y(InterfaceC1198n.a aVar) {
        AbstractC0924k.m3502g(aVar);
        return (aVar.f3866d && aVar.f3865c == 0) ? aVar.f3864b : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public void m4521z(InterfaceC1198n.a aVar) {
        boolean zM4513q;
        AbstractC1460a abstractC1460aM4520y;
        AbstractC0924k.m3502g(aVar);
        synchronized (this) {
            m4509k(aVar);
            zM4513q = m4513q(aVar);
            abstractC1460aM4520y = m4520y(aVar);
        }
        AbstractC1460a.m5390v(abstractC1460aM4520y);
        if (!zM4513q) {
            aVar = null;
        }
        m4515t(aVar);
        m4518w();
        m4524s();
    }

    @Override // p123K2.InterfaceC1208x
    /* JADX INFO: renamed from: b */
    public void mo4496b(Object obj) {
        AbstractC0924k.m3502g(obj);
        synchronized (this) {
            try {
                InterfaceC1198n.a aVar = (InterfaceC1198n.a) this.f3880b.m4474i(obj);
                if (aVar != null) {
                    this.f3880b.m4473h(obj, aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p123K2.InterfaceC1208x
    /* JADX INFO: renamed from: c */
    public synchronized boolean mo4497c(InterfaceC0925l interfaceC0925l) {
        return !this.f3881c.m4471e(interfaceC0925l).isEmpty();
    }

    @Override // p123K2.InterfaceC1208x
    public synchronized boolean contains(Object obj) {
        return this.f3881c.m4467a(obj);
    }

    @Override // p123K2.InterfaceC1198n
    /* JADX INFO: renamed from: d */
    public AbstractC1460a mo4477d(Object obj) {
        InterfaceC1198n.a aVar;
        boolean z10;
        AbstractC1460a abstractC1460a;
        AbstractC0924k.m3502g(obj);
        synchronized (this) {
            try {
                aVar = (InterfaceC1198n.a) this.f3880b.m4474i(obj);
                z10 = false;
                if (aVar != null) {
                    InterfaceC1198n.a aVar2 = (InterfaceC1198n.a) this.f3881c.m4474i(obj);
                    AbstractC0924k.m3502g(aVar2);
                    AbstractC0924k.m3504i(aVar2.f3865c == 0);
                    abstractC1460a = aVar2.f3864b;
                    z10 = true;
                } else {
                    abstractC1460a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            m4516u(aVar);
        }
        return abstractC1460a;
    }

    @Override // p123K2.InterfaceC1208x
    /* JADX INFO: renamed from: e */
    public AbstractC1460a mo4498e(Object obj, AbstractC1460a abstractC1460a) {
        return mo4478f(obj, abstractC1460a, this.f3879a);
    }

    @Override // p123K2.InterfaceC1198n
    /* JADX INFO: renamed from: f */
    public AbstractC1460a mo4478f(Object obj, AbstractC1460a abstractC1460a, InterfaceC1198n.b bVar) {
        InterfaceC1198n.a aVar;
        AbstractC1460a abstractC1460aM4519x;
        AbstractC1460a abstractC1460aM4520y;
        AbstractC0924k.m3502g(obj);
        AbstractC0924k.m3502g(abstractC1460a);
        m4518w();
        synchronized (this) {
            try {
                aVar = (InterfaceC1198n.a) this.f3880b.m4474i(obj);
                InterfaceC1198n.a aVar2 = (InterfaceC1198n.a) this.f3881c.m4474i(obj);
                abstractC1460aM4519x = null;
                if (aVar2 != null) {
                    m4511o(aVar2);
                    abstractC1460aM4520y = m4520y(aVar2);
                } else {
                    abstractC1460aM4520y = null;
                }
                int iMo4434a = this.f3883e.mo4434a(abstractC1460a.m5392B());
                if (m4508j(iMo4434a)) {
                    InterfaceC1198n.a aVarM4479a = this.f3888j ? InterfaceC1198n.a.m4479a(obj, abstractC1460a, iMo4434a, bVar) : InterfaceC1198n.a.m4480b(obj, abstractC1460a, bVar);
                    this.f3881c.m4473h(obj, aVarM4479a);
                    abstractC1460aM4519x = m4519x(aVarM4479a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        AbstractC1460a.m5390v(abstractC1460aM4520y);
        m4516u(aVar);
        m4524s();
        return abstractC1460aM4519x;
    }

    @Override // p123K2.InterfaceC1208x
    /* JADX INFO: renamed from: g */
    public int mo4499g(InterfaceC0925l interfaceC0925l) {
        ArrayList arrayListM4475j;
        ArrayList arrayListM4475j2;
        synchronized (this) {
            arrayListM4475j = this.f3880b.m4475j(interfaceC0925l);
            arrayListM4475j2 = this.f3881c.m4475j(interfaceC0925l);
            m4512p(arrayListM4475j2);
        }
        m4514r(arrayListM4475j2);
        m4517v(arrayListM4475j);
        m4518w();
        m4524s();
        return arrayListM4475j2.size();
    }

    @Override // p123K2.InterfaceC1208x
    public AbstractC1460a get(Object obj) {
        InterfaceC1198n.a aVar;
        AbstractC1460a abstractC1460aM4519x;
        AbstractC0924k.m3502g(obj);
        synchronized (this) {
            try {
                aVar = (InterfaceC1198n.a) this.f3880b.m4474i(obj);
                InterfaceC1198n.a aVar2 = (InterfaceC1198n.a) this.f3881c.m4468b(obj);
                abstractC1460aM4519x = aVar2 != null ? m4519x(aVar2) : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        m4516u(aVar);
        m4518w();
        m4524s();
        return abstractC1460aM4519x;
    }

    /* JADX INFO: renamed from: l */
    public synchronized int m4522l() {
        return this.f3881c.m4469c() - this.f3880b.m4469c();
    }

    /* JADX INFO: renamed from: m */
    public synchronized int m4523m() {
        return this.f3881c.m4472f() - this.f3880b.m4472f();
    }

    /* JADX INFO: renamed from: s */
    public void m4524s() {
        ArrayList arrayListM4504A;
        synchronized (this) {
            C1209y c1209y = this.f3886h;
            int iMin = Math.min(c1209y.f3897d, c1209y.f3895b - m4522l());
            C1209y c1209y2 = this.f3886h;
            arrayListM4504A = m4504A(iMin, Math.min(c1209y2.f3896c, c1209y2.f3894a - m4523m()));
            m4512p(arrayListM4504A);
        }
        m4514r(arrayListM4504A);
        m4517v(arrayListM4504A);
    }
}
