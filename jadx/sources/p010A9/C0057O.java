package p010A9;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1398g0;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1434z;
import p153M8.InterfaceC1548h;
import p177O8.AbstractC1879s;
import p177O8.C1851O;
import p386f9.C6515j;
import p410h9.C6773h;
import p410h9.C6774i;
import p410h9.InterfaceC6769d;
import p449k9.C7922f;

/* JADX INFO: renamed from: A9.O */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0057O extends C1851O implements InterfaceC0063b {

    /* JADX INFO: renamed from: K */
    private final C6515j f282K;

    /* JADX INFO: renamed from: L */
    private final InterfaceC6769d f283L;

    /* JADX INFO: renamed from: M */
    private final C6773h f284M;

    /* JADX INFO: renamed from: N */
    private final C6774i f285N;

    /* JADX INFO: renamed from: O */
    private final InterfaceC0080s f286O;

    public /* synthetic */ C0057O(InterfaceC1409m interfaceC1409m, InterfaceC1398g0 interfaceC1398g0, InterfaceC1548h interfaceC1548h, C7922f c7922f, InterfaceC1387b.a aVar, C6515j c6515j, InterfaceC6769d interfaceC6769d, C6773h c6773h, C6774i c6774i, InterfaceC0080s interfaceC0080s, InterfaceC1400h0 interfaceC1400h0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC1409m, interfaceC1398g0, interfaceC1548h, c7922f, aVar, c6515j, interfaceC6769d, c6773h, c6774i, interfaceC0080s, (i10 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? null : interfaceC1400h0);
    }

    @Override // p177O8.C1851O, p177O8.AbstractC1879s
    /* JADX INFO: renamed from: J0 */
    protected AbstractC1879s mo191m1(InterfaceC1409m newOwner, InterfaceC1434z interfaceC1434z, InterfaceC1387b.a kind, C7922f c7922f, InterfaceC1548h annotations, InterfaceC1400h0 source) {
        C7922f c7922f2;
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(source, "source");
        InterfaceC1398g0 interfaceC1398g0 = (InterfaceC1398g0) interfaceC1434z;
        if (c7922f == null) {
            C7922f name = getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            c7922f2 = name;
        } else {
            c7922f2 = c7922f;
        }
        C0057O c0057o = new C0057O(newOwner, interfaceC1398g0, annotations, c7922f2, kind, mo161D(), mo164W(), mo163Q(), m170o1(), mo165Y(), source);
        c0057o.mo7293W0(mo7287O0());
        return c0057o;
    }

    @Override // p010A9.InterfaceC0081t
    /* JADX INFO: renamed from: Q */
    public C6773h mo163Q() {
        return this.f284M;
    }

    @Override // p010A9.InterfaceC0081t
    /* JADX INFO: renamed from: W */
    public InterfaceC6769d mo164W() {
        return this.f283L;
    }

    @Override // p010A9.InterfaceC0081t
    /* JADX INFO: renamed from: Y */
    public InterfaceC0080s mo165Y() {
        return this.f286O;
    }

    @Override // p010A9.InterfaceC0081t
    /* JADX INFO: renamed from: n1, reason: merged with bridge method [inline-methods] */
    public C6515j mo161D() {
        return this.f282K;
    }

    /* JADX INFO: renamed from: o1 */
    public C6774i m170o1() {
        return this.f285N;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0057O(InterfaceC1409m containingDeclaration, InterfaceC1398g0 interfaceC1398g0, InterfaceC1548h annotations, C7922f name, InterfaceC1387b.a kind, C6515j proto, InterfaceC6769d nameResolver, C6773h typeTable, C6774i versionRequirementTable, InterfaceC0080s interfaceC0080s, InterfaceC1400h0 interfaceC1400h0) {
        super(containingDeclaration, interfaceC1398g0, annotations, name, kind, interfaceC1400h0 == null ? InterfaceC1400h0.f4611a : interfaceC1400h0);
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        this.f282K = proto;
        this.f283L = nameResolver;
        this.f284M = typeTable;
        this.f285N = versionRequirementTable;
        this.f286O = interfaceC0080s;
    }
}
