package p459l5;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: l5.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8179n {

    /* JADX INFO: renamed from: a */
    private static final Set f31084a = new HashSet(Arrays.asList("app_update", "review"));

    /* JADX INFO: renamed from: b */
    private static final Set f31085b = new HashSet(Arrays.asList("native", "unity"));

    /* JADX INFO: renamed from: c */
    private static final Map f31086c = new HashMap();

    /* JADX INFO: renamed from: d */
    private static final C8181p f31087d = new C8181p("PlayCoreVersion");

    /* JADX INFO: renamed from: a */
    public static synchronized Map m35208a(String str) {
        Map map;
        try {
            map = f31086c;
            if (!map.containsKey("app_update")) {
                HashMap map2 = new HashMap();
                map2.put("java", 11004);
                map.put("app_update", map2);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Map) map.get("app_update");
    }
}
