package p359d9;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p022B9.InterfaceC0205n;
import p034C9.C0421x;
import p046D9.InterfaceC0482p;
import p070F9.C0753a;
import p105I8.C0994n;
import p141L8.C1372M;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1406k0;
import p237T8.InterfaceC2379c;
import p249U8.C2523D;
import p249U8.C2544d;
import p249U8.InterfaceC2520A;
import p249U8.InterfaceC2561u;
import p249U8.InterfaceC2562v;
import p261V8.InterfaceC2731i;
import p261V8.InterfaceC2732j;
import p261V8.InterfaceC2737o;
import p285X8.C2866d;
import p285X8.C2872j;
import p285X8.InterfaceC2867e;
import p285X8.InterfaceC2876n;
import p322a9.InterfaceC3240b;
import p347c9.C4126g;
import p347c9.C4139m0;
import p410h9.C6768c;
import p449k9.C7918b;
import p574u9.C9165b;
import p624y9.InterfaceC9452m;
import p624y9.InterfaceC9454o;
import p624y9.InterfaceC9462w;

/* JADX INFO: renamed from: d9.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6068l {

    /* JADX INFO: renamed from: d9.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC2520A {
        a() {
        }

        @Override // p249U8.InterfaceC2520A
        /* JADX INFO: renamed from: a */
        public List mo9791a(C7918b classId) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C6067k m25743a(InterfaceC1367H module, InterfaceC0205n storageManager, C1372M notFoundClasses, C2872j lazyJavaPackageFragmentProvider, InterfaceC6078v reflectKotlinClassFinder, C6070n deserializedDescriptorResolver, InterfaceC9462w errorReporter, C6768c metadataVersion) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(lazyJavaPackageFragmentProvider, "lazyJavaPackageFragmentProvider");
        Intrinsics.checkNotNullParameter(reflectKotlinClassFinder, "reflectKotlinClassFinder");
        Intrinsics.checkNotNullParameter(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        return new C6067k(storageManager, module, InterfaceC9454o.a.f35405a, new C6071o(reflectKotlinClassFinder, deserializedDescriptorResolver), AbstractC6065i.m25733a(module, notFoundClasses, storageManager, reflectKotlinClassFinder, metadataVersion), lazyJavaPackageFragmentProvider, notFoundClasses, errorReporter, InterfaceC2379c.a.f8159a, InterfaceC9452m.f35381a.m40185a(), InterfaceC0482p.f1578b.m1902a(), new C0753a(CollectionsKt.m34519e(C0421x.f1459a)));
    }

    /* JADX INFO: renamed from: b */
    public static final C2872j m25744b(InterfaceC2561u javaClassFinder, InterfaceC1367H module, InterfaceC0205n storageManager, C1372M notFoundClasses, InterfaceC6078v reflectKotlinClassFinder, C6070n deserializedDescriptorResolver, InterfaceC9462w errorReporter, InterfaceC3240b javaSourceElementFactory, InterfaceC2876n singleModuleClassResolver, InterfaceC6050D packagePartProvider) {
        Intrinsics.checkNotNullParameter(javaClassFinder, "javaClassFinder");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(reflectKotlinClassFinder, "reflectKotlinClassFinder");
        Intrinsics.checkNotNullParameter(deserializedDescriptorResolver, "deserializedDescriptorResolver");
        Intrinsics.checkNotNullParameter(errorReporter, "errorReporter");
        Intrinsics.checkNotNullParameter(javaSourceElementFactory, "javaSourceElementFactory");
        Intrinsics.checkNotNullParameter(singleModuleClassResolver, "singleModuleClassResolver");
        Intrinsics.checkNotNullParameter(packagePartProvider, "packagePartProvider");
        InterfaceC2737o DO_NOTHING = InterfaceC2737o.f9759a;
        Intrinsics.checkNotNullExpressionValue(DO_NOTHING, "DO_NOTHING");
        InterfaceC2732j EMPTY = InterfaceC2732j.f9752a;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        InterfaceC2731i.a aVar = InterfaceC2731i.a.f9751a;
        C9165b c9165b = new C9165b(storageManager, CollectionsKt.m34527m());
        InterfaceC1406k0.a aVar2 = InterfaceC1406k0.a.f4614a;
        InterfaceC2379c.a aVar3 = InterfaceC2379c.a.f8159a;
        C0994n c0994n = new C0994n(module, notFoundClasses);
        C2523D.b bVar = C2523D.f8974d;
        C2544d c2544d = new C2544d(bVar.m9810a());
        InterfaceC2867e.a aVar4 = InterfaceC2867e.a.f10286a;
        return new C2872j(new C2866d(storageManager, javaClassFinder, reflectKotlinClassFinder, deserializedDescriptorResolver, DO_NOTHING, errorReporter, EMPTY, aVar, c9165b, javaSourceElementFactory, singleModuleClassResolver, packagePartProvider, aVar2, aVar3, module, c0994n, c2544d, new C4139m0(new C4126g(aVar4)), InterfaceC2562v.a.f9126a, aVar4, InterfaceC0482p.f1578b.m1902a(), bVar.m9810a(), new a(), null, 8388608, null));
    }
}
