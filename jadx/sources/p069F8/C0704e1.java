package p069F8;

import java.io.IOException;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8070j;
import p034C9.AbstractC0367S;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1424t0;
import p141L8.InterfaceC1434z;
import p449k9.C7922f;
import p462l8.C8206k;
import p486n9.AbstractC8369n;

/* JADX INFO: renamed from: F8.e1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0704e1 {

    /* JADX INFO: renamed from: a */
    public static final C0704e1 f2304a = new C0704e1();

    /* JADX INFO: renamed from: b */
    private static final AbstractC8369n f2305b = AbstractC8369n.f31650h;

    /* JADX INFO: renamed from: F8.e1$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2306a;

        static {
            int[] iArr = new int[InterfaceC8070j.a.values().length];
            try {
                iArr[InterfaceC8070j.a.EXTENSION_RECEIVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC8070j.a.INSTANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InterfaceC8070j.a.VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f2306a = iArr;
        }
    }

    private C0704e1() {
    }

    /* JADX INFO: renamed from: c */
    private final void m2835c(StringBuilder sb2, InterfaceC1390c0 interfaceC1390c0) {
        if (interfaceC1390c0 != null) {
            AbstractC0367S type = interfaceC1390c0.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            sb2.append(m2844l(type));
            sb2.append(".");
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m2836d(StringBuilder sb2, InterfaceC1385a interfaceC1385a) {
        InterfaceC1390c0 interfaceC1390c0M2898i = AbstractC0719j1.m2898i(interfaceC1385a);
        InterfaceC1390c0 interfaceC1390c0Mo2279h0 = interfaceC1385a.mo2279h0();
        m2835c(sb2, interfaceC1390c0M2898i);
        boolean z10 = (interfaceC1390c0M2898i == null || interfaceC1390c0Mo2279h0 == null) ? false : true;
        if (z10) {
            sb2.append("(");
        }
        m2835c(sb2, interfaceC1390c0Mo2279h0);
        if (z10) {
            sb2.append(")");
        }
    }

    /* JADX INFO: renamed from: e */
    private final String m2837e(InterfaceC1385a interfaceC1385a) {
        if (interfaceC1385a instanceof InterfaceC1384Z) {
            return m2843k((InterfaceC1384Z) interfaceC1385a);
        }
        if (interfaceC1385a instanceof InterfaceC1434z) {
            return m2840f((InterfaceC1434z) interfaceC1385a);
        }
        throw new IllegalStateException(("Illegal callable: " + interfaceC1385a).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final CharSequence m2838g(InterfaceC1424t0 interfaceC1424t0) {
        C0704e1 c0704e1 = f2304a;
        AbstractC0367S type = interfaceC1424t0.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return c0704e1.m2844l(type);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final CharSequence m2839i(InterfaceC1424t0 interfaceC1424t0) {
        C0704e1 c0704e1 = f2304a;
        AbstractC0367S type = interfaceC1424t0.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return c0704e1.m2844l(type);
    }

    /* JADX INFO: renamed from: f */
    public final String m2840f(InterfaceC1434z descriptor) throws IOException {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("fun ");
        C0704e1 c0704e1 = f2304a;
        c0704e1.m2836d(sb2, descriptor);
        AbstractC8369n abstractC8369n = f2305b;
        C7922f name = descriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        sb2.append(abstractC8369n.mo35973R(name, true));
        List listMo2278h = descriptor.mo2278h();
        Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
        CollectionsKt___CollectionsKt.m34294p0(listMo2278h, sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) == 0 ? ")" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : C0698c1.f2287a);
        sb2.append(": ");
        AbstractC0367S returnType = descriptor.getReturnType();
        Intrinsics.m34619d(returnType);
        sb2.append(c0704e1.m2844l(returnType));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: h */
    public final String m2841h(InterfaceC1434z invoke) throws IOException {
        Intrinsics.checkNotNullParameter(invoke, "invoke");
        StringBuilder sb2 = new StringBuilder();
        C0704e1 c0704e1 = f2304a;
        c0704e1.m2836d(sb2, invoke);
        List listMo2278h = invoke.mo2278h();
        Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
        CollectionsKt___CollectionsKt.m34294p0(listMo2278h, sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) == 0 ? ")" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : C0701d1.f2301a);
        sb2.append(" -> ");
        AbstractC0367S returnType = invoke.getReturnType();
        Intrinsics.m34619d(returnType);
        sb2.append(c0704e1.m2844l(returnType));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: j */
    public final String m2842j(C0750y0 parameter) {
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        StringBuilder sb2 = new StringBuilder();
        int i10 = a.f2306a[parameter.mo2984i().ordinal()];
        if (i10 == 1) {
            sb2.append("extension receiver parameter");
        } else if (i10 == 2) {
            sb2.append("instance parameter");
        } else {
            if (i10 != 3) {
                throw new C8206k();
            }
            sb2.append("parameter #" + parameter.getIndex() + ' ' + parameter.getName());
        }
        sb2.append(" of ");
        sb2.append(f2304a.m2837e(parameter.m2985q().mo2664Z()));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: k */
    public final String m2843k(InterfaceC1384Z descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(descriptor.mo2276f0() ? "var " : "val ");
        C0704e1 c0704e1 = f2304a;
        c0704e1.m2836d(sb2, descriptor);
        AbstractC8369n abstractC8369n = f2305b;
        C7922f name = descriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        sb2.append(abstractC8369n.mo35973R(name, true));
        sb2.append(": ");
        AbstractC0367S type = descriptor.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        sb2.append(c0704e1.m2844l(type));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: l */
    public final String m2844l(AbstractC0367S type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return f2305b.mo35974S(type);
    }
}
