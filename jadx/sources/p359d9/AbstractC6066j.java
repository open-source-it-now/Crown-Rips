package p359d9;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p034C9.AbstractC0349H;
import p034C9.AbstractC0354J0;
import p034C9.AbstractC0367S;
import p034C9.C0366Q;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0338B0;
import p034C9.InterfaceC0418v0;
import p046D9.C0485s;
import p058E9.C0564l;
import p094H9.AbstractC0889d;
import p105I8.AbstractC0988h;
import p105I8.AbstractC0989i;
import p105I8.AbstractC0996p;
import p141L8.EnumC1395f;
import p141L8.InterfaceC1373N;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1386a0;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1407l;
import p141L8.InterfaceC1408l0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1410m0;
import p154M9.AbstractC1567i;
import p449k9.C7919c;
import p449k9.C7924h;
import p498o9.AbstractC8500k;
import p610x8.InterfaceC9350n;

/* JADX INFO: renamed from: d9.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6066j {
    /* JADX INFO: renamed from: a */
    public static final String m25734a(InterfaceC1393e klass, InterfaceC6053G typeMappingConfiguration) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        Intrinsics.checkNotNullParameter(typeMappingConfiguration, "typeMappingConfiguration");
        String strMo25649d = typeMappingConfiguration.mo25649d(klass);
        if (strMo25649d != null) {
            return strMo25649d;
        }
        InterfaceC1409m interfaceC1409mMo230b = klass.mo230b();
        Intrinsics.checkNotNullExpressionValue(interfaceC1409mMo230b, "getContainingDeclaration(...)");
        String strM34185d = C7924h.m34189b(klass.getName()).m34185d();
        Intrinsics.checkNotNullExpressionValue(strM34185d, "getIdentifier(...)");
        if (interfaceC1409mMo230b instanceof InterfaceC1373N) {
            C7919c c7919cMo5180d = ((InterfaceC1373N) interfaceC1409mMo230b).mo5180d();
            if (c7919cMo5180d.m34149c()) {
                return strM34185d;
            }
            return StringsKt.m35008D(c7919cMo5180d.m34147a(), '.', '/', false, 4, null) + '/' + strM34185d;
        }
        InterfaceC1393e interfaceC1393e = interfaceC1409mMo230b instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1409mMo230b : null;
        if (interfaceC1393e == null) {
            throw new IllegalArgumentException("Unexpected container: " + interfaceC1409mMo230b + " for " + klass);
        }
        String strMo25650e = typeMappingConfiguration.mo25650e(interfaceC1393e);
        if (strMo25650e == null) {
            strMo25650e = m25734a(interfaceC1393e, typeMappingConfiguration);
        }
        return strMo25650e + '$' + strM34185d;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ String m25735b(InterfaceC1393e interfaceC1393e, InterfaceC6053G interfaceC6053G, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC6053G = C6054H.f22911a;
        }
        return m25734a(interfaceC1393e, interfaceC6053G);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m25736c(InterfaceC1385a descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (descriptor instanceof InterfaceC1407l) {
            return true;
        }
        AbstractC0367S returnType = descriptor.getReturnType();
        Intrinsics.m34619d(returnType);
        if (!AbstractC0989i.m3717D0(returnType)) {
            return false;
        }
        AbstractC0367S returnType2 = descriptor.getReturnType();
        Intrinsics.m34619d(returnType2);
        return (AbstractC0354J0.m1351l(returnType2) || (descriptor instanceof InterfaceC1386a0)) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public static final Object m25737d(AbstractC0367S kotlinType, InterfaceC6076t factory, C6055I mode, InterfaceC6053G typeMappingConfiguration, AbstractC6073q abstractC6073q, InterfaceC9350n writeGenericType) {
        Object objMo25651f;
        AbstractC0367S abstractC0367S;
        Object objM25737d;
        Intrinsics.checkNotNullParameter(kotlinType, "kotlinType");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(typeMappingConfiguration, "typeMappingConfiguration");
        Intrinsics.checkNotNullParameter(writeGenericType, "writeGenericType");
        AbstractC0367S abstractC0367SMo25648c = typeMappingConfiguration.mo25648c(kotlinType);
        if (abstractC0367SMo25648c != null) {
            return m25737d(abstractC0367SMo25648c, factory, mode, typeMappingConfiguration, abstractC6073q, writeGenericType);
        }
        if (AbstractC0988h.m3709r(kotlinType)) {
            return m25737d(AbstractC0996p.m3832a(kotlinType), factory, mode, typeMappingConfiguration, abstractC6073q, writeGenericType);
        }
        C0485s c0485s = C0485s.f1585a;
        Object objM25661b = AbstractC6056J.m25661b(c0485s, kotlinType, factory, mode);
        if (objM25661b != null) {
            Object objM25660a = AbstractC6056J.m25660a(factory, objM25661b, mode.m25656d());
            writeGenericType.mo741k(kotlinType, objM25660a, mode);
            return objM25660a;
        }
        InterfaceC0418v0 interfaceC0418v0Mo1242L0 = kotlinType.mo1242L0();
        if (interfaceC0418v0Mo1242L0 instanceof C0366Q) {
            C0366Q c0366q = (C0366Q) interfaceC0418v0Mo1242L0;
            AbstractC0367S abstractC0367SM1395i = c0366q.m1395i();
            if (abstractC0367SM1395i == null) {
                abstractC0367SM1395i = typeMappingConfiguration.mo25647b(c0366q.mo1399p());
            }
            return m25737d(AbstractC0889d.m3401D(abstractC0367SM1395i), factory, mode, typeMappingConfiguration, abstractC6073q, writeGenericType);
        }
        InterfaceC1399h interfaceC1399hMo267q = interfaceC0418v0Mo1242L0.mo267q();
        if (interfaceC1399hMo267q == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + kotlinType);
        }
        if (C0564l.m2303m(interfaceC1399hMo267q)) {
            Object objMo25791c = factory.mo25791c("error/NonExistentClass");
            typeMappingConfiguration.mo25646a(kotlinType, (InterfaceC1393e) interfaceC1399hMo267q);
            return objMo25791c;
        }
        boolean z10 = interfaceC1399hMo267q instanceof InterfaceC1393e;
        if (z10 && AbstractC0989i.m3729d0(kotlinType)) {
            if (kotlinType.mo1240J0().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            InterfaceC0338B0 interfaceC0338B0 = (InterfaceC0338B0) kotlinType.mo1240J0().get(0);
            AbstractC0367S type = interfaceC0338B0.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            if (interfaceC0338B0.mo1267b() == EnumC0362N0.IN_VARIANCE) {
                objM25737d = factory.mo25791c("java/lang/Object");
            } else {
                EnumC0362N0 enumC0362N0Mo1267b = interfaceC0338B0.mo1267b();
                Intrinsics.checkNotNullExpressionValue(enumC0362N0Mo1267b, "getProjectionKind(...)");
                objM25737d = m25737d(type, factory, mode.m25658f(enumC0362N0Mo1267b, true), typeMappingConfiguration, abstractC6073q, writeGenericType);
            }
            return factory.mo25790b('[' + factory.mo25789a(objM25737d));
        }
        if (!z10) {
            if (interfaceC1399hMo267q instanceof InterfaceC1410m0) {
                AbstractC0367S abstractC0367SM3418o = AbstractC0889d.m3418o((InterfaceC1410m0) interfaceC1399hMo267q);
                if (kotlinType.mo1243M0()) {
                    abstractC0367SM3418o = AbstractC0889d.m3399B(abstractC0367SM3418o);
                }
                return m25737d(abstractC0367SM3418o, factory, mode, typeMappingConfiguration, null, AbstractC1567i.m5880l());
            }
            if ((interfaceC1399hMo267q instanceof InterfaceC1408l0) && mode.m25654b()) {
                return m25737d(((InterfaceC1408l0) interfaceC1399hMo267q).mo173T(), factory, mode, typeMappingConfiguration, abstractC6073q, writeGenericType);
            }
            throw new UnsupportedOperationException("Unknown type " + kotlinType);
        }
        if (AbstractC8500k.m36754b(interfaceC1399hMo267q) && !mode.m25655c() && (abstractC0367S = (AbstractC0367S) AbstractC0349H.m1320a(c0485s, kotlinType)) != null) {
            return m25737d(abstractC0367S, factory, mode.m25659g(), typeMappingConfiguration, abstractC6073q, writeGenericType);
        }
        if (mode.m25657e() && AbstractC0989i.m3739m0((InterfaceC1393e) interfaceC1399hMo267q)) {
            objMo25651f = factory.mo25794f();
        } else {
            InterfaceC1393e interfaceC1393e = (InterfaceC1393e) interfaceC1399hMo267q;
            InterfaceC1393e interfaceC1393eMo2263a = interfaceC1393e.mo2263a();
            Intrinsics.checkNotNullExpressionValue(interfaceC1393eMo2263a, "getOriginal(...)");
            objMo25651f = typeMappingConfiguration.mo25651f(interfaceC1393eMo2263a);
            if (objMo25651f == null) {
                if (interfaceC1393e.mo237i() == EnumC1395f.ENUM_ENTRY) {
                    InterfaceC1409m interfaceC1409mMo230b = interfaceC1393e.mo230b();
                    Intrinsics.m34620e(interfaceC1409mMo230b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    interfaceC1393e = (InterfaceC1393e) interfaceC1409mMo230b;
                }
                InterfaceC1393e interfaceC1393eMo2263a2 = interfaceC1393e.mo2263a();
                Intrinsics.checkNotNullExpressionValue(interfaceC1393eMo2263a2, "getOriginal(...)");
                objMo25651f = factory.mo25791c(m25734a(interfaceC1393eMo2263a2, typeMappingConfiguration));
            }
        }
        writeGenericType.mo741k(kotlinType, objMo25651f, mode);
        return objMo25651f;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Object m25738e(AbstractC0367S abstractC0367S, InterfaceC6076t interfaceC6076t, C6055I c6055i, InterfaceC6053G interfaceC6053G, AbstractC6073q abstractC6073q, InterfaceC9350n interfaceC9350n, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            interfaceC9350n = AbstractC1567i.m5880l();
        }
        return m25737d(abstractC0367S, interfaceC6076t, c6055i, interfaceC6053G, abstractC6073q, interfaceC9350n);
    }
}
