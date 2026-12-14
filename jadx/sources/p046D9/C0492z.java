package p046D9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0357L;
import p034C9.AbstractC0360M0;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p034C9.AbstractC0390h0;
import p034C9.C0366Q;
import p034C9.C0410r0;
import p034C9.C0423y;
import p524q8.AbstractC8800a;
import p525q9.C8824q;

/* JADX INFO: renamed from: D9.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0492z {

    /* JADX INFO: renamed from: a */
    public static final C0492z f1590a = new C0492z();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: D9.z$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f1591a = new c("START", 0);

        /* JADX INFO: renamed from: b */
        public static final a f1592b = new C9519a("ACCEPT_NULL", 1);

        /* JADX INFO: renamed from: c */
        public static final a f1593c = new d("UNKNOWN", 2);

        /* JADX INFO: renamed from: d */
        public static final a f1594d = new b("NOT_NULL", 3);

        /* JADX INFO: renamed from: e */
        private static final /* synthetic */ a[] f1595e;

        /* JADX INFO: renamed from: f */
        private static final /* synthetic */ EnumEntries f1596f;

        /* JADX INFO: renamed from: D9.z$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class C9519a extends a {
            C9519a(String str, int i10) {
                super(str, i10, null);
            }

            @Override // p046D9.C0492z.a
            /* JADX INFO: renamed from: b */
            public a mo1995b(AbstractC0360M0 nextType) {
                Intrinsics.checkNotNullParameter(nextType, "nextType");
                return m1996c(nextType);
            }
        }

        /* JADX INFO: renamed from: D9.z$a$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class b extends a {
            b(String str, int i10) {
                super(str, i10, null);
            }

            @Override // p046D9.C0492z.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public b mo1995b(AbstractC0360M0 nextType) {
                Intrinsics.checkNotNullParameter(nextType, "nextType");
                return this;
            }
        }

        /* JADX INFO: renamed from: D9.z$a$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class c extends a {
            c(String str, int i10) {
                super(str, i10, null);
            }

            @Override // p046D9.C0492z.a
            /* JADX INFO: renamed from: b */
            public a mo1995b(AbstractC0360M0 nextType) {
                Intrinsics.checkNotNullParameter(nextType, "nextType");
                return m1996c(nextType);
            }
        }

        /* JADX INFO: renamed from: D9.z$a$d */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class d extends a {
            d(String str, int i10) {
                super(str, i10, null);
            }

            @Override // p046D9.C0492z.a
            /* JADX INFO: renamed from: b */
            public a mo1995b(AbstractC0360M0 nextType) {
                Intrinsics.checkNotNullParameter(nextType, "nextType");
                a aVarM1996c = m1996c(nextType);
                return aVarM1996c == a.f1592b ? this : aVarM1996c;
            }
        }

        static {
            a[] aVarArrM1994a = m1994a();
            f1595e = aVarArrM1994a;
            f1596f = AbstractC8800a.m37687a(aVarArrM1994a);
        }

        public /* synthetic */ a(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10);
        }

        /* JADX INFO: renamed from: a */
        private static final /* synthetic */ a[] m1994a() {
            return new a[]{f1591a, f1592b, f1593c, f1594d};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f1595e.clone();
        }

        /* JADX INFO: renamed from: b */
        public abstract a mo1995b(AbstractC0360M0 abstractC0360M0);

        /* JADX INFO: renamed from: c */
        protected final a m1996c(AbstractC0360M0 abstractC0360M0) {
            Intrinsics.checkNotNullParameter(abstractC0360M0, "<this>");
            if (abstractC0360M0.mo1243M0()) {
                return f1592b;
            }
            if (abstractC0360M0 instanceof C0423y) {
                ((C0423y) abstractC0360M0).m1605X0();
            }
            return C0484r.f1584a.m1906a(abstractC0360M0) ? f1594d : f1593c;
        }

        private a(String str, int i10) {
            super(str, i10);
        }
    }

    /* JADX INFO: renamed from: D9.z$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class b extends AbstractC8029k implements Function2 {
        b(Object obj) {
            super(2, obj, C0492z.class, "isStrictSupertype", "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(AbstractC0367S p10, AbstractC0367S p11) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            Intrinsics.checkNotNullParameter(p11, "p1");
            return Boolean.valueOf(((C0492z) this.receiver).m1992g(p10, p11));
        }
    }

    /* JADX INFO: renamed from: D9.z$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class c extends AbstractC8029k implements Function2 {
        c(Object obj) {
            super(2, obj, C0483q.class, "equalTypes", "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(AbstractC0367S p10, AbstractC0367S p11) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            Intrinsics.checkNotNullParameter(p11, "p1");
            return Boolean.valueOf(((C0483q) this.receiver).mo1863d(p10, p11));
        }
    }

    private C0492z() {
    }

    /* JADX INFO: renamed from: c */
    private final Collection m1989c(Collection collection, Function2 function2) {
        ArrayList<AbstractC0382d0> arrayList = new ArrayList(collection);
        Iterator it = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            AbstractC0382d0 abstractC0382d0 = (AbstractC0382d0) it.next();
            if (!arrayList.isEmpty()) {
                for (AbstractC0382d0 abstractC0382d1 : arrayList) {
                    if (abstractC0382d1 != abstractC0382d0) {
                        Intrinsics.m34619d(abstractC0382d1);
                        Intrinsics.m34619d(abstractC0382d0);
                        if (((Boolean) function2.invoke(abstractC0382d1, abstractC0382d0)).booleanValue()) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    private final AbstractC0382d0 m1990e(Set set) {
        if (set.size() == 1) {
            return (AbstractC0382d0) CollectionsKt.m34247E0(set);
        }
        new C0491y(set);
        Collection collectionM1989c = m1989c(set, new b(this));
        collectionM1989c.isEmpty();
        AbstractC0382d0 abstractC0382d0M37730b = C8824q.f32994f.m37730b(collectionM1989c);
        if (abstractC0382d0M37730b != null) {
            return abstractC0382d0M37730b;
        }
        Collection collectionM1989c2 = m1989c(collectionM1989c, new c(InterfaceC0482p.f1578b.m1902a()));
        collectionM1989c2.isEmpty();
        return collectionM1989c2.size() < 2 ? (AbstractC0382d0) CollectionsKt.m34247E0(collectionM1989c2) : new C0366Q(set).m1394g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final String m1991f(Set set) {
        return "This collections cannot be empty! input types: " + CollectionsKt.m34297s0(set, null, null, null, 0, null, null, 63, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final boolean m1992g(AbstractC0367S abstractC0367S, AbstractC0367S abstractC0367S2) {
        C0483q c0483qM1902a = InterfaceC0482p.f1578b.m1902a();
        return c0483qM1902a.mo1862b(abstractC0367S, abstractC0367S2) && !c0483qM1902a.mo1862b(abstractC0367S2, abstractC0367S);
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC0382d0 m1993d(List types) {
        Intrinsics.checkNotNullParameter(types, "types");
        types.size();
        ArrayList<AbstractC0382d0> arrayList = new ArrayList();
        Iterator it = types.iterator();
        while (it.hasNext()) {
            AbstractC0382d0 abstractC0382d0 = (AbstractC0382d0) it.next();
            if (abstractC0382d0.mo1242L0() instanceof C0366Q) {
                Collection<AbstractC0367S> collectionMo1399p = abstractC0382d0.mo1242L0().mo1399p();
                Intrinsics.checkNotNullExpressionValue(collectionMo1399p, "getSupertypes(...)");
                ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(collectionMo1399p, 10));
                for (AbstractC0367S abstractC0367S : collectionMo1399p) {
                    Intrinsics.m34619d(abstractC0367S);
                    AbstractC0382d0 abstractC0382d0M1372d = AbstractC0357L.m1372d(abstractC0367S);
                    if (abstractC0382d0.mo1243M0()) {
                        abstractC0382d0M1372d = abstractC0382d0M1372d.mo1262P0(true);
                    }
                    arrayList2.add(abstractC0382d0M1372d);
                }
                arrayList.addAll(arrayList2);
            } else {
                arrayList.add(abstractC0382d0);
            }
        }
        a aVarMo1995b = a.f1591a;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            aVarMo1995b = aVarMo1995b.mo1995b((AbstractC0360M0) it2.next());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (AbstractC0382d0 abstractC0382d0M1484i : arrayList) {
            if (aVarMo1995b == a.f1594d) {
                if (abstractC0382d0M1484i instanceof C0475i) {
                    abstractC0382d0M1484i = AbstractC0390h0.m1486k((C0475i) abstractC0382d0M1484i);
                }
                abstractC0382d0M1484i = AbstractC0390h0.m1484i(abstractC0382d0M1484i, false, 1, null);
            }
            linkedHashSet.add(abstractC0382d0M1484i);
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m34538x(types, 10));
        Iterator it3 = types.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((AbstractC0382d0) it3.next()).mo1241K0());
        }
        Iterator it4 = arrayList3.iterator();
        if (!it4.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it4.next();
        while (it4.hasNext()) {
            next = ((C0410r0) next).m1554m((C0410r0) it4.next());
        }
        return m1990e(linkedHashSet).mo1263R0((C0410r0) next);
    }
}
