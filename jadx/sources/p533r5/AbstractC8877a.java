package p533r5;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: r5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8877a {

    /* JADX INFO: renamed from: a */
    private static final Map f33230a;

    /* JADX INFO: renamed from: b */
    private static final Map f33231b;

    static {
        HashMap map = new HashMap();
        f33230a = map;
        HashMap map2 = new HashMap();
        f33231b = map2;
        map.put(-1, "The Play Store app is either not installed or not the official version.");
        map.put(-2, "Call first requestReviewFlow to get the ReviewInfo.");
        map.put(-100, "Retry with an exponential backoff. Consider filing a bug if fails consistently.");
        map2.put(-1, "PLAY_STORE_NOT_FOUND");
        map2.put(-2, "INVALID_REQUEST");
        map2.put(-100, "INTERNAL_ERROR");
    }

    /* JADX INFO: renamed from: a */
    public static String m37983a(int i10) {
        Map map = f33230a;
        Integer numValueOf = Integer.valueOf(i10);
        if (!map.containsKey(numValueOf)) {
            return "";
        }
        return ((String) map.get(numValueOf)) + " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#" + ((String) f33231b.get(numValueOf)) + ")";
    }
}
