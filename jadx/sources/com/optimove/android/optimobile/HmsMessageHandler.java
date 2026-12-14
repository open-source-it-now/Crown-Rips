package com.optimove.android.optimobile;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.firebase.messaging.Constants;
import com.huawei.hms.push.RemoteMessage;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class HmsMessageHandler {
    private static final String TAG = "com.optimove.android.optimobile.HmsMessageHandler";

    public static boolean onMessageReceived(Context context, RemoteMessage remoteMessage) {
        if (remoteMessage == null) {
            return false;
        }
        Optimobile.log(TAG, "Received a push message");
        try {
            JSONObject jSONObject = new JSONObject(remoteMessage.getData());
            if (jSONObject.has("custom") && !jSONObject.isNull("custom")) {
                String strOptNullableString = optNullableString(jSONObject, "bicon");
                String strOptNullableString2 = optNullableString(jSONObject, "sound");
                try {
                    JSONObject jSONObject2 = new JSONObject(jSONObject.getString("custom"));
                    Uri uri = !jSONObject2.isNull("u") ? Uri.parse(jSONObject2.getString("u")) : null;
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("a");
                    int i10 = jSONObject3.getJSONObject("k.message").getJSONObject(Constants.ScionAnalytics.MessageType.DATA_MESSAGE).getInt("id");
                    JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray("k.buttons");
                    String strOptNullableString3 = optNullableString(jSONObject, "bgn");
                    PushMessage pushMessage = new PushMessage(i10, optNullableString(jSONObject, "title"), optNullableString(jSONObject, "alert"), jSONObject3, remoteMessage.getSentTime(), uri, strOptNullableString3 != null && strOptNullableString3.equals("1"), strOptNullableString, jSONArrayOptJSONArray, strOptNullableString2, remoteMessage.getCollapseKey());
                    Intent intent = new Intent(PushBroadcastReceiver.ACTION_PUSH_RECEIVED);
                    intent.setPackage(context.getPackageName());
                    intent.putExtra(PushMessage.EXTRAS_KEY, pushMessage);
                    context.sendBroadcast(intent);
                    return true;
                } catch (JSONException unused) {
                    Optimobile.log(TAG, "Push received shouldn't be processed by Optimove or was incorrectly formatted, ignoring...");
                }
            }
            return false;
        } catch (JSONException e10) {
            e10.printStackTrace();
            return false;
        }
    }

    private static String optNullableString(JSONObject jSONObject, String str) {
        if (!jSONObject.has(str) || jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str);
    }
}
