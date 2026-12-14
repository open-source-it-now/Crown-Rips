package ua;

import java.util.HashMap;
import java.util.Map;
import p155Ma.C1575e;
import p625ya.C9466a;

/* JADX INFO: renamed from: ua.d */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC9169d {

    /* JADX INFO: renamed from: a */
    private static Map f34411a;

    static {
        HashMap map = new HashMap();
        f34411a = map;
        map.put(C9466a.f35435b.m40237b(), C1575e.f5293d);
        f34411a.put(C9466a.f35436c.m40237b(), C1575e.f5294e);
        f34411a.put(C9466a.f35437d.m40237b(), C1575e.f5295f);
    }

    /* JADX INFO: renamed from: a */
    static C1575e m39366a(String str) {
        return (C1575e) f34411a.get(str);
    }
}
