package p249U8;

import java.util.List;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import p347c9.C4136l;
import p347c9.EnumC4134k;
import p449k9.C7919c;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: U8.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2564x {

    /* JADX INFO: renamed from: a */
    private static final List f9130a;

    /* JADX INFO: renamed from: b */
    private static final List f9131b;

    /* JADX INFO: renamed from: c */
    private static final Map f9132c;

    /* JADX INFO: renamed from: d */
    private static final Map f9133d;

    /* JADX INFO: renamed from: e */
    private static final Map f9134e;

    static {
        EnumC2543c enumC2543c = EnumC2543c.FIELD;
        EnumC2543c enumC2543c2 = EnumC2543c.METHOD_RETURN_TYPE;
        EnumC2543c enumC2543c3 = EnumC2543c.VALUE_PARAMETER;
        List listP = CollectionsKt.m34530p(enumC2543c, enumC2543c2, enumC2543c3, EnumC2543c.TYPE_PARAMETER_BOUNDS, EnumC2543c.TYPE_USE);
        f9130a = listP;
        List listE = CollectionsKt.m34519e(enumC2543c3);
        f9131b = listE;
        C7919c c7919cM9835k = AbstractC2529J.m9835k();
        EnumC4134k enumC4134k = EnumC4134k.NOT_NULL;
        Map mapL = AbstractC7944L.m34336l(AbstractC8213r.m35247a(c7919cM9835k, new C2563w(new C4136l(enumC4134k, false, 2, null), listP, false)), AbstractC8213r.m35247a(AbstractC2529J.m9833i(), new C2563w(new C4136l(enumC4134k, false, 2, null), listP, false)), AbstractC8213r.m35247a(AbstractC2529J.m9834j(), new C2563w(new C4136l(EnumC4134k.FORCE_FLEXIBILITY, false, 2, null), listP, false, 4, null)));
        f9132c = mapL;
        Map mapL2 = AbstractC7944L.m34336l(AbstractC8213r.m35247a(AbstractC2529J.m9828d(), new C2563w(new C4136l(enumC4134k, false, 2, null), listE, false, 4, null)), AbstractC8213r.m35247a(AbstractC2529J.m9829e(), new C2563w(new C4136l(EnumC4134k.NULLABLE, false, 2, null), listE, false, 4, null)));
        f9133d = mapL2;
        f9134e = AbstractC7944L.m34339o(mapL, mapL2);
    }

    /* JADX INFO: renamed from: a */
    public static final Map m9977a() {
        return f9134e;
    }

    /* JADX INFO: renamed from: b */
    public static final Map m9978b() {
        return f9132c;
    }
}
