package com.optimove.android.optimobile;

import android.util.Base64;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.JSONArray;
import p246U5.C2506e;
import p246U5.C2507f;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class OptimobileHttpClient {
    private static OptimobileHttpClient instance;
    private static final Object lock = new Object();
    private String authHeader;
    private final OkHttpClient okHttpClient = buildOkHttpClient();

    private OptimobileHttpClient() {
    }

    private static String buildBasicAuthHeader(String str, String str2) {
        return "Basic " + Base64.encodeToString((str + ":" + str2).getBytes(), 2);
    }

    private OkHttpClient buildOkHttpClient() {
        return new OkHttpClient();
    }

    private Request buildRequest(Request.Builder builder, String str) throws Optimobile.PartialInitialisationException {
        if (this.authHeader == null) {
            C2507f c2507fM9655g = C2506e.m9655g();
            String strM9732q = c2507fM9655g.m9732q();
            String strM9720G = c2507fM9655g.m9720G();
            if (strM9732q == null && strM9720G == null) {
                throw new Optimobile.PartialInitialisationException();
            }
            this.authHeader = buildBasicAuthHeader(strM9732q, strM9720G);
        }
        return builder.url(str).addHeader("Authorization", this.authHeader).addHeader("Accept", "application/json").addHeader("Content-Type", "application/json").build();
    }

    private void doAsyncRequest(Request request, Callback callback) {
        this.okHttpClient.newCall(request).enqueue(callback);
    }

    private Response doSyncRequest(Request request) {
        return this.okHttpClient.newCall(request).execute();
    }

    static OptimobileHttpClient getInstance() {
        OptimobileHttpClient optimobileHttpClient = instance;
        if (optimobileHttpClient != null) {
            return optimobileHttpClient;
        }
        synchronized (lock) {
            try {
                if (instance == null) {
                    instance = new OptimobileHttpClient();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return instance;
    }

    void getAsync(String str, Callback callback) {
        doAsyncRequest(buildRequest(new Request.Builder().get(), str), callback);
    }

    Response getSync(String str) {
        return doSyncRequest(buildRequest(new Request.Builder().get(), str));
    }

    Response postSync(String str, JSONArray jSONArray) {
        return doSyncRequest(buildRequest(new Request.Builder().post(RequestBody.create(jSONArray.toString(), MediaType.parse("application/json; charset=utf-8"))), str));
    }
}
