package p057E8;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import kotlin.reflect.InterfaceC8065e;
import kotlin.reflect.InterfaceC8075o;
import kotlin.reflect.InterfaceC8076p;
import p069F8.C0679U0;
import p069F8.C0687Y0;
import p141L8.EnumC1395f;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;

/* JADX INFO: renamed from: E8.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0550b {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC8064d m2220a(InterfaceC8065e interfaceC8065e) {
        Object obj;
        InterfaceC8064d interfaceC8064dM2221b;
        Intrinsics.checkNotNullParameter(interfaceC8065e, "<this>");
        if (interfaceC8065e instanceof InterfaceC8064d) {
            return (InterfaceC8064d) interfaceC8065e;
        }
        if (!(interfaceC8065e instanceof InterfaceC8076p)) {
            throw new C0687Y0("Cannot calculate JVM erasure for type: " + interfaceC8065e);
        }
        List upperBounds = ((InterfaceC8076p) interfaceC8065e).getUpperBounds();
        Iterator it = upperBounds.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InterfaceC8075o interfaceC8075o = (InterfaceC8075o) next;
            Intrinsics.m34620e(interfaceC8075o, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
            InterfaceC1399h interfaceC1399hMo267q = ((C0679U0) interfaceC8075o).m2696y().mo1242L0().mo267q();
            InterfaceC1393e interfaceC1393e = interfaceC1399hMo267q instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1399hMo267q : null;
            if (interfaceC1393e != null && interfaceC1393e.mo237i() != EnumC1395f.INTERFACE && interfaceC1393e.mo237i() != EnumC1395f.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        InterfaceC8075o interfaceC8075o2 = (InterfaceC8075o) obj;
        if (interfaceC8075o2 == null) {
            interfaceC8075o2 = (InterfaceC8075o) CollectionsKt.firstOrNull(upperBounds);
        }
        return (interfaceC8075o2 == null || (interfaceC8064dM2221b = m2221b(interfaceC8075o2)) == null) ? C8010F.m34599b(Object.class) : interfaceC8064dM2221b;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC8064d m2221b(InterfaceC8075o interfaceC8075o) {
        InterfaceC8064d interfaceC8064dM2220a;
        Intrinsics.checkNotNullParameter(interfaceC8075o, "<this>");
        InterfaceC8065e interfaceC8065eMo2694j = interfaceC8075o.mo2694j();
        if (interfaceC8065eMo2694j != null && (interfaceC8064dM2220a = m2220a(interfaceC8065eMo2694j)) != null) {
            return interfaceC8064dM2220a;
        }
        throw new C0687Y0("Cannot calculate JVM erasure for type: " + interfaceC8075o);
    }
}
