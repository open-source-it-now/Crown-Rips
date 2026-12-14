package p261V8;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p058E9.C0564l;
import p058E9.EnumC0563k;
import p105I8.C0995o;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1424t0;
import p153M8.EnumC1557q;
import p153M8.EnumC1558r;
import p336b9.InterfaceC4014b;
import p336b9.InterfaceC4025m;
import p449k9.C7918b;
import p449k9.C7922f;
import p462l8.AbstractC8213r;
import p525q9.AbstractC8814g;
import p525q9.C8809b;
import p525q9.C8818k;

/* JADX INFO: renamed from: V8.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2728f {

    /* JADX INFO: renamed from: a */
    public static final C2728f f9745a = new C2728f();

    /* JADX INFO: renamed from: b */
    private static final Map f9746b = AbstractC7944L.m34336l(AbstractC8213r.m35247a("PACKAGE", EnumSet.noneOf(EnumC1558r.class)), AbstractC8213r.m35247a("TYPE", EnumSet.of(EnumC1558r.CLASS, EnumC1558r.FILE)), AbstractC8213r.m35247a("ANNOTATION_TYPE", EnumSet.of(EnumC1558r.ANNOTATION_CLASS)), AbstractC8213r.m35247a("TYPE_PARAMETER", EnumSet.of(EnumC1558r.TYPE_PARAMETER)), AbstractC8213r.m35247a("FIELD", EnumSet.of(EnumC1558r.FIELD)), AbstractC8213r.m35247a("LOCAL_VARIABLE", EnumSet.of(EnumC1558r.LOCAL_VARIABLE)), AbstractC8213r.m35247a("PARAMETER", EnumSet.of(EnumC1558r.VALUE_PARAMETER)), AbstractC8213r.m35247a("CONSTRUCTOR", EnumSet.of(EnumC1558r.CONSTRUCTOR)), AbstractC8213r.m35247a("METHOD", EnumSet.of(EnumC1558r.FUNCTION, EnumC1558r.PROPERTY_GETTER, EnumC1558r.PROPERTY_SETTER)), AbstractC8213r.m35247a("TYPE_USE", EnumSet.of(EnumC1558r.TYPE)));

    /* JADX INFO: renamed from: c */
    private static final Map f9747c = AbstractC7944L.m34336l(AbstractC8213r.m35247a("RUNTIME", EnumC1557q.RUNTIME), AbstractC8213r.m35247a("CLASS", EnumC1557q.BINARY), AbstractC8213r.m35247a("SOURCE", EnumC1557q.SOURCE));

    private C2728f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final AbstractC0367S m10624e(InterfaceC1367H module) {
        AbstractC0367S type;
        Intrinsics.checkNotNullParameter(module, "module");
        InterfaceC1424t0 interfaceC1424t0M10604b = AbstractC2723a.m10604b(C2726d.f9739a.m10621d(), module.mo2265o().m3788p(C0995o.a.f3152H));
        return (interfaceC1424t0M10604b == null || (type = interfaceC1424t0M10604b.getType()) == null) ? C0564l.m2302d(EnumC0563k.f1882I0, new String[0]) : type;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC8814g m10625b(InterfaceC4014b interfaceC4014b) {
        InterfaceC4025m interfaceC4025m = interfaceC4014b instanceof InterfaceC4025m ? (InterfaceC4025m) interfaceC4014b : null;
        if (interfaceC4025m != null) {
            Map map = f9747c;
            C7922f c7922fMo8342d = interfaceC4025m.mo8342d();
            EnumC1557q enumC1557q = (EnumC1557q) map.get(c7922fMo8342d != null ? c7922fMo8342d.m34183b() : null);
            if (enumC1557q != null) {
                C7918b c7918bM34146c = C7918b.f30495d.m34146c(C0995o.a.f3158K);
                C7922f c7922fM34180f = C7922f.m34180f(enumC1557q.name());
                Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
                return new C8818k(c7918bM34146c, c7922fM34180f);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final Set m10626c(String str) {
        EnumSet enumSet = (EnumSet) f9746b.get(str);
        return enumSet != null ? enumSet : AbstractC7953V.m34364e();
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC8814g m10627d(List arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        ArrayList<InterfaceC4025m> arrayList = new ArrayList();
        for (Object obj : arguments) {
            if (obj instanceof InterfaceC4025m) {
                arrayList.add(obj);
            }
        }
        ArrayList<EnumC1558r> arrayList2 = new ArrayList();
        for (InterfaceC4025m interfaceC4025m : arrayList) {
            C2728f c2728f = f9745a;
            C7922f c7922fMo8342d = interfaceC4025m.mo8342d();
            CollectionsKt.m34543C(arrayList2, c2728f.m10626c(c7922fMo8342d != null ? c7922fMo8342d.m34183b() : null));
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m34538x(arrayList2, 10));
        for (EnumC1558r enumC1558r : arrayList2) {
            C7918b c7918bM34146c = C7918b.f30495d.m34146c(C0995o.a.f3156J);
            C7922f c7922fM34180f = C7922f.m34180f(enumC1558r.name());
            Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
            arrayList3.add(new C8818k(c7918bM34146c, c7922fM34180f));
        }
        return new C8809b(arrayList3, C2727e.f9744a);
    }
}
