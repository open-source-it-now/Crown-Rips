package p285X8;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p022B9.InterfaceC0199h;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1410m0;
import p154M9.AbstractC1559a;
import p297Y8.C3033c0;
import p336b9.InterfaceC4037y;
import p336b9.InterfaceC4038z;

/* JADX INFO: renamed from: X8.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2875m implements InterfaceC2878p {

    /* JADX INFO: renamed from: a */
    private final C2873k f10301a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1409m f10302b;

    /* JADX INFO: renamed from: c */
    private final int f10303c;

    /* JADX INFO: renamed from: d */
    private final Map f10304d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0199h f10305e;

    public C2875m(C2873k c10, InterfaceC1409m containingDeclaration, InterfaceC4038z typeParameterOwner, int i10) {
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(typeParameterOwner, "typeParameterOwner");
        this.f10301a = c10;
        this.f10302b = containingDeclaration;
        this.f10303c = i10;
        this.f10304d = AbstractC1559a.m5854d(typeParameterOwner.getTypeParameters());
        this.f10305e = c10.m11230e().mo772i(new C2874l(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final C3033c0 m11234c(C2875m c2875m, InterfaceC4037y typeParameter) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        Integer num = (Integer) c2875m.f10304d.get(typeParameter);
        if (num == null) {
            return null;
        }
        return new C3033c0(AbstractC2865c.m11188k(AbstractC2865c.m11181d(c2875m.f10301a, c2875m), c2875m.f10302b.getAnnotations()), typeParameter, c2875m.f10303c + num.intValue(), c2875m.f10302b);
    }

    @Override // p285X8.InterfaceC2878p
    /* JADX INFO: renamed from: a */
    public InterfaceC1410m0 mo11235a(InterfaceC4037y javaTypeParameter) {
        Intrinsics.checkNotNullParameter(javaTypeParameter, "javaTypeParameter");
        C3033c0 c3033c0 = (C3033c0) this.f10305e.invoke(javaTypeParameter);
        return c3033c0 != null ? c3033c0 : this.f10301a.m11231f().mo11235a(javaTypeParameter);
    }
}
