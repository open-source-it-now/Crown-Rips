package p141L8;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.AbstractC8092j;
import p237T8.EnumC2380d;
import p449k9.C7918b;
import p449k9.C7922f;
import p498o9.AbstractC8508s;

/* JADX INFO: renamed from: L8.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1433y {
    /* JADX INFO: renamed from: b */
    public static final InterfaceC1393e m5290b(InterfaceC1367H interfaceC1367H, C7918b classId) {
        Intrinsics.checkNotNullParameter(interfaceC1367H, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        InterfaceC1399h interfaceC1399hM5291c = m5291c(interfaceC1367H, classId);
        if (interfaceC1399hM5291c instanceof InterfaceC1393e) {
            return (InterfaceC1393e) interfaceC1399hM5291c;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC1399h m5291c(InterfaceC1367H interfaceC1367H, C7918b classId) {
        Intrinsics.checkNotNullParameter(interfaceC1367H, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        InterfaceC1367H interfaceC1367HM36825a = AbstractC8508s.m36825a(interfaceC1367H);
        if (interfaceC1367HM36825a == null) {
            InterfaceC1380V interfaceC1380VMo2262Z = interfaceC1367H.mo2262Z(classId.m34139f());
            List listM34151e = classId.m34140g().m34151e();
            InterfaceC1399h interfaceC1399hMo153e = interfaceC1380VMo2262Z.mo5194p().mo153e((C7922f) CollectionsKt.m34288j0(listM34151e), EnumC2380d.FROM_DESERIALIZATION);
            if (interfaceC1399hMo153e == null) {
                return null;
            }
            for (C7922f c7922f : listM34151e.subList(1, listM34151e.size())) {
                if (!(interfaceC1399hMo153e instanceof InterfaceC1393e)) {
                    return null;
                }
                InterfaceC1399h interfaceC1399hMo153e2 = ((InterfaceC1393e) interfaceC1399hMo153e).mo5209w0().mo153e(c7922f, EnumC2380d.FROM_DESERIALIZATION);
                interfaceC1399hMo153e = interfaceC1399hMo153e2 instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1399hMo153e2 : null;
                if (interfaceC1399hMo153e == null) {
                    return null;
                }
            }
            return interfaceC1399hMo153e;
        }
        InterfaceC1380V interfaceC1380VMo2262Z2 = interfaceC1367HM36825a.mo2262Z(classId.m34139f());
        List listM34151e2 = classId.m34140g().m34151e();
        InterfaceC1399h interfaceC1399hMo153e3 = interfaceC1380VMo2262Z2.mo5194p().mo153e((C7922f) CollectionsKt.m34288j0(listM34151e2), EnumC2380d.FROM_DESERIALIZATION);
        if (interfaceC1399hMo153e3 == null) {
            interfaceC1399hMo153e3 = null;
            break;
        }
        for (C7922f c7922f2 : listM34151e2.subList(1, listM34151e2.size())) {
            if (interfaceC1399hMo153e3 instanceof InterfaceC1393e) {
                InterfaceC1399h interfaceC1399hMo153e4 = ((InterfaceC1393e) interfaceC1399hMo153e3).mo5209w0().mo153e(c7922f2, EnumC2380d.FROM_DESERIALIZATION);
                interfaceC1399hMo153e3 = interfaceC1399hMo153e4 instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1399hMo153e4 : null;
                if (interfaceC1399hMo153e3 != null) {
                }
            }
            interfaceC1399hMo153e3 = null;
        }
        if (interfaceC1399hMo153e3 != null) {
            return interfaceC1399hMo153e3;
        }
        InterfaceC1380V interfaceC1380VMo2262Z3 = interfaceC1367H.mo2262Z(classId.m34139f());
        List listM34151e3 = classId.m34140g().m34151e();
        InterfaceC1399h interfaceC1399hMo153e5 = interfaceC1380VMo2262Z3.mo5194p().mo153e((C7922f) CollectionsKt.m34288j0(listM34151e3), EnumC2380d.FROM_DESERIALIZATION);
        if (interfaceC1399hMo153e5 == null) {
            return null;
        }
        for (C7922f c7922f3 : listM34151e3.subList(1, listM34151e3.size())) {
            if (!(interfaceC1399hMo153e5 instanceof InterfaceC1393e)) {
                return null;
            }
            InterfaceC1399h interfaceC1399hMo153e6 = ((InterfaceC1393e) interfaceC1399hMo153e5).mo5209w0().mo153e(c7922f3, EnumC2380d.FROM_DESERIALIZATION);
            interfaceC1399hMo153e5 = interfaceC1399hMo153e6 instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1399hMo153e6 : null;
            if (interfaceC1399hMo153e5 == null) {
                return null;
            }
        }
        return interfaceC1399hMo153e5;
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC1393e m5292d(InterfaceC1367H interfaceC1367H, C7918b classId, C1372M notFoundClasses) {
        Intrinsics.checkNotNullParameter(interfaceC1367H, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        InterfaceC1393e interfaceC1393eM5290b = m5290b(interfaceC1367H, classId);
        return interfaceC1393eM5290b != null ? interfaceC1393eM5290b : notFoundClasses.m5174d(classId, AbstractC8092j.m34803Q(AbstractC8092j.m34795I(AbstractC8092j.m34781n(classId, new C8042x() { // from class: L8.y.a
            @Override // kotlin.jvm.internal.C8042x, kotlin.reflect.InterfaceC8073m
            public Object get(Object obj) {
                return ((C7918b) obj).m34138e();
            }
        }), C1431x.f4649a)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final int m5293e(C7918b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC1408l0 m5294f(InterfaceC1367H interfaceC1367H, C7918b classId) {
        Intrinsics.checkNotNullParameter(interfaceC1367H, "<this>");
        Intrinsics.checkNotNullParameter(classId, "classId");
        InterfaceC1399h interfaceC1399hM5291c = m5291c(interfaceC1367H, classId);
        if (interfaceC1399hM5291c instanceof InterfaceC1408l0) {
            return (InterfaceC1408l0) interfaceC1399hM5291c;
        }
        return null;
    }
}
