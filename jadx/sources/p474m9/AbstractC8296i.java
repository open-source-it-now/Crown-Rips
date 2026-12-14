package p474m9;

import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: m9.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8296i extends AbstractC8288a implements Serializable {

    /* JADX INFO: renamed from: m9.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f31410a;

        static {
            int[] iArr = new int[AbstractC8312y.c.values().length];
            f31410a = iArr;
            try {
                iArr[AbstractC8312y.c.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31410a[AbstractC8312y.c.ENUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: m9.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class b extends AbstractC8288a.a {

        /* JADX INFO: renamed from: a */
        private AbstractC8291d f31411a = AbstractC8291d.f31375a;

        protected b() {
        }

        /* JADX INFO: renamed from: j */
        public final AbstractC8291d m35701j() {
            return this.f31411a;
        }

        /* JADX INFO: renamed from: k */
        public abstract b mo27694k(AbstractC8296i abstractC8296i);

        /* JADX INFO: renamed from: l */
        public final b m35702l(AbstractC8291d abstractC8291d) {
            this.f31411a = abstractC8291d;
            return this;
        }
    }

    /* JADX INFO: renamed from: m9.i$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class c extends b implements InterfaceC8304q {

        /* JADX INFO: renamed from: b */
        private C8295h f31412b = C8295h.m35666g();

        /* JADX INFO: renamed from: c */
        private boolean f31413c;

        protected c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public C8295h m35704n() {
            this.f31412b.m35685q();
            this.f31413c = false;
            return this.f31412b;
        }

        /* JADX INFO: renamed from: o */
        private void m35705o() {
            if (this.f31413c) {
                return;
            }
            this.f31412b = this.f31412b.clone();
            this.f31413c = true;
        }

        /* JADX INFO: renamed from: p */
        protected final void m35706p(d dVar) {
            m35705o();
            this.f31412b.m35686r(dVar.f31414b);
        }
    }

    /* JADX INFO: renamed from: m9.i$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class e implements C8295h.b {

        /* JADX INFO: renamed from: a */
        final AbstractC8297j.b f31419a;

        /* JADX INFO: renamed from: b */
        final int f31420b;

        /* JADX INFO: renamed from: c */
        final AbstractC8312y.b f31421c;

        /* JADX INFO: renamed from: d */
        final boolean f31422d;

        /* JADX INFO: renamed from: e */
        final boolean f31423e;

        e(AbstractC8297j.b bVar, int i10, AbstractC8312y.b bVar2, boolean z10, boolean z11) {
            this.f31419a = bVar;
            this.f31420b = i10;
            this.f31421c = bVar2;
            this.f31422d = z10;
            this.f31423e = z11;
        }

        @Override // p474m9.C8295h.b
        /* JADX INFO: renamed from: A */
        public boolean mo35688A() {
            return this.f31423e;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(e eVar) {
            return this.f31420b - eVar.f31420b;
        }

        /* JADX INFO: renamed from: b */
        public AbstractC8297j.b m35718b() {
            return this.f31419a;
        }

        @Override // p474m9.C8295h.b
        /* JADX INFO: renamed from: g */
        public boolean mo35689g() {
            return this.f31422d;
        }

        @Override // p474m9.C8295h.b
        public int getNumber() {
            return this.f31420b;
        }

        @Override // p474m9.C8295h.b
        /* JADX INFO: renamed from: i */
        public AbstractC8312y.b mo35690i() {
            return this.f31421c;
        }

        @Override // p474m9.C8295h.b
        /* JADX INFO: renamed from: k1 */
        public InterfaceC8303p.a mo35691k1(InterfaceC8303p.a aVar, InterfaceC8303p interfaceC8303p) {
            return ((b) aVar).mo27694k((AbstractC8296i) interfaceC8303p);
        }

        @Override // p474m9.C8295h.b
        /* JADX INFO: renamed from: v1 */
        public AbstractC8312y.c mo35692v1() {
            return this.f31421c.m35812a();
        }
    }

    /* JADX INFO: renamed from: m9.i$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class f {

        /* JADX INFO: renamed from: a */
        final InterfaceC8303p f31424a;

        /* JADX INFO: renamed from: b */
        final Object f31425b;

        /* JADX INFO: renamed from: c */
        final InterfaceC8303p f31426c;

        /* JADX INFO: renamed from: d */
        final e f31427d;

        /* JADX INFO: renamed from: e */
        final Class f31428e;

        /* JADX INFO: renamed from: f */
        final Method f31429f;

        f(InterfaceC8303p interfaceC8303p, Object obj, InterfaceC8303p interfaceC8303p2, e eVar, Class cls) {
            if (interfaceC8303p == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (eVar.mo35690i() == AbstractC8312y.b.f31492s && interfaceC8303p2 == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f31424a = interfaceC8303p;
            this.f31425b = obj;
            this.f31426c = interfaceC8303p2;
            this.f31427d = eVar;
            this.f31428e = cls;
            if (AbstractC8297j.a.class.isAssignableFrom(cls)) {
                this.f31429f = AbstractC8296i.m35694k(cls, "valueOf", Integer.TYPE);
            } else {
                this.f31429f = null;
            }
        }

        /* JADX INFO: renamed from: a */
        Object m35719a(Object obj) {
            if (!this.f31427d.mo35689g()) {
                return m35723e(obj);
            }
            if (this.f31427d.mo35692v1() != AbstractC8312y.c.ENUM) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(m35723e(it.next()));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: b */
        public InterfaceC8303p m35720b() {
            return this.f31424a;
        }

        /* JADX INFO: renamed from: c */
        public InterfaceC8303p m35721c() {
            return this.f31426c;
        }

        /* JADX INFO: renamed from: d */
        public int m35722d() {
            return this.f31427d.getNumber();
        }

        /* JADX INFO: renamed from: e */
        Object m35723e(Object obj) {
            return this.f31427d.mo35692v1() == AbstractC8312y.c.ENUM ? AbstractC8296i.m35695l(this.f31429f, null, (Integer) obj) : obj;
        }

        /* JADX INFO: renamed from: f */
        Object m35724f(Object obj) {
            return this.f31427d.mo35692v1() == AbstractC8312y.c.ENUM ? Integer.valueOf(((AbstractC8297j.a) obj).getNumber()) : obj;
        }
    }

    protected AbstractC8296i() {
    }

    /* JADX INFO: renamed from: k */
    static Method m35694k(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e10) {
            String name = cls.getName();
            String strValueOf = String.valueOf(str);
            StringBuilder sb2 = new StringBuilder(name.length() + 45 + strValueOf.length());
            sb2.append("Generated message class \"");
            sb2.append(name);
            sb2.append("\" missing method \"");
            sb2.append(strValueOf);
            sb2.append("\".");
            throw new RuntimeException(sb2.toString(), e10);
        }
    }

    /* JADX INFO: renamed from: l */
    static Object m35695l(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* JADX INFO: renamed from: n */
    public static f m35696n(InterfaceC8303p interfaceC8303p, InterfaceC8303p interfaceC8303p2, AbstractC8297j.b bVar, int i10, AbstractC8312y.b bVar2, boolean z10, Class cls) {
        return new f(interfaceC8303p, Collections.EMPTY_LIST, interfaceC8303p2, new e(bVar, i10, bVar2, true, z10), cls);
    }

    /* JADX INFO: renamed from: o */
    public static f m35697o(InterfaceC8303p interfaceC8303p, Object obj, InterfaceC8303p interfaceC8303p2, AbstractC8297j.b bVar, int i10, AbstractC8312y.b bVar2, Class cls) {
        return new f(interfaceC8303p, obj, interfaceC8303p2, new e(bVar, i10, bVar2, false, false), cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:4:0x0010  */
    /* JADX INFO: renamed from: r */
    public static boolean m35698r(C8295h c8295h, InterfaceC8303p interfaceC8303p, C8292e c8292e, C8293f c8293f, C8294g c8294g, int i10) throws C8298k {
        boolean z10;
        boolean z11;
        Object objBuild;
        InterfaceC8303p interfaceC8303p2;
        int iM35810b = AbstractC8312y.m35810b(i10);
        f fVarM35661b = c8294g.m35661b(interfaceC8303p, AbstractC8312y.m35809a(i10));
        if (fVarM35661b == null) {
            z11 = true;
            z10 = false;
        } else if (iM35810b == C8295h.m35667l(fVarM35661b.f31427d.mo35690i(), false)) {
            z11 = false;
            z10 = false;
        } else {
            e eVar = fVarM35661b.f31427d;
            if (eVar.f31422d && eVar.f31421c.mo35814c() && iM35810b == C8295h.m35667l(fVarM35661b.f31427d.mo35690i(), true)) {
                z10 = true;
                z11 = false;
            } else {
                z11 = true;
                z10 = false;
            }
        }
        if (z11) {
            return c8292e.m35557O(i10, c8293f);
        }
        if (z10) {
            int iM35564i = c8292e.m35564i(c8292e.m35580z());
            if (fVarM35661b.f31427d.mo35690i() == AbstractC8312y.b.f31495v) {
                while (c8292e.m35561e() > 0) {
                    AbstractC8297j.a aVarMo27766a = fVarM35661b.f31427d.m35718b().mo27766a(c8292e.m35568m());
                    if (aVarMo27766a == null) {
                        return true;
                    }
                    c8295h.m35676a(fVarM35661b.f31427d, fVarM35661b.m35724f(aVarMo27766a));
                }
            } else {
                while (c8292e.m35561e() > 0) {
                    c8295h.m35676a(fVarM35661b.f31427d, C8295h.m35671u(c8292e, fVarM35661b.f31427d.mo35690i(), false));
                }
            }
            c8292e.m35563h(iM35564i);
        } else {
            int i11 = a.f31410a[fVarM35661b.f31427d.mo35692v1().ordinal()];
            if (i11 == 1) {
                InterfaceC8303p.a aVarMo27668e = (fVarM35661b.f31427d.mo35689g() || (interfaceC8303p2 = (InterfaceC8303p) c8295h.m35678h(fVarM35661b.f31427d)) == null) ? null : interfaceC8303p2.mo27668e();
                if (aVarMo27668e == null) {
                    aVarMo27668e = fVarM35661b.m35721c().mo27665b();
                }
                if (fVarM35661b.f31427d.mo35690i() == AbstractC8312y.b.f31491r) {
                    c8292e.m35572q(fVarM35661b.m35722d(), aVarMo27668e, c8294g);
                } else {
                    c8292e.m35576u(aVarMo27668e, c8294g);
                }
                objBuild = aVarMo27668e.build();
            } else if (i11 != 2) {
                objBuild = C8295h.m35671u(c8292e, fVarM35661b.f31427d.mo35690i(), false);
            } else {
                int iM35568m = c8292e.m35568m();
                AbstractC8297j.a aVarMo27766a2 = fVarM35661b.f31427d.m35718b().mo27766a(iM35568m);
                if (aVarMo27766a2 == null) {
                    c8293f.m35646n0(i10);
                    c8293f.m35656x0(iM35568m);
                    return true;
                }
                objBuild = aVarMo27766a2;
            }
            if (fVarM35661b.f31427d.mo35689g()) {
                c8295h.m35676a(fVarM35661b.f31427d, fVarM35661b.m35724f(objBuild));
            } else {
                c8295h.m35687v(fVarM35661b.f31427d, fVarM35661b.m35724f(objBuild));
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    protected boolean mo35700p(C8292e c8292e, C8293f c8293f, C8294g c8294g, int i10) {
        return c8292e.m35557O(i10, c8293f);
    }

    /* JADX INFO: renamed from: m9.i$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class d extends AbstractC8296i implements InterfaceC8304q {

        /* JADX INFO: renamed from: b */
        private final C8295h f31414b;

        /* JADX INFO: renamed from: m9.i$d$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        protected class a {

            /* JADX INFO: renamed from: a */
            private final Iterator f31415a;

            /* JADX INFO: renamed from: b */
            private Map.Entry f31416b;

            /* JADX INFO: renamed from: c */
            private final boolean f31417c;

            /* synthetic */ a(d dVar, boolean z10, a aVar) {
                this(z10);
            }

            /* JADX INFO: renamed from: a */
            public void m35716a(int i10, C8293f c8293f) {
                while (true) {
                    Map.Entry entry = this.f31416b;
                    if (entry == null || ((e) entry.getKey()).getNumber() >= i10) {
                        return;
                    }
                    e eVar = (e) this.f31416b.getKey();
                    if (this.f31417c && eVar.mo35692v1() == AbstractC8312y.c.MESSAGE && !eVar.mo35689g()) {
                        c8293f.m35637e0(eVar.getNumber(), (InterfaceC8303p) this.f31416b.getValue());
                    } else {
                        C8295h.m35675z(eVar, this.f31416b.getValue(), c8293f);
                    }
                    if (this.f31415a.hasNext()) {
                        this.f31416b = (Map.Entry) this.f31415a.next();
                    } else {
                        this.f31416b = null;
                    }
                }
            }

            private a(boolean z10) {
                Iterator itM35684p = d.this.f31414b.m35684p();
                this.f31415a = itM35684p;
                if (itM35684p.hasNext()) {
                    this.f31416b = (Map.Entry) itM35684p.next();
                }
                this.f31417c = z10;
            }
        }

        protected d() {
            this.f31414b = C8295h.m35670t();
        }

        /* JADX INFO: renamed from: A */
        private void m35707A(f fVar) {
            if (fVar.m35720b() != mo27854a()) {
                throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
            }
        }

        @Override // p474m9.AbstractC8296i
        /* JADX INFO: renamed from: m */
        protected void mo35699m() {
            this.f31414b.m35685q();
        }

        @Override // p474m9.AbstractC8296i
        /* JADX INFO: renamed from: p */
        protected boolean mo35700p(C8292e c8292e, C8293f c8293f, C8294g c8294g, int i10) {
            return AbstractC8296i.m35698r(this.f31414b, mo27854a(), c8292e, c8293f, c8294g, i10);
        }

        /* JADX INFO: renamed from: t */
        protected boolean m35709t() {
            return this.f31414b.m35683n();
        }

        /* JADX INFO: renamed from: u */
        protected int m35710u() {
            return this.f31414b.m35681k();
        }

        /* JADX INFO: renamed from: v */
        public final Object m35711v(f fVar) {
            m35707A(fVar);
            Object objM35678h = this.f31414b.m35678h(fVar.f31427d);
            return objM35678h == null ? fVar.f31425b : fVar.m35719a(objM35678h);
        }

        /* JADX INFO: renamed from: w */
        public final Object m35712w(f fVar, int i10) {
            m35707A(fVar);
            return fVar.m35723e(this.f31414b.m35679i(fVar.f31427d, i10));
        }

        /* JADX INFO: renamed from: x */
        public final int m35713x(f fVar) {
            m35707A(fVar);
            return this.f31414b.m35680j(fVar.f31427d);
        }

        /* JADX INFO: renamed from: y */
        public final boolean m35714y(f fVar) {
            m35707A(fVar);
            return this.f31414b.m35682m(fVar.f31427d);
        }

        /* JADX INFO: renamed from: z */
        protected a m35715z() {
            return new a(this, false, null);
        }

        protected d(c cVar) {
            this.f31414b = cVar.m35704n();
        }
    }

    protected AbstractC8296i(b bVar) {
    }

    /* JADX INFO: renamed from: m */
    protected void mo35699m() {
    }
}
