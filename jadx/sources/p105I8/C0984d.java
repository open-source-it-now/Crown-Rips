package p105I8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import p449k9.C7918b;
import p449k9.C7919c;

/* JADX INFO: renamed from: I8.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0984d {

    /* JADX INFO: renamed from: a */
    public static final C0984d f3050a = new C0984d();

    /* JADX INFO: renamed from: b */
    private static final Set f3051b;

    static {
        Set set = EnumC0992l.f3073f;
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(C0995o.m3821c((EnumC0992l) it.next()));
        }
        List listD0 = CollectionsKt.m34246D0(CollectionsKt.m34246D0(CollectionsKt.m34246D0(arrayList, C0995o.a.f3200h.m34169m()), C0995o.a.f3204j.m34169m()), C0995o.a.f3222s.m34169m());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C7918b.a aVar = C7918b.f30495d;
        Iterator it2 = listD0.iterator();
        while (it2.hasNext()) {
            linkedHashSet.add(aVar.m34146c((C7919c) it2.next()));
        }
        f3051b = linkedHashSet;
    }

    private C0984d() {
    }

    /* JADX INFO: renamed from: a */
    public final Set m3685a() {
        return f3051b;
    }

    /* JADX INFO: renamed from: b */
    public final Set m3686b() {
        return f3051b;
    }
}
