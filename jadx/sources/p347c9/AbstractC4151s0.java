package p347c9;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p046D9.C0485s;
import p129K8.C1250d;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p153M8.C1555o;
import p153M8.InterfaceC1548h;
import p249U8.AbstractC2528I;
import p449k9.C7919c;

/* JADX INFO: renamed from: c9.s0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC4151s0 {

    /* JADX INFO: renamed from: a */
    private static final InterfaceC1548h f16909a;

    /* JADX INFO: renamed from: b */
    private static final C4124f f16910b;

    /* JADX INFO: renamed from: c9.s0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16911a;

        static {
            int[] iArr = new int[EnumC4134k.values().length];
            try {
                iArr[EnumC4134k.NULLABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4134k.NOT_NULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f16911a = iArr;
        }
    }

    static {
        C7919c ENHANCED_NULLABILITY_ANNOTATION = AbstractC2528I.f9013v;
        Intrinsics.checkNotNullExpressionValue(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
        f16909a = new C4124f(ENHANCED_NULLABILITY_ANNOTATION);
        C7919c ENHANCED_MUTABILITY_ANNOTATION = AbstractC2528I.f9014w;
        Intrinsics.checkNotNullExpressionValue(ENHANCED_MUTABILITY_ANNOTATION, "ENHANCED_MUTABILITY_ANNOTATION");
        f16910b = new C4124f(ENHANCED_MUTABILITY_ANNOTATION);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final InterfaceC1548h m18698e(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? new C1555o(CollectionsKt.m34262T0(list)) : (InterfaceC1548h) CollectionsKt.m34248F0(list);
        }
        throw new IllegalStateException("At least one Annotations object expected");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final InterfaceC1399h m18699f(InterfaceC1399h interfaceC1399h, C4128h c4128h, EnumC4145p0 enumC4145p0) {
        C1250d c1250d = C1250d.f4118a;
        if (!AbstractC4147q0.m18691a(enumC4145p0) || !(interfaceC1399h instanceof InterfaceC1393e)) {
            return null;
        }
        if (c4128h.m18643e() == EnumC4130i.READ_ONLY && enumC4145p0 == EnumC4145p0.FLEXIBLE_LOWER) {
            InterfaceC1393e interfaceC1393e = (InterfaceC1393e) interfaceC1399h;
            if (c1250d.m4699c(interfaceC1393e)) {
                return c1250d.m4697a(interfaceC1393e);
            }
        }
        if (c4128h.m18643e() == EnumC4130i.MUTABLE && enumC4145p0 == EnumC4145p0.FLEXIBLE_UPPER) {
            InterfaceC1393e interfaceC1393e2 = (InterfaceC1393e) interfaceC1399h;
            if (c1250d.m4700d(interfaceC1393e2)) {
                return c1250d.m4698b(interfaceC1393e2);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final InterfaceC1548h m18700g() {
        return f16909a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Boolean m18701h(C4128h c4128h, EnumC4145p0 enumC4145p0) {
        if (!AbstractC4147q0.m18691a(enumC4145p0)) {
            return null;
        }
        EnumC4134k enumC4134kM18644f = c4128h.m18644f();
        int i10 = enumC4134kM18644f == null ? -1 : a.f16911a[enumC4134kM18644f.ordinal()];
        if (i10 == 1) {
            return Boolean.TRUE;
        }
        if (i10 != 2) {
            return null;
        }
        return Boolean.FALSE;
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m18702i(AbstractC0367S abstractC0367S) {
        Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
        return AbstractC4153t0.m18705c(C0485s.f1585a, abstractC0367S);
    }
}
