package p297Y8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;
import p022B9.AbstractC0204m;
import p022B9.InterfaceC0200i;
import p022B9.InterfaceC0201j;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0371W;
import p034C9.AbstractC0382d0;
import p034C9.EnumC0352I0;
import p034C9.EnumC0362N0;
import p058E9.C0564l;
import p058E9.EnumC0563k;
import p129K8.C1250d;
import p141L8.AbstractC1433y;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1424t0;
import p249U8.AbstractC2528I;
import p261V8.AbstractC2723a;
import p273W8.InterfaceC2773g;
import p285X8.C2873k;
import p309Z8.AbstractC3160b;
import p322a9.InterfaceC3239a;
import p336b9.InterfaceC4013a;
import p336b9.InterfaceC4014b;
import p336b9.InterfaceC4015c;
import p336b9.InterfaceC4017e;
import p336b9.InterfaceC4019g;
import p336b9.InterfaceC4020h;
import p336b9.InterfaceC4025m;
import p336b9.InterfaceC4027o;
import p336b9.InterfaceC4036x;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7922f;
import p462l8.AbstractC8213r;
import p486n9.AbstractC8369n;
import p525q9.AbstractC8814g;
import p525q9.C8808a;
import p525q9.C8816i;
import p525q9.C8818k;
import p525q9.C8826s;
import p525q9.C8828u;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: Y8.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3040j implements InterfaceC2773g {

    /* JADX INFO: renamed from: i */
    static final /* synthetic */ InterfaceC8071k[] f10879i = {C8010F.m34605h(new C8042x(C3040j.class, "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;", 0)), C8010F.m34605h(new C8042x(C3040j.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0)), C8010F.m34605h(new C8042x(C3040j.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0))};

    /* JADX INFO: renamed from: a */
    private final C2873k f10880a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC4013a f10881b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0201j f10882c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0200i f10883d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC3239a f10884e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC0200i f10885f;

    /* JADX INFO: renamed from: g */
    private final boolean f10886g;

    /* JADX INFO: renamed from: h */
    private final boolean f10887h;

    public C3040j(C2873k c10, InterfaceC4013a javaAnnotation, boolean z10) {
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(javaAnnotation, "javaAnnotation");
        this.f10880a = c10;
        this.f10881b = javaAnnotation;
        this.f10882c = c10.m11230e().mo769f(new C3037g(this));
        this.f10883d = c10.m11230e().mo767d(new C3038h(this));
        this.f10884e = c10.m11226a().m11210t().mo8099a(javaAnnotation);
        this.f10885f = c10.m11230e().mo767d(new C3039i(this));
        this.f10886g = javaAnnotation.mo8289i();
        this.f10887h = javaAnnotation.mo8290w() || z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Map m11734f(C3040j c3040j) {
        Collection<InterfaceC4014b> collectionMo8287e = c3040j.f10881b.mo8287e();
        ArrayList arrayList = new ArrayList();
        for (InterfaceC4014b interfaceC4014b : collectionMo8287e) {
            C7922f name = interfaceC4014b.getName();
            if (name == null) {
                name = AbstractC2528I.f8994c;
            }
            AbstractC8814g abstractC8814gM11737n = c3040j.m11737n(interfaceC4014b);
            Pair pairM35247a = abstractC8814gM11737n != null ? AbstractC8213r.m35247a(name, abstractC8814gM11737n) : null;
            if (pairM35247a != null) {
                arrayList.add(pairM35247a);
            }
        }
        return AbstractC7944L.m34342r(arrayList);
    }

    /* JADX INFO: renamed from: g */
    private final InterfaceC1393e m11735g(C7919c c7919c) {
        return AbstractC1433y.m5292d(this.f10880a.m11229d(), C7918b.f30495d.m34146c(c7919c), this.f10880a.m11226a().m11192b().m25757f().m40203r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final C7919c m11736h(C3040j c3040j) {
        C7918b c7918bMo8288g = c3040j.f10881b.mo8288g();
        if (c7918bMo8288g != null) {
            return c7918bMo8288g.m34135a();
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    private final AbstractC8814g m11737n(InterfaceC4014b interfaceC4014b) {
        if (interfaceC4014b instanceof InterfaceC4027o) {
            return C8816i.m37706f(C8816i.f32987a, ((InterfaceC4027o) interfaceC4014b).getValue(), null, 2, null);
        }
        if (interfaceC4014b instanceof InterfaceC4025m) {
            InterfaceC4025m interfaceC4025m = (InterfaceC4025m) interfaceC4014b;
            return m11740q(interfaceC4025m.mo8341b(), interfaceC4025m.mo8342d());
        }
        if (!(interfaceC4014b instanceof InterfaceC4017e)) {
            if (interfaceC4014b instanceof InterfaceC4015c) {
                return m11738o(((InterfaceC4015c) interfaceC4014b).mo8292a());
            }
            if (interfaceC4014b instanceof InterfaceC4020h) {
                return m11741r(((InterfaceC4020h) interfaceC4014b).mo8333c());
            }
            return null;
        }
        InterfaceC4017e interfaceC4017e = (InterfaceC4017e) interfaceC4014b;
        C7922f name = interfaceC4017e.getName();
        if (name == null) {
            name = AbstractC2528I.f8994c;
        }
        Intrinsics.m34619d(name);
        return m11739p(name, interfaceC4017e.mo8295e());
    }

    /* JADX INFO: renamed from: o */
    private final AbstractC8814g m11738o(InterfaceC4013a interfaceC4013a) {
        return new C8808a(new C3040j(this.f10880a, interfaceC4013a, false, 4, null));
    }

    /* JADX INFO: renamed from: p */
    private final AbstractC8814g m11739p(C7922f c7922f, List list) {
        AbstractC0367S abstractC0367SM3785m;
        if (AbstractC0371W.m1420a(getType())) {
            return null;
        }
        InterfaceC1393e interfaceC1393eM38594l = AbstractC9005e.m38594l(this);
        Intrinsics.m34619d(interfaceC1393eM38594l);
        InterfaceC1424t0 interfaceC1424t0M10604b = AbstractC2723a.m10604b(c7922f, interfaceC1393eM38594l);
        if (interfaceC1424t0M10604b == null || (abstractC0367SM3785m = interfaceC1424t0M10604b.getType()) == null) {
            abstractC0367SM3785m = this.f10880a.m11226a().m11203m().mo2265o().m3785m(EnumC0362N0.INVARIANT, C0564l.m2302d(EnumC0563k.f1884J0, new String[0]));
            Intrinsics.checkNotNullExpressionValue(abstractC0367SM3785m, "getArrayType(...)");
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC8814g abstractC8814gM11737n = m11737n((InterfaceC4014b) it.next());
            if (abstractC8814gM11737n == null) {
                abstractC8814gM11737n = new C8828u();
            }
            arrayList.add(abstractC8814gM11737n);
        }
        return C8816i.f32987a.m37707b(arrayList, abstractC0367SM3785m);
    }

    /* JADX INFO: renamed from: q */
    private final AbstractC8814g m11740q(C7918b c7918b, C7922f c7922f) {
        if (c7918b == null || c7922f == null) {
            return null;
        }
        return new C8818k(c7918b, c7922f);
    }

    /* JADX INFO: renamed from: r */
    private final AbstractC8814g m11741r(InterfaceC4036x interfaceC4036x) {
        return C8826s.f33005b.m37733a(this.f10880a.m11232g().m12325p(interfaceC4036x, AbstractC3160b.m12307b(EnumC0352I0.COMMON, false, false, null, 7, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final AbstractC0382d0 m11742s(C3040j c3040j) {
        C7919c c7919cMo5825d = c3040j.mo5825d();
        if (c7919cMo5825d == null) {
            return C0564l.m2302d(EnumC0563k.f1886K0, c3040j.f10881b.toString());
        }
        InterfaceC1393e interfaceC1393eM4696f = C1250d.m4696f(C1250d.f4118a, c7919cMo5825d, c3040j.f10880a.m11229d().mo2265o(), null, 4, null);
        if (interfaceC1393eM4696f == null) {
            InterfaceC4019g interfaceC4019gMo8286b = c3040j.f10881b.mo8286b();
            interfaceC1393eM4696f = interfaceC4019gMo8286b != null ? c3040j.f10880a.m11226a().m11204n().mo11236a(interfaceC4019gMo8286b) : null;
            if (interfaceC1393eM4696f == null) {
                interfaceC1393eM4696f = c3040j.m11735g(c7919cMo5825d);
            }
        }
        return interfaceC1393eM4696f.mo180s();
    }

    @Override // p153M8.InterfaceC1543c
    /* JADX INFO: renamed from: a */
    public Map mo5824a() {
        return (Map) AbstractC0204m.m808a(this.f10885f, this, f10879i[2]);
    }

    @Override // p153M8.InterfaceC1543c
    /* JADX INFO: renamed from: d */
    public C7919c mo5825d() {
        return (C7919c) AbstractC0204m.m809b(this.f10882c, this, f10879i[0]);
    }

    @Override // p273W8.InterfaceC2773g
    /* JADX INFO: renamed from: i */
    public boolean mo10616i() {
        return this.f10886g;
    }

    @Override // p153M8.InterfaceC1543c
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public InterfaceC3239a mo5826j() {
        return this.f10884e;
    }

    @Override // p153M8.InterfaceC1543c
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public AbstractC0382d0 getType() {
        return (AbstractC0382d0) AbstractC0204m.m808a(this.f10883d, this, f10879i[1]);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m11745m() {
        return this.f10887h;
    }

    public String toString() {
        return AbstractC8369n.m35958O(AbstractC8369n.f31650h, this, null, 2, null);
    }

    public /* synthetic */ C3040j(C2873k c2873k, InterfaceC4013a interfaceC4013a, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c2873k, interfaceC4013a, (i10 & 4) != 0 ? false : z10);
    }
}
