package p010A9;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1407l;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1434z;
import p153M8.InterfaceC1548h;
import p177O8.C1869i;
import p386f9.C6510e;
import p410h9.C6773h;
import p410h9.C6774i;
import p410h9.InterfaceC6769d;
import p449k9.C7922f;

/* JADX INFO: renamed from: A9.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0064c extends C1869i implements InterfaceC0063b {

    /* JADX INFO: renamed from: L */
    private final C6510e f302L;

    /* JADX INFO: renamed from: M */
    private final InterfaceC6769d f303M;

    /* JADX INFO: renamed from: N */
    private final C6773h f304N;

    /* JADX INFO: renamed from: O */
    private final C6774i f305O;

    /* JADX INFO: renamed from: P */
    private final InterfaceC0080s f306P;

    public /* synthetic */ C0064c(InterfaceC1393e interfaceC1393e, InterfaceC1407l interfaceC1407l, InterfaceC1548h interfaceC1548h, boolean z10, InterfaceC1387b.a aVar, C6510e c6510e, InterfaceC6769d interfaceC6769d, C6773h c6773h, C6774i c6774i, InterfaceC0080s interfaceC0080s, InterfaceC1400h0 interfaceC1400h0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC1393e, interfaceC1407l, interfaceC1548h, z10, aVar, c6510e, interfaceC6769d, c6773h, c6774i, interfaceC0080s, (i10 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? null : interfaceC1400h0);
    }

    @Override // p177O8.AbstractC1879s, p141L8.InterfaceC1434z
    /* JADX INFO: renamed from: N */
    public boolean mo190N() {
        return false;
    }

    @Override // p010A9.InterfaceC0081t
    /* JADX INFO: renamed from: Q */
    public C6773h mo163Q() {
        return this.f304N;
    }

    @Override // p010A9.InterfaceC0081t
    /* JADX INFO: renamed from: W */
    public InterfaceC6769d mo164W() {
        return this.f303M;
    }

    @Override // p010A9.InterfaceC0081t
    /* JADX INFO: renamed from: Y */
    public InterfaceC0080s mo165Y() {
        return this.f306P;
    }

    @Override // p177O8.AbstractC1879s, p141L8.InterfaceC1363D
    public boolean isExternal() {
        return false;
    }

    @Override // p177O8.AbstractC1879s, p141L8.InterfaceC1434z
    public boolean isInline() {
        return false;
    }

    @Override // p177O8.AbstractC1879s, p141L8.InterfaceC1434z
    public boolean isSuspend() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p177O8.C1869i
    /* JADX INFO: renamed from: q1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C0064c mo191m1(InterfaceC1409m newOwner, InterfaceC1434z interfaceC1434z, InterfaceC1387b.a kind, C7922f c7922f, InterfaceC1548h annotations, InterfaceC1400h0 source) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(source, "source");
        C0064c c0064c = new C0064c((InterfaceC1393e) newOwner, (InterfaceC1407l) interfaceC1434z, annotations, this.f6664K, kind, mo161D(), mo164W(), mo163Q(), m194s1(), mo165Y(), source);
        c0064c.mo7293W0(mo7287O0());
        return c0064c;
    }

    @Override // p010A9.InterfaceC0081t
    /* JADX INFO: renamed from: r1, reason: merged with bridge method [inline-methods] */
    public C6510e mo161D() {
        return this.f302L;
    }

    /* JADX INFO: renamed from: s1 */
    public C6774i m194s1() {
        return this.f305O;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0064c(InterfaceC1393e containingDeclaration, InterfaceC1407l interfaceC1407l, InterfaceC1548h annotations, boolean z10, InterfaceC1387b.a kind, C6510e proto, InterfaceC6769d nameResolver, C6773h typeTable, C6774i versionRequirementTable, InterfaceC0080s interfaceC0080s, InterfaceC1400h0 interfaceC1400h0) {
        super(containingDeclaration, interfaceC1407l, annotations, z10, kind, interfaceC1400h0 == null ? InterfaceC1400h0.f4611a : interfaceC1400h0);
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        this.f302L = proto;
        this.f303M = nameResolver;
        this.f304N = typeTable;
        this.f305O = versionRequirementTable;
        this.f306P = interfaceC0080s;
    }
}
