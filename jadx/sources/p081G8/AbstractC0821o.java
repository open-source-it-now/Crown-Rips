package p081G8;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0346F0;
import p034C9.AbstractC0354J0;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p069F8.AbstractC0719j1;
import p069F8.C0687Y0;
import p094H9.AbstractC0889d;
import p105I8.AbstractC0989i;
import p141L8.C1368I;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1407l;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1424t0;
import p141L8.InterfaceC1426u0;
import p436j9.C7796b;
import p449k9.C7918b;
import p449k9.C7922f;
import p498o9.AbstractC8500k;
import p550s9.AbstractC9005e;
import p597w8.AbstractC9303a;

/* JADX INFO: renamed from: G8.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0821o {
    /* JADX INFO: renamed from: a */
    private static final boolean m3253a(Member member) {
        Class<?> declaringClass = member.getDeclaringClass();
        if (declaringClass == null) {
            return false;
        }
        return !AbstractC9303a.m39845e(declaringClass).mo2723m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m3259g(InterfaceC0814h interfaceC0814h, int i10, InterfaceC1387b interfaceC1387b, boolean z10) {
        if (AbstractC0816j.m3240a(interfaceC0814h) == i10) {
            return;
        }
        throw new C0687Y0("Inconsistent number of parameters in the descriptor and Java reflection object: " + AbstractC0816j.m3240a(interfaceC0814h) + " != " + i10 + "\nCalling: " + interfaceC1387b + "\nParameter types: " + interfaceC0814h.mo3206a() + ")\nDefault: " + z10);
    }

    /* JADX INFO: renamed from: h */
    public static final Object m3260h(Object obj, InterfaceC1387b descriptor) {
        AbstractC0367S abstractC0367SM3264l;
        Class clsM3271s;
        Method methodM3265m;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return (((descriptor instanceof InterfaceC1384Z) && AbstractC8500k.m36757e((InterfaceC1426u0) descriptor)) || (abstractC0367SM3264l = m3264l(descriptor)) == null || (clsM3271s = m3271s(abstractC0367SM3264l)) == null || (methodM3265m = m3265m(clsM3271s, descriptor)) == null) ? obj : methodM3265m.invoke(obj, null);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0078  */
    /* JADX WARN: Code duplicated, block: B:31:0x0080  */
    /* JADX WARN: Code duplicated, block: B:38:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:? A[LOOP:0: B:21:0x0058->B:39:?, LOOP_END, SYNTHETIC] */
    /* JADX INFO: renamed from: i */
    public static final InterfaceC0814h m3261i(InterfaceC0814h interfaceC0814h, InterfaceC1387b descriptor, boolean z10) {
        List listMo2278h;
        Iterator it;
        AbstractC0367S type;
        AbstractC0367S returnType;
        Intrinsics.checkNotNullParameter(interfaceC0814h, "<this>");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (!AbstractC8500k.m36753a(descriptor)) {
            List listMo2283n0 = descriptor.mo2283n0();
            Intrinsics.checkNotNullExpressionValue(listMo2283n0, "getContextReceiverParameters(...)");
            if (listMo2283n0 != null && listMo2283n0.isEmpty()) {
                listMo2278h = descriptor.mo2278h();
                Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
                if (listMo2278h == null) {
                    it = listMo2278h.iterator();
                    while (it.hasNext()) {
                        type = ((InterfaceC1424t0) it.next()).getType();
                        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                        if (AbstractC8500k.m36760h(type)) {
                        }
                    }
                    returnType = descriptor.getReturnType();
                    if (returnType != null) {
                    }
                }
                it = listMo2278h.iterator();
                while (it.hasNext()) {
                    type = ((InterfaceC1424t0) it.next()).getType();
                    Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                    if (AbstractC8500k.m36760h(type)) {
                    }
                }
                returnType = descriptor.getReturnType();
                if (returnType != null) {
                }
            }
            Iterator it2 = listMo2283n0.iterator();
            while (it2.hasNext()) {
                AbstractC0367S type2 = ((InterfaceC1390c0) it2.next()).getType();
                Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                if (AbstractC8500k.m36760h(type2)) {
                }
            }
            listMo2278h = descriptor.mo2278h();
            Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
            if (listMo2278h == null && listMo2278h.isEmpty()) {
                returnType = descriptor.getReturnType();
                return returnType != null ? interfaceC0814h : interfaceC0814h;
            }
            it = listMo2278h.iterator();
            while (it.hasNext()) {
                type = ((InterfaceC1424t0) it.next()).getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                if (AbstractC8500k.m36760h(type)) {
                }
            }
            returnType = descriptor.getReturnType();
            if ((returnType != null || !AbstractC8500k.m36755c(returnType)) && !m3269q(descriptor)) {
            }
        }
        return new C0820n(descriptor, interfaceC0814h, z10);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ InterfaceC0814h m3262j(InterfaceC0814h interfaceC0814h, InterfaceC1387b interfaceC1387b, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m3261i(interfaceC0814h, interfaceC1387b, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Method m3263k(Class cls, InterfaceC1387b interfaceC1387b) {
        try {
            Method declaredMethod = cls.getDeclaredMethod("box-impl", m3265m(cls, interfaceC1387b).getReturnType());
            Intrinsics.m34619d(declaredMethod);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new C0687Y0("No box method found in inline class: " + cls + " (calling " + interfaceC1387b + ')');
        }
    }

    /* JADX INFO: renamed from: l */
    private static final AbstractC0367S m3264l(InterfaceC1387b interfaceC1387b) {
        InterfaceC1390c0 interfaceC1390c0Mo2279h0 = interfaceC1387b.mo2279h0();
        InterfaceC1390c0 interfaceC1390c0Mo2274b0 = interfaceC1387b.mo2274b0();
        if (interfaceC1390c0Mo2279h0 != null) {
            return interfaceC1390c0Mo2279h0.getType();
        }
        if (interfaceC1390c0Mo2274b0 == null) {
            return null;
        }
        if (interfaceC1387b instanceof InterfaceC1407l) {
            return interfaceC1390c0Mo2274b0.getType();
        }
        InterfaceC1409m interfaceC1409mMo230b = interfaceC1387b.mo230b();
        InterfaceC1393e interfaceC1393e = interfaceC1409mMo230b instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1409mMo230b : null;
        if (interfaceC1393e != null) {
            return interfaceC1393e.mo180s();
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static final Method m3265m(Class cls, InterfaceC1387b descriptor) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        try {
            Method declaredMethod = cls.getDeclaredMethod("unbox-impl", null);
            Intrinsics.m34619d(declaredMethod);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new C0687Y0("No unbox method found in inline class: " + cls + " (calling " + descriptor + ')');
        }
    }

    /* JADX INFO: renamed from: n */
    public static final List m3266n(AbstractC0382d0 type) {
        Intrinsics.checkNotNullParameter(type, "type");
        List listM3267o = m3267o(AbstractC0346F0.m1287a(type));
        if (listM3267o == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM3267o, 10));
        Iterator it = listM3267o.iterator();
        while (it.hasNext()) {
            arrayList.add("unbox-impl-" + ((String) it.next()));
        }
        InterfaceC1399h interfaceC1399hMo267q = type.mo1242L0().mo267q();
        Intrinsics.m34620e(interfaceC1399hMo267q, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Class clsM2906q = AbstractC0719j1.m2906q((InterfaceC1393e) interfaceC1399hMo267q);
        Intrinsics.m34619d(clsM2906q);
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(clsM2906q.getDeclaredMethod((String) it2.next(), null));
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: o */
    private static final List m3267o(AbstractC0382d0 abstractC0382d0) {
        Collection collectionE;
        if (!AbstractC8500k.m36761i(abstractC0382d0)) {
            return null;
        }
        InterfaceC1399h interfaceC1399hMo267q = abstractC0382d0.mo1242L0().mo267q();
        Intrinsics.m34620e(interfaceC1399hMo267q, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        C1368I c1368iM38602t = AbstractC9005e.m38602t((InterfaceC1393e) interfaceC1399hMo267q);
        Intrinsics.m34619d(c1368iM38602t);
        List<Pair> listM5169c = c1368iM38602t.m5169c();
        ArrayList arrayList = new ArrayList();
        for (Pair pair : listM5169c) {
            C7922f c7922f = (C7922f) pair.getFirst();
            List listM3267o = m3267o((AbstractC0382d0) pair.getSecond());
            if (listM3267o != null) {
                collectionE = new ArrayList(CollectionsKt.m34538x(listM3267o, 10));
                Iterator it = listM3267o.iterator();
                while (it.hasNext()) {
                    collectionE.add(c7922f.m34185d() + '-' + ((String) it.next()));
                }
            } else {
                collectionE = CollectionsKt.m34519e(c7922f.m34185d());
            }
            CollectionsKt.m34543C(arrayList, collectionE);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final List m3268p(AbstractC0382d0 abstractC0382d0, InterfaceC1387b interfaceC1387b) {
        Method methodM3265m;
        List listM3266n = m3266n(abstractC0382d0);
        if (listM3266n != null) {
            return listM3266n;
        }
        Class clsM3271s = m3271s(abstractC0382d0);
        if (clsM3271s == null || (methodM3265m = m3265m(clsM3271s, interfaceC1387b)) == null) {
            return null;
        }
        return CollectionsKt.m34519e(methodM3265m);
    }

    /* JADX INFO: renamed from: q */
    private static final boolean m3269q(InterfaceC1387b interfaceC1387b) {
        AbstractC0367S abstractC0367SM3264l = m3264l(interfaceC1387b);
        return abstractC0367SM3264l != null && AbstractC8500k.m36760h(abstractC0367SM3264l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final List m3270r(InterfaceC1387b interfaceC1387b, Member member, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        InterfaceC1390c0 interfaceC1390c0Mo2279h0 = interfaceC1387b.mo2279h0();
        AbstractC0367S type = interfaceC1390c0Mo2279h0 != null ? interfaceC1390c0Mo2279h0.getType() : null;
        if (type != null) {
            arrayList.add(type);
        } else if (interfaceC1387b instanceof InterfaceC1407l) {
            InterfaceC1393e interfaceC1393eMo5225B = ((InterfaceC1407l) interfaceC1387b).mo5225B();
            Intrinsics.checkNotNullExpressionValue(interfaceC1393eMo5225B, "getConstructedClass(...)");
            if (interfaceC1393eMo5225B.mo226L()) {
                InterfaceC1409m interfaceC1409mMo230b = interfaceC1393eMo5225B.mo230b();
                Intrinsics.m34620e(interfaceC1409mMo230b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                arrayList.add(((InterfaceC1393e) interfaceC1409mMo230b).mo180s());
            }
        } else {
            InterfaceC1409m interfaceC1409mMo230b2 = interfaceC1387b.mo230b();
            Intrinsics.checkNotNullExpressionValue(interfaceC1409mMo230b2, "getContainingDeclaration(...)");
            if ((interfaceC1409mMo230b2 instanceof InterfaceC1393e) && ((Boolean) function1.invoke(interfaceC1409mMo230b2)).booleanValue()) {
                if (member == null || !m3253a(member)) {
                    arrayList.add(((InterfaceC1393e) interfaceC1409mMo230b2).mo180s());
                } else {
                    AbstractC0382d0 abstractC0382d0Mo180s = ((InterfaceC1393e) interfaceC1409mMo230b2).mo180s();
                    Intrinsics.checkNotNullExpressionValue(abstractC0382d0Mo180s, "getDefaultType(...)");
                    arrayList.add(AbstractC0889d.m3399B(abstractC0382d0Mo180s));
                }
            }
        }
        List listMo2278h = interfaceC1387b.mo2278h();
        Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
        Iterator it = listMo2278h.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1424t0) it.next()).getType());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final Class m3271s(AbstractC0367S abstractC0367S) {
        AbstractC0367S abstractC0367SM36763k;
        Class clsM3272t = m3272t(abstractC0367S.mo1242L0().mo267q());
        if (clsM3272t == null) {
            return null;
        }
        if (AbstractC0354J0.m1351l(abstractC0367S) && ((abstractC0367SM36763k = AbstractC8500k.m36763k(abstractC0367S)) == null || AbstractC0354J0.m1351l(abstractC0367SM36763k) || AbstractC0989i.m3748t0(abstractC0367SM36763k))) {
            return null;
        }
        return clsM3272t;
    }

    /* JADX INFO: renamed from: t */
    public static final Class m3272t(InterfaceC1409m interfaceC1409m) {
        if (!(interfaceC1409m instanceof InterfaceC1393e) || !AbstractC8500k.m36754b(interfaceC1409m)) {
            return null;
        }
        InterfaceC1393e interfaceC1393e = (InterfaceC1393e) interfaceC1409m;
        Class clsM2906q = AbstractC0719j1.m2906q(interfaceC1393e);
        if (clsM2906q != null) {
            return clsM2906q;
        }
        throw new C0687Y0("Class object for the class " + interfaceC1393e.getName() + " cannot be found (classId=" + AbstractC9005e.m38596n((InterfaceC1399h) interfaceC1409m) + ')');
    }

    /* JADX INFO: renamed from: u */
    public static final String m3273u(InterfaceC1399h interfaceC1399h) {
        Intrinsics.checkNotNullParameter(interfaceC1399h, "<this>");
        C7918b c7918bM38596n = AbstractC9005e.m38596n(interfaceC1399h);
        Intrinsics.m34619d(c7918bM38596n);
        return C7796b.m33906b(c7918bM38596n.m34136b());
    }
}
