package com.optimove.android.optimobile;

import android.content.Context;
import android.net.Uri;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class InAppRequestService {
    private static final String TAG = "com.optimove.android.optimobile.InAppRequestService";

    InAppRequestService() {
    }

    private static List<InAppMessage> getMessages(Response response) {
        try {
            JSONArray jSONArray = new JSONArray(response.body().string());
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                arrayList.add(new InAppMessage(jSONArray.getJSONObject(i10)));
            }
            return arrayList;
        } catch (IOException | NullPointerException | ParseException | JSONException e10) {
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

    static List<InAppMessage> readInAppMessages(Context context, Date date) {
        String str;
        OptimobileHttpClient optimobileHttpClient = OptimobileHttpClient.getInstance();
        String currentUserIdentifier = Optimobile.getCurrentUserIdentifier(context);
        if (date != null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            str = "?after=" + simpleDateFormat.format(date);
        } else {
            str = "";
        }
        String strEncode = Uri.encode(currentUserIdentifier);
        List<InAppMessage> messages = null;
        try {
            Response sync = optimobileHttpClient.getSync(Optimobile.urlForService(UrlBuilder.Service.PUSH, "/v1/users/" + strEncode + "/messages" + str));
            try {
                if (sync.isSuccessful()) {
                    messages = getMessages(sync);
                } else {
                    logFailedResponse(sync);
                }
                sync.close();
                return messages;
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
