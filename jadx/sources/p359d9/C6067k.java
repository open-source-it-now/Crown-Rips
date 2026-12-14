package p359d9;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p022B9.C0197f;
import p022B9.InterfaceC0205n;
import p046D9.InterfaceC0482p;
import p070F9.C0753a;
import p105I8.AbstractC0989i;
import p129K8.C1257k;
import p129K8.C1269w;
import p141L8.C1372M;
import p141L8.InterfaceC1367H;
import p165N8.InterfaceC1744a;
import p165N8.InterfaceC1746c;
import p177O8.C1842F;
import p177O8.C1872l;
import p237T8.InterfaceC2379c;
import p249U8.InterfaceC2561u;
import p261V8.InterfaceC2732j;
import p285X8.C2872j;
import p285X8.C2877o;
import p322a9.InterfaceC3240b;
import p410h9.C6768c;
import p436j9.C7802h;
import p449k9.C7922f;
import p561t9.C9060c;
import p574u9.C9165b;
import p624y9.C9453n;
import p624y9.C9465z;
import p624y9.InterfaceC9416B;
import p624y9.InterfaceC9452m;
import p624y9.InterfaceC9454o;
import p624y9.InterfaceC9462w;

/* JADX INFO: renamed from: d9.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6067k {

    /* JADX INFO: renamed from: b */
    public static final a f22983b = new a(null);

    /* JADX INFO: renamed from: a */
    private final C9453n f22984a;

    /* JADX INFO: renamed from: d9.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: d9.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9592a {

            /* JADX INFO: renamed from: a */
            private final C6067k f22985a;

            /* JADX INFO: renamed from: b */
            private final C6070n f22986b;

            public C9592a(C6067k deserializationComponentsForJava, C6070n deserializedDescriptorResolver) {
                Intrinsics.checkNotNullParameter(deserializationComponentsForJava, "deserializationComponentsForJava");
                Intrinsics.checkNotNullParameter(deserializedDescriptorResolver, "deserializedDescriptorResolver");
                this.f22985a = deserializationComponentsForJava;
                this.f22986b = deserializedDescriptorResolver;
            }

            /* JADX INFO: renamed from: a */
            public final C6067k m25741a() {
                return this.f22985a;
            }

            /* JADX INFO: renamed from: b */
            public final C6070n m25742b() {
                return this.f22986b;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C9592a m25740a(InterfaceC6078v kotlinClassFinder, InterfaceC6078v jvmBuiltInsKotlinClassFinder, InterfaceC2561u javaClassFinder, String moduleName, InterfaceC9462w errorReporter, InterfaceC3240b javaSourceElementFactory) {
            Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
            Intrinsics.checkNotNullParameter(jvmBuiltInsKotlinClassFinder, "jvmBuiltInsKotlinClassFinder");
            Intrinsics.checkNotNullParameter(javaClassFinder, "javaClassFinder");
            Intrinsics.checkNotNullParameter(moduleName, "moduleName");
            Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
            Intrinsics.checkNotNullParameter(javaSourceElementFactory, "javaSourceElementFactory");
            C0197f c0197f = new C0197f("DeserializationComponentsForJava.ModuleData");
            C1257k c1257k = new C1257k(c0197f, C1257k.a.FROM_DEPENDENCIES);
            C7922f c7922fM34182k = C7922f.m34182k('<' + moduleName + '>');
            Intrinsics.checkNotNullExpressionValue(c7922fM34182k, "special(...)");
            C1842F c1842f = new C1842F(c7922fM34182k, c0197f, c1257k, null, null, null, 56, null);
            c1257k.m3760F0(c1842f);
            c1257k.m4718N0(c1842f, true);
            C6070n c6070n = new C6070n();
            C2877o c2877o = new C2877o();
            C1372M c1372m = new C1372M(c0197f, c1842f);
            C2872j c2872jM25744b = AbstractC6068l.m25744b(javaClassFinder, c1842f, c0197f, c1372m, kotlinClassFinder, c6070n, errorReporter, javaSourceElementFactory, c2877o, (UserVerificationMethods.USER_VERIFY_NONE & UserVerificationMethods.USER_VERIFY_NONE) != 0 ? InterfaceC6050D.a.f22908a : null);
            C6067k c6067kM25743a = AbstractC6068l.m25743a(c1842f, c0197f, c1372m, c2872jM25744b, kotlinClassFinder, c6070n, errorReporter, C6768c.f26844i);
            c6070n.m25760o(c6067kM25743a);
            InterfaceC2732j EMPTY = InterfaceC2732j.f9752a;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            C9060c c9060c = new C9060c(c2872jM25744b, EMPTY);
            c2877o.m11238c(c9060c);
            C1269w c1269w = new C1269w(c0197f, jvmBuiltInsKotlinClassFinder, c1842f, c1372m, c1257k.m4717M0(), c1257k.m4717M0(), InterfaceC9454o.a.f35405a, InterfaceC0482p.f1578b.m1902a(), new C9165b(c0197f, CollectionsKt.m34527m()));
            c1842f.m7110U0(c1842f);
            c1842f.m7105M0(new C1872l(CollectionsKt.m34530p(c9060c.m38812a(), c1269w), "CompositeProvider@RuntimeModuleData for " + c1842f));
            return new C9592a(c6067kM25743a, c6070n);
        }

        private a() {
        }
    }

    public C6067k(InterfaceC0205n storageManager, InterfaceC1367H moduleDescriptor, InterfaceC9454o configuration, C6071o classDataFinder, C6064h annotationAndConstantLoader, C2872j packageFragmentProvider, C1372M notFoundClasses, InterfaceC9462w errorReporter, InterfaceC2379c lookupTracker, InterfaceC9452m contractDeserializer, InterfaceC0482p kotlinTypeChecker, C0753a typeAttributeTranslators) {
        InterfaceC1746c interfaceC1746cM4717M0;
        InterfaceC1744a interfaceC1744aM4717M0;
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(classDataFinder, "classDataFinder");
        Intrinsics.checkNotNullParameter(annotationAndConstantLoader, "annotationAndConstantLoader");
        Intrinsics.checkNotNullParameter(packageFragmentProvider, "packageFragmentProvider");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
        Intrinsics.checkNotNullParameter(lookupTracker, "lookupTracker");
        Intrinsics.checkNotNullParameter(contractDeserializer, "contractDeserializer");
        Intrinsics.checkNotNullParameter(kotlinTypeChecker, "kotlinTypeChecker");
        Intrinsics.checkNotNullParameter(typeAttributeTranslators, "typeAttributeTranslators");
        AbstractC0989i abstractC0989iMo2265o = moduleDescriptor.mo2265o();
        C1257k c1257k = abstractC0989iMo2265o instanceof C1257k ? (C1257k) abstractC0989iMo2265o : null;
        this.f22984a = new C9453n(storageManager, moduleDescriptor, configuration, classDataFinder, annotationAndConstantLoader, packageFragmentProvider, InterfaceC9416B.a.f35280a, errorReporter, lookupTracker, C6072p.f22997a, CollectionsKt.m34527m(), notFoundClasses, contractDeserializer, (c1257k == null || (interfaceC1744aM4717M0 = c1257k.m4717M0()) == null) ? InterfaceC1744a.a.f5761a : interfaceC1744aM4717M0, (c1257k == null || (interfaceC1746cM4717M0 = c1257k.m4717M0()) == null) ? InterfaceC1746c.b.f5763a : interfaceC1746cM4717M0, C7802h.f30168a.m33927a(), kotlinTypeChecker, new C9165b(storageManager, CollectionsKt.m34527m()), typeAttributeTranslators.m2987a(), C9465z.f35434a);
    }

    /* JADX INFO: renamed from: a */
    public final C9453n m25739a() {
        return this.f22984a;
    }
}
