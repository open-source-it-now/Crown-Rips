package p637z9;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.Intrinsics;
import p022B9.InterfaceC0205n;
import p105I8.C0995o;
import p105I8.InterfaceC0982b;
import p141L8.C1372M;
import p141L8.C1377S;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1374O;
import p165N8.InterfaceC1744a;
import p165N8.InterfaceC1746c;
import p237T8.InterfaceC2379c;
import p449k9.C7919c;
import p574u9.C9165b;
import p624y9.C9445f;
import p624y9.C9453n;
import p624y9.C9456q;
import p624y9.InterfaceC9416B;
import p624y9.InterfaceC9452m;
import p624y9.InterfaceC9454o;
import p624y9.InterfaceC9462w;
import p624y9.InterfaceC9463x;

/* JADX INFO: renamed from: z9.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9507b implements InterfaceC0982b {

    /* JADX INFO: renamed from: b */
    private final C9509d f35495b = new C9509d();

    /* JADX INFO: renamed from: z9.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class a extends AbstractC8029k implements Function1 {
        a(Object obj) {
            super(1, obj, C9509d.class, "loadResource", "loadResource(Ljava/lang/String;)Ljava/io/InputStream;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InputStream invoke(String p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return ((C9509d) this.receiver).m40379a(p10);
        }
    }

    @Override // p105I8.InterfaceC0982b
    /* JADX INFO: renamed from: a */
    public InterfaceC1374O mo3681a(InterfaceC0205n storageManager, InterfaceC1367H builtInsModule, Iterable classDescriptorFactories, InterfaceC1746c platformDependentDeclarationFilter, InterfaceC1744a additionalClassPartsProvider, boolean z10) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(builtInsModule, "builtInsModule");
        Intrinsics.checkNotNullParameter(classDescriptorFactories, "classDescriptorFactories");
        Intrinsics.checkNotNullParameter(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics.checkNotNullParameter(additionalClassPartsProvider, "additionalClassPartsProvider");
        return m40376b(storageManager, builtInsModule, C0995o.f3111J, classDescriptorFactories, platformDependentDeclarationFilter, additionalClassPartsProvider, z10, new a(this.f35495b));
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC1374O m40376b(InterfaceC0205n interfaceC0205n, InterfaceC1367H interfaceC1367H, Set packageFqNames, Iterable classDescriptorFactories, InterfaceC1746c platformDependentDeclarationFilter, InterfaceC1744a additionalClassPartsProvider, boolean z10, Function1 loadResource) throws IOException {
        C9508c c9508cM40378a;
        InterfaceC0205n storageManager = interfaceC0205n;
        InterfaceC1367H module = interfaceC1367H;
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(packageFqNames, "packageFqNames");
        Intrinsics.checkNotNullParameter(classDescriptorFactories, "classDescriptorFactories");
        Intrinsics.checkNotNullParameter(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        Intrinsics.checkNotNullParameter(additionalClassPartsProvider, "additionalClassPartsProvider");
        Intrinsics.checkNotNullParameter(loadResource, "loadResource");
        ArrayList arrayList = new ArrayList();
        Iterator it = packageFqNames.iterator();
        while (it.hasNext()) {
            C7919c c7919c = (C7919c) it.next();
            InputStream inputStream = (InputStream) loadResource.invoke(C9506a.f35494r.m40375r(c7919c));
            if (inputStream != null) {
                InterfaceC1367H interfaceC1367H2 = module;
                c9508cM40378a = C9508c.f35496u.m40378a(c7919c, interfaceC0205n, interfaceC1367H2, inputStream, z10);
                storageManager = interfaceC0205n;
                module = interfaceC1367H2;
            } else {
                c9508cM40378a = null;
            }
            if (c9508cM40378a != null) {
                arrayList.add(c9508cM40378a);
            }
        }
        C1377S c1377s = new C1377S(arrayList);
        C1372M c1372m = new C1372M(storageManager, module);
        InterfaceC9454o.a aVar = InterfaceC9454o.a.f35405a;
        C9456q c9456q = new C9456q(c1377s);
        C9506a c9506a = C9506a.f35494r;
        C9445f c9445f = new C9445f(module, c1372m, c9506a);
        InterfaceC9416B.a aVar2 = InterfaceC9416B.a.f35280a;
        InterfaceC9462w DO_NOTHING = InterfaceC9462w.f35426a;
        Intrinsics.checkNotNullExpressionValue(DO_NOTHING, "DO_NOTHING");
        C9453n c9453n = new C9453n(storageManager, interfaceC1367H, aVar, c9456q, c9445f, c1377s, aVar2, DO_NOTHING, InterfaceC2379c.a.f8159a, InterfaceC9463x.a.f35427a, classDescriptorFactories, c1372m, InterfaceC9452m.f35381a.m40185a(), additionalClassPartsProvider, platformDependentDeclarationFilter, c9506a.m39891e(), null, new C9165b(storageManager, CollectionsKt.m34527m()), null, null, 851968, null);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((C9508c) it2.next()).mo40228J0(c9453n);
        }
        return c1377s;
    }
}
