package p624y9;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import p010A9.InterfaceC0080s;
import p022B9.InterfaceC0205n;
import p034C9.C0421x;
import p046D9.InterfaceC0482p;
import p141L8.C1372M;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1373N;
import p141L8.InterfaceC1374O;
import p141L8.InterfaceC1393e;
import p165N8.InterfaceC1744a;
import p165N8.InterfaceC1746c;
import p237T8.InterfaceC2379c;
import p410h9.AbstractC6766a;
import p410h9.C6773h;
import p410h9.C6774i;
import p410h9.InterfaceC6769d;
import p449k9.C7918b;
import p474m9.C8294g;
import p574u9.InterfaceC9164a;

/* JADX INFO: renamed from: y9.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9453n {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0205n f35384a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1367H f35385b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC9454o f35386c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC9449j f35387d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC9444e f35388e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC1374O f35389f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC9416B f35390g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC9462w f35391h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC2379c f35392i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC9463x f35393j;

    /* JADX INFO: renamed from: k */
    private final Iterable f35394k;

    /* JADX INFO: renamed from: l */
    private final C1372M f35395l;

    /* JADX INFO: renamed from: m */
    private final InterfaceC9452m f35396m;

    /* JADX INFO: renamed from: n */
    private final InterfaceC1744a f35397n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC1746c f35398o;

    /* JADX INFO: renamed from: p */
    private final C8294g f35399p;

    /* JADX INFO: renamed from: q */
    private final InterfaceC0482p f35400q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC9164a f35401r;

    /* JADX INFO: renamed from: s */
    private final List f35402s;

    /* JADX INFO: renamed from: t */
    private final InterfaceC9461v f35403t;

    /* JADX INFO: renamed from: u */
    private final C9451l f35404u;

    public C9453n(InterfaceC0205n storageManager, InterfaceC1367H moduleDescriptor, InterfaceC9454o configuration, InterfaceC9449j classDataFinder, InterfaceC9444e annotationAndConstantLoader, InterfaceC1374O packageFragmentProvider, InterfaceC9416B localClassifierTypeSettings, InterfaceC9462w errorReporter, InterfaceC2379c lookupTracker, InterfaceC9463x flexibleTypeDeserializer, Iterable fictitiousClassDescriptorFactories, C1372M notFoundClasses, InterfaceC9452m contractDeserializer, InterfaceC1744a additionalClassPartsProvider, InterfaceC1746c platformDependentDeclarationFilter, C8294g extensionRegistryLite, InterfaceC0482p kotlinTypeChecker, InterfaceC9164a samConversionResolver, List typeAttributeTranslators, InterfaceC9461v enumEntriesDeserializationSupport) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(classDataFinder, "classDataFinder");
        Intrinsics.checkNotNullParameter(annotationAndConstantLoader, "annotationAndConstantLoader");
        Intrinsics.checkNotNullParameter(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics.checkNotNullParameter(localClassifierTypeSettings, "localClassifierTypeSettings");
        Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
        Intrinsics.checkNotNullParameter(lookupTracker, "lookupTracker");
        Intrinsics.checkNotNullParameter(flexibleTypeDeserializer, "flexibleTypeDeserializer");
        Intrinsics.checkNotNullParameter(fictitiousClassDescriptorFactories, "fictitiousClassDescriptorFactories");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(contractDeserializer, "contractDeserializer");
        Intrinsics.checkNotNullParameter(additionalClassPartsProvider, "additionalClassPartsProvider");
        Intrinsics.checkNotNullParameter(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics.checkNotNullParameter(extensionRegistryLite, "extensionRegistryLite");
        Intrinsics.checkNotNullParameter(kotlinTypeChecker, "kotlinTypeChecker");
        Intrinsics.checkNotNullParameter(samConversionResolver, "samConversionResolver");
        Intrinsics.checkNotNullParameter(typeAttributeTranslators, "typeAttributeTranslators");
        Intrinsics.checkNotNullParameter(enumEntriesDeserializationSupport, "enumEntriesDeserializationSupport");
        this.f35384a = storageManager;
        this.f35385b = moduleDescriptor;
        this.f35386c = configuration;
        this.f35387d = classDataFinder;
        this.f35388e = annotationAndConstantLoader;
        this.f35389f = packageFragmentProvider;
        this.f35390g = localClassifierTypeSettings;
        this.f35391h = errorReporter;
        this.f35392i = lookupTracker;
        this.f35393j = flexibleTypeDeserializer;
        this.f35394k = fictitiousClassDescriptorFactories;
        this.f35395l = notFoundClasses;
        this.f35396m = contractDeserializer;
        this.f35397n = additionalClassPartsProvider;
        this.f35398o = platformDependentDeclarationFilter;
        this.f35399p = extensionRegistryLite;
        this.f35400q = kotlinTypeChecker;
        this.f35401r = samConversionResolver;
        this.f35402s = typeAttributeTranslators;
        this.f35403t = enumEntriesDeserializationSupport;
        this.f35404u = new C9451l(this);
    }

    /* JADX INFO: renamed from: a */
    public final C9455p m40186a(InterfaceC1373N descriptor, InterfaceC6769d nameResolver, C6773h typeTable, C6774i versionRequirementTable, AbstractC6766a metadataVersion, InterfaceC0080s interfaceC0080s) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        return new C9455p(this, nameResolver, descriptor, typeTable, versionRequirementTable, metadataVersion, interfaceC0080s, null, CollectionsKt.m34527m());
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC1393e m40187b(C7918b classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        return C9451l.m40179f(this.f35404u, classId, null, 2, null);
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC1744a m40188c() {
        return this.f35397n;
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC9444e m40189d() {
        return this.f35388e;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC9449j m40190e() {
        return this.f35387d;
    }

    /* JADX INFO: renamed from: f */
    public final C9451l m40191f() {
        return this.f35404u;
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC9454o m40192g() {
        return this.f35386c;
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC9452m m40193h() {
        return this.f35396m;
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC9461v m40194i() {
        return this.f35403t;
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC9462w m40195j() {
        return this.f35391h;
    }

    /* JADX INFO: renamed from: k */
    public final C8294g m40196k() {
        return this.f35399p;
    }

    /* JADX INFO: renamed from: l */
    public final Iterable m40197l() {
        return this.f35394k;
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC9463x m40198m() {
        return this.f35393j;
    }

    /* JADX INFO: renamed from: n */
    public final InterfaceC0482p m40199n() {
        return this.f35400q;
    }

    /* JADX INFO: renamed from: o */
    public final InterfaceC9416B m40200o() {
        return this.f35390g;
    }

    /* JADX INFO: renamed from: p */
    public final InterfaceC2379c m40201p() {
        return this.f35392i;
    }

    /* JADX INFO: renamed from: q */
    public final InterfaceC1367H m40202q() {
        return this.f35385b;
    }

    /* JADX INFO: renamed from: r */
    public final C1372M m40203r() {
        return this.f35395l;
    }

    /* JADX INFO: renamed from: s */
    public final InterfaceC1374O m40204s() {
        return this.f35389f;
    }

    /* JADX INFO: renamed from: t */
    public final InterfaceC1746c m40205t() {
        return this.f35398o;
    }

    /* JADX INFO: renamed from: u */
    public final InterfaceC0205n m40206u() {
        return this.f35384a;
    }

    /* JADX INFO: renamed from: v */
    public final List m40207v() {
        return this.f35402s;
    }

    public /* synthetic */ C9453n(InterfaceC0205n interfaceC0205n, InterfaceC1367H interfaceC1367H, InterfaceC9454o interfaceC9454o, InterfaceC9449j interfaceC9449j, InterfaceC9444e interfaceC9444e, InterfaceC1374O interfaceC1374O, InterfaceC9416B interfaceC9416B, InterfaceC9462w interfaceC9462w, InterfaceC2379c interfaceC2379c, InterfaceC9463x interfaceC9463x, Iterable iterable, C1372M c1372m, InterfaceC9452m interfaceC9452m, InterfaceC1744a interfaceC1744a, InterfaceC1746c interfaceC1746c, C8294g c8294g, InterfaceC0482p interfaceC0482p, InterfaceC9164a interfaceC9164a, List list, InterfaceC9461v interfaceC9461v, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC0205n, interfaceC1367H, interfaceC9454o, interfaceC9449j, interfaceC9444e, interfaceC1374O, interfaceC9416B, interfaceC9462w, interfaceC2379c, interfaceC9463x, iterable, c1372m, interfaceC9452m, (i10 & 8192) != 0 ? InterfaceC1744a.a.f5761a : interfaceC1744a, (i10 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? InterfaceC1746c.a.f5762a : interfaceC1746c, c8294g, (65536 & i10) != 0 ? InterfaceC0482p.f1578b.m1902a() : interfaceC0482p, interfaceC9164a, (262144 & i10) != 0 ? CollectionsKt.m34519e(C0421x.f1459a) : list, (i10 & 524288) != 0 ? InterfaceC9461v.a.f35425a : interfaceC9461v);
    }
}
