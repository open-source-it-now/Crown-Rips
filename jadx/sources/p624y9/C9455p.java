package p624y9;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p010A9.InterfaceC0080s;
import p022B9.InterfaceC0205n;
import p141L8.InterfaceC1409m;
import p410h9.AbstractC6766a;
import p410h9.AbstractC6775j;
import p410h9.C6773h;
import p410h9.C6774i;
import p410h9.InterfaceC6769d;

/* JADX INFO: renamed from: y9.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9455p {

    /* JADX INFO: renamed from: a */
    private final C9453n f35406a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6769d f35407b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1409m f35408c;

    /* JADX INFO: renamed from: d */
    private final C6773h f35409d;

    /* JADX INFO: renamed from: e */
    private final C6774i f35410e;

    /* JADX INFO: renamed from: f */
    private final AbstractC6766a f35411f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC0080s f35412g;

    /* JADX INFO: renamed from: h */
    private final C9437X f35413h;

    /* JADX INFO: renamed from: i */
    private final C9425K f35414i;

    public C9455p(C9453n components, InterfaceC6769d nameResolver, InterfaceC1409m containingDeclaration, C6773h typeTable, C6774i versionRequirementTable, AbstractC6766a metadataVersion, InterfaceC0080s interfaceC0080s, C9437X c9437x, List typeParameters) {
        String strMo283c;
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(typeParameters, "typeParameters");
        this.f35406a = components;
        this.f35407b = nameResolver;
        this.f35408c = containingDeclaration;
        this.f35409d = typeTable;
        this.f35410e = versionRequirementTable;
        this.f35411f = metadataVersion;
        this.f35412g = interfaceC0080s;
        this.f35413h = new C9437X(this, c9437x, typeParameters, "Deserializer for \"" + containingDeclaration.getName() + '\"', (interfaceC0080s == null || (strMo283c = interfaceC0080s.mo283c()) == null) ? "[container not found]" : strMo283c);
        this.f35414i = new C9425K(this);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C9455p m40215b(C9455p c9455p, InterfaceC1409m interfaceC1409m, List list, InterfaceC6769d interfaceC6769d, C6773h c6773h, C6774i c6774i, AbstractC6766a abstractC6766a, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            interfaceC6769d = c9455p.f35407b;
        }
        InterfaceC6769d interfaceC6769d2 = interfaceC6769d;
        if ((i10 & 8) != 0) {
            c6773h = c9455p.f35409d;
        }
        C6773h c6773h2 = c6773h;
        if ((i10 & 16) != 0) {
            c6774i = c9455p.f35410e;
        }
        C6774i c6774i2 = c6774i;
        if ((i10 & 32) != 0) {
            abstractC6766a = c9455p.f35411f;
        }
        return c9455p.m40216a(interfaceC1409m, list, interfaceC6769d2, c6773h2, c6774i2, abstractC6766a);
    }

    /* JADX INFO: renamed from: a */
    public final C9455p m40216a(InterfaceC1409m descriptor, List typeParameterProtos, InterfaceC6769d nameResolver, C6773h typeTable, C6774i versionRequirementTable, AbstractC6766a metadataVersion) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(typeParameterProtos, "typeParameterProtos");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        return new C9455p(this.f35406a, nameResolver, descriptor, typeTable, AbstractC6775j.m29673b(metadataVersion) ? versionRequirementTable : this.f35410e, metadataVersion, this.f35412g, this.f35413h, typeParameterProtos);
    }

    /* JADX INFO: renamed from: c */
    public final C9453n m40217c() {
        return this.f35406a;
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC0080s m40218d() {
        return this.f35412g;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC1409m m40219e() {
        return this.f35408c;
    }

    /* JADX INFO: renamed from: f */
    public final C9425K m40220f() {
        return this.f35414i;
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC6769d m40221g() {
        return this.f35407b;
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC0205n m40222h() {
        return this.f35406a.m40206u();
    }

    /* JADX INFO: renamed from: i */
    public final C9437X m40223i() {
        return this.f35413h;
    }

    /* JADX INFO: renamed from: j */
    public final C6773h m40224j() {
        return this.f35409d;
    }

    /* JADX INFO: renamed from: k */
    public final C6774i m40225k() {
        return this.f35410e;
    }
}
