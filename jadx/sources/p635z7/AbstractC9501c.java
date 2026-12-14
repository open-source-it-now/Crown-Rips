package p635z7;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.AbstractC8092j;
import kotlin.sequences.Sequence;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: z7.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9501c {
    /* JADX INFO: renamed from: a */
    public static final Map m40362a(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        Sequence sequenceG = AbstractC8092j.m34774g(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequenceG) {
            Object objM40362a = jSONObject.get((String) obj);
            if (objM40362a instanceof JSONObject) {
                objM40362a = m40362a((JSONObject) objM40362a);
            }
            linkedHashMap.put(obj, objM40362a);
        }
        return linkedHashMap;
    }
}
