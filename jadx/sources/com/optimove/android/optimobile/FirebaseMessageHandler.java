package com.optimove.android.optimobile;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.google.firebase.messaging.Constants;
import com.google.firebase.messaging.RemoteMessage;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class FirebaseMessageHandler {
    private static final String TAG = FirebaseMessagingService.class.getName();

    public static boolean onMessageReceived(Context context, RemoteMessage remoteMessage) {
        if (remoteMessage == null) {
            return false;
        }
        Optimobile.log(TAG, "Received a push message");
        Map<String, String> data = remoteMessage.getData();
        String str = data.get("custom");
        if (str == null) {
            return false;
        }
        String str2 = data.get("bicon");
        String str3 = data.get("sound");
        try {
            JSONObject jSONObject = new JSONObject(str);
            Uri uri = !jSONObject.isNull("u") ? Uri.parse(jSONObject.getString("u")) : null;
            JSONObject jSONObject2 = jSONObject.getJSONObject("a");
            int i10 = jSONObject2.getJSONObject("k.message").getJSONObject(Constants.ScionAnalytics.MessageType.DATA_MESSAGE).getInt("id");
            JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("k.buttons");
            String str4 = data.get("bgn");
            PushMessage pushMessage = new PushMessage(i10, data.get("title"), data.get("alert"), jSONObject2, remoteMessage.getSentTime(), uri, str4 != null && str4.equals("1"), str2, jSONArrayOptJSONArray, str3, remoteMessage.getCollapseKey());
            Intent intent = new Intent(PushBroadcastReceiver.ACTION_PUSH_RECEIVED);
            intent.setPackage(context.getPackageName());
            intent.putExtra(PushMessage.EXTRAS_KEY, pushMessage);
            context.sendBroadcast(intent);
            return true;
        } catch (JSONException unused) {
            Optimobile.log(TAG, "Push received shouldn't be processed by Optimove or was incorrectlyformatted, ignoring...");
            return false;
        }
    }
}
