package p347c9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p359d9.C6052F;
import p462l8.AbstractC8213r;
import p561t9.EnumC9062e;

/* JADX INFO: renamed from: c9.n0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C4141n0 {

    /* JADX INFO: renamed from: a */
    private final Map f16885a = new LinkedHashMap();

    /* JADX INFO: renamed from: c9.n0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public final class a {

        /* JADX INFO: renamed from: a */
        private final String f16886a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C4141n0 f16887b;

        /* JADX INFO: renamed from: c9.n0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public final class C9568a {

            /* JADX INFO: renamed from: a */
            private final String f16888a;

            /* JADX INFO: renamed from: b */
            private final String f16889b;

            /* JADX INFO: renamed from: c */
            private final List f16890c;

            /* JADX INFO: renamed from: d */
            private Pair f16891d;

            /* JADX INFO: renamed from: e */
            final /* synthetic */ a f16892e;

            public C9568a(a aVar, String functionName, String str) {
                Intrinsics.checkNotNullParameter(functionName, "functionName");
                this.f16892e = aVar;
                this.f16888a = functionName;
                this.f16889b = str;
                this.f16890c = new ArrayList();
                this.f16891d = AbstractC8213r.m35247a("V", null);
            }

            /* JADX INFO: renamed from: a */
            public final Pair m18682a() {
                C6052F c6052f = C6052F.f22910a;
                String strM18681c = this.f16892e.m18681c();
                String str = this.f16888a;
                List list = this.f16890c;
                ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Pair) it.next()).m34239c());
                }
                String strM25645m = c6052f.m25645m(strM18681c, c6052f.m25644k(str, arrayList, (String) this.f16891d.m34239c()));
                C4149r0 c4149r0 = (C4149r0) this.f16891d.m34240d();
                List list2 = this.f16890c;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((C4149r0) ((Pair) it2.next()).m34240d());
                }
                return AbstractC8213r.m35247a(strM25645m, new C4127g0(c4149r0, arrayList2, this.f16889b));
            }

            /* JADX INFO: renamed from: b */
            public final void m18683b(String type, C4128h... qualifiers) {
                C4149r0 c4149r0;
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
                List list = this.f16890c;
                if (qualifiers.length == 0) {
                    c4149r0 = null;
                } else {
                    Iterable<IndexedValue> iterableW0 = AbstractC7967j.m34477W0(qualifiers);
                    LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC8056f.m34708c(AbstractC7944L.m34329e(CollectionsKt.m34538x(iterableW0, 10)), 16));
                    for (IndexedValue indexedValue : iterableW0) {
                        linkedHashMap.put(Integer.valueOf(indexedValue.m34322c()), (C4128h) indexedValue.m34323d());
                    }
                    c4149r0 = new C4149r0(linkedHashMap);
                }
                list.add(AbstractC8213r.m35247a(type, c4149r0));
            }

            /* JADX INFO: renamed from: c */
            public final void m18684c(String type, C4128h... qualifiers) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
                Iterable<IndexedValue> iterableW0 = AbstractC7967j.m34477W0(qualifiers);
                LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC8056f.m34708c(AbstractC7944L.m34329e(CollectionsKt.m34538x(iterableW0, 10)), 16));
                for (IndexedValue indexedValue : iterableW0) {
                    linkedHashMap.put(Integer.valueOf(indexedValue.m34322c()), (C4128h) indexedValue.m34323d());
                }
                this.f16891d = AbstractC8213r.m35247a(type, new C4149r0(linkedHashMap));
            }

            /* JADX INFO: renamed from: d */
            public final void m18685d(EnumC9062e type) {
                Intrinsics.checkNotNullParameter(type, "type");
                String strM38825d = type.m38825d();
                Intrinsics.checkNotNullExpressionValue(strM38825d, "getDesc(...)");
                this.f16891d = AbstractC8213r.m35247a(strM38825d, null);
            }
        }

        public a(C4141n0 c4141n0, String className) {
            Intrinsics.checkNotNullParameter(className, "className");
            this.f16887b = c4141n0;
            this.f16886a = className;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m18679b(a aVar, String str, String str2, Function1 function1, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            aVar.m18680a(str, str2, function1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18680a(String name, String str, Function1 block) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(block, "block");
            Map map = this.f16887b.f16885a;
            C9568a c9568a = new C9568a(this, name, str);
            block.invoke(c9568a);
            Pair pairM18682a = c9568a.m18682a();
            map.put(pairM18682a.m34239c(), pairM18682a.m34240d());
        }

        /* JADX INFO: renamed from: c */
        public final String m18681c() {
            return this.f16886a;
        }
    }

    /* JADX INFO: renamed from: b */
    public final Map m18678b() {
        return this.f16885a;
    }
}
