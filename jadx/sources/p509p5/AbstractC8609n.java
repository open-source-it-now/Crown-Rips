package p509p5;

import android.os.Bundle;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p521q5.C8727i;

/* JADX INFO: renamed from: p5.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8609n {

    /* JADX INFO: renamed from: a */
    private static final Set f32453a = new HashSet(Arrays.asList("native", "unity"));

    /* JADX INFO: renamed from: b */
    private static final Map f32454b = new HashMap();

    /* JADX INFO: renamed from: c */
    private static final C8727i f32455c = new C8727i("PlayCoreVersion");

    /* JADX INFO: renamed from: a */
    public static Bundle m37148a() {
        Bundle bundle = new Bundle();
        Map mapM37149b = m37149b();
        bundle.putInt("playcore_version_code", ((Integer) mapM37149b.get("java")).intValue());
        if (mapM37149b.containsKey("native")) {
            bundle.putInt("playcore_native_version", ((Integer) mapM37149b.get("native")).intValue());
        }
        if (mapM37149b.containsKey("unity")) {
            bundle.putInt("playcore_unity_version", ((Integer) mapM37149b.get("unity")).intValue());
        }
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized Map m37149b() {
        Map map;
        map = f32454b;
        map.put("java", 11004);
        return map;
    }
}
