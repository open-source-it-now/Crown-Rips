package com.optimove.android.optimobile;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Pair;
import com.google.firebase.messaging.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class AnalyticsUploadHelper {
    private static final String TAG = "com.optimove.android.optimobile.AnalyticsUploadHelper";

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    enum Result {
        SUCCESS,
        FAILED_RETRY_LATER,
        FAILED_NO_RETRY
    }

    AnalyticsUploadHelper() {
    }

    private void deletePersistedEvents(Context context, long j10) {
        try {
            AnalyticsDbHelper analyticsDbHelper = new AnalyticsDbHelper(context);
            try {
                analyticsDbHelper.getWritableDatabase().delete("events", "id <= ?", new String[]{String.valueOf(j10)});
                Optimobile.log(TAG, "Deleted persistent events up to " + j10 + " (inclusive)");
                analyticsDbHelper.close();
            } catch (Throwable th) {
                try {
                    analyticsDbHelper.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (SQLiteException e10) {
            Optimobile.log(TAG, "Failed to delete persistent events up to " + j10 + " (inclusive)");
            e10.printStackTrace();
        }
    }

    private boolean flushBatchToNetwork(Context context, ArrayList<JSONObject> arrayList, long j10) throws Optimobile.PartialInitialisationException {
        JSONArray jSONArray = new JSONArray((Collection) arrayList);
        boolean zIsSuccessful = false;
        try {
            Response responsePostSync = OptimobileHttpClient.getInstance().postSync(Optimobile.urlForService(UrlBuilder.Service.EVENTS, "/v1/app-installs/" + Optimobile.getInstallId() + "/events"), jSONArray);
            try {
                zIsSuccessful = responsePostSync.isSuccessful();
                responsePostSync.close();
            } catch (Throwable th) {
                if (responsePostSync != null) {
                    try {
                        responsePostSync.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        }
        if (zIsSuccessful) {
            deletePersistedEvents(context, j10);
        }
        return zIsSuccessful;
    }

    private Pair<ArrayList<JSONObject>, Long> getBatchOfEvents(SQLiteDatabase sQLiteDatabase, long j10) {
        Cursor cursorQuery = sQLiteDatabase.query("events", new String[]{"id", "happened_at", "uuid", "type", "properties", "user_identifier"}, "id > ?", new String[]{String.valueOf(j10)}, null, null, "id ASC", String.valueOf(100));
        ArrayList arrayList = new ArrayList();
        long j11 = -1;
        while (cursorQuery.moveToNext()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("type", cursorQuery.getString(cursorQuery.getColumnIndex("type")));
                jSONObject.put("uuid", cursorQuery.getString(cursorQuery.getColumnIndex("uuid")));
                jSONObject.put("timestamp", cursorQuery.getLong(cursorQuery.getColumnIndex("happened_at")));
                int columnIndex = cursorQuery.getColumnIndex("properties");
                if (!cursorQuery.isNull(columnIndex)) {
                    jSONObject.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, new JSONObject(cursorQuery.getString(columnIndex)));
                }
                int columnIndex2 = cursorQuery.getColumnIndex("user_identifier");
                jSONObject.put("userId", !cursorQuery.isNull(columnIndex2) ? cursorQuery.getString(columnIndex2) : null);
                arrayList.add(jSONObject);
                j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("id"));
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        cursorQuery.close();
        return new Pair<>(arrayList, Long.valueOf(j11));
    }

    Result flushEvents(Context context) {
        try {
            AnalyticsDbHelper analyticsDbHelper = new AnalyticsDbHelper(context);
            try {
                SQLiteDatabase readableDatabase = analyticsDbHelper.getReadableDatabase();
                Pair<ArrayList<JSONObject>, Long> batchOfEvents = getBatchOfEvents(readableDatabase, 0L);
                ArrayList<JSONObject> arrayList = (ArrayList) batchOfEvents.first;
                long jLongValue = ((Long) batchOfEvents.second).longValue();
                while (!arrayList.isEmpty()) {
                    if (!flushBatchToNetwork(context, arrayList, jLongValue)) {
                        Result result = Result.FAILED_RETRY_LATER;
                        analyticsDbHelper.close();
                        return result;
                    }
                    Pair<ArrayList<JSONObject>, Long> batchOfEvents2 = getBatchOfEvents(readableDatabase, jLongValue);
                    arrayList = (ArrayList) batchOfEvents2.first;
                    jLongValue = ((Long) batchOfEvents2.second).longValue();
                    e.printStackTrace();
                    return Result.FAILED_RETRY_LATER;
                }
                analyticsDbHelper.close();
                return Result.SUCCESS;
            } catch (Throwable th) {
                try {
                    analyticsDbHelper.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (SQLiteException e10) {
            e10.printStackTrace();
            return Result.FAILED_RETRY_LATER;
        } catch (Optimobile.PartialInitialisationException unused) {
            return Result.FAILED_NO_RETRY;
        }
    }
}
