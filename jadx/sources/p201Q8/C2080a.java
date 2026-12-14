package p201Q8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p177O8.C1876p;
import p359d9.AbstractC6079w;
import p359d9.C6070n;
import p359d9.InterfaceC6080x;
import p372e9.C6200a;
import p449k9.C7918b;
import p449k9.C7919c;
import p561t9.C9061d;
import p586v9.C9253b;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: Q8.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2080a {

    /* JADX INFO: renamed from: a */
    private final C6070n f7207a;

    /* JADX INFO: renamed from: b */
    private final C2086g f7208b;

    /* JADX INFO: renamed from: c */
    private final ConcurrentHashMap f7209c;

    public C2080a(C6070n resolver, C2086g kotlinClassFinder) {
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        this.f7207a = resolver;
        this.f7208b = kotlinClassFinder;
        this.f7209c = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC9262k m8064a(C2085f fileClass) {
        Collection collectionE;
        Intrinsics.checkNotNullParameter(fileClass, "fileClass");
        ConcurrentHashMap concurrentHashMap = this.f7209c;
        C7918b c7918bMo8084g = fileClass.mo8084g();
        Object obj = concurrentHashMap.get(c7918bMo8084g);
        if (obj == null) {
            C7919c c7919cM34139f = fileClass.mo8084g().m34139f();
            if (fileClass.mo8082d().m26557c() == C6200a.a.MULTIFILE_CLASS) {
                List<String> listM26560f = fileClass.mo8082d().m26560f();
                collectionE = new ArrayList();
                for (String str : listM26560f) {
                    C7918b.a aVar = C7918b.f30495d;
                    C7919c c7919cM38819e = C9061d.m38817d(str).m38819e();
                    Intrinsics.checkNotNullExpressionValue(c7919cM38819e, "getFqNameForTopLevelClassMaybeWithDollars(...)");
                    InterfaceC6080x interfaceC6080xM25804b = AbstractC6079w.m25804b(this.f7208b, aVar.m34146c(c7919cM38819e), this.f7207a.m25757f().m40192g().mo40214g());
                    if (interfaceC6080xM25804b != null) {
                        collectionE.add(interfaceC6080xM25804b);
                    }
                }
            } else {
                collectionE = CollectionsKt.m34519e(fileClass);
            }
            C1876p c1876p = new C1876p(this.f7207a.m25757f().m40202q(), c7919cM34139f);
            ArrayList arrayList = new ArrayList();
            Iterator it = collectionE.iterator();
            while (it.hasNext()) {
                InterfaceC9262k interfaceC9262kM25756c = this.f7207a.m25756c(c1876p, (InterfaceC6080x) it.next());
                if (interfaceC9262kM25756c != null) {
                    arrayList.add(interfaceC9262kM25756c);
                }
            }
            List listT0 = CollectionsKt.m34262T0(arrayList);
            InterfaceC9262k interfaceC9262kM39696a = C9253b.f34779d.m39696a("package " + c7919cM34139f + " (" + fileClass + ')', listT0);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(c7918bMo8084g, interfaceC9262kM39696a);
            obj = objPutIfAbsent == null ? interfaceC9262kM39696a : objPutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(obj, "getOrPut(...)");
        return (InterfaceC9262k) obj;
    }
}
