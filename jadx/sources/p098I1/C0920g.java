package p098I1;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: I1.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0920g extends HashMap {
    private C0920g(Map map) {
        super(map);
    }

    /* JADX INFO: renamed from: a */
    public static C0920g m3485a(Map map) {
        return new C0920g(map);
    }

    /* JADX INFO: renamed from: of */
    public static Map m3486of(Object obj, Object obj2) {
        HashMap map = new HashMap(1);
        map.put(obj, obj2);
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: of */
    public static Map m3487of(Object obj, Object obj2, Object obj3, Object obj4) {
        HashMap map = new HashMap(2);
        map.put(obj, obj2);
        map.put(obj3, obj4);
        return Collections.unmodifiableMap(map);
    }
}
