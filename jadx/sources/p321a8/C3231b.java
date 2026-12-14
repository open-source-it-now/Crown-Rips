package p321a8;

import expo.modules.updates.C6360d;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p200Q7.C2079d;

/* JADX INFO: renamed from: a8.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3231b implements InterfaceC3230a {

    /* JADX INFO: renamed from: a */
    private final String f11504a;

    /* JADX INFO: renamed from: b */
    private final C6360d f11505b;

    public C3231b(String runtimeVersion, C6360d config) {
        Intrinsics.checkNotNullParameter(runtimeVersion, "runtimeVersion");
        Intrinsics.checkNotNullParameter(config, "config");
        this.f11504a = runtimeVersion;
        this.f11505b = config;
    }

    @Override // p321a8.InterfaceC3230a
    /* JADX INFO: renamed from: a */
    public C2079d mo12551a(List updates, JSONObject jSONObject) {
        Object obj;
        Intrinsics.checkNotNullParameter(updates, "updates");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : updates) {
            C2079d c2079d = (C2079d) obj2;
            if (Intrinsics.m34617b(this.f11504a, c2079d.m8051k()) && C3236g.f11507a.m12555a(c2079d, jSONObject)) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : arrayList) {
            C2079d c2079d2 = (C2079d) obj3;
            if ((c2079d2.m8055o() == null && c2079d2.m8050j() == null) || (Intrinsics.m34617b(c2079d2.m8055o(), this.f11505b.m27164t()) && Intrinsics.m34617b(c2079d2.m8050j(), this.f11505b.m27160p()))) {
                arrayList2.add(obj3);
            }
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                Date dateM8042b = ((C2079d) next).m8042b();
                do {
                    Object next2 = it.next();
                    Date dateM8042b2 = ((C2079d) next2).m8042b();
                    if (dateM8042b.compareTo(dateM8042b2) < 0) {
                        next = next2;
                        dateM8042b = dateM8042b2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (C2079d) obj;
    }
}
