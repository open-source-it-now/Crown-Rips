package p129K8;

import java.io.InputStream;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p022B9.InterfaceC0205n;
import p046D9.InterfaceC0482p;
import p117J8.C1098a;
import p141L8.C1372M;
import p141L8.InterfaceC1367H;
import p165N8.InterfaceC1744a;
import p165N8.InterfaceC1746c;
import p237T8.InterfaceC2379c;
import p359d9.InterfaceC6078v;
import p449k9.C7919c;
import p574u9.InterfaceC9164a;
import p624y9.AbstractC9442c;
import p624y9.AbstractC9457r;
import p624y9.C9445f;
import p624y9.C9453n;
import p624y9.C9456q;
import p624y9.C9465z;
import p624y9.InterfaceC9416B;
import p624y9.InterfaceC9452m;
import p624y9.InterfaceC9454o;
import p624y9.InterfaceC9462w;
import p624y9.InterfaceC9463x;
import p637z9.C9506a;
import p637z9.C9508c;

/* JADX INFO: renamed from: K8.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1269w extends AbstractC9442c {

    /* JADX INFO: renamed from: f */
    public static final a f4179f = new a(null);

    /* JADX INFO: renamed from: K8.w$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1269w(InterfaceC0205n storageManager, InterfaceC6078v finder, InterfaceC1367H moduleDescriptor, C1372M notFoundClasses, InterfaceC1744a additionalClassPartsProvider, InterfaceC1746c platformDependentDeclarationFilter, InterfaceC9454o deserializationConfiguration, InterfaceC0482p kotlinTypeChecker, InterfaceC9164a samConversionResolver) {
        super(storageManager, finder, moduleDescriptor);
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(finder, "finder");
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(additionalClassPartsProvider, "additionalClassPartsProvider");
        Intrinsics.checkNotNullParameter(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics.checkNotNullParameter(deserializationConfiguration, "deserializationConfiguration");
        Intrinsics.checkNotNullParameter(kotlinTypeChecker, "kotlinTypeChecker");
        Intrinsics.checkNotNullParameter(samConversionResolver, "samConversionResolver");
        C9456q c9456q = new C9456q(this);
        C9506a c9506a = C9506a.f35494r;
        C9445f c9445f = new C9445f(moduleDescriptor, notFoundClasses, c9506a);
        InterfaceC9416B.a aVar = InterfaceC9416B.a.f35280a;
        InterfaceC9462w DO_NOTHING = InterfaceC9462w.f35426a;
        Intrinsics.checkNotNullExpressionValue(DO_NOTHING, "DO_NOTHING");
        m40160k(new C9453n(storageManager, moduleDescriptor, deserializationConfiguration, c9456q, c9445f, this, aVar, DO_NOTHING, InterfaceC2379c.a.f8159a, InterfaceC9463x.a.f35427a, CollectionsKt.m34530p(new C1098a(storageManager, moduleDescriptor), new C1253g(storageManager, moduleDescriptor, null, 4, null)), notFoundClasses, InterfaceC9452m.f35381a.m40185a(), additionalClassPartsProvider, platformDependentDeclarationFilter, c9506a.m39891e(), kotlinTypeChecker, samConversionResolver, null, C9465z.f35434a, 262144, null));
    }

    @Override // p624y9.AbstractC9442c
    /* JADX INFO: renamed from: e */
    protected AbstractC9457r mo4768e(C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        InputStream inputStreamMo8089c = m40157h().mo8089c(fqName);
        if (inputStreamMo8089c != null) {
            return C9508c.f35496u.m40378a(fqName, m40159j(), m40158i(), inputStreamMo8089c, false);
        }
        return null;
    }
}
