package p045D8;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.EnumC8077q;
import kotlin.reflect.InterfaceC8065e;
import kotlin.reflect.InterfaceC8075o;
import kotlin.reflect.KTypeProjection;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p034C9.C0342D0;
import p034C9.C0370V;
import p034C9.C0396k0;
import p034C9.C0410r0;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0418v0;
import p069F8.C0679U0;
import p069F8.C0687Y0;
import p069F8.InterfaceC0686Y;
import p082G9.InterfaceC0834m;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1410m0;
import p462l8.C8206k;

/* JADX INFO: renamed from: D8.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0465d {

    /* JADX INFO: renamed from: D8.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1555a;

        static {
            int[] iArr = new int[EnumC8077q.values().length];
            try {
                iArr[EnumC8077q.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC8077q.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC8077q.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f1555a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    private static final AbstractC0382d0 m1772a(C0410r0 c0410r0, InterfaceC0418v0 interfaceC0418v0, List list, boolean z10) {
        InterfaceC0834m c0396k0;
        List parameters = interfaceC0418v0.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(list, 10));
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.m34537w();
            }
            KTypeProjection kTypeProjection = (KTypeProjection) obj;
            C0679U0 c0679u0 = (C0679U0) kTypeProjection.m34725c();
            AbstractC0367S abstractC0367SM2696y = c0679u0 != null ? c0679u0.m2696y() : null;
            EnumC8077q enumC8077qM34726d = kTypeProjection.m34726d();
            int i12 = enumC8077qM34726d == null ? -1 : a.f1555a[enumC8077qM34726d.ordinal()];
            if (i12 == -1) {
                Object obj2 = parameters.get(i10);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                c0396k0 = new C0396k0((InterfaceC1410m0) obj2);
            } else if (i12 == 1) {
                EnumC0362N0 enumC0362N0 = EnumC0362N0.INVARIANT;
                Intrinsics.m34619d(abstractC0367SM2696y);
                c0396k0 = new C0342D0(enumC0362N0, abstractC0367SM2696y);
            } else if (i12 == 2) {
                EnumC0362N0 enumC0362N1 = EnumC0362N0.IN_VARIANCE;
                Intrinsics.m34619d(abstractC0367SM2696y);
                c0396k0 = new C0342D0(enumC0362N1, abstractC0367SM2696y);
            } else {
                if (i12 != 3) {
                    throw new C8206k();
                }
                EnumC0362N0 enumC0362N2 = EnumC0362N0.OUT_VARIANCE;
                Intrinsics.m34619d(abstractC0367SM2696y);
                c0396k0 = new C0342D0(enumC0362N2, abstractC0367SM2696y);
            }
            arrayList.add(c0396k0);
            i10 = i11;
        }
        return C0370V.m1412k(c0410r0, interfaceC0418v0, arrayList, z10, null, 16, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final InterfaceC8075o m1773b(InterfaceC8065e interfaceC8065e, List arguments, boolean z10, List annotations) {
        InterfaceC1399h interfaceC1399hMo2702h;
        Intrinsics.checkNotNullParameter(interfaceC8065e, "<this>");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Function0 function0 = null;
        Object[] objArr = 0;
        InterfaceC0686Y interfaceC0686Y = interfaceC8065e instanceof InterfaceC0686Y ? (InterfaceC0686Y) interfaceC8065e : null;
        if (interfaceC0686Y == null || (interfaceC1399hMo2702h = interfaceC0686Y.mo2702h()) == null) {
            throw new C0687Y0("Cannot create type for an unsupported classifier: " + interfaceC8065e + " (" + interfaceC8065e.getClass() + ')');
        }
        InterfaceC0418v0 interfaceC0418v0Mo240k = interfaceC1399hMo2702h.mo240k();
        Intrinsics.checkNotNullExpressionValue(interfaceC0418v0Mo240k, "getTypeConstructor(...)");
        List parameters = interfaceC0418v0Mo240k.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        if (parameters.size() == arguments.size()) {
            return new C0679U0(m1772a(annotations.isEmpty() ? C0410r0.f1427b.m1560k() : C0410r0.f1427b.m1560k(), interfaceC0418v0Mo240k, arguments, z10), function0, 2, objArr == true ? 1 : 0);
        }
        throw new IllegalArgumentException("Class declares " + parameters.size() + " type parameters, but " + arguments.size() + " were provided.");
    }
}
