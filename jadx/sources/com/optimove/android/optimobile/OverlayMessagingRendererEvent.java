package com.optimove.android.optimobile;

import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class OverlayMessagingRendererEvent {
    final JSONObject data;
    final boolean immediateFlush;
    final String type;

    private OverlayMessagingRendererEvent(String str, boolean z10, JSONObject jSONObject) {
        this.type = str;
        this.immediateFlush = z10;
        this.data = jSONObject;
    }

    static List<OverlayMessagingRendererEvent> parseAll(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(new OverlayMessagingRendererEvent(jSONObjectOptJSONObject.optString("type"), jSONObjectOptJSONObject.optBoolean("immediateFlush", true), jSONObjectOptJSONObject.optJSONObject(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)));
                }
            }
        }
        return arrayList;
    }
}
