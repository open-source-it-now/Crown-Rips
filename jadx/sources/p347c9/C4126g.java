package p347c9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0351I;
import p034C9.AbstractC0354J0;
import p034C9.AbstractC0357L;
import p034C9.AbstractC0358L0;
import p034C9.AbstractC0360M0;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0371W;
import p034C9.AbstractC0382d0;
import p034C9.AbstractC0390h0;
import p034C9.AbstractC0412s0;
import p034C9.C0370V;
import p034C9.C0410r0;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0338B0;
import p034C9.InterfaceC0380c0;
import p034C9.InterfaceC0418v0;
import p094H9.AbstractC0889d;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1410m0;
import p153M8.InterfaceC1548h;
import p285X8.InterfaceC2867e;
import p309Z8.C3169k;
import p462l8.C8206k;

/* JADX INFO: renamed from: c9.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4126g {

    /* JADX INFO: renamed from: a */
    private final InterfaceC2867e f16849a;

    /* JADX INFO: renamed from: c9.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final AbstractC0367S f16850a;

        /* JADX INFO: renamed from: b */
        private final int f16851b;

        public a(AbstractC0367S abstractC0367S, int i10) {
            this.f16850a = abstractC0367S;
            this.f16851b = i10;
        }

        /* JADX INFO: renamed from: a */
        public final int m18630a() {
            return this.f16851b;
        }

        /* JADX INFO: renamed from: b */
        public final AbstractC0367S m18631b() {
            return this.f16850a;
        }
    }

    /* JADX INFO: renamed from: c9.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private final AbstractC0382d0 f16852a;

        /* JADX INFO: renamed from: b */
        private final int f16853b;

        /* JADX INFO: renamed from: c */
        private final boolean f16854c;

        public b(AbstractC0382d0 abstractC0382d0, int i10, boolean z10) {
            this.f16852a = abstractC0382d0;
            this.f16853b = i10;
            this.f16854c = z10;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m18632a() {
            return this.f16854c;
        }

        /* JADX INFO: renamed from: b */
        public final int m18633b() {
            return this.f16853b;
        }

        /* JADX INFO: renamed from: c */
        public final AbstractC0382d0 m18634c() {
            return this.f16852a;
        }
    }

    public C4126g(InterfaceC2867e javaResolverSettings) {
        Intrinsics.checkNotNullParameter(javaResolverSettings, "javaResolverSettings");
        this.f16849a = javaResolverSettings;
    }

    /* JADX INFO: renamed from: b */
    private final b m18625b(AbstractC0382d0 abstractC0382d0, Function1 function1, int i10, EnumC4145p0 enumC4145p0, boolean z10, boolean z11) {
        InterfaceC0418v0 interfaceC0418v0Mo1242L0;
        Boolean bool;
        a aVar;
        InterfaceC0338B0 interfaceC0338B0M1358s;
        Function1 function2 = function1;
        boolean zM18691a = AbstractC4147q0.m18691a(enumC4145p0);
        boolean z12 = (z11 && z10) ? false : true;
        AbstractC0367S abstractC0367S = null;
        if (!zM18691a && abstractC0382d0.mo1240J0().isEmpty()) {
            return new b(null, 1, false);
        }
        InterfaceC1399h interfaceC1399hMo267q = abstractC0382d0.mo1242L0().mo267q();
        if (interfaceC1399hMo267q == null) {
            return new b(null, 1, false);
        }
        C4128h c4128h = (C4128h) function2.invoke(Integer.valueOf(i10));
        InterfaceC1399h interfaceC1399hM18699f = AbstractC4151s0.m18699f(interfaceC1399hMo267q, c4128h, enumC4145p0);
        Boolean boolM18701h = AbstractC4151s0.m18701h(c4128h, enumC4145p0);
        if (interfaceC1399hM18699f == null || (interfaceC0418v0Mo1242L0 = interfaceC1399hM18699f.mo240k()) == null) {
            interfaceC0418v0Mo1242L0 = abstractC0382d0.mo1242L0();
        }
        InterfaceC0418v0 interfaceC0418v0 = interfaceC0418v0Mo1242L0;
        int iM18630a = i10 + 1;
        List listMo1240J0 = abstractC0382d0.mo1240J0();
        List parameters = interfaceC0418v0.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        Iterator it = listMo1240J0.iterator();
        Iterator it2 = parameters.iterator();
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt.m34538x(listMo1240J0, 10), CollectionsKt.m34538x(parameters, 10)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            InterfaceC1410m0 interfaceC1410m0 = (InterfaceC1410m0) it2.next();
            InterfaceC0338B0 interfaceC0338B0 = (InterfaceC0338B0) next;
            if (z12) {
                bool = boolM18701h;
                if (!interfaceC0338B0.mo1268c()) {
                    aVar = m18627d(interfaceC0338B0.getType().mo1379O0(), function2, iM18630a, z11);
                } else if (((C4128h) function2.invoke(Integer.valueOf(iM18630a))).m18644f() == EnumC4134k.FORCE_FLEXIBILITY) {
                    AbstractC0360M0 abstractC0360M0Mo1379O0 = interfaceC0338B0.getType().mo1379O0();
                    aVar = new a(C0370V.m1406e(AbstractC0357L.m1371c(abstractC0360M0Mo1379O0).mo1262P0(false), AbstractC0357L.m1372d(abstractC0360M0Mo1379O0).mo1262P0(true)), 1);
                } else {
                    aVar = new a(null, 1);
                }
            } else {
                bool = boolM18701h;
                aVar = new a(abstractC0367S, 0);
            }
            iM18630a += aVar.m18630a();
            if (aVar.m18631b() != null) {
                AbstractC0367S abstractC0367SM18631b = aVar.m18631b();
                EnumC0362N0 enumC0362N0Mo1267b = interfaceC0338B0.mo1267b();
                Intrinsics.checkNotNullExpressionValue(enumC0362N0Mo1267b, "getProjectionKind(...)");
                interfaceC0338B0M1358s = AbstractC0889d.m3414k(abstractC0367SM18631b, enumC0362N0Mo1267b, interfaceC1410m0);
            } else if (interfaceC1399hM18699f == null || interfaceC0338B0.mo1268c()) {
                interfaceC0338B0M1358s = interfaceC1399hM18699f != null ? AbstractC0354J0.m1358s(interfaceC1410m0) : null;
            } else {
                AbstractC0367S type = interfaceC0338B0.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                EnumC0362N0 enumC0362N0Mo1267b2 = interfaceC0338B0.mo1267b();
                Intrinsics.checkNotNullExpressionValue(enumC0362N0Mo1267b2, "getProjectionKind(...)");
                interfaceC0338B0M1358s = AbstractC0889d.m3414k(type, enumC0362N0Mo1267b2, interfaceC1410m0);
            }
            arrayList.add(interfaceC0338B0M1358s);
            function2 = function1;
            boolM18701h = bool;
            abstractC0367S = null;
        }
        Boolean bool2 = boolM18701h;
        int i11 = iM18630a - i10;
        if (interfaceC1399hM18699f == null && bool2 == null) {
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                do {
                    if (it3.hasNext()) {
                    }
                } while (((InterfaceC0338B0) it3.next()) == null);
            }
            return new b(null, i11, false);
        }
        InterfaceC1548h annotations = abstractC0382d0.getAnnotations();
        C4124f c4124f = AbstractC4151s0.f16910b;
        if (interfaceC1399hM18699f == null) {
            c4124f = null;
        }
        C0410r0 c0410r0M1565b = AbstractC0412s0.m1565b(AbstractC4151s0.m18698e(CollectionsKt.m34532r(annotations, c4124f, bool2 != null ? AbstractC4151s0.m18700g() : null)));
        List listMo1240J1 = abstractC0382d0.mo1240J0();
        Iterator it4 = arrayList.iterator();
        Iterator it5 = listMo1240J1.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(CollectionsKt.m34538x(arrayList, 10), CollectionsKt.m34538x(listMo1240J1, 10)));
        while (it4.hasNext() && it5.hasNext()) {
            Object next2 = it4.next();
            InterfaceC0338B0 interfaceC0338B1 = (InterfaceC0338B0) it5.next();
            InterfaceC0338B0 interfaceC0338B2 = (InterfaceC0338B0) next2;
            if (interfaceC0338B2 != null) {
                interfaceC0338B1 = interfaceC0338B2;
            }
            arrayList2.add(interfaceC0338B1);
        }
        AbstractC0382d0 abstractC0382d0M1412k = C0370V.m1412k(c0410r0M1565b, interfaceC0418v0, arrayList2, bool2 != null ? bool2.booleanValue() : abstractC0382d0.mo1243M0(), null, 16, null);
        if (c4128h.m18642d()) {
            abstractC0382d0M1412k = m18628e(abstractC0382d0M1412k);
        }
        return new b(abstractC0382d0M1412k, i11, bool2 != null && c4128h.m18645g());
    }

    /* JADX INFO: renamed from: c */
    static /* synthetic */ b m18626c(C4126g c4126g, AbstractC0382d0 abstractC0382d0, Function1 function1, int i10, EnumC4145p0 enumC4145p0, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z10 = false;
        }
        if ((i11 & 16) != 0) {
            z11 = false;
        }
        return c4126g.m18625b(abstractC0382d0, function1, i10, enumC4145p0, z10, z11);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x009d  */
    /* JADX INFO: renamed from: d */
    private final a m18627d(AbstractC0360M0 abstractC0360M0, Function1 function1, int i10, boolean z10) {
        AbstractC0367S abstractC0367SM18634c;
        AbstractC0367S abstractC0367SM1376d = null;
        if (AbstractC0371W.m1420a(abstractC0360M0)) {
            return new a(null, 1);
        }
        if (!(abstractC0360M0 instanceof AbstractC0351I)) {
            if (!(abstractC0360M0 instanceof AbstractC0382d0)) {
                throw new C8206k();
            }
            b bVarM18626c = m18626c(this, (AbstractC0382d0) abstractC0360M0, function1, i10, EnumC4145p0.INFLEXIBLE, false, z10, 8, null);
            return new a(bVarM18626c.m18632a() ? AbstractC0358L0.m1376d(abstractC0360M0, bVarM18626c.m18634c()) : bVarM18626c.m18634c(), bVarM18626c.m18633b());
        }
        boolean z11 = abstractC0360M0 instanceof InterfaceC0380c0;
        AbstractC0351I abstractC0351I = (AbstractC0351I) abstractC0360M0;
        b bVarM18625b = m18625b(abstractC0351I.m1332T0(), function1, i10, EnumC4145p0.FLEXIBLE_LOWER, z11, z10);
        b bVarM18625b2 = m18625b(abstractC0351I.m1333U0(), function1, i10, EnumC4145p0.FLEXIBLE_UPPER, z11, z10);
        bVarM18625b.m18633b();
        bVarM18625b2.m18633b();
        if (bVarM18625b.m18634c() != null || bVarM18625b2.m18634c() != null) {
            if (bVarM18625b.m18632a() || bVarM18625b2.m18632a()) {
                AbstractC0382d0 abstractC0382d0M18634c = bVarM18625b2.m18634c();
                if (abstractC0382d0M18634c == null) {
                    abstractC0367SM18634c = bVarM18625b.m18634c();
                    Intrinsics.m34619d(abstractC0367SM18634c);
                } else {
                    AbstractC0382d0 abstractC0382d0M18634c2 = bVarM18625b.m18634c();
                    if (abstractC0382d0M18634c2 == null) {
                        abstractC0382d0M18634c2 = abstractC0382d0M18634c;
                    }
                    abstractC0367SM18634c = C0370V.m1406e(abstractC0382d0M18634c2, abstractC0382d0M18634c);
                    if (abstractC0367SM18634c == null) {
                        abstractC0367SM18634c = bVarM18625b.m18634c();
                        Intrinsics.m34619d(abstractC0367SM18634c);
                    }
                }
                abstractC0367SM1376d = AbstractC0358L0.m1376d(abstractC0360M0, abstractC0367SM18634c);
            } else if (z11) {
                AbstractC0382d0 abstractC0382d0M18634c3 = bVarM18625b.m18634c();
                if (abstractC0382d0M18634c3 == null) {
                    abstractC0382d0M18634c3 = abstractC0351I.m1332T0();
                }
                AbstractC0382d0 abstractC0382d0M18634c4 = bVarM18625b2.m18634c();
                if (abstractC0382d0M18634c4 == null) {
                    abstractC0382d0M18634c4 = abstractC0351I.m1333U0();
                }
                abstractC0367SM1376d = new C3169k(abstractC0382d0M18634c3, abstractC0382d0M18634c4);
            } else {
                AbstractC0382d0 abstractC0382d0M18634c5 = bVarM18625b.m18634c();
                if (abstractC0382d0M18634c5 == null) {
                    abstractC0382d0M18634c5 = abstractC0351I.m1332T0();
                }
                AbstractC0382d0 abstractC0382d0M18634c6 = bVarM18625b2.m18634c();
                if (abstractC0382d0M18634c6 == null) {
                    abstractC0382d0M18634c6 = abstractC0351I.m1333U0();
                }
                abstractC0367SM1376d = C0370V.m1406e(abstractC0382d0M18634c5, abstractC0382d0M18634c6);
            }
        }
        return new a(abstractC0367SM1376d, bVarM18625b.m18633b());
    }

    /* JADX INFO: renamed from: e */
    private final AbstractC0382d0 m18628e(AbstractC0382d0 abstractC0382d0) {
        return this.f16849a.mo11215a() ? AbstractC0390h0.m1483h(abstractC0382d0, true) : new C4132j(abstractC0382d0);
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC0367S m18629a(AbstractC0367S abstractC0367S, Function1 qualifiers, boolean z10) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
        return m18627d(abstractC0367S.mo1379O0(), qualifiers, 0, z10).m18631b();
    }
}
