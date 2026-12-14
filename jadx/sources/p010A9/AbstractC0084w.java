package p010A9;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import kotlin.reflect.InterfaceC8071k;
import kotlin.sequences.AbstractC8092j;
import p022B9.AbstractC0204m;
import p022B9.InterfaceC0198g;
import p022B9.InterfaceC0199h;
import p022B9.InterfaceC0200i;
import p022B9.InterfaceC0201j;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1398g0;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1408l0;
import p141L8.InterfaceC1409m;
import p154M9.AbstractC1559a;
import p237T8.InterfaceC2378b;
import p386f9.C6515j;
import p386f9.C6520o;
import p386f9.C6524s;
import p449k9.C7918b;
import p449k9.C7922f;
import p474m9.AbstractC8288a;
import p474m9.InterfaceC8303p;
import p474m9.InterfaceC8305r;
import p498o9.C8501l;
import p586v9.AbstractC9263l;
import p586v9.C9255d;
import p624y9.AbstractC9426L;
import p624y9.C9425K;
import p624y9.C9455p;

/* JADX INFO: renamed from: A9.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0084w extends AbstractC9263l {

    /* JADX INFO: renamed from: f */
    static final /* synthetic */ InterfaceC8071k[] f360f = {C8010F.m34605h(new C8042x(AbstractC0084w.class, "classNames", "getClassNames$deserialization()Ljava/util/Set;", 0)), C8010F.m34605h(new C8042x(AbstractC0084w.class, "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;", 0))};

    /* JADX INFO: renamed from: b */
    private final C9455p f361b;

    /* JADX INFO: renamed from: c */
    private final a f362c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0200i f363d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0201j f364e;

    /* JADX INFO: renamed from: A9.w$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private interface a {
        /* JADX INFO: renamed from: a */
        Collection mo298a(C7922f c7922f, InterfaceC2378b interfaceC2378b);

        /* JADX INFO: renamed from: b */
        Set mo299b();

        /* JADX INFO: renamed from: c */
        Collection mo300c(C7922f c7922f, InterfaceC2378b interfaceC2378b);

        /* JADX INFO: renamed from: d */
        Set mo301d();

        /* JADX INFO: renamed from: e */
        void mo302e(Collection collection, C9255d c9255d, Function1 function1, InterfaceC2378b interfaceC2378b);

        /* JADX INFO: renamed from: f */
        InterfaceC1408l0 mo303f(C7922f c7922f);

        /* JADX INFO: renamed from: g */
        Set mo304g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A9.w$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    final class b implements a {

        /* JADX INFO: renamed from: o */
        static final /* synthetic */ InterfaceC8071k[] f365o = {C8010F.m34605h(new C8042x(b.class, "declaredFunctions", "getDeclaredFunctions()Ljava/util/List;", 0)), C8010F.m34605h(new C8042x(b.class, "declaredProperties", "getDeclaredProperties()Ljava/util/List;", 0)), C8010F.m34605h(new C8042x(b.class, "allTypeAliases", "getAllTypeAliases()Ljava/util/List;", 0)), C8010F.m34605h(new C8042x(b.class, "allFunctions", "getAllFunctions()Ljava/util/List;", 0)), C8010F.m34605h(new C8042x(b.class, "allProperties", "getAllProperties()Ljava/util/List;", 0)), C8010F.m34605h(new C8042x(b.class, "typeAliasesByName", "getTypeAliasesByName()Ljava/util/Map;", 0)), C8010F.m34605h(new C8042x(b.class, "functionsByName", "getFunctionsByName()Ljava/util/Map;", 0)), C8010F.m34605h(new C8042x(b.class, "propertiesByName", "getPropertiesByName()Ljava/util/Map;", 0)), C8010F.m34605h(new C8042x(b.class, "functionNames", "getFunctionNames()Ljava/util/Set;", 0)), C8010F.m34605h(new C8042x(b.class, "variableNames", "getVariableNames()Ljava/util/Set;", 0))};

        /* JADX INFO: renamed from: a */
        private final List f366a;

        /* JADX INFO: renamed from: b */
        private final List f367b;

        /* JADX INFO: renamed from: c */
        private final List f368c;

        /* JADX INFO: renamed from: d */
        private final InterfaceC0200i f369d;

        /* JADX INFO: renamed from: e */
        private final InterfaceC0200i f370e;

        /* JADX INFO: renamed from: f */
        private final InterfaceC0200i f371f;

        /* JADX INFO: renamed from: g */
        private final InterfaceC0200i f372g;

        /* JADX INFO: renamed from: h */
        private final InterfaceC0200i f373h;

        /* JADX INFO: renamed from: i */
        private final InterfaceC0200i f374i;

        /* JADX INFO: renamed from: j */
        private final InterfaceC0200i f375j;

        /* JADX INFO: renamed from: k */
        private final InterfaceC0200i f376k;

        /* JADX INFO: renamed from: l */
        private final InterfaceC0200i f377l;

        /* JADX INFO: renamed from: m */
        private final InterfaceC0200i f378m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ AbstractC0084w f379n;

        public b(AbstractC0084w abstractC0084w, List functionList, List propertyList, List typeAliasList) {
            Intrinsics.checkNotNullParameter(functionList, "functionList");
            Intrinsics.checkNotNullParameter(propertyList, "propertyList");
            Intrinsics.checkNotNullParameter(typeAliasList, "typeAliasList");
            this.f379n = abstractC0084w;
            this.f366a = functionList;
            this.f367b = propertyList;
            this.f368c = abstractC0084w.m296s().m40217c().m40192g().mo40213f() ? typeAliasList : CollectionsKt.m34527m();
            this.f369d = abstractC0084w.m296s().m40222h().mo767d(new C0085x(this));
            this.f370e = abstractC0084w.m296s().m40222h().mo767d(new C0086y(this));
            this.f371f = abstractC0084w.m296s().m40222h().mo767d(new C0087z(this));
            this.f372g = abstractC0084w.m296s().m40222h().mo767d(new C0043A(this));
            this.f373h = abstractC0084w.m296s().m40222h().mo767d(new C0044B(this));
            this.f374i = abstractC0084w.m296s().m40222h().mo767d(new C0045C(this));
            this.f375j = abstractC0084w.m296s().m40222h().mo767d(new C0046D(this));
            this.f376k = abstractC0084w.m296s().m40222h().mo767d(new C0047E(this));
            this.f377l = abstractC0084w.m296s().m40222h().mo767d(new C0048F(this, abstractC0084w));
            this.f378m = abstractC0084w.m296s().m40222h().mo767d(new C0049G(this, abstractC0084w));
        }

        /* JADX INFO: renamed from: A */
        private final List m305A() {
            List list = this.f368c;
            AbstractC0084w abstractC0084w = this.f379n;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InterfaceC1408l0 interfaceC1408l0M40104z = abstractC0084w.m296s().m40220f().m40104z((C6524s) ((InterfaceC8303p) it.next()));
                if (interfaceC1408l0M40104z != null) {
                    arrayList.add(interfaceC1408l0M40104z);
                }
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: B */
        public static final List m306B(b bVar) {
            return bVar.m336w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: C */
        public static final List m307C(b bVar) {
            return bVar.m339z();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: D */
        public static final Set m308D(b bVar, AbstractC0084w abstractC0084w) {
            List list = bVar.f366a;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            AbstractC0084w abstractC0084w2 = bVar.f379n;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(AbstractC9426L.m40106b(abstractC0084w2.m296s().m40221g(), ((C6515j) ((InterfaceC8303p) it.next())).m28157i0()));
            }
            return AbstractC7953V.m34372m(linkedHashSet, abstractC0084w.mo158w());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: E */
        public static final Map m309E(b bVar) {
            List listM310F = bVar.m310F();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : listM310F) {
                C7922f name = ((InterfaceC1398g0) obj).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                Object arrayList = linkedHashMap.get(name);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(name, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            return linkedHashMap;
        }

        /* JADX INFO: renamed from: F */
        private final List m310F() {
            return (List) AbstractC0204m.m808a(this.f372g, this, f365o[3]);
        }

        /* JADX INFO: renamed from: G */
        private final List m311G() {
            return (List) AbstractC0204m.m808a(this.f373h, this, f365o[4]);
        }

        /* JADX INFO: renamed from: H */
        private final List m312H() {
            return (List) AbstractC0204m.m808a(this.f371f, this, f365o[2]);
        }

        /* JADX INFO: renamed from: I */
        private final List m313I() {
            return (List) AbstractC0204m.m808a(this.f369d, this, f365o[0]);
        }

        /* JADX INFO: renamed from: J */
        private final List m314J() {
            return (List) AbstractC0204m.m808a(this.f370e, this, f365o[1]);
        }

        /* JADX INFO: renamed from: K */
        private final Map m315K() {
            return (Map) AbstractC0204m.m808a(this.f375j, this, f365o[6]);
        }

        /* JADX INFO: renamed from: L */
        private final Map m316L() {
            return (Map) AbstractC0204m.m808a(this.f376k, this, f365o[7]);
        }

        /* JADX INFO: renamed from: M */
        private final Map m317M() {
            return (Map) AbstractC0204m.m808a(this.f374i, this, f365o[5]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: N */
        public static final Map m318N(b bVar) {
            List listM311G = bVar.m311G();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : listM311G) {
                C7922f name = ((InterfaceC1384Z) obj).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                Object arrayList = linkedHashMap.get(name);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(name, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: O */
        public static final Map m319O(b bVar) {
            List listM312H = bVar.m312H();
            LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC8056f.m34708c(AbstractC7944L.m34329e(CollectionsKt.m34538x(listM312H, 10)), 16));
            for (Object obj : listM312H) {
                C7922f name = ((InterfaceC1408l0) obj).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                linkedHashMap.put(name, obj);
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: P */
        public static final Set m320P(b bVar, AbstractC0084w abstractC0084w) {
            List list = bVar.f367b;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            AbstractC0084w abstractC0084w2 = bVar.f379n;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(AbstractC9426L.m40106b(abstractC0084w2.m296s().m40221g(), ((C6520o) ((InterfaceC8303p) it.next())).m28325h0()));
            }
            return AbstractC7953V.m34372m(linkedHashSet, abstractC0084w.mo159x());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: r */
        public static final List m331r(b bVar) {
            return CollectionsKt.m34245C0(bVar.m313I(), bVar.m334u());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: s */
        public static final List m332s(b bVar) {
            return CollectionsKt.m34245C0(bVar.m314J(), bVar.m335v());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: t */
        public static final List m333t(b bVar) {
            return bVar.m305A();
        }

        /* JADX INFO: renamed from: u */
        private final List m334u() {
            Set setMo158w = this.f379n.mo158w();
            ArrayList arrayList = new ArrayList();
            Iterator it = setMo158w.iterator();
            while (it.hasNext()) {
                CollectionsKt.m34543C(arrayList, m337x((C7922f) it.next()));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: v */
        private final List m335v() {
            Set setMo159x = this.f379n.mo159x();
            ArrayList arrayList = new ArrayList();
            Iterator it = setMo159x.iterator();
            while (it.hasNext()) {
                CollectionsKt.m34543C(arrayList, m338y((C7922f) it.next()));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: w */
        private final List m336w() {
            List list = this.f366a;
            AbstractC0084w abstractC0084w = this.f379n;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InterfaceC1398g0 interfaceC1398g0M40102s = abstractC0084w.m296s().m40220f().m40102s((C6515j) ((InterfaceC8303p) it.next()));
                if (!abstractC0084w.mo254A(interfaceC1398g0M40102s)) {
                    interfaceC1398g0M40102s = null;
                }
                if (interfaceC1398g0M40102s != null) {
                    arrayList.add(interfaceC1398g0M40102s);
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: x */
        private final List m337x(C7922f c7922f) {
            List listM313I = m313I();
            AbstractC0084w abstractC0084w = this.f379n;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM313I) {
                if (Intrinsics.m34617b(((InterfaceC1409m) obj).getName(), c7922f)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            abstractC0084w.mo258n(c7922f, arrayList);
            return arrayList.subList(size, arrayList.size());
        }

        /* JADX INFO: renamed from: y */
        private final List m338y(C7922f c7922f) {
            List listM314J = m314J();
            AbstractC0084w abstractC0084w = this.f379n;
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM314J) {
                if (Intrinsics.m34617b(((InterfaceC1409m) obj).getName(), c7922f)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            abstractC0084w.mo259o(c7922f, arrayList);
            return arrayList.subList(size, arrayList.size());
        }

        /* JADX INFO: renamed from: z */
        private final List m339z() {
            List list = this.f367b;
            AbstractC0084w abstractC0084w = this.f379n;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InterfaceC1384Z interfaceC1384ZM40103u = abstractC0084w.m296s().m40220f().m40103u((C6520o) ((InterfaceC8303p) it.next()));
                if (interfaceC1384ZM40103u != null) {
                    arrayList.add(interfaceC1384ZM40103u);
                }
            }
            return arrayList;
        }

        @Override // p010A9.AbstractC0084w.a
        /* JADX INFO: renamed from: a */
        public Collection mo298a(C7922f name, InterfaceC2378b location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            if (!mo301d().contains(name)) {
                return CollectionsKt.m34527m();
            }
            Collection collection = (Collection) m316L().get(name);
            return collection == null ? CollectionsKt.m34527m() : collection;
        }

        @Override // p010A9.AbstractC0084w.a
        /* JADX INFO: renamed from: b */
        public Set mo299b() {
            return (Set) AbstractC0204m.m808a(this.f377l, this, f365o[8]);
        }

        @Override // p010A9.AbstractC0084w.a
        /* JADX INFO: renamed from: c */
        public Collection mo300c(C7922f name, InterfaceC2378b location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            if (!mo299b().contains(name)) {
                return CollectionsKt.m34527m();
            }
            Collection collection = (Collection) m315K().get(name);
            return collection == null ? CollectionsKt.m34527m() : collection;
        }

        @Override // p010A9.AbstractC0084w.a
        /* JADX INFO: renamed from: d */
        public Set mo301d() {
            return (Set) AbstractC0204m.m808a(this.f378m, this, f365o[9]);
        }

        @Override // p010A9.AbstractC0084w.a
        /* JADX INFO: renamed from: e */
        public void mo302e(Collection result, C9255d kindFilter, Function1 nameFilter, InterfaceC2378b location) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
            Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
            Intrinsics.checkNotNullParameter(location, "location");
            if (kindFilter.m39709a(C9255d.f34785c.m39722i())) {
                for (Object obj : m311G()) {
                    C7922f name = ((InterfaceC1384Z) obj).getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (((Boolean) nameFilter.invoke(name)).booleanValue()) {
                        result.add(obj);
                    }
                }
            }
            if (kindFilter.m39709a(C9255d.f34785c.m39717d())) {
                for (Object obj2 : m310F()) {
                    C7922f name2 = ((InterfaceC1398g0) obj2).getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    if (((Boolean) nameFilter.invoke(name2)).booleanValue()) {
                        result.add(obj2);
                    }
                }
            }
        }

        @Override // p010A9.AbstractC0084w.a
        /* JADX INFO: renamed from: f */
        public InterfaceC1408l0 mo303f(C7922f name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return (InterfaceC1408l0) m317M().get(name);
        }

        @Override // p010A9.AbstractC0084w.a
        /* JADX INFO: renamed from: g */
        public Set mo304g() {
            List list = this.f368c;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            AbstractC0084w abstractC0084w = this.f379n;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(AbstractC9426L.m40106b(abstractC0084w.m296s().m40221g(), ((C6524s) ((InterfaceC8303p) it.next())).m28578b0()));
            }
            return linkedHashSet;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A9.w$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    final class c implements a {

        /* JADX INFO: renamed from: j */
        static final /* synthetic */ InterfaceC8071k[] f380j = {C8010F.m34605h(new C8042x(c.class, "functionNames", "getFunctionNames()Ljava/util/Set;", 0)), C8010F.m34605h(new C8042x(c.class, "variableNames", "getVariableNames()Ljava/util/Set;", 0))};

        /* JADX INFO: renamed from: a */
        private final Map f381a;

        /* JADX INFO: renamed from: b */
        private final Map f382b;

        /* JADX INFO: renamed from: c */
        private final Map f383c;

        /* JADX INFO: renamed from: d */
        private final InterfaceC0198g f384d;

        /* JADX INFO: renamed from: e */
        private final InterfaceC0198g f385e;

        /* JADX INFO: renamed from: f */
        private final InterfaceC0199h f386f;

        /* JADX INFO: renamed from: g */
        private final InterfaceC0200i f387g;

        /* JADX INFO: renamed from: h */
        private final InterfaceC0200i f388h;

        /* JADX INFO: renamed from: i */
        final /* synthetic */ AbstractC0084w f389i;

        /* JADX INFO: renamed from: A9.w$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a implements Function0 {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ InterfaceC8305r f390a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ ByteArrayInputStream f391b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ AbstractC0084w f392c;

            public a(InterfaceC8305r interfaceC8305r, ByteArrayInputStream byteArrayInputStream, AbstractC0084w abstractC0084w) {
                this.f390a = interfaceC8305r;
                this.f391b = byteArrayInputStream;
                this.f392c = abstractC0084w;
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final InterfaceC8303p invoke() {
                return (InterfaceC8303p) this.f390a.mo35503b(this.f391b, this.f392c.m296s().m40217c().m40196k());
            }
        }

        public c(AbstractC0084w abstractC0084w, List functionList, List propertyList, List typeAliasList) throws IOException {
            Map mapI;
            Intrinsics.checkNotNullParameter(functionList, "functionList");
            Intrinsics.checkNotNullParameter(propertyList, "propertyList");
            Intrinsics.checkNotNullParameter(typeAliasList, "typeAliasList");
            this.f389i = abstractC0084w;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : functionList) {
                C7922f c7922fM40106b = AbstractC9426L.m40106b(abstractC0084w.m296s().m40221g(), ((C6515j) ((InterfaceC8303p) obj)).m28157i0());
                Object arrayList = linkedHashMap.get(c7922fM40106b);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(c7922fM40106b, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            this.f381a = m350r(linkedHashMap);
            AbstractC0084w abstractC0084w2 = this.f389i;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj2 : propertyList) {
                C7922f c7922fM40106b2 = AbstractC9426L.m40106b(abstractC0084w2.m296s().m40221g(), ((C6520o) ((InterfaceC8303p) obj2)).m28325h0());
                Object arrayList2 = linkedHashMap2.get(c7922fM40106b2);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    linkedHashMap2.put(c7922fM40106b2, arrayList2);
                }
                ((List) arrayList2).add(obj2);
            }
            this.f382b = m350r(linkedHashMap2);
            if (this.f389i.m296s().m40217c().m40192g().mo40213f()) {
                AbstractC0084w abstractC0084w3 = this.f389i;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Object obj3 : typeAliasList) {
                    C7922f c7922fM40106b3 = AbstractC9426L.m40106b(abstractC0084w3.m296s().m40221g(), ((C6524s) ((InterfaceC8303p) obj3)).m28578b0());
                    Object arrayList3 = linkedHashMap3.get(c7922fM40106b3);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap3.put(c7922fM40106b3, arrayList3);
                    }
                    ((List) arrayList3).add(obj3);
                }
                mapI = m350r(linkedHashMap3);
            } else {
                mapI = AbstractC7944L.m34333i();
            }
            this.f383c = mapI;
            this.f384d = this.f389i.m296s().m40222h().mo771h(new C0050H(this));
            this.f385e = this.f389i.m296s().m40222h().mo771h(new C0051I(this));
            this.f386f = this.f389i.m296s().m40222h().mo772i(new C0052J(this));
            this.f387g = this.f389i.m296s().m40222h().mo767d(new C0053K(this, this.f389i));
            this.f388h = this.f389i.m296s().m40222h().mo767d(new C0054L(this, this.f389i));
        }

        /* JADX WARN: Code duplicated, block: B:7:0x002a  */
        /* JADX INFO: renamed from: m */
        private final Collection m345m(C7922f c7922f) {
            List<C6515j> listM;
            Map map = this.f381a;
            InterfaceC8305r PARSER = C6515j.f25389D;
            Intrinsics.checkNotNullExpressionValue(PARSER, "PARSER");
            AbstractC0084w abstractC0084w = this.f389i;
            byte[] bArr = (byte[]) map.get(c7922f);
            if (bArr != null) {
                listM = AbstractC8092j.m34803Q(AbstractC8092j.m34782o(new a(PARSER, new ByteArrayInputStream(bArr), this.f389i)));
                if (listM == null) {
                    listM = CollectionsKt.m34527m();
                }
            } else {
                listM = CollectionsKt.m34527m();
            }
            ArrayList arrayList = new ArrayList(listM.size());
            for (C6515j c6515j : listM) {
                C9425K c9425kM40220f = abstractC0084w.m296s().m40220f();
                Intrinsics.m34619d(c6515j);
                InterfaceC1398g0 interfaceC1398g0M40102s = c9425kM40220f.m40102s(c6515j);
                if (!abstractC0084w.mo254A(interfaceC1398g0M40102s)) {
                    interfaceC1398g0M40102s = null;
                }
                if (interfaceC1398g0M40102s != null) {
                    arrayList.add(interfaceC1398g0M40102s);
                }
            }
            abstractC0084w.mo258n(c7922f, arrayList);
            return AbstractC1559a.m5853c(arrayList);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x002a  */
        /* JADX INFO: renamed from: n */
        private final Collection m346n(C7922f c7922f) {
            List<C6520o> listM;
            Map map = this.f382b;
            InterfaceC8305r PARSER = C6520o.f25473D;
            Intrinsics.checkNotNullExpressionValue(PARSER, "PARSER");
            AbstractC0084w abstractC0084w = this.f389i;
            byte[] bArr = (byte[]) map.get(c7922f);
            if (bArr != null) {
                listM = AbstractC8092j.m34803Q(AbstractC8092j.m34782o(new a(PARSER, new ByteArrayInputStream(bArr), this.f389i)));
                if (listM == null) {
                    listM = CollectionsKt.m34527m();
                }
            } else {
                listM = CollectionsKt.m34527m();
            }
            ArrayList arrayList = new ArrayList(listM.size());
            for (C6520o c6520o : listM) {
                C9425K c9425kM40220f = abstractC0084w.m296s().m40220f();
                Intrinsics.m34619d(c6520o);
                InterfaceC1384Z interfaceC1384ZM40103u = c9425kM40220f.m40103u(c6520o);
                if (interfaceC1384ZM40103u != null) {
                    arrayList.add(interfaceC1384ZM40103u);
                }
            }
            abstractC0084w.mo259o(c7922f, arrayList);
            return AbstractC1559a.m5853c(arrayList);
        }

        /* JADX INFO: renamed from: o */
        private final InterfaceC1408l0 m347o(C7922f c7922f) {
            C6524s c6524sM28568s0;
            byte[] bArr = (byte[]) this.f383c.get(c7922f);
            if (bArr == null || (c6524sM28568s0 = C6524s.m28568s0(new ByteArrayInputStream(bArr), this.f389i.m296s().m40217c().m40196k())) == null) {
                return null;
            }
            return this.f389i.m296s().m40220f().m40104z(c6524sM28568s0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public static final Set m348p(c cVar, AbstractC0084w abstractC0084w) {
            return AbstractC7953V.m34372m(cVar.f381a.keySet(), abstractC0084w.mo158w());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public static final Collection m349q(c cVar, C7922f it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return cVar.m345m(it);
        }

        /* JADX INFO: renamed from: r */
        private final Map m350r(Map map) throws IOException {
            LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC7944L.m34329e(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Iterable iterable = (Iterable) entry.getValue();
                ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    ((AbstractC8288a) it.next()).m35498h(byteArrayOutputStream);
                    arrayList.add(Unit.f30640a);
                }
                linkedHashMap.put(key, byteArrayOutputStream.toByteArray());
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: s */
        public static final Collection m351s(c cVar, C7922f it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return cVar.m346n(it);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: t */
        public static final InterfaceC1408l0 m352t(c cVar, C7922f it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return cVar.m347o(it);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u */
        public static final Set m353u(c cVar, AbstractC0084w abstractC0084w) {
            return AbstractC7953V.m34372m(cVar.f382b.keySet(), abstractC0084w.mo159x());
        }

        @Override // p010A9.AbstractC0084w.a
        /* JADX INFO: renamed from: a */
        public Collection mo298a(C7922f name, InterfaceC2378b location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            return !mo301d().contains(name) ? CollectionsKt.m34527m() : (Collection) this.f385e.invoke(name);
        }

        @Override // p010A9.AbstractC0084w.a
        /* JADX INFO: renamed from: b */
        public Set mo299b() {
            return (Set) AbstractC0204m.m808a(this.f387g, this, f380j[0]);
        }

        @Override // p010A9.AbstractC0084w.a
        /* JADX INFO: renamed from: c */
        public Collection mo300c(C7922f name, InterfaceC2378b location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            return !mo299b().contains(name) ? CollectionsKt.m34527m() : (Collection) this.f384d.invoke(name);
        }

        @Override // p010A9.AbstractC0084w.a
        /* JADX INFO: renamed from: d */
        public Set mo301d() {
            return (Set) AbstractC0204m.m808a(this.f388h, this, f380j[1]);
        }

        @Override // p010A9.AbstractC0084w.a
        /* JADX INFO: renamed from: e */
        public void mo302e(Collection result, C9255d kindFilter, Function1 nameFilter, InterfaceC2378b location) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
            Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
            Intrinsics.checkNotNullParameter(location, "location");
            if (kindFilter.m39709a(C9255d.f34785c.m39722i())) {
                Set<C7922f> setMo301d = mo301d();
                ArrayList arrayList = new ArrayList();
                for (C7922f c7922f : setMo301d) {
                    if (((Boolean) nameFilter.invoke(c7922f)).booleanValue()) {
                        arrayList.addAll(mo298a(c7922f, location));
                    }
                }
                C8501l INSTANCE = C8501l.f32202a;
                Intrinsics.checkNotNullExpressionValue(INSTANCE, "INSTANCE");
                CollectionsKt.m34542B(arrayList, INSTANCE);
                result.addAll(arrayList);
            }
            if (kindFilter.m39709a(C9255d.f34785c.m39717d())) {
                Set<C7922f> setMo299b = mo299b();
                ArrayList arrayList2 = new ArrayList();
                for (C7922f c7922f2 : setMo299b) {
                    if (((Boolean) nameFilter.invoke(c7922f2)).booleanValue()) {
                        arrayList2.addAll(mo300c(c7922f2, location));
                    }
                }
                C8501l INSTANCE2 = C8501l.f32202a;
                Intrinsics.checkNotNullExpressionValue(INSTANCE2, "INSTANCE");
                CollectionsKt.m34542B(arrayList2, INSTANCE2);
                result.addAll(arrayList2);
            }
        }

        @Override // p010A9.AbstractC0084w.a
        /* JADX INFO: renamed from: f */
        public InterfaceC1408l0 mo303f(C7922f name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return (InterfaceC1408l0) this.f386f.invoke(name);
        }

        @Override // p010A9.AbstractC0084w.a
        /* JADX INFO: renamed from: g */
        public Set mo304g() {
            return this.f383c.keySet();
        }
    }

    protected AbstractC0084w(C9455p c10, List functionList, List propertyList, List typeAliasList, Function0 classNames) {
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(functionList, "functionList");
        Intrinsics.checkNotNullParameter(propertyList, "propertyList");
        Intrinsics.checkNotNullParameter(typeAliasList, "typeAliasList");
        Intrinsics.checkNotNullParameter(classNames, "classNames");
        this.f361b = c10;
        this.f362c = m288q(functionList, propertyList, typeAliasList);
        this.f363d = c10.m40222h().mo767d(new C0082u(classNames));
        this.f364e = c10.m40222h().mo769f(new C0083v(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Set m286k(Function0 function0) {
        return CollectionsKt.m34272Y0((Iterable) function0.invoke());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final Set m287l(AbstractC0084w abstractC0084w) {
        Set setMo157v = abstractC0084w.mo157v();
        if (setMo157v == null) {
            return null;
        }
        return AbstractC7953V.m34372m(AbstractC7953V.m34372m(abstractC0084w.m297t(), abstractC0084w.f362c.mo304g()), setMo157v);
    }

    /* JADX INFO: renamed from: q */
    private final a m288q(List list, List list2, List list3) {
        return this.f361b.m40217c().m40192g().mo40208a() ? new b(this, list, list2, list3) : new c(this, list, list2, list3);
    }

    /* JADX INFO: renamed from: r */
    private final InterfaceC1393e m289r(C7922f c7922f) {
        return this.f361b.m40217c().m40187b(mo156p(c7922f));
    }

    /* JADX INFO: renamed from: u */
    private final Set m290u() {
        return (Set) AbstractC0204m.m809b(this.f364e, this, f360f[1]);
    }

    /* JADX INFO: renamed from: y */
    private final InterfaceC1408l0 m291y(C7922f c7922f) {
        return this.f362c.mo303f(c7922f);
    }

    /* JADX INFO: renamed from: A */
    protected boolean mo254A(InterfaceC1398g0 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        return true;
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: a */
    public Collection mo256a(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return this.f362c.mo298a(name, location);
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: b */
    public Set mo292b() {
        return this.f362c.mo299b();
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: c */
    public Collection mo257c(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return this.f362c.mo300c(name, location);
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: d */
    public Set mo293d() {
        return this.f362c.mo301d();
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: e */
    public InterfaceC1399h mo153e(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        if (mo160z(name)) {
            return m289r(name);
        }
        if (this.f362c.mo304g().contains(name)) {
            return m291y(name);
        }
        return null;
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: g */
    public Set mo294g() {
        return m290u();
    }

    /* JADX INFO: renamed from: j */
    protected abstract void mo155j(Collection collection, Function1 function1);

    /* JADX INFO: renamed from: m */
    protected final Collection m295m(C9255d kindFilter, Function1 nameFilter, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        Intrinsics.checkNotNullParameter(location, "location");
        ArrayList arrayList = new ArrayList(0);
        C9255d.a aVar = C9255d.f34785c;
        if (kindFilter.m39709a(aVar.m39720g())) {
            mo155j(arrayList, nameFilter);
        }
        this.f362c.mo302e(arrayList, kindFilter, nameFilter, location);
        if (kindFilter.m39709a(aVar.m39716c())) {
            for (C7922f c7922f : m297t()) {
                if (((Boolean) nameFilter.invoke(c7922f)).booleanValue()) {
                    AbstractC1559a.m5851a(arrayList, m289r(c7922f));
                }
            }
        }
        if (kindFilter.m39709a(C9255d.f34785c.m39721h())) {
            for (C7922f c7922f2 : this.f362c.mo304g()) {
                if (((Boolean) nameFilter.invoke(c7922f2)).booleanValue()) {
                    AbstractC1559a.m5851a(arrayList, this.f362c.mo303f(c7922f2));
                }
            }
        }
        return AbstractC1559a.m5853c(arrayList);
    }

    /* JADX INFO: renamed from: n */
    protected void mo258n(C7922f name, List functions) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(functions, "functions");
    }

    /* JADX INFO: renamed from: o */
    protected void mo259o(C7922f name, List descriptors) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
    }

    /* JADX INFO: renamed from: p */
    protected abstract C7918b mo156p(C7922f c7922f);

    /* JADX INFO: renamed from: s */
    protected final C9455p m296s() {
        return this.f361b;
    }

    /* JADX INFO: renamed from: t */
    public final Set m297t() {
        return (Set) AbstractC0204m.m808a(this.f363d, this, f360f[0]);
    }

    /* JADX INFO: renamed from: v */
    protected abstract Set mo157v();

    /* JADX INFO: renamed from: w */
    protected abstract Set mo158w();

    /* JADX INFO: renamed from: x */
    protected abstract Set mo159x();

    /* JADX INFO: renamed from: z */
    protected boolean mo160z(C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return m297t().contains(name);
    }
}
