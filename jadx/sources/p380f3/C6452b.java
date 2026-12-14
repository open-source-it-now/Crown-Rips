package p380f3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f3.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6452b {

    /* JADX INFO: renamed from: a */
    private final ConcurrentHashMap f24901a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public final List m27462a(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f24901a.get(appId);
        if (concurrentHashMap == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(concurrentHashMap.size());
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((C6451a) ((Map.Entry) it.next()).getValue());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final void m27463b(String appId, List gateKeeperList) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(gateKeeperList, "gateKeeperList");
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        Iterator it = gateKeeperList.iterator();
        while (it.hasNext()) {
            C6451a c6451a = (C6451a) it.next();
            concurrentHashMap.put(c6451a.m27460a(), c6451a);
        }
        this.f24901a.put(appId, concurrentHashMap);
    }
}
