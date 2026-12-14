package p321a8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p200Q7.C2079d;
import p212R7.EnumC2168b;

/* JADX INFO: renamed from: a8.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3235f implements InterfaceC3234e {
    @Override // p321a8.InterfaceC3234e
    /* JADX INFO: renamed from: a */
    public List mo12554a(List updates, C2079d c2079d, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(updates, "updates");
        if (c2079d == null) {
            return CollectionsKt.m34527m();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = updates.iterator();
        C2079d c2079d2 = null;
        C2079d c2079d3 = null;
        while (it.hasNext()) {
            C2079d c2079d4 = (C2079d) it.next();
            if (Intrinsics.m34617b(c2079d4.m8052l(), c2079d.m8052l()) && c2079d4.m8042b().before(c2079d.m8042b())) {
                arrayList.add(c2079d4);
                if (c2079d3 == null || c2079d3.m8042b().before(c2079d4.m8042b())) {
                    c2079d3 = c2079d4;
                }
                if (C3236g.f11507a.m12555a(c2079d4, jSONObject) && (c2079d2 == null || c2079d2.m8042b().before(c2079d4.m8042b()))) {
                    c2079d2 = c2079d4;
                }
            }
        }
        if (c2079d2 != null) {
            arrayList.remove(c2079d2);
        } else if (c2079d3 != null) {
            arrayList.remove(c2079d3);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((C2079d) obj).m8053m() != EnumC2168b.EMBEDDED) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }
}
