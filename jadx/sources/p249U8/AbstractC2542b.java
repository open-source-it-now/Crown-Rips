package p249U8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p105I8.C0995o;
import p347c9.C4136l;
import p347c9.EnumC4130i;
import p347c9.EnumC4134k;
import p449k9.C7919c;

/* JADX INFO: renamed from: U8.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2542b {

    /* JADX INFO: renamed from: c */
    private static final a f9091c = new a(null);

    /* JADX INFO: renamed from: d */
    private static final Map f9092d;

    /* JADX INFO: renamed from: a */
    private final C2523D f9093a;

    /* JADX INFO: renamed from: b */
    private final ConcurrentHashMap f9094b;

    /* JADX INFO: renamed from: U8.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (EnumC2543c enumC2543c : EnumC2543c.values()) {
            String strM9924b = enumC2543c.m9924b();
            if (linkedHashMap.get(strM9924b) == null) {
                linkedHashMap.put(strM9924b, enumC2543c);
            }
        }
        f9092d = linkedHashMap;
    }

    public AbstractC2542b(C2523D javaTypeEnhancementState) {
        Intrinsics.checkNotNullParameter(javaTypeEnhancementState, "javaTypeEnhancementState");
        this.f9093a = javaTypeEnhancementState;
        this.f9094b = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: b */
    private final Set m9901b(Set set) {
        return set.contains(EnumC2543c.TYPE_USE) ? AbstractC7953V.m34372m(AbstractC7953V.m34371l(AbstractC7967j.m34475V0(EnumC2543c.values()), EnumC2543c.TYPE_PARAMETER_BOUNDS), set) : set;
    }

    /* JADX INFO: renamed from: e */
    private final C2563w m9902e(Object obj) {
        C4136l c4136lM9904i;
        C2563w c2563wM9911u = m9911u(obj);
        if (c2563wM9911u != null) {
            return c2563wM9911u;
        }
        Pair pairM9912w = m9912w(obj);
        if (pairM9912w == null) {
            return null;
        }
        Object first = pairM9912w.getFirst();
        Set set = (Set) pairM9912w.getSecond();
        EnumC2534O enumC2534OM9910t = m9910t(obj);
        if (enumC2534OM9910t == null) {
            enumC2534OM9910t = m9909s(first);
        }
        if (enumC2534OM9910t.m9853c() || (c4136lM9904i = m9904i(first, C2541a.f9090a)) == null) {
            return null;
        }
        return new C2563w(C4136l.m18652b(c4136lM9904i, null, enumC2534OM9910t.m9854d(), 1, null), set, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final boolean m9903f(Object extractNullability) {
        Intrinsics.checkNotNullParameter(extractNullability, "$this$extractNullability");
        return false;
    }

    /* JADX INFO: renamed from: i */
    private final C4136l m9904i(Object obj, Function1 function1) {
        C4136l c4136lM9907q;
        C4136l c4136lM9907q2 = m9907q(obj, ((Boolean) function1.invoke(obj)).booleanValue());
        if (c4136lM9907q2 != null) {
            return c4136lM9907q2;
        }
        Object objM9922v = m9922v(obj);
        if (objM9922v == null) {
            return null;
        }
        EnumC2534O enumC2534OM9909s = m9909s(obj);
        if (enumC2534OM9909s.m9853c() || (c4136lM9907q = m9907q(objM9922v, ((Boolean) function1.invoke(objM9922v)).booleanValue())) == null) {
            return null;
        }
        return C4136l.m18652b(c4136lM9907q, null, enumC2534OM9909s.m9854d(), 1, null);
    }

    /* JADX INFO: renamed from: j */
    private final Object m9905j(Object obj, C7919c c7919c) {
        for (Object obj2 : mo9919m(obj)) {
            if (Intrinsics.m34617b(mo9917k(obj2), c7919c)) {
                return obj2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    private final boolean m9906n(Object obj, C7919c c7919c) {
        Iterable iterableMo9919m = mo9919m(obj);
        if ((iterableMo9919m instanceof Collection) && ((Collection) iterableMo9919m).isEmpty()) {
            return false;
        }
        Iterator it = iterableMo9919m.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m34617b(mo9917k(it.next()), c7919c)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
    
        if (r5.equals("ALWAYS") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r5.equals("NEVER") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0085, code lost:
    
        if (r5.equals("MAYBE") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0088, code lost:
    
        r5 = p347c9.EnumC4134k.NULLABLE;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C4136l m9907q(Object obj, boolean z10) {
        EnumC4134k enumC4134k;
        C7919c c7919cMo9917k = mo9917k(obj);
        if (c7919cMo9917k == null) {
            return null;
        }
        EnumC2534O enumC2534O = (EnumC2534O) this.f9093a.m9807c().invoke(c7919cMo9917k);
        if (enumC2534O.m9853c()) {
            return null;
        }
        if (AbstractC2529J.m9837m().contains(c7919cMo9917k)) {
            enumC4134k = EnumC4134k.NOT_NULL;
        } else if (AbstractC2529J.m9838n().contains(c7919cMo9917k)) {
            enumC4134k = EnumC4134k.NULLABLE;
        } else if (AbstractC2529J.m9826b().contains(c7919cMo9917k)) {
            enumC4134k = EnumC4134k.FORCE_FLEXIBILITY;
        } else {
            if (!Intrinsics.m34617b(c7919cMo9917k, AbstractC2529J.m9827c())) {
                return null;
            }
            String str = (String) CollectionsKt.m34289k0(mo9913c(obj, false));
            if (str != null) {
                switch (str.hashCode()) {
                    case 73135176:
                        break;
                    case 74175084:
                        break;
                    case 433141802:
                        if (str.equals("UNKNOWN")) {
                            enumC4134k = EnumC4134k.FORCE_FLEXIBILITY;
                            break;
                        }
                        return null;
                    case 1933739535:
                        break;
                    default:
                        return null;
                }
            } else {
                enumC4134k = EnumC4134k.NOT_NULL;
            }
        }
        return new C4136l(enumC4134k, enumC2534O.m9854d() || z10);
    }

    /* JADX INFO: renamed from: r */
    private final EnumC2534O m9908r(Object obj) {
        C7919c c7919cMo9917k = mo9917k(obj);
        return (c7919cMo9917k == null || !AbstractC2564x.m9978b().containsKey(c7919cMo9917k)) ? m9909s(obj) : (EnumC2534O) this.f9093a.m9807c().invoke(c7919cMo9917k);
    }

    /* JADX INFO: renamed from: s */
    private final EnumC2534O m9909s(Object obj) {
        EnumC2534O enumC2534OM9910t = m9910t(obj);
        return enumC2534OM9910t != null ? enumC2534OM9910t : this.f9093a.m9808d().m9815c();
    }

    /* JADX INFO: renamed from: t */
    private final EnumC2534O m9910t(Object obj) {
        Iterable iterableMo9913c;
        String str;
        EnumC2534O enumC2534O = (EnumC2534O) this.f9093a.m9808d().m9817e().get(mo9917k(obj));
        if (enumC2534O != null) {
            return enumC2534O;
        }
        Object objM9905j = m9905j(obj, AbstractC2529J.m9840p());
        if (objM9905j == null || (iterableMo9913c = mo9913c(objM9905j, false)) == null || (str = (String) CollectionsKt.m34289k0(iterableMo9913c)) == null) {
            return null;
        }
        EnumC2534O enumC2534OM9816d = this.f9093a.m9808d().m9816d();
        if (enumC2534OM9816d != null) {
            return enumC2534OM9816d;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -2137067054) {
            if (iHashCode != -1838656823) {
                if (iHashCode == 2656902 && str.equals("WARN")) {
                    return EnumC2534O.WARN;
                }
            } else if (str.equals("STRICT")) {
                return EnumC2534O.STRICT;
            }
        } else if (str.equals("IGNORE")) {
            return EnumC2534O.IGNORE;
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    private final C2563w m9911u(Object obj) {
        C2563w c2563w;
        if (this.f9093a.m9806b() || (c2563w = (C2563w) AbstractC2564x.m9977a().get(mo9917k(obj))) == null) {
            return null;
        }
        EnumC2534O enumC2534OM9908r = m9908r(obj);
        if (enumC2534OM9908r == EnumC2534O.IGNORE) {
            enumC2534OM9908r = null;
        }
        if (enumC2534OM9908r == null) {
            return null;
        }
        return C2563w.m9972b(c2563w, C4136l.m18652b(c2563w.m9975d(), null, enumC2534OM9908r.m9854d(), 1, null), null, false, 6, null);
    }

    /* JADX INFO: renamed from: w */
    private final Pair m9912w(Object obj) {
        Object objM9905j;
        Object next;
        if (this.f9093a.m9808d().m9818f() || (objM9905j = m9905j(obj, AbstractC2529J.m9831g())) == null) {
            return null;
        }
        Iterator it = mo9919m(obj).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (m9922v(next) == null);
        if (next == null) {
            return null;
        }
        Iterable iterableMo9913c = mo9913c(objM9905j, true);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = iterableMo9913c.iterator();
        while (it2.hasNext()) {
            EnumC2543c enumC2543c = (EnumC2543c) f9092d.get((String) it2.next());
            if (enumC2543c != null) {
                linkedHashSet.add(enumC2543c);
            }
        }
        return new Pair(next, m9901b(linkedHashSet));
    }

    /* JADX INFO: renamed from: c */
    protected abstract Iterable mo9913c(Object obj, boolean z10);

    /* JADX INFO: renamed from: d */
    public final C2524E m9914d(C2524E c2524e, Iterable annotations) {
        EnumMap enumMapM9812b;
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        if (!this.f9093a.m9806b()) {
            ArrayList<C2563w> arrayList = new ArrayList();
            Iterator it = annotations.iterator();
            while (it.hasNext()) {
                C2563w c2563wM9902e = m9902e(it.next());
                if (c2563wM9902e != null) {
                    arrayList.add(c2563wM9902e);
                }
            }
            if (!arrayList.isEmpty()) {
                EnumMap enumMap = new EnumMap(EnumC2543c.class);
                for (C2563w c2563w : arrayList) {
                    for (EnumC2543c enumC2543c : c2563w.m9976e()) {
                        if (enumMap.containsKey(enumC2543c) && mo9920o()) {
                            C2563w c2563w2 = (C2563w) enumMap.get(enumC2543c);
                            if (c2563w2 != null) {
                                C4136l c4136lM9975d = c2563w2.m9975d();
                                C4136l c4136lM9975d2 = c2563w.m9975d();
                                if (!Intrinsics.m34617b(c4136lM9975d2, c4136lM9975d) && (!c4136lM9975d2.m18655d() || c4136lM9975d.m18655d())) {
                                    c2563w2 = (c4136lM9975d2.m18655d() || !c4136lM9975d.m18655d()) ? null : c2563w;
                                }
                                enumMap.put(enumC2543c, c2563w2);
                            }
                        } else {
                            enumMap.put(enumC2543c, c2563w);
                        }
                    }
                }
                EnumMap enumMap2 = (c2524e == null || (enumMapM9812b = c2524e.m9812b()) == null) ? new EnumMap(EnumC2543c.class) : new EnumMap(enumMapM9812b);
                boolean z10 = false;
                for (Map.Entry entry : enumMap.entrySet()) {
                    EnumC2543c enumC2543c2 = (EnumC2543c) entry.getKey();
                    C2563w c2563w3 = (C2563w) entry.getValue();
                    if (c2563w3 != null) {
                        enumMap2.put(enumC2543c2, c2563w3);
                        z10 = true;
                    }
                }
                if (z10) {
                    return new C2524E(enumMap2);
                }
            }
        }
        return c2524e;
    }

    /* JADX INFO: renamed from: g */
    public final EnumC4130i m9915g(Iterable annotations) {
        EnumC4130i enumC4130i;
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Iterator it = annotations.iterator();
        EnumC4130i enumC4130i2 = null;
        while (it.hasNext()) {
            C7919c c7919cMo9917k = mo9917k(it.next());
            if (CollectionsKt.m34271Y(AbstractC2529J.m9839o(), c7919cMo9917k)) {
                enumC4130i = EnumC4130i.READ_ONLY;
            } else if (CollectionsKt.m34271Y(AbstractC2529J.m9836l(), c7919cMo9917k)) {
                enumC4130i = EnumC4130i.MUTABLE;
            } else {
                continue;
            }
            if (enumC4130i2 != null && enumC4130i2 != enumC4130i) {
                return null;
            }
            enumC4130i2 = enumC4130i;
        }
        return enumC4130i2;
    }

    /* JADX INFO: renamed from: h */
    public final C4136l m9916h(Iterable annotations, Function1 forceWarning) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(forceWarning, "forceWarning");
        Iterator it = annotations.iterator();
        C4136l c4136l = null;
        while (it.hasNext()) {
            C4136l c4136lM9904i = m9904i(it.next(), forceWarning);
            if (c4136l != null) {
                if (c4136lM9904i != null && !Intrinsics.m34617b(c4136lM9904i, c4136l) && (!c4136lM9904i.m18655d() || c4136l.m18655d())) {
                    if (c4136lM9904i.m18655d() || !c4136l.m18655d()) {
                        return null;
                    }
                }
            }
            c4136l = c4136lM9904i;
        }
        return c4136l;
    }

    /* JADX INFO: renamed from: k */
    protected abstract C7919c mo9917k(Object obj);

    /* JADX INFO: renamed from: l */
    protected abstract Object mo9918l(Object obj);

    /* JADX INFO: renamed from: m */
    protected abstract Iterable mo9919m(Object obj);

    /* JADX INFO: renamed from: o */
    public abstract boolean mo9920o();

    /* JADX INFO: renamed from: p */
    public final boolean m9921p(Object annotation) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        Object objM9905j = m9905j(annotation, C0995o.a.f3152H);
        if (objM9905j == null) {
            return false;
        }
        Iterable iterableMo9913c = mo9913c(objM9905j, false);
        if ((iterableMo9913c instanceof Collection) && ((Collection) iterableMo9913c).isEmpty()) {
            return false;
        }
        Iterator it = iterableMo9913c.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m34617b((String) it.next(), "TYPE")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: v */
    public final Object m9922v(Object annotation) {
        Object objM9922v;
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        if (this.f9093a.m9808d().m9818f()) {
            return null;
        }
        if (CollectionsKt.m34271Y(AbstractC2529J.m9825a(), mo9917k(annotation)) || m9906n(annotation, AbstractC2529J.m9830f())) {
            return annotation;
        }
        if (!m9906n(annotation, AbstractC2529J.m9832h())) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.f9094b;
        Object objMo9918l = mo9918l(annotation);
        Object obj = concurrentHashMap.get(objMo9918l);
        if (obj != null) {
            return obj;
        }
        Iterator it = mo9919m(annotation).iterator();
        do {
            if (!it.hasNext()) {
                objM9922v = null;
                break;
            }
            objM9922v = m9922v(it.next());
        } while (objM9922v == null);
        if (objM9922v == null) {
            return null;
        }
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(objMo9918l, objM9922v);
        return objPutIfAbsent == null ? objM9922v : objPutIfAbsent;
    }
}
