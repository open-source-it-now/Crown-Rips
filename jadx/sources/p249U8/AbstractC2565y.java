package p249U8;

import com.google.firebase.messaging.Constants;
import java.util.HashMap;
import java.util.Map;
import p141L8.AbstractC1419r;
import p141L8.AbstractC1423t;
import p141L8.AbstractC1425u;
import p141L8.AbstractC1432x0;
import p141L8.InterfaceC1373N;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1417q;
import p189P8.C1925a;
import p189P8.C1926b;
import p189P8.C1927c;
import p498o9.AbstractC8498i;
import p598w9.InterfaceC9311g;

/* JADX INFO: renamed from: U8.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2565y {

    /* JADX INFO: renamed from: a */
    public static final AbstractC1425u f9135a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC1425u f9136b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC1425u f9137c;

    /* JADX INFO: renamed from: d */
    private static final Map f9138d;

    /* JADX INFO: renamed from: U8.y$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC1419r {
        a(AbstractC1432x0 abstractC1432x0) {
            super(abstractC1432x0);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m9986g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            } else if (i10 == 2) {
                objArr[0] = "fromPackage";
            } else if (i10 != 3) {
                objArr[0] = "what";
            } else {
                objArr[0] = "myPackage";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1";
            if (i10 == 2 || i10 == 3) {
                objArr[2] = "visibleFromPackage";
            } else {
                objArr[2] = "isVisible";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p141L8.AbstractC1425u
        /* JADX INFO: renamed from: e */
        public boolean mo5266e(InterfaceC9311g interfaceC9311g, InterfaceC1417q interfaceC1417q, InterfaceC1409m interfaceC1409m, boolean z10) {
            if (interfaceC1417q == null) {
                m9986g(0);
            }
            if (interfaceC1409m == null) {
                m9986g(1);
            }
            return AbstractC2565y.m9982d(interfaceC1417q, interfaceC1409m);
        }
    }

    /* JADX INFO: renamed from: U8.y$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b extends AbstractC1419r {
        b(AbstractC1432x0 abstractC1432x0) {
            super(abstractC1432x0);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m9987g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$2";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p141L8.AbstractC1425u
        /* JADX INFO: renamed from: e */
        public boolean mo5266e(InterfaceC9311g interfaceC9311g, InterfaceC1417q interfaceC1417q, InterfaceC1409m interfaceC1409m, boolean z10) {
            if (interfaceC1417q == null) {
                m9987g(0);
            }
            if (interfaceC1409m == null) {
                m9987g(1);
            }
            return AbstractC2565y.m9983e(interfaceC9311g, interfaceC1417q, interfaceC1409m);
        }
    }

    /* JADX INFO: renamed from: U8.y$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class c extends AbstractC1419r {
        c(AbstractC1432x0 abstractC1432x0) {
            super(abstractC1432x0);
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m9988g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = Constants.MessagePayloadKeys.FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$3";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p141L8.AbstractC1425u
        /* JADX INFO: renamed from: e */
        public boolean mo5266e(InterfaceC9311g interfaceC9311g, InterfaceC1417q interfaceC1417q, InterfaceC1409m interfaceC1409m, boolean z10) {
            if (interfaceC1417q == null) {
                m9988g(0);
            }
            if (interfaceC1409m == null) {
                m9988g(1);
            }
            return AbstractC2565y.m9983e(interfaceC9311g, interfaceC1417q, interfaceC1409m);
        }
    }

    static {
        a aVar = new a(C1925a.f6880c);
        f9135a = aVar;
        b bVar = new b(C1927c.f6882c);
        f9136b = bVar;
        c cVar = new c(C1926b.f6881c);
        f9137c = cVar;
        f9138d = new HashMap();
        m9984f(aVar);
        m9984f(bVar);
        m9984f(cVar);
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m9979a(int i10) {
        String str = (i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 5 || i10 == 6) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = Constants.MessagePayloadKeys.FROM;
                break;
            case 2:
                objArr[0] = "first";
                break;
            case 3:
                objArr[0] = "second";
                break;
            case 4:
                objArr[0] = "visibility";
                break;
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            default:
                objArr[0] = "what";
                break;
        }
        if (i10 == 5 || i10 == 6) {
            objArr[1] = "toDescriptorVisibility";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        }
        if (i10 == 2 || i10 == 3) {
            objArr[2] = "areInSamePackage";
        } else if (i10 == 4) {
            objArr[2] = "toDescriptorVisibility";
        } else if (i10 != 5 && i10 != 6) {
            objArr[2] = "isVisibleForProtectedAndPackage";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static boolean m9982d(InterfaceC1409m interfaceC1409m, InterfaceC1409m interfaceC1409m2) {
        if (interfaceC1409m == null) {
            m9979a(2);
        }
        if (interfaceC1409m2 == null) {
            m9979a(3);
        }
        InterfaceC1373N interfaceC1373N = (InterfaceC1373N) AbstractC8498i.m36744r(interfaceC1409m, InterfaceC1373N.class, false);
        InterfaceC1373N interfaceC1373N2 = (InterfaceC1373N) AbstractC8498i.m36744r(interfaceC1409m2, InterfaceC1373N.class, false);
        return (interfaceC1373N2 == null || interfaceC1373N == null || !interfaceC1373N.mo5180d().equals(interfaceC1373N2.mo5180d())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static boolean m9983e(InterfaceC9311g interfaceC9311g, InterfaceC1417q interfaceC1417q, InterfaceC1409m interfaceC1409m) {
        if (interfaceC1417q == null) {
            m9979a(0);
        }
        if (interfaceC1409m == null) {
            m9979a(1);
        }
        if (m9982d(AbstractC8498i.m36726M(interfaceC1417q), interfaceC1409m)) {
            return true;
        }
        return AbstractC1423t.f4621c.mo5266e(interfaceC9311g, interfaceC1417q, interfaceC1409m, false);
    }

    /* JADX INFO: renamed from: f */
    private static void m9984f(AbstractC1425u abstractC1425u) {
        f9138d.put(abstractC1425u.mo5246b(), abstractC1425u);
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC1425u m9985g(AbstractC1432x0 abstractC1432x0) {
        if (abstractC1432x0 == null) {
            m9979a(4);
        }
        AbstractC1425u abstractC1425u = (AbstractC1425u) f9138d.get(abstractC1432x0);
        if (abstractC1425u != null) {
            return abstractC1425u;
        }
        AbstractC1425u abstractC1425uM5263j = AbstractC1423t.m5263j(abstractC1432x0);
        if (abstractC1425uM5263j == null) {
            m9979a(5);
        }
        return abstractC1425uM5263j;
    }
}
