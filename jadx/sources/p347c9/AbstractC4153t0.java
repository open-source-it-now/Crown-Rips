package p347c9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p034C9.InterfaceC0350H0;
import p082G9.InterfaceC0830i;
import p249U8.AbstractC2528I;
import p449k9.C7919c;

/* JADX INFO: renamed from: c9.t0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC4153t0 {
    /* JADX INFO: renamed from: a */
    public static final C4128h m18703a(C4128h c4128h, Collection superQualifiers, boolean z10, boolean z11, boolean z12) {
        EnumC4134k enumC4134kM18707e;
        Intrinsics.checkNotNullParameter(c4128h, "<this>");
        Intrinsics.checkNotNullParameter(superQualifiers, "superQualifiers");
        ArrayList arrayList = new ArrayList();
        Iterator it = superQualifiers.iterator();
        while (it.hasNext()) {
            EnumC4134k enumC4134kM18704b = m18704b((C4128h) it.next());
            if (enumC4134kM18704b != null) {
                arrayList.add(enumC4134kM18704b);
            }
        }
        EnumC4134k enumC4134kM18707e2 = m18707e(CollectionsKt.m34272Y0(arrayList), m18704b(c4128h), z10);
        if (enumC4134kM18707e2 == null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = superQualifiers.iterator();
            while (it2.hasNext()) {
                EnumC4134k enumC4134kM18644f = ((C4128h) it2.next()).m18644f();
                if (enumC4134kM18644f != null) {
                    arrayList2.add(enumC4134kM18644f);
                }
            }
            enumC4134kM18707e = m18707e(CollectionsKt.m34272Y0(arrayList2), c4128h.m18644f(), z10);
        } else {
            enumC4134kM18707e = enumC4134kM18707e2;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = superQualifiers.iterator();
        while (it3.hasNext()) {
            EnumC4130i enumC4130iM18643e = ((C4128h) it3.next()).m18643e();
            if (enumC4130iM18643e != null) {
                arrayList3.add(enumC4130iM18643e);
            }
        }
        EnumC4130i enumC4130i = (EnumC4130i) m18708f(CollectionsKt.m34272Y0(arrayList3), EnumC4130i.MUTABLE, EnumC4130i.READ_ONLY, c4128h.m18643e(), z10);
        if (enumC4134kM18707e == null || z12 || (z11 && enumC4134kM18707e == EnumC4134k.NULLABLE)) {
            enumC4134kM18707e = null;
        }
        boolean z13 = false;
        boolean z14 = enumC4134kM18707e != null && enumC4134kM18707e2 == null;
        if (enumC4134kM18707e == EnumC4134k.NOT_NULL) {
            if (m18706d(c4128h, z14)) {
                z13 = true;
                break;
            }
            if (!superQualifiers.isEmpty()) {
                Iterator it4 = superQualifiers.iterator();
                while (it4.hasNext()) {
                    if (m18706d((C4128h) it4.next(), z14)) {
                        z13 = true;
                        break;
                    }
                }
            }
        }
        return new C4128h(enumC4134kM18707e, enumC4130i, z13, z14);
    }

    /* JADX INFO: renamed from: b */
    private static final EnumC4134k m18704b(C4128h c4128h) {
        if (c4128h.m18645g()) {
            return null;
        }
        return c4128h.m18644f();
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m18705c(InterfaceC0350H0 interfaceC0350H0, InterfaceC0830i type) {
        Intrinsics.checkNotNullParameter(interfaceC0350H0, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        C7919c ENHANCED_NULLABILITY_ANNOTATION = AbstractC2528I.f9013v;
        Intrinsics.checkNotNullExpressionValue(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        return interfaceC0350H0.mo1324m0(type, ENHANCED_NULLABILITY_ANNOTATION);
    }

    /* JADX INFO: renamed from: d */
    private static final boolean m18706d(C4128h c4128h, boolean z10) {
        return c4128h.m18645g() == z10 && c4128h.m18642d();
    }

    /* JADX INFO: renamed from: e */
    private static final EnumC4134k m18707e(Set set, EnumC4134k enumC4134k, boolean z10) {
        EnumC4134k enumC4134k2 = EnumC4134k.FORCE_FLEXIBILITY;
        return enumC4134k == enumC4134k2 ? enumC4134k2 : (EnumC4134k) m18708f(set, EnumC4134k.NOT_NULL, EnumC4134k.NULLABLE, enumC4134k, z10);
    }

    /* JADX INFO: renamed from: f */
    private static final Object m18708f(Set set, Object obj, Object obj2, Object obj3, boolean z10) {
        Set setY0;
        Object obj4;
        if (!z10) {
            if (obj3 != null && (setY0 = CollectionsKt.m34272Y0(AbstractC7953V.m34373n(set, obj3))) != null) {
                set = setY0;
            }
            return CollectionsKt.m34249G0(set);
        }
        if (set.contains(obj)) {
            obj4 = obj;
        } else {
            obj4 = set.contains(obj2) ? obj2 : null;
        }
        if (Intrinsics.m34617b(obj4, obj) && Intrinsics.m34617b(obj3, obj2)) {
            return null;
        }
        return obj3 == null ? obj4 : obj3;
    }
}
