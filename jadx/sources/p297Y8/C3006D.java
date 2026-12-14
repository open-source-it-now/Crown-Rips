package p297Y8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;
import p022B9.AbstractC0204m;
import p022B9.InterfaceC0200i;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1400h0;
import p153M8.InterfaceC1548h;
import p177O8.AbstractC1844H;
import p285X8.AbstractC2865c;
import p285X8.AbstractC2870h;
import p285X8.C2873k;
import p336b9.InterfaceC4019g;
import p336b9.InterfaceC4033u;
import p359d9.AbstractC6079w;
import p359d9.C6081y;
import p359d9.InterfaceC6080x;
import p372e9.C6200a;
import p410h9.C6768c;
import p449k9.C7918b;
import p449k9.C7919c;
import p462l8.AbstractC8213r;
import p561t9.C9061d;

/* JADX INFO: renamed from: Y8.D */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3006D extends AbstractC1844H {

    /* JADX INFO: renamed from: u */
    static final /* synthetic */ InterfaceC8071k[] f10791u = {C8010F.m34605h(new C8042x(C3006D.class, "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;", 0)), C8010F.m34605h(new C8042x(C3006D.class, "partToFacade", "getPartToFacade()Ljava/util/HashMap;", 0))};

    /* JADX INFO: renamed from: i */
    private final InterfaceC4033u f10792i;

    /* JADX INFO: renamed from: n */
    private final C2873k f10793n;

    /* JADX INFO: renamed from: o */
    private final C6768c f10794o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC0200i f10795p;

    /* JADX INFO: renamed from: q */
    private final C3036f f10796q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC0200i f10797r;

    /* JADX INFO: renamed from: s */
    private final InterfaceC1548h f10798s;

    /* JADX INFO: renamed from: t */
    private final InterfaceC0200i f10799t;

    /* JADX INFO: renamed from: Y8.D$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10800a;

        static {
            int[] iArr = new int[C6200a.a.values().length];
            try {
                iArr[C6200a.a.MULTIFILE_CLASS_PART.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C6200a.a.FILE_FACADE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10800a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3006D(C2873k outerContext, InterfaceC4033u jPackage) {
        super(outerContext.m11229d(), jPackage.mo8236d());
        Intrinsics.checkNotNullParameter(outerContext, "outerContext");
        Intrinsics.checkNotNullParameter(jPackage, "jPackage");
        this.f10792i = jPackage;
        C2873k c2873kM11183f = AbstractC2865c.m11183f(outerContext, this, null, 0, 6, null);
        this.f10793n = c2873kM11183f;
        this.f10794o = outerContext.m11226a().m11192b().m25757f().m40192g().mo40214g();
        this.f10795p = c2873kM11183f.m11230e().mo767d(new C3003A(this));
        this.f10796q = new C3036f(c2873kM11183f, jPackage, this);
        this.f10797r = c2873kM11183f.m11230e().mo766c(new C3004B(this), CollectionsKt.m34527m());
        this.f10798s = c2873kM11183f.m11226a().m11199i().m9806b() ? InterfaceC1548h.f5150g.m5836b() : AbstractC2870h.m11221a(c2873kM11183f, jPackage);
        this.f10799t = c2873kM11183f.m11230e().mo767d(new C3005C(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K0 */
    public static final Map m11619K0(C3006D c3006d) {
        List<String> listMo25632a = c3006d.f10793n.m11226a().m11205o().mo25632a(c3006d.mo5180d().m34147a());
        ArrayList arrayList = new ArrayList();
        for (String str : listMo25632a) {
            C7918b.a aVar = C7918b.f30495d;
            C7919c c7919cM38819e = C9061d.m38817d(str).m38819e();
            Intrinsics.checkNotNullExpressionValue(c7919cM38819e, "getFqNameForTopLevelClassMaybeWithDollars(...)");
            InterfaceC6080x interfaceC6080xM25804b = AbstractC6079w.m25804b(c3006d.f10793n.m11226a().m11200j(), aVar.m34146c(c7919cM38819e), c3006d.f10794o);
            Pair pairM35247a = interfaceC6080xM25804b != null ? AbstractC8213r.m35247a(str, interfaceC6080xM25804b) : null;
            if (pairM35247a != null) {
                arrayList.add(pairM35247a);
            }
        }
        return AbstractC7944L.m34342r(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P0 */
    public static final HashMap m11620P0(C3006D c3006d) {
        HashMap map = new HashMap();
        for (Map.Entry entry : c3006d.m11623M0().entrySet()) {
            String str = (String) entry.getKey();
            InterfaceC6080x interfaceC6080x = (InterfaceC6080x) entry.getValue();
            C9061d c9061dM38817d = C9061d.m38817d(str);
            Intrinsics.checkNotNullExpressionValue(c9061dM38817d, "byInternalName(...)");
            C6200a c6200aMo8082d = interfaceC6080x.mo8082d();
            int i10 = a.f10800a[c6200aMo8082d.m26557c().ordinal()];
            if (i10 == 1) {
                String strM26559e = c6200aMo8082d.m26559e();
                if (strM26559e != null) {
                    map.put(c9061dM38817d, C9061d.m38817d(strM26559e));
                }
            } else if (i10 == 2) {
                map.put(c9061dM38817d, c9061dM38817d);
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q0 */
    public static final List m11621Q0(C3006D c3006d) {
        Collection collectionMo8234A = c3006d.f10792i.mo8234A();
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(collectionMo8234A, 10));
        Iterator it = collectionMo8234A.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC4033u) it.next()).mo8236d());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: L0 */
    public final InterfaceC1393e m11622L0(InterfaceC4019g jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        return this.f10796q.m11729i().m11636k0(jClass);
    }

    /* JADX INFO: renamed from: M0 */
    public final Map m11623M0() {
        return (Map) AbstractC0204m.m808a(this.f10795p, this, f10791u[0]);
    }

    @Override // p141L8.InterfaceC1373N
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public C3036f mo4761p() {
        return this.f10796q;
    }

    /* JADX INFO: renamed from: O0 */
    public final List m11625O0() {
        return (List) this.f10797r.invoke();
    }

    @Override // p153M8.AbstractC1542b, p153M8.InterfaceC1541a
    public InterfaceC1548h getAnnotations() {
        return this.f10798s;
    }

    @Override // p177O8.AbstractC1844H, p177O8.AbstractC1874n, p141L8.InterfaceC1415p
    /* JADX INFO: renamed from: j */
    public InterfaceC1400h0 mo239j() {
        return new C6081y(this);
    }

    @Override // p177O8.AbstractC1844H, p177O8.AbstractC1873m
    public String toString() {
        return "Lazy Java package fragment: " + mo5180d() + " of module " + this.f10793n.m11226a().m11203m();
    }
}
