package p141L8;

import com.google.firebase.messaging.Constants;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;
import kotlin.collections.AbstractC7953V;
import p034C9.AbstractC0343E;
import p034C9.AbstractC0367S;
import p118J9.InterfaceC1117l;
import p154M9.AbstractC1559a;
import p177O8.InterfaceC1853Q;
import p498o9.AbstractC8498i;
import p598w9.InterfaceC9311g;
import p598w9.InterfaceC9312h;

/* JADX INFO: renamed from: L8.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1423t {

    /* JADX INFO: renamed from: a */
    public static final AbstractC1425u f4619a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC1425u f4620b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC1425u f4621c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC1425u f4622d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC1425u f4623e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC1425u f4624f;

    /* JADX INFO: renamed from: g */
    public static final AbstractC1425u f4625g;

    /* JADX INFO: renamed from: h */
    public static final AbstractC1425u f4626h;

    /* JADX INFO: renamed from: i */
    public static final AbstractC1425u f4627i;

    /* JADX INFO: renamed from: j */
    public static final Set f4628j;

    /* JADX INFO: renamed from: k */
    private static final Map f4629k;

    /* JADX INFO: renamed from: l */
    public static final AbstractC1425u f4630l;

    /* JADX INFO: renamed from: m */
    private static final InterfaceC9311g f4631m;

    /* JADX INFO: renamed from: n */
    public static final InterfaceC9311g f4632n;

    /* JADX INFO: renamed from: o */
    public static final InterfaceC9311g f4633o;

    /* JADX INFO: renamed from: p */
    private static final InterfaceC1117l f4634p;

    /* JADX INFO: renamed from: q */
    private static final Map f4635q;

    /* JADX INFO: renamed from: L8.t$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a implements InterfaceC9311g {
        a() {
        }

        @Override // p598w9.InterfaceC9311g
        public AbstractC0367S getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: L8.t$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b implements InterfaceC9311g {
        b() {
        }

        @Override // p598w9.InterfaceC9311g
        public AbstractC0367S getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: L8.t$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class c implements InterfaceC9311g {
        c() {
        }

        @Override // p598w9.InterfaceC9311g
        public AbstractC0367S getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: renamed from: L8.t$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class d extends AbstractC1419r {
        d(AbstractC1432x0 abstractC1432x0) {
            super(abstractC1432x0);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m5264g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "what";
            } else if (i10 != 2) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "isVisible";
            } else {
                objArr[2] = "hasContainingSourceFile";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* JADX INFO: renamed from: h */
        private boolean m5265h(InterfaceC1409m interfaceC1409m) {
            if (interfaceC1409m == null) {
                m5264g(0);
            }
            return AbstractC8498i.m36736j(interfaceC1409m) != InterfaceC1402i0.f4612a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p141L8.AbstractC1425u
        /* JADX INFO: renamed from: e */
        public boolean mo5266e(InterfaceC9311g interfaceC9311g, InterfaceC1417q interfaceC1417q, InterfaceC1409m interfaceC1409m, boolean z10) {
            if (interfaceC1417q == 0) {
                m5264g(1);
            }
            if (interfaceC1409m == null) {
                m5264g(2);
            }
            if (AbstractC8498i.m36723J(interfaceC1417q) && m5265h(interfaceC1409m)) {
                return AbstractC1423t.m5259f(interfaceC1417q, interfaceC1409m);
            }
            if (interfaceC1417q instanceof InterfaceC1407l) {
                InterfaceC1401i interfaceC1401iMo230b = ((InterfaceC1407l) interfaceC1417q).mo230b();
                if (z10 && AbstractC8498i.m36720G(interfaceC1401iMo230b) && AbstractC8498i.m36723J(interfaceC1401iMo230b) && (interfaceC1409m instanceof InterfaceC1407l) && AbstractC8498i.m36723J(interfaceC1409m.mo230b()) && AbstractC1423t.m5259f(interfaceC1417q, interfaceC1409m)) {
                    return true;
                }
            }
            while (interfaceC1417q != 0) {
                interfaceC1417q = interfaceC1417q.mo230b();
                if (((interfaceC1417q instanceof InterfaceC1393e) && !AbstractC8498i.m36750x(interfaceC1417q)) || (interfaceC1417q instanceof InterfaceC1373N)) {
                    break;
                }
            }
            if (interfaceC1417q == 0) {
                return false;
            }
            while (interfaceC1409m != null) {
                if (interfaceC1417q == interfaceC1409m) {
                    return true;
                }
                if (interfaceC1409m instanceof InterfaceC1373N) {
                    return (interfaceC1417q instanceof InterfaceC1373N) && ((InterfaceC1373N) interfaceC1417q).mo5180d().equals(((InterfaceC1373N) interfaceC1409m).mo5180d()) && AbstractC8498i.m36728b(interfaceC1409m, interfaceC1417q);
                }
                interfaceC1409m = interfaceC1409m.mo230b();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: L8.t$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class e extends AbstractC1419r {
        e(AbstractC1432x0 abstractC1432x0) {
            super(abstractC1432x0);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m5267g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p141L8.AbstractC1425u
        /* JADX INFO: renamed from: e */
        public boolean mo5266e(InterfaceC9311g interfaceC9311g, InterfaceC1417q interfaceC1417q, InterfaceC1409m interfaceC1409m, boolean z10) {
            InterfaceC1409m interfaceC1409mM36743q;
            if (interfaceC1417q == null) {
                m5267g(0);
            }
            if (interfaceC1409m == null) {
                m5267g(1);
            }
            if (!AbstractC1423t.f4619a.mo5266e(interfaceC9311g, interfaceC1417q, interfaceC1409m, z10)) {
                return false;
            }
            if (interfaceC9311g == AbstractC1423t.f4632n) {
                return true;
            }
            if (interfaceC9311g == AbstractC1423t.f4631m || (interfaceC1409mM36743q = AbstractC8498i.m36743q(interfaceC1417q, InterfaceC1393e.class)) == null || !(interfaceC9311g instanceof InterfaceC9312h)) {
                return false;
            }
            return ((InterfaceC9312h) interfaceC9311g).mo39851q().mo2263a().equals(interfaceC1409mM36743q.mo2263a());
        }
    }

    /* JADX INFO: renamed from: L8.t$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class f extends AbstractC1419r {
        f(AbstractC1432x0 abstractC1432x0) {
            super(abstractC1432x0);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m5268g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            } else if (i10 == 2) {
                objArr[0] = "whatDeclaration";
            } else if (i10 != 3) {
                objArr[0] = "what";
            } else {
                objArr[0] = "fromClass";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3";
            if (i10 == 2 || i10 == 3) {
                objArr[2] = "doesReceiverFitForProtectedVisibility";
            } else {
                objArr[2] = "isVisible";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* JADX INFO: renamed from: h */
        private boolean m5269h(InterfaceC9311g interfaceC9311g, InterfaceC1417q interfaceC1417q, InterfaceC1393e interfaceC1393e) {
            if (interfaceC1417q == null) {
                m5268g(2);
            }
            if (interfaceC1393e == null) {
                m5268g(3);
            }
            if (interfaceC9311g == AbstractC1423t.f4633o) {
                return false;
            }
            if (!(interfaceC1417q instanceof InterfaceC1387b) || (interfaceC1417q instanceof InterfaceC1407l) || interfaceC9311g == AbstractC1423t.f4632n) {
                return true;
            }
            if (interfaceC9311g == AbstractC1423t.f4631m || interfaceC9311g == null) {
                return false;
            }
            AbstractC0367S type = interfaceC9311g.getType();
            return AbstractC8498i.m36722I(type, interfaceC1393e) || AbstractC0343E.m1281a(type);
        }

        @Override // p141L8.AbstractC1425u
        /* JADX INFO: renamed from: e */
        public boolean mo5266e(InterfaceC9311g interfaceC9311g, InterfaceC1417q interfaceC1417q, InterfaceC1409m interfaceC1409m, boolean z10) {
            InterfaceC1393e interfaceC1393e;
            if (interfaceC1417q == null) {
                m5268g(0);
            }
            if (interfaceC1409m == null) {
                m5268g(1);
            }
            InterfaceC1393e interfaceC1393e2 = (InterfaceC1393e) AbstractC8498i.m36743q(interfaceC1417q, InterfaceC1393e.class);
            InterfaceC1393e interfaceC1393e3 = (InterfaceC1393e) AbstractC8498i.m36744r(interfaceC1409m, InterfaceC1393e.class, false);
            if (interfaceC1393e3 == null) {
                return false;
            }
            if (interfaceC1393e2 != null && AbstractC8498i.m36750x(interfaceC1393e2) && (interfaceC1393e = (InterfaceC1393e) AbstractC8498i.m36743q(interfaceC1393e2, InterfaceC1393e.class)) != null && AbstractC8498i.m36721H(interfaceC1393e3, interfaceC1393e)) {
                return true;
            }
            InterfaceC1417q interfaceC1417qM36726M = AbstractC8498i.m36726M(interfaceC1417q);
            InterfaceC1393e interfaceC1393e4 = (InterfaceC1393e) AbstractC8498i.m36743q(interfaceC1417qM36726M, InterfaceC1393e.class);
            if (interfaceC1393e4 == null) {
                return false;
            }
            if (AbstractC8498i.m36721H(interfaceC1393e3, interfaceC1393e4) && m5269h(interfaceC9311g, interfaceC1417qM36726M, interfaceC1393e3)) {
                return true;
            }
            return mo5266e(interfaceC9311g, interfaceC1417q, interfaceC1393e3.mo230b(), z10);
        }
    }

    /* JADX INFO: renamed from: L8.t$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class g extends AbstractC1419r {
        g(AbstractC1432x0 abstractC1432x0) {
            super(abstractC1432x0);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m5270g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p141L8.AbstractC1425u
        /* JADX INFO: renamed from: e */
        public boolean mo5266e(InterfaceC9311g interfaceC9311g, InterfaceC1417q interfaceC1417q, InterfaceC1409m interfaceC1409m, boolean z10) {
            if (interfaceC1417q == null) {
                m5270g(0);
            }
            if (interfaceC1409m == null) {
                m5270g(1);
            }
            if (AbstractC8498i.m36733g(interfaceC1409m).mo2264c0(AbstractC8498i.m36733g(interfaceC1417q))) {
                return AbstractC1423t.f4634p.mo4234a(interfaceC1417q, interfaceC1409m);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: L8.t$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class h extends AbstractC1419r {
        h(AbstractC1432x0 abstractC1432x0) {
            super(abstractC1432x0);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m5271g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p141L8.AbstractC1425u
        /* JADX INFO: renamed from: e */
        public boolean mo5266e(InterfaceC9311g interfaceC9311g, InterfaceC1417q interfaceC1417q, InterfaceC1409m interfaceC1409m, boolean z10) {
            if (interfaceC1417q == null) {
                m5271g(0);
            }
            if (interfaceC1409m == null) {
                m5271g(1);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: L8.t$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class i extends AbstractC1419r {
        i(AbstractC1432x0 abstractC1432x0) {
            super(abstractC1432x0);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m5272g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p141L8.AbstractC1425u
        /* JADX INFO: renamed from: e */
        public boolean mo5266e(InterfaceC9311g interfaceC9311g, InterfaceC1417q interfaceC1417q, InterfaceC1409m interfaceC1409m, boolean z10) {
            if (interfaceC1417q == null) {
                m5272g(0);
            }
            if (interfaceC1409m == null) {
                m5272g(1);
            }
            throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
        }
    }

    /* JADX INFO: renamed from: L8.t$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class j extends AbstractC1419r {
        j(AbstractC1432x0 abstractC1432x0) {
            super(abstractC1432x0);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m5273g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p141L8.AbstractC1425u
        /* JADX INFO: renamed from: e */
        public boolean mo5266e(InterfaceC9311g interfaceC9311g, InterfaceC1417q interfaceC1417q, InterfaceC1409m interfaceC1409m, boolean z10) {
            if (interfaceC1417q == null) {
                m5273g(0);
            }
            if (interfaceC1409m == null) {
                m5273g(1);
            }
            throw new IllegalStateException("Visibility is unknown yet");
        }
    }

    /* JADX INFO: renamed from: L8.t$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class k extends AbstractC1419r {
        k(AbstractC1432x0 abstractC1432x0) {
            super(abstractC1432x0);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m5274g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p141L8.AbstractC1425u
        /* JADX INFO: renamed from: e */
        public boolean mo5266e(InterfaceC9311g interfaceC9311g, InterfaceC1417q interfaceC1417q, InterfaceC1409m interfaceC1409m, boolean z10) {
            if (interfaceC1417q == null) {
                m5274g(0);
            }
            if (interfaceC1409m == null) {
                m5274g(1);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: L8.t$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class l extends AbstractC1419r {
        l(AbstractC1432x0 abstractC1432x0) {
            super(abstractC1432x0);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m5275g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p141L8.AbstractC1425u
        /* JADX INFO: renamed from: e */
        public boolean mo5266e(InterfaceC9311g interfaceC9311g, InterfaceC1417q interfaceC1417q, InterfaceC1409m interfaceC1409m, boolean z10) {
            if (interfaceC1417q == null) {
                m5275g(0);
            }
            if (interfaceC1409m == null) {
                m5275g(1);
            }
            return false;
        }
    }

    static {
        d dVar = new d(C1430w0.e.f4644c);
        f4619a = dVar;
        e eVar = new e(C1430w0.f.f4645c);
        f4620b = eVar;
        f fVar = new f(C1430w0.g.f4646c);
        f4621c = fVar;
        g gVar = new g(C1430w0.b.f4641c);
        f4622d = gVar;
        h hVar = new h(C1430w0.h.f4647c);
        f4623e = hVar;
        i iVar = new i(C1430w0.d.f4643c);
        f4624f = iVar;
        j jVar = new j(C1430w0.a.f4640c);
        f4625g = jVar;
        k kVar = new k(C1430w0.c.f4642c);
        f4626h = kVar;
        l lVar = new l(C1430w0.i.f4648c);
        f4627i = lVar;
        f4628j = Collections.unmodifiableSet(AbstractC7953V.m34369j(dVar, eVar, gVar, iVar));
        HashMap mapM5855e = AbstractC1559a.m5855e(4);
        mapM5855e.put(eVar, 0);
        mapM5855e.put(dVar, 0);
        mapM5855e.put(gVar, 1);
        mapM5855e.put(fVar, 1);
        mapM5855e.put(hVar, 2);
        f4629k = Collections.unmodifiableMap(mapM5855e);
        f4630l = hVar;
        f4631m = new a();
        f4632n = new b();
        f4633o = new c();
        Iterator it = ServiceLoader.load(InterfaceC1117l.class, InterfaceC1117l.class.getClassLoader()).iterator();
        f4634p = it.hasNext() ? (InterfaceC1117l) it.next() : InterfaceC1117l.a.f3587a;
        f4635q = new HashMap();
        m5262i(dVar);
        m5262i(eVar);
        m5262i(fVar);
        m5262i(gVar);
        m5262i(hVar);
        m5262i(iVar);
        m5262i(jVar);
        m5262i(kVar);
        m5262i(lVar);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003a  */
    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m5254a(int i10) {
        String str = i10 != 16 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 16 ? 3 : 2];
        if (i10 != 1 && i10 != 3 && i10 != 5 && i10 != 7) {
            switch (i10) {
                case 9:
                    objArr[0] = Constants.MessagePayloadKeys.FROM;
                    break;
                case 10:
                case 12:
                    objArr[0] = "first";
                    break;
                case 11:
                case 13:
                    objArr[0] = "second";
                    break;
                case 14:
                case 15:
                    objArr[0] = "visibility";
                    break;
                case 16:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
                    break;
                default:
                    objArr[0] = "what";
                    break;
            }
        } else {
            objArr[0] = Constants.MessagePayloadKeys.FROM;
        }
        if (i10 != 16) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
        } else {
            objArr[1] = "toDescriptorVisibility";
        }
        switch (i10) {
            case 2:
            case 3:
                objArr[2] = "isVisibleIgnoringReceiver";
                break;
            case 4:
            case 5:
                objArr[2] = "isVisibleWithAnyReceiver";
                break;
            case 6:
            case 7:
                objArr[2] = "inSameFile";
                break;
            case 8:
            case 9:
                objArr[2] = "findInvisibleMember";
                break;
            case 10:
            case 11:
                objArr[2] = "compareLocal";
                break;
            case 12:
            case 13:
                objArr[2] = "compare";
                break;
            case 14:
                objArr[2] = "isPrivate";
                break;
            case 15:
                objArr[2] = "toDescriptorVisibility";
                break;
            case 16:
                break;
            default:
                objArr[2] = "isVisible";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 == 16) {
            throw new IllegalStateException(str2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static Integer m5257d(AbstractC1425u abstractC1425u, AbstractC1425u abstractC1425u2) {
        if (abstractC1425u == null) {
            m5254a(12);
        }
        if (abstractC1425u2 == null) {
            m5254a(13);
        }
        Integer numM5281a = abstractC1425u.m5281a(abstractC1425u2);
        if (numM5281a != null) {
            return numM5281a;
        }
        Integer numM5281a2 = abstractC1425u2.m5281a(abstractC1425u);
        if (numM5281a2 != null) {
            return Integer.valueOf(-numM5281a2.intValue());
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC1417q m5258e(InterfaceC9311g interfaceC9311g, InterfaceC1417q interfaceC1417q, InterfaceC1409m interfaceC1409m, boolean z10) {
        InterfaceC1417q interfaceC1417qM5258e;
        if (interfaceC1417q == null) {
            m5254a(8);
        }
        if (interfaceC1409m == null) {
            m5254a(9);
        }
        for (InterfaceC1417q interfaceC1417q2 = (InterfaceC1417q) interfaceC1417q.mo2263a(); interfaceC1417q2 != null && interfaceC1417q2.getVisibility() != f4624f; interfaceC1417q2 = (InterfaceC1417q) AbstractC8498i.m36743q(interfaceC1417q2, InterfaceC1417q.class)) {
            if (!interfaceC1417q2.getVisibility().mo5266e(interfaceC9311g, interfaceC1417q2, interfaceC1409m, z10)) {
                return interfaceC1417q2;
            }
        }
        if (!(interfaceC1417q instanceof InterfaceC1853Q) || (interfaceC1417qM5258e = m5258e(interfaceC9311g, ((InterfaceC1853Q) interfaceC1417q).mo7183l0(), interfaceC1409m, z10)) == null) {
            return null;
        }
        return interfaceC1417qM5258e;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m5259f(InterfaceC1409m interfaceC1409m, InterfaceC1409m interfaceC1409m2) {
        if (interfaceC1409m == null) {
            m5254a(6);
        }
        if (interfaceC1409m2 == null) {
            m5254a(7);
        }
        InterfaceC1402i0 interfaceC1402i0M36736j = AbstractC8498i.m36736j(interfaceC1409m2);
        if (interfaceC1402i0M36736j != InterfaceC1402i0.f4612a) {
            return interfaceC1402i0M36736j.equals(AbstractC8498i.m36736j(interfaceC1409m));
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m5260g(AbstractC1425u abstractC1425u) {
        if (abstractC1425u == null) {
            m5254a(14);
        }
        return abstractC1425u == f4619a || abstractC1425u == f4620b;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m5261h(InterfaceC1417q interfaceC1417q, InterfaceC1409m interfaceC1409m, boolean z10) {
        if (interfaceC1417q == null) {
            m5254a(2);
        }
        if (interfaceC1409m == null) {
            m5254a(3);
        }
        return m5258e(f4632n, interfaceC1417q, interfaceC1409m, z10) == null;
    }

    /* JADX INFO: renamed from: i */
    private static void m5262i(AbstractC1425u abstractC1425u) {
        f4635q.put(abstractC1425u.mo5246b(), abstractC1425u);
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC1425u m5263j(AbstractC1432x0 abstractC1432x0) {
        if (abstractC1432x0 == null) {
            m5254a(15);
        }
        AbstractC1425u abstractC1425u = (AbstractC1425u) f4635q.get(abstractC1432x0);
        if (abstractC1425u != null) {
            return abstractC1425u;
        }
        throw new IllegalArgumentException("Inapplicable visibility: " + abstractC1432x0);
    }
}
