package com.optimove.android.optimobile;

import android.content.Context;
import android.net.Uri;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.io.IOException;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class OverlayMessagingRequestService {
    private static final String TAG = "com.optimove.android.optimobile.OverlayMessagingRequestService";

    OverlayMessagingRequestService() {
    }

    private static OverlayMessagingMessage buildMessage(Response response, OverlayMessagingMessage.MessageType messageType) {
        try {
            JSONObject jSONObject = new JSONObject(response.body().string());
            return new OverlayMessagingMessage(jSONObject.getLong("id"), jSONObject.getJSONObject(FirebaseAnalytics.Param.CONTENT), jSONObject.optJSONObject(Constants.ScionAnalytics.MessageType.DATA_MESSAGE), messageType);
        } catch (IOException | NullPointerException | JSONException e10) {
            Optimobile.log(TAG, e10.getMessage());
            return null;
        }
    }

    private static void logFailedResponse(Response response) {
        int iCode = response.code();
        if (iCode == 404) {
            Optimobile.log(TAG, "User not found");
            return;
        }
        if (iCode != 422) {
            Optimobile.log(TAG, response.message());
            return;
        }
        try {
            Optimobile.log(TAG, response.body().string());
        } catch (IOException | NullPointerException e10) {
            Optimobile.log(TAG, e10.getMessage());
        }
    }

    static OverlayMessagingMessage readOverlayMessage(Context context, OverlayMessagingMessage.MessageType messageType) {
        OptimobileHttpClient optimobileHttpClient = OptimobileHttpClient.getInstance();
        String strEncode = Uri.encode(Optimobile.getCurrentUserIdentifier(context));
        try {
            String str = messageType == OverlayMessagingMessage.MessageType.SESSION ? "session" : "immediate";
            Response sync = optimobileHttpClient.getSync(Optimobile.urlForService(UrlBuilder.Service.OVERLAY_MESSAGING, "/api/v1/users/" + strEncode + "/messages/mobile?messageType=" + str));
            try {
                if (!sync.isSuccessful()) {
                    logFailedResponse(sync);
                } else if (sync.code() != 204) {
                    OverlayMessagingMessage overlayMessagingMessageBuildMessage = buildMessage(sync, messageType);
                    sync.close();
                    return overlayMessagingMessageBuildMessage;
                }
                sync.close();
                return null;
            } catch (Throwable th) {
                if (sync != null) {
                    try {
                        sync.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Optimobile.PartialInitialisationException unused) {
            return null;
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }
}
