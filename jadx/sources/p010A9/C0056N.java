package p010A9;

import kotlin.jvm.internal.Intrinsics;
import p141L8.AbstractC1425u;
import p141L8.EnumC1364E;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1409m;
import p153M8.InterfaceC1548h;
import p177O8.C1847K;
import p386f9.C6520o;
import p410h9.AbstractC6767b;
import p410h9.C6773h;
import p410h9.C6774i;
import p410h9.InterfaceC6769d;
import p449k9.C7922f;

/* JADX INFO: renamed from: A9.N */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0056N extends C1847K implements InterfaceC0063b {

    /* JADX INFO: renamed from: I */
    private final C6520o f277I;

    /* JADX INFO: renamed from: J */
    private final InterfaceC6769d f278J;

    /* JADX INFO: renamed from: K */
    private final C6773h f279K;

    /* JADX INFO: renamed from: L */
    private final C6774i f280L;

    /* JADX INFO: renamed from: M */
    private final InterfaceC0080s f281M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0056N(InterfaceC1409m containingDeclaration, InterfaceC1384Z interfaceC1384Z, InterfaceC1548h annotations, EnumC1364E modality, AbstractC1425u visibility, boolean z10, C7922f name, InterfaceC1387b.a kind, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, C6520o proto, InterfaceC6769d nameResolver, C6773h typeTable, C6774i versionRequirementTable, InterfaceC0080s interfaceC0080s) {
        super(containingDeclaration, interfaceC1384Z, annotations, modality, visibility, z10, name, kind, InterfaceC1400h0.f4611a, z11, z12, z15, false, z13, z14);
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(modality, "modality");
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        this.f277I = proto;
        this.f278J = nameResolver;
        this.f279K = typeTable;
        this.f280L = versionRequirementTable;
        this.f281M = interfaceC0080s;
    }

    @Override // p177O8.C1847K
    /* JADX INFO: renamed from: N0 */
    protected C1847K mo162N0(InterfaceC1409m newOwner, EnumC1364E newModality, AbstractC1425u newVisibility, InterfaceC1384Z interfaceC1384Z, InterfaceC1387b.a kind, C7922f newName, InterfaceC1400h0 source) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(newModality, "newModality");
        Intrinsics.checkNotNullParameter(newVisibility, "newVisibility");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(newName, "newName");
        Intrinsics.checkNotNullParameter(source, "source");
        return new C0056N(newOwner, interfaceC1384Z, getAnnotations(), newModality, newVisibility, mo2276f0(), newName, kind, mo2284o0(), isConst(), isExternal(), mo2272M(), mo225K(), mo161D(), mo164W(), mo163Q(), m167e1(), mo165Y());
    }

    @Override // p010A9.InterfaceC0081t
    /* JADX INFO: renamed from: Q */
    public C6773h mo163Q() {
        return this.f279K;
    }

    @Override // p010A9.InterfaceC0081t
    /* JADX INFO: renamed from: W */
    public InterfaceC6769d mo164W() {
        return this.f278J;
    }

    @Override // p010A9.InterfaceC0081t
    /* JADX INFO: renamed from: Y */
    public InterfaceC0080s mo165Y() {
        return this.f281M;
    }

    @Override // p010A9.InterfaceC0081t
    /* JADX INFO: renamed from: d1, reason: merged with bridge method [inline-methods] */
    public C6520o mo161D() {
        return this.f277I;
    }

    /* JADX INFO: renamed from: e1 */
    public C6774i m167e1() {
        return this.f280L;
    }

    @Override // p177O8.C1847K, p141L8.InterfaceC1363D
    public boolean isExternal() {
        Boolean boolMo29626d = AbstractC6767b.f26802E.mo29626d(mo161D().m28323f0());
        Intrinsics.checkNotNullExpressionValue(boolMo29626d, "get(...)");
        return boolMo29626d.booleanValue();
    }
}
