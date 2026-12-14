package p081G8;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.AbstractC7941I;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import p034C9.AbstractC0346F0;
import p034C9.AbstractC0367S;
import p069F8.AbstractC0700d0;
import p069F8.AbstractC0719j1;
import p105I8.AbstractC0989i;
import p141L8.InterfaceC1381W;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1407l;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1424t0;
import p141L8.InterfaceC1434z;
import p213R8.AbstractC2182f;
import p498o9.AbstractC8500k;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: G8.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0820n implements InterfaceC0814h {

    /* JADX INFO: renamed from: a */
    private final boolean f2692a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0814h f2693b;

    /* JADX INFO: renamed from: c */
    private final Member f2694c;

    /* JADX INFO: renamed from: d */
    private final a f2695d;

    /* JADX INFO: renamed from: e */
    private final IntRange[] f2696e;

    /* JADX INFO: renamed from: f */
    private final boolean f2697f;

    /* JADX INFO: renamed from: G8.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final IntRange f2698a;

        /* JADX INFO: renamed from: b */
        private final List[] f2699b;

        /* JADX INFO: renamed from: c */
        private final Method f2700c;

        public a(IntRange argumentRange, List[] unboxParameters, Method method) {
            Intrinsics.checkNotNullParameter(argumentRange, "argumentRange");
            Intrinsics.checkNotNullParameter(unboxParameters, "unboxParameters");
            this.f2698a = argumentRange;
            this.f2699b = unboxParameters;
            this.f2700c = method;
        }

        /* JADX INFO: renamed from: a */
        public final IntRange m3248a() {
            return this.f2698a;
        }

        /* JADX INFO: renamed from: b */
        public final Method m3249b() {
            return this.f2700c;
        }

        /* JADX INFO: renamed from: c */
        public final List[] m3250c() {
            return this.f2699b;
        }
    }

    /* JADX INFO: renamed from: G8.n$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements InterfaceC0814h {

        /* JADX INFO: renamed from: a */
        private final Method f2701a;

        /* JADX INFO: renamed from: b */
        private final Method f2702b;

        /* JADX INFO: renamed from: c */
        private final List f2703c;

        /* JADX INFO: renamed from: d */
        private final List f2704d;

        /* JADX INFO: renamed from: e */
        private final List f2705e;

        public b(InterfaceC1434z descriptor, AbstractC0700d0 container, String constructorDesc, List originalParameters) {
            Collection collectionE;
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(constructorDesc, "constructorDesc");
            Intrinsics.checkNotNullParameter(originalParameters, "originalParameters");
            Method methodM2816C = container.m2816C("constructor-impl", constructorDesc);
            Intrinsics.m34619d(methodM2816C);
            this.f2701a = methodM2816C;
            Method methodM2816C2 = container.m2816C("box-impl", StringsKt.m34843A0(constructorDesc, "V") + AbstractC2182f.m8277f(container.mo2717b()));
            Intrinsics.m34619d(methodM2816C2);
            this.f2702b = methodM2816C2;
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(originalParameters, 10));
            Iterator it = originalParameters.iterator();
            while (it.hasNext()) {
                AbstractC0367S type = ((InterfaceC1381W) it.next()).getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                arrayList.add(AbstractC0821o.m3268p(AbstractC0346F0.m1287a(type), descriptor));
            }
            this.f2703c = arrayList;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(originalParameters, 10));
            int i10 = 0;
            for (Object obj : originalParameters) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.m34537w();
                }
                InterfaceC1399h interfaceC1399hMo267q = ((InterfaceC1381W) obj).getType().mo1242L0().mo267q();
                Intrinsics.m34620e(interfaceC1399hMo267q, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                InterfaceC1393e interfaceC1393e = (InterfaceC1393e) interfaceC1399hMo267q;
                List list = (List) this.f2703c.get(i10);
                if (list != null) {
                    collectionE = new ArrayList(CollectionsKt.m34538x(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        collectionE.add(((Method) it2.next()).getReturnType());
                    }
                } else {
                    Class clsM2906q = AbstractC0719j1.m2906q(interfaceC1393e);
                    Intrinsics.m34619d(clsM2906q);
                    collectionE = CollectionsKt.m34519e(clsM2906q);
                }
                arrayList2.add(collectionE);
                i10 = i11;
            }
            this.f2704d = arrayList2;
            this.f2705e = CollectionsKt.m34540z(arrayList2);
        }

        @Override // p081G8.InterfaceC0814h
        /* JADX INFO: renamed from: a */
        public List mo3206a() {
            return this.f2705e;
        }

        @Override // p081G8.InterfaceC0814h
        /* JADX INFO: renamed from: b */
        public /* bridge */ /* synthetic */ Member mo3207b() {
            return (Member) m3251d();
        }

        @Override // p081G8.InterfaceC0814h
        /* JADX INFO: renamed from: c */
        public boolean mo3208c() {
            return InterfaceC0814h.a.m3231b(this);
        }

        @Override // p081G8.InterfaceC0814h
        public Object call(Object[] args) throws IllegalAccessException, InvocationTargetException {
            Collection collectionE;
            Intrinsics.checkNotNullParameter(args, "args");
            List<Pair> listZ0 = AbstractC7967j.m34483Z0(args, this.f2703c);
            ArrayList arrayList = new ArrayList();
            for (Pair pair : listZ0) {
                Object first = pair.getFirst();
                List list = (List) pair.getSecond();
                if (list != null) {
                    collectionE = new ArrayList(CollectionsKt.m34538x(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        collectionE.add(((Method) it.next()).invoke(first, null));
                    }
                } else {
                    collectionE = CollectionsKt.m34519e(first);
                }
                CollectionsKt.m34543C(arrayList, collectionE);
            }
            Object[] array = arrayList.toArray(new Object[0]);
            this.f2701a.invoke(null, Arrays.copyOf(array, array.length));
            return this.f2702b.invoke(null, Arrays.copyOf(array, array.length));
        }

        /* JADX INFO: renamed from: d */
        public Void m3251d() {
            return null;
        }

        /* JADX INFO: renamed from: e */
        public final List m3252e() {
            return this.f2704d;
        }

        @Override // p081G8.InterfaceC0814h
        public Type getReturnType() {
            Class<?> returnType = this.f2702b.getReturnType();
            Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
            return returnType;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0079 A[LOOP:1: B:25:0x0073->B:27:0x0079, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x0109  */
    public C0820n(InterfaceC1387b descriptor, InterfaceC0814h oldCaller, boolean z10) {
        Class clsM3271s;
        a aVar;
        AbstractC0367S abstractC0367SM36762j;
        ArrayList arrayList;
        Iterator it;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(oldCaller, "oldCaller");
        this.f2692a = z10;
        boolean z11 = false;
        if (oldCaller instanceof AbstractC0815i.h.c) {
            InterfaceC1390c0 interfaceC1390c0Mo2279h0 = descriptor.mo2279h0();
            interfaceC1390c0Mo2279h0 = interfaceC1390c0Mo2279h0 == null ? descriptor.mo2274b0() : interfaceC1390c0Mo2279h0;
            AbstractC0367S type = interfaceC1390c0Mo2279h0 != null ? interfaceC1390c0Mo2279h0.getType() : null;
            if (type != null && AbstractC8500k.m36761i(type)) {
                if (z10) {
                    List listMo2278h = descriptor.mo2278h();
                    Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
                    if (listMo2278h == null || !listMo2278h.isEmpty()) {
                        Iterator it2 = listMo2278h.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((InterfaceC1424t0) it2.next()).mo5280q0()) {
                                    List listM3266n = AbstractC0821o.m3266n(AbstractC0346F0.m1287a(type));
                                    Intrinsics.m34619d(listM3266n);
                                    arrayList = new ArrayList(CollectionsKt.m34538x(listM3266n, 10));
                                    it = listM3266n.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((Method) it.next()).invoke(((AbstractC0815i.h.c) oldCaller).m3236h(), null));
                                    }
                                    oldCaller = new AbstractC0815i.h.d((Method) ((AbstractC0815i.h) oldCaller).mo3207b(), arrayList.toArray(new Object[0]));
                                }
                            }
                        }
                    }
                } else {
                    List listM3266n2 = AbstractC0821o.m3266n(AbstractC0346F0.m1287a(type));
                    Intrinsics.m34619d(listM3266n2);
                    arrayList = new ArrayList(CollectionsKt.m34538x(listM3266n2, 10));
                    it = listM3266n2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Method) it.next()).invoke(((AbstractC0815i.h.c) oldCaller).m3236h(), null));
                    }
                    oldCaller = new AbstractC0815i.h.d((Method) ((AbstractC0815i.h) oldCaller).mo3207b(), arrayList.toArray(new Object[0]));
                }
            }
        }
        this.f2693b = oldCaller;
        this.f2694c = oldCaller.mo3207b();
        AbstractC0367S returnType = descriptor.getReturnType();
        Intrinsics.m34619d(returnType);
        boolean z12 = descriptor instanceof InterfaceC1434z;
        Method methodM3263k = ((z12 && ((InterfaceC1434z) descriptor).isSuspend() && (abstractC0367SM36762j = AbstractC8500k.m36762j(returnType)) != null && AbstractC0989i.m3748t0(abstractC0367SM36762j)) || (clsM3271s = AbstractC0821o.m3271s(returnType)) == null) ? null : AbstractC0821o.m3263k(clsM3271s, descriptor);
        if (AbstractC8500k.m36753a(descriptor)) {
            aVar = new a(IntRange.INSTANCE.m34690a(), new List[0], methodM3263k);
        } else {
            int i10 = -1;
            if ((!(oldCaller instanceof AbstractC0815i.h.c) || ((AbstractC0815i.h.c) oldCaller).m3237i()) && !(oldCaller instanceof AbstractC0815i.h.d)) {
                if (descriptor instanceof InterfaceC1407l) {
                    if (!(oldCaller instanceof InterfaceC0813g)) {
                        i10 = 0;
                    }
                } else if (descriptor.mo2274b0() == null || (oldCaller instanceof InterfaceC0813g)) {
                    i10 = 0;
                } else {
                    InterfaceC1409m interfaceC1409mMo230b = descriptor.mo230b();
                    Intrinsics.checkNotNullExpressionValue(interfaceC1409mMo230b, "getContainingDeclaration(...)");
                    if (AbstractC8500k.m36759g(interfaceC1409mMo230b)) {
                        i10 = 0;
                    } else {
                        i10 = 1;
                    }
                }
            }
            int i11 = oldCaller instanceof AbstractC0815i.h.d ? -((AbstractC0815i.h.d) oldCaller).m3239i() : i10;
            List listM3270r = AbstractC0821o.m3270r(descriptor, oldCaller.mo3207b(), C0819m.f2691a);
            Iterator it3 = listM3270r.iterator();
            int size = 0;
            while (it3.hasNext()) {
                List listM3266n3 = AbstractC0821o.m3266n(AbstractC0346F0.m1287a((AbstractC0367S) it3.next()));
                size += listM3266n3 != null ? listM3266n3.size() : 1;
            }
            int i12 = size + i11 + (this.f2692a ? ((size + 31) / 32) + 1 : 0) + ((z12 && ((InterfaceC1434z) descriptor).isSuspend()) ? 1 : 0);
            AbstractC0821o.m3259g(this, i12, descriptor, this.f2692a);
            IntRange intRangeP = AbstractC8056f.m34721p(Math.max(i10, 0), listM3270r.size() + i10);
            List[] listArr = new List[i12];
            int i13 = 0;
            while (i13 < i12) {
                listArr[i13] = (i13 > intRangeP.m34695d() || intRangeP.m34694a() > i13) ? null : AbstractC0821o.m3268p(AbstractC0346F0.m1287a((AbstractC0367S) listM3270r.get(i13 - i10)), descriptor);
                i13++;
            }
            aVar = new a(intRangeP, listArr, methodM3263k);
        }
        this.f2695d = aVar;
        List listC = CollectionsKt.m34517c();
        InterfaceC0814h interfaceC0814h = this.f2693b;
        int length = interfaceC0814h instanceof AbstractC0815i.h.d ? ((AbstractC0815i.h.d) interfaceC0814h).m3238h().length : interfaceC0814h instanceof AbstractC0815i.h.c ? 1 : 0;
        if (length > 0) {
            listC.add(AbstractC8056f.m34721p(0, length));
        }
        List[] listArrM3250c = aVar.m3250c();
        int length2 = listArrM3250c.length;
        int i14 = 0;
        while (i14 < length2) {
            List list = listArrM3250c[i14];
            int size2 = (list != null ? list.size() : 1) + length;
            listC.add(AbstractC8056f.m34721p(length, size2));
            i14++;
            length = size2;
        }
        this.f2696e = (IntRange[]) CollectionsKt.m34515a(listC).toArray(new IntRange[0]);
        Iterable iterableM3248a = this.f2695d.m3248a();
        if (!(iterableM3248a instanceof Collection) || !((Collection) iterableM3248a).isEmpty()) {
            Iterator it4 = iterableM3248a.iterator();
            while (it4.hasNext()) {
                List list2 = this.f2695d.m3250c()[((AbstractC7941I) it4).nextInt()];
                if (list2 != null && list2.size() > 1) {
                    z11 = true;
                    break;
                }
            }
        }
        this.f2697f = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final boolean m3246e(InterfaceC1393e makeKotlinParameterTypes) {
        Intrinsics.checkNotNullParameter(makeKotlinParameterTypes, "$this$makeKotlinParameterTypes");
        return AbstractC8500k.m36759g(makeKotlinParameterTypes);
    }

    @Override // p081G8.InterfaceC0814h
    /* JADX INFO: renamed from: a */
    public List mo3206a() {
        return this.f2693b.mo3206a();
    }

    @Override // p081G8.InterfaceC0814h
    /* JADX INFO: renamed from: b */
    public Member mo3207b() {
        return this.f2694c;
    }

    @Override // p081G8.InterfaceC0814h
    /* JADX INFO: renamed from: c */
    public boolean mo3208c() {
        return this.f2693b instanceof AbstractC0815i.h.a;
    }

    @Override // p081G8.InterfaceC0814h
    public Object call(Object[] args) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke;
        Object objM2896g;
        Object objM2896g2;
        Intrinsics.checkNotNullParameter(args, "args");
        IntRange intRangeM3248a = this.f2695d.m3248a();
        List[] listArrM3250c = this.f2695d.m3250c();
        Method methodM3249b = this.f2695d.m3249b();
        if (!intRangeM3248a.isEmpty()) {
            if (this.f2697f) {
                List listD = CollectionsKt.m34518d(args.length);
                int iM34694a = intRangeM3248a.m34694a();
                for (int i10 = 0; i10 < iM34694a; i10++) {
                    listD.add(args[i10]);
                }
                int iM34694a2 = intRangeM3248a.m34694a();
                int iM34695d = intRangeM3248a.m34695d();
                if (iM34694a2 <= iM34695d) {
                    while (true) {
                        List<Method> list = listArrM3250c[iM34694a2];
                        Object obj = args[iM34694a2];
                        if (list != null) {
                            for (Method method : list) {
                                if (obj != null) {
                                    objM2896g2 = method.invoke(obj, null);
                                } else {
                                    Class<?> returnType = method.getReturnType();
                                    Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
                                    objM2896g2 = AbstractC0719j1.m2896g(returnType);
                                }
                                listD.add(objM2896g2);
                            }
                        } else {
                            listD.add(obj);
                        }
                        if (iM34694a2 == iM34695d) {
                            break;
                        }
                        iM34694a2++;
                    }
                }
                int iM34695d2 = intRangeM3248a.m34695d() + 1;
                int iL = AbstractC7967j.m34454L(args);
                if (iM34695d2 <= iL) {
                    while (true) {
                        listD.add(args[iM34695d2]);
                        if (iM34695d2 == iL) {
                            break;
                        }
                        iM34695d2++;
                    }
                }
                args = CollectionsKt.m34515a(listD).toArray(new Object[0]);
            } else {
                int length = args.length;
                Object[] objArr = new Object[length];
                for (int i11 = 0; i11 < length; i11++) {
                    int iM34694a3 = intRangeM3248a.m34694a();
                    if (i11 > intRangeM3248a.m34695d() || iM34694a3 > i11) {
                        objM2896g = args[i11];
                    } else {
                        List list2 = listArrM3250c[i11];
                        Method method2 = list2 != null ? (Method) CollectionsKt.m34248F0(list2) : null;
                        objM2896g = args[i11];
                        if (method2 != null) {
                            if (objM2896g != null) {
                                objM2896g = method2.invoke(objM2896g, null);
                            } else {
                                Class<?> returnType2 = method2.getReturnType();
                                Intrinsics.checkNotNullExpressionValue(returnType2, "getReturnType(...)");
                                objM2896g = AbstractC0719j1.m2896g(returnType2);
                            }
                        }
                    }
                    objArr[i11] = objM2896g;
                }
                args = objArr;
            }
        }
        Object objCall = this.f2693b.call(args);
        return (objCall == AbstractC8638b.m37196e() || methodM3249b == null || (objInvoke = methodM3249b.invoke(null, objCall)) == null) ? objCall : objInvoke;
    }

    /* JADX INFO: renamed from: f */
    public final IntRange m3247f(int i10) {
        if (i10 >= 0) {
            IntRange[] intRangeArr = this.f2696e;
            if (i10 < intRangeArr.length) {
                return intRangeArr[i10];
            }
        }
        IntRange[] intRangeArr2 = this.f2696e;
        if (intRangeArr2.length == 0) {
            return new IntRange(i10, i10);
        }
        int length = (i10 - intRangeArr2.length) + ((IntRange) AbstractC7967j.m34499o0(intRangeArr2)).m34695d() + 1;
        return new IntRange(length, length);
    }

    @Override // p081G8.InterfaceC0814h
    public Type getReturnType() {
        return this.f2693b.getReturnType();
    }
}
