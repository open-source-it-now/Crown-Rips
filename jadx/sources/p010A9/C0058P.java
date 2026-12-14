package p010A9;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p022B9.InterfaceC0205n;
import p034C9.AbstractC0346F0;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0371W;
import p034C9.AbstractC0382d0;
import p034C9.C0348G0;
import p034C9.EnumC0362N0;
import p141L8.AbstractC1418q0;
import p141L8.AbstractC1425u;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1408l0;
import p141L8.InterfaceC1409m;
import p153M8.InterfaceC1548h;
import p177O8.AbstractC1867g;
import p386f9.C6524s;
import p410h9.C6773h;
import p410h9.C6774i;
import p410h9.InterfaceC6769d;
import p449k9.C7922f;

/* JADX INFO: renamed from: A9.P */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0058P extends AbstractC1867g implements InterfaceC0081t {

    /* JADX INFO: renamed from: q */
    private final C6524s f287q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC6769d f288r;

    /* JADX INFO: renamed from: s */
    private final C6773h f289s;

    /* JADX INFO: renamed from: t */
    private final C6774i f290t;

    /* JADX INFO: renamed from: u */
    private final InterfaceC0080s f291u;

    /* JADX INFO: renamed from: v */
    private AbstractC0382d0 f292v;

    /* JADX INFO: renamed from: w */
    private AbstractC0382d0 f293w;

    /* JADX INFO: renamed from: x */
    private List f294x;

    /* JADX INFO: renamed from: y */
    private AbstractC0382d0 f295y;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0058P(InterfaceC0205n storageManager, InterfaceC1409m containingDeclaration, InterfaceC1548h annotations, C7922f name, AbstractC1425u visibility, C6524s proto, InterfaceC6769d nameResolver, C6773h typeTable, C6774i versionRequirementTable, InterfaceC0080s interfaceC0080s) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        InterfaceC1400h0 NO_SOURCE = InterfaceC1400h0.f4611a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        super(storageManager, containingDeclaration, annotations, name, NO_SOURCE, visibility);
        this.f287q = proto;
        this.f288r = nameResolver;
        this.f289s = typeTable;
        this.f290t = versionRequirementTable;
        this.f291u = interfaceC0080s;
    }

    @Override // p177O8.AbstractC1867g
    /* JADX INFO: renamed from: P0 */
    protected List mo171P0() {
        List list = this.f294x;
        if (list != null) {
            return list;
        }
        Intrinsics.m34635t("typeConstructorParameters");
        return null;
    }

    @Override // p010A9.InterfaceC0081t
    /* JADX INFO: renamed from: Q */
    public C6773h mo163Q() {
        return this.f289s;
    }

    @Override // p010A9.InterfaceC0081t
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public C6524s mo161D() {
        return this.f287q;
    }

    @Override // p141L8.InterfaceC1408l0
    /* JADX INFO: renamed from: T */
    public AbstractC0382d0 mo173T() {
        AbstractC0382d0 abstractC0382d0 = this.f293w;
        if (abstractC0382d0 != null) {
            return abstractC0382d0;
        }
        Intrinsics.m34635t("expandedType");
        return null;
    }

    /* JADX INFO: renamed from: T0 */
    public C6774i m174T0() {
        return this.f290t;
    }

    /* JADX INFO: renamed from: U0 */
    public final void m175U0(List declaredTypeParameters, AbstractC0382d0 underlyingType, AbstractC0382d0 expandedType) {
        Intrinsics.checkNotNullParameter(declaredTypeParameters, "declaredTypeParameters");
        Intrinsics.checkNotNullParameter(underlyingType, "underlyingType");
        Intrinsics.checkNotNullParameter(expandedType, "expandedType");
        m7235Q0(declaredTypeParameters);
        this.f292v = underlyingType;
        this.f293w = expandedType;
        this.f294x = AbstractC1418q0.m5242g(this);
        this.f295y = m7232K0();
    }

    @Override // p141L8.InterfaceC1404j0
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public InterfaceC1408l0 mo177c(C0348G0 substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        if (substitutor.m1312k()) {
            return this;
        }
        InterfaceC0205n interfaceC0205nM7236e0 = m7236e0();
        InterfaceC1409m interfaceC1409mMo230b = mo230b();
        Intrinsics.checkNotNullExpressionValue(interfaceC1409mMo230b, "getContainingDeclaration(...)");
        InterfaceC1548h annotations = getAnnotations();
        Intrinsics.checkNotNullExpressionValue(annotations, "<get-annotations>(...)");
        C7922f name = getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        C0058P c0058p = new C0058P(interfaceC0205nM7236e0, interfaceC1409mMo230b, annotations, name, getVisibility(), mo161D(), mo164W(), mo163Q(), m174T0(), mo165Y());
        List listMo243u = mo243u();
        AbstractC0382d0 abstractC0382d0Mo178d0 = mo178d0();
        EnumC0362N0 enumC0362N0 = EnumC0362N0.INVARIANT;
        AbstractC0367S abstractC0367SM1314n = substitutor.m1314n(abstractC0382d0Mo178d0, enumC0362N0);
        Intrinsics.checkNotNullExpressionValue(abstractC0367SM1314n, "safeSubstitute(...)");
        AbstractC0382d0 abstractC0382d0M1287a = AbstractC0346F0.m1287a(abstractC0367SM1314n);
        AbstractC0367S abstractC0367SM1314n2 = substitutor.m1314n(mo173T(), enumC0362N0);
        Intrinsics.checkNotNullExpressionValue(abstractC0367SM1314n2, "safeSubstitute(...)");
        c0058p.m175U0(listMo243u, abstractC0382d0M1287a, AbstractC0346F0.m1287a(abstractC0367SM1314n2));
        return c0058p;
    }

    @Override // p010A9.InterfaceC0081t
    /* JADX INFO: renamed from: W */
    public InterfaceC6769d mo164W() {
        return this.f288r;
    }

    @Override // p010A9.InterfaceC0081t
    /* JADX INFO: renamed from: Y */
    public InterfaceC0080s mo165Y() {
        return this.f291u;
    }

    @Override // p141L8.InterfaceC1408l0
    /* JADX INFO: renamed from: d0 */
    public AbstractC0382d0 mo178d0() {
        AbstractC0382d0 abstractC0382d0 = this.f292v;
        if (abstractC0382d0 != null) {
            return abstractC0382d0;
        }
        Intrinsics.m34635t("underlyingType");
        return null;
    }

    @Override // p141L8.InterfaceC1408l0
    /* JADX INFO: renamed from: q */
    public InterfaceC1393e mo179q() {
        if (AbstractC0371W.m1420a(mo173T())) {
            return null;
        }
        InterfaceC1399h interfaceC1399hMo267q = mo173T().mo1242L0().mo267q();
        if (interfaceC1399hMo267q instanceof InterfaceC1393e) {
            return (InterfaceC1393e) interfaceC1399hMo267q;
        }
        return null;
    }

    @Override // p141L8.InterfaceC1399h
    /* JADX INFO: renamed from: s */
    public AbstractC0382d0 mo180s() {
        AbstractC0382d0 abstractC0382d0 = this.f295y;
        if (abstractC0382d0 != null) {
            return abstractC0382d0;
        }
        Intrinsics.m34635t("defaultTypeImpl");
        return null;
    }
}
