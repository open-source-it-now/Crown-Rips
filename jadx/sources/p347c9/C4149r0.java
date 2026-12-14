package p347c9;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c9.r0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4149r0 {

    /* JADX INFO: renamed from: a */
    private final Map f16907a;

    public C4149r0(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.f16907a = map;
    }

    /* JADX INFO: renamed from: a */
    public final C4149r0 m18692a() {
        Map map = this.f16907a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC7944L.m34329e(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), C4128h.m18640c((C4128h) entry.getValue(), null, null, false, true, 7, null));
        }
        return new C4149r0(linkedHashMap);
    }

    /* JADX INFO: renamed from: b */
    public final Map m18693b() {
        return this.f16907a;
    }
}
