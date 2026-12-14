package p309Z8;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0345F;
import p034C9.AbstractC0347G;
import p034C9.AbstractC0354J0;
import p034C9.AbstractC0367S;
import p034C9.C0336A0;
import p034C9.C0342D0;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0338B0;
import p141L8.InterfaceC1410m0;
import p462l8.C8206k;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: Z8.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3165g extends AbstractC0345F {

    /* JADX INFO: renamed from: Z8.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11286a;

        static {
            int[] iArr = new int[EnumC3161c.values().length];
            try {
                iArr[EnumC3161c.FLEXIBLE_LOWER_BOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3161c.FLEXIBLE_UPPER_BOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3161c.INFLEXIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f11286a = iArr;
        }
    }

    @Override // p034C9.AbstractC0345F
    /* JADX INFO: renamed from: a */
    public InterfaceC0338B0 mo1286a(InterfaceC1410m0 parameter, AbstractC0347G typeAttr, C0336A0 typeParameterUpperBoundEraser, AbstractC0367S erasedUpperBound) {
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        Intrinsics.checkNotNullParameter(typeAttr, "typeAttr");
        Intrinsics.checkNotNullParameter(typeParameterUpperBoundEraser, "typeParameterUpperBoundEraser");
        Intrinsics.checkNotNullParameter(erasedUpperBound, "erasedUpperBound");
        if (!(typeAttr instanceof C3159a)) {
            return super.mo1286a(parameter, typeAttr, typeParameterUpperBoundEraser, erasedUpperBound);
        }
        C3159a c3159aM12304l = (C3159a) typeAttr;
        if (!c3159aM12304l.m12301i()) {
            c3159aM12304l = c3159aM12304l.m12304l(EnumC3161c.INFLEXIBLE);
        }
        int i10 = a.f11286a[c3159aM12304l.m12299g().ordinal()];
        if (i10 == 1) {
            return new C0342D0(EnumC0362N0.INVARIANT, erasedUpperBound);
        }
        if (i10 != 2 && i10 != 3) {
            throw new C8206k();
        }
        if (!parameter.mo5205n().m1381b()) {
            return new C0342D0(EnumC0362N0.INVARIANT, AbstractC9005e.m38595m(parameter).m3763I());
        }
        List parameters = erasedUpperBound.mo1242L0().getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        if (!parameters.isEmpty()) {
            return new C0342D0(EnumC0362N0.OUT_VARIANCE, erasedUpperBound);
        }
        InterfaceC0338B0 interfaceC0338B0M1359t = AbstractC0354J0.m1359t(parameter, c3159aM12304l);
        Intrinsics.m34619d(interfaceC0338B0M1359t);
        return interfaceC0338B0M1359t;
    }
}
