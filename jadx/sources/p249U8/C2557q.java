package p249U8;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.AbstractC8092j;
import kotlin.sequences.Sequence;
import p034C9.AbstractC0367S;
import p034C9.C0336A0;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1398g0;
import p141L8.InterfaceC1424t0;
import p273W8.C2771e;
import p309Z8.C3167i;
import p309Z8.C3169k;
import p498o9.C8504o;
import p498o9.InterfaceC8499j;

/* JADX INFO: renamed from: U8.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2557q implements InterfaceC8499j {

    /* JADX INFO: renamed from: U8.q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9119a;

        static {
            int[] iArr = new int[C8504o.i.a.values().length];
            try {
                iArr[C8504o.i.a.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f9119a = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final AbstractC0367S m9963d(InterfaceC1424t0 interfaceC1424t0) {
        return interfaceC1424t0.getType();
    }

    @Override // p498o9.InterfaceC8499j
    /* JADX INFO: renamed from: a */
    public InterfaceC8499j.a mo9964a() {
        return InterfaceC8499j.a.SUCCESS_ONLY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p498o9.InterfaceC8499j
    /* JADX INFO: renamed from: b */
    public InterfaceC8499j.b mo9965b(InterfaceC1385a superDescriptor, InterfaceC1385a subDescriptor, InterfaceC1393e interfaceC1393e) {
        Intrinsics.checkNotNullParameter(superDescriptor, "superDescriptor");
        Intrinsics.checkNotNullParameter(subDescriptor, "subDescriptor");
        if (subDescriptor instanceof C2771e) {
            C2771e c2771e = (C2771e) subDescriptor;
            List typeParameters = c2771e.getTypeParameters();
            Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
            if (typeParameters.isEmpty()) {
                C8504o.i iVarM36799w = C8504o.m36799w(superDescriptor, subDescriptor);
                C0336A0 c0336a0 = null;
                Object[] objArr = 0;
                if ((iVarM36799w != null ? iVarM36799w.m36818c() : null) != null) {
                    return InterfaceC8499j.b.UNKNOWN;
                }
                List listMo2278h = c2771e.mo2278h();
                Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
                Sequence sequenceI = AbstractC8092j.m34795I(CollectionsKt.m34269X(listMo2278h), C2556p.f9118a);
                AbstractC0367S returnType = c2771e.getReturnType();
                Intrinsics.m34619d(returnType);
                Sequence sequenceL = AbstractC8092j.m34798L(sequenceI, returnType);
                InterfaceC1390c0 interfaceC1390c0Mo2279h0 = c2771e.mo2279h0();
                for (AbstractC0367S abstractC0367S : AbstractC8092j.m34797K(sequenceL, CollectionsKt.m34531q(interfaceC1390c0Mo2279h0 != null ? interfaceC1390c0Mo2279h0.getType() : null))) {
                    if (!abstractC0367S.mo1240J0().isEmpty() && !(abstractC0367S.mo1379O0() instanceof C3169k)) {
                        return InterfaceC8499j.b.UNKNOWN;
                    }
                }
                InterfaceC1385a interfaceC1385aBuild = (InterfaceC1385a) superDescriptor.mo177c(new C3167i(c0336a0, 1, objArr == true ? 1 : 0).m1282c());
                if (interfaceC1385aBuild == null) {
                    return InterfaceC8499j.b.UNKNOWN;
                }
                if (interfaceC1385aBuild instanceof InterfaceC1398g0) {
                    InterfaceC1398g0 interfaceC1398g0 = (InterfaceC1398g0) interfaceC1385aBuild;
                    List typeParameters2 = interfaceC1398g0.getTypeParameters();
                    Intrinsics.checkNotNullExpressionValue(typeParameters2, "getTypeParameters(...)");
                    if (!typeParameters2.isEmpty()) {
                        interfaceC1385aBuild = interfaceC1398g0.mo2237t().mo2251m(CollectionsKt.m34527m()).build();
                        Intrinsics.m34619d(interfaceC1385aBuild);
                    }
                }
                C8504o.i.a aVarM36818c = C8504o.f32204f.m36805F(interfaceC1385aBuild, subDescriptor, false).m36818c();
                Intrinsics.checkNotNullExpressionValue(aVarM36818c, "getResult(...)");
                return a.f9119a[aVarM36818c.ordinal()] == 1 ? InterfaceC8499j.b.OVERRIDABLE : InterfaceC8499j.b.UNKNOWN;
            }
        }
        return InterfaceC8499j.b.UNKNOWN;
    }
}
