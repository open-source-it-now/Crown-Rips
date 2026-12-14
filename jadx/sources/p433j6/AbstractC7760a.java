package p433j6;

import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.WritableNativeMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: j6.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7760a {
    /* JADX INFO: renamed from: a */
    public static WritableArray m33793a(JSONArray jSONArray) throws JSONException {
        WritableNativeArray writableNativeArray = new WritableNativeArray();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            Object obj = jSONArray.get(i10);
            if ((obj instanceof Float) || (obj instanceof Double)) {
                writableNativeArray.pushDouble(jSONArray.getDouble(i10));
            } else if (obj instanceof Number) {
                writableNativeArray.pushInt(jSONArray.getInt(i10));
            } else if (obj instanceof String) {
                writableNativeArray.pushString(jSONArray.getString(i10));
            } else if (obj instanceof Boolean) {
                writableNativeArray.pushBoolean(jSONArray.getBoolean(i10));
            } else if (obj instanceof JSONObject) {
                writableNativeArray.pushMap(m33794b(jSONArray.getJSONObject(i10)));
            } else if (obj instanceof JSONArray) {
                writableNativeArray.pushArray(m33793a(jSONArray.getJSONArray(i10)));
            } else if (obj == JSONObject.NULL) {
                writableNativeArray.pushNull();
            }
        }
        return writableNativeArray;
    }

    /* JADX INFO: renamed from: b */
    public static WritableMap m33794b(JSONObject jSONObject) throws JSONException {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if ((obj instanceof Float) || (obj instanceof Double)) {
                writableNativeMap.putDouble(next, jSONObject.getDouble(next));
            } else if (obj instanceof Number) {
                writableNativeMap.putInt(next, jSONObject.getInt(next));
            } else if (obj instanceof String) {
                writableNativeMap.putString(next, jSONObject.getString(next));
            } else if (obj instanceof JSONObject) {
                writableNativeMap.putMap(next, m33794b(jSONObject.getJSONObject(next)));
            } else if (obj instanceof JSONArray) {
                writableNativeMap.putArray(next, m33793a(jSONObject.getJSONArray(next)));
            } else if (obj instanceof Boolean) {
                writableNativeMap.putBoolean(next, jSONObject.getBoolean(next));
            } else if (obj == JSONObject.NULL) {
                writableNativeMap.putNull(next);
            }
        }
        return writableNativeMap;
    }
}
