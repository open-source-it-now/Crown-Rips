package p058E9;

import java.util.List;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p022B9.C0197f;
import p034C9.AbstractC0344E0;
import p034C9.C0348G0;
import p046D9.AbstractC0473g;
import p141L8.AbstractC1423t;
import p141L8.EnumC1364E;
import p141L8.EnumC1395f;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1400h0;
import p153M8.InterfaceC1548h;
import p177O8.C1869i;
import p177O8.C1871k;
import p449k9.C7922f;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: E9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0553a extends C1871k {
    /* JADX WARN: Illegal instructions before constructor call */
    public C0553a(C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C0564l c0564l = C0564l.f1952a;
        InterfaceC1367H interfaceC1367HM2311i = c0564l.m2311i();
        EnumC1364E enumC1364E = EnumC1364E.OPEN;
        EnumC1395f enumC1395f = EnumC1395f.CLASS;
        List listM = CollectionsKt.m34527m();
        InterfaceC1400h0 interfaceC1400h0 = InterfaceC1400h0.f4611a;
        super(interfaceC1367HM2311i, name, enumC1364E, enumC1395f, listM, interfaceC1400h0, false, C0197f.f704e);
        C1869i c1869iM7245l1 = C1869i.m7245l1(this, InterfaceC1548h.f5150g.m5836b(), true, interfaceC1400h0);
        c1869iM7245l1.m7250o1(CollectionsKt.m34527m(), AbstractC1423t.f4622d);
        Intrinsics.checkNotNullExpressionValue(c1869iM7245l1, "apply(...)");
        InterfaceC9262k interfaceC9262kM2301b = C0564l.m2301b(EnumC0560h.SCOPE_FOR_ERROR_CLASS, c1869iM7245l1.getName().toString(), "");
        EnumC0563k enumC0563k = EnumC0563k.f1947y0;
        c1869iM7245l1.m7298e1(new C0561i(c0564l.m2307e(enumC0563k, new String[0]), interfaceC9262kM2301b, enumC0563k, null, false, new String[0], 24, null));
        m7254I0(interfaceC9262kM2301b, AbstractC7953V.m34363d(c1869iM7245l1), c1869iM7245l1);
    }

    @Override // p177O8.AbstractC1861a, p141L8.InterfaceC1404j0
    /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
    public InterfaceC1393e mo177c(C0348G0 substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        return this;
    }

    @Override // p177O8.C1871k
    public String toString() {
        String strM34183b = getName().m34183b();
        Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
        return strM34183b;
    }

    @Override // p177O8.AbstractC1861a, p177O8.AbstractC1886z
    /* JADX INFO: renamed from: x */
    public InterfaceC9262k mo2231x(AbstractC0344E0 typeSubstitution, AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(typeSubstitution, "typeSubstitution");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return C0564l.m2301b(EnumC0560h.SCOPE_FOR_ERROR_CLASS, getName().toString(), typeSubstitution.toString());
    }
}
