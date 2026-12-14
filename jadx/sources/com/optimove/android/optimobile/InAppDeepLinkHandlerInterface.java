package com.optimove.android.optimobile;

import android.content.Context;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InAppDeepLinkHandlerInterface {

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class InAppButtonPress {
        private final JSONObject deepLinkData;
        private final JSONObject messageData;
        private final int messageId;

        InAppButtonPress(JSONObject jSONObject, int i10, JSONObject jSONObject2) {
            this.deepLinkData = jSONObject;
            this.messageId = i10;
            this.messageData = jSONObject2;
        }

        public JSONObject getDeepLinkData() {
            return this.deepLinkData;
        }

        public JSONObject getMessageData() {
            return this.messageData;
        }

        public int getMessageId() {
            return this.messageId;
        }
    }

    void handle(Context context, InAppButtonPress inAppButtonPress);
}
