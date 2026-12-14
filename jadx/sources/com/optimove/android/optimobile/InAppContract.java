package com.optimove.android.optimobile;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Pair;
import com.google.firebase.messaging.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class InAppContract {
    private static final String ASC_SORT_ORDER = "sentAt ASC, updatedAt ASC, inAppId ASC";
    private static final String DESC_SORT_ORDER = "sentAt DESC, updatedAt DESC, inAppId DESC";
    private static final Integer STORED_IN_APP_LIMIT;
    private static final SimpleDateFormat dbDateFormat;
    private static final SimpleDateFormat incomingDateFormat;

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class ClearDbRunnable implements Runnable {
        private static final String TAG = "com.optimove.android.optimobile.InAppContract$ClearDbRunnable";
        private Context mContext;

        ClearDbRunnable(Context context) {
            this.mContext = context.getApplicationContext();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                InAppDbHelper inAppDbHelper = new InAppDbHelper(this.mContext);
                try {
                    inAppDbHelper.getWritableDatabase().execSQL("delete from in_app_messages");
                    inAppDbHelper.close();
                } catch (Throwable th) {
                    try {
                        inAppDbHelper.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (SQLiteException e10) {
                Optimobile.log(TAG, "Failed clearing in-app db ");
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class DeleteInAppInboxMessageCallable implements Callable<Boolean> {
        private static final String TAG = "com.optimove.android.optimobile.InAppContract$DeleteInAppInboxMessageCallable";
        private final Context mContext;
        private final int mId;

        DeleteInAppInboxMessageCallable(Context context, int i10) {
            this.mContext = context.getApplicationContext();
            this.mId = i10;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() {
            try {
                InAppDbHelper inAppDbHelper = new InAppDbHelper(this.mContext);
                try {
                    SQLiteDatabase writableDatabase = inAppDbHelper.getWritableDatabase();
                    ContentValues contentValues = new ContentValues();
                    contentValues.putNull("inboxFrom");
                    contentValues.putNull("inboxTo");
                    contentValues.putNull("inboxConfigJson");
                    contentValues.put("dismissedAt", InAppContract.dbDateFormat.format(new Date()));
                    contentValues.put("readAt", InAppContract.dbDateFormat.format(new Date()));
                    if (writableDatabase.update("in_app_messages", contentValues, "inAppId = ?", new String[]{this.mId + ""}) != 0) {
                        inAppDbHelper.close();
                        return Boolean.TRUE;
                    }
                    Boolean bool = Boolean.FALSE;
                    inAppDbHelper.close();
                    return bool;
                } catch (Throwable th) {
                    try {
                        inAppDbHelper.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (SQLiteException e10) {
                Optimobile.log(TAG, "Failed to delete inbox message with inAppID: " + this.mId);
                e10.printStackTrace();
                return Boolean.FALSE;
            }
            Optimobile.log(TAG, "Failed to delete inbox message with inAppID: " + this.mId);
            e10.printStackTrace();
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class InAppMessageTable {
        static final String COL_BADGE_CONFIG_JSON = "badgeConfigJson";
        static final String COL_CONTENT_JSON = "contentJson";
        static final String COL_DATA_JSON = "dataJson";
        static final String COL_DISMISSED_AT = "dismissedAt";
        static final String COL_EXPIRES_AT = "expiresAt";
        static final String COL_ID = "inAppId";
        static final String COL_INBOX_CONFIG_JSON = "inboxConfigJson";
        static final String COL_INBOX_FROM = "inboxFrom";
        static final String COL_INBOX_TO = "inboxTo";
        static final String COL_PRESENTED_WHEN = "presentedWhen";
        static final String COL_READ_AT = "readAt";
        static final String COL_SENT_AT = "sentAt";
        static final String COL_UPDATED_AT = "updatedAt";
        static final String TABLE_NAME = "in_app_messages";

        InAppMessageTable() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class MarkInAppInboxMessageAsReadCallable implements Callable<Boolean> {
        private static final String TAG = "com.optimove.android.optimobile.InAppContract$MarkInAppInboxMessageAsReadCallable";
        private final Context mContext;
        private final int mId;

        MarkInAppInboxMessageAsReadCallable(Context context, int i10) {
            this.mContext = context.getApplicationContext();
            this.mId = i10;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() {
            try {
                InAppDbHelper inAppDbHelper = new InAppDbHelper(this.mContext);
                try {
                    SQLiteDatabase writableDatabase = inAppDbHelper.getWritableDatabase();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("readAt", InAppContract.dbDateFormat.format(new Date()));
                    if (writableDatabase.update("in_app_messages", contentValues, "inAppId = ? AND readAt IS NULL", new String[]{this.mId + ""}) != 0) {
                        inAppDbHelper.close();
                        return Boolean.TRUE;
                    }
                    Boolean bool = Boolean.FALSE;
                    inAppDbHelper.close();
                    return bool;
                } catch (Throwable th) {
                    try {
                        inAppDbHelper.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (SQLiteException e10) {
                Optimobile.log(TAG, "Failed to set readAt of inbox message with inAppID: " + this.mId);
                e10.printStackTrace();
                return Boolean.FALSE;
            }
            Optimobile.log(TAG, "Failed to set readAt of inbox message with inAppID: " + this.mId);
            e10.printStackTrace();
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class ReadInAppInboxCallable implements Callable<List<InAppInboxItem>> {
        private static final String TAG = "com.optimove.android.optimobile.InAppContract$ReadInAppInboxCallable";
        private final Context mContext;

        ReadInAppInboxCallable(Context context) {
            this.mContext = context.getApplicationContext();
        }

        @Override // java.util.concurrent.Callable
        public List<InAppInboxItem> call() {
            ArrayList arrayList = new ArrayList();
            String mediaBaseUrl = Optimobile.getMediaBaseUrl(this.mContext);
            try {
                InAppDbHelper inAppDbHelper = new InAppDbHelper(this.mContext);
                try {
                    Cursor cursorRawQuery = inAppDbHelper.getReadableDatabase().rawQuery("SELECT inAppId, dismissedAt, readAt, sentAt, dataJson, inboxFrom, inboxTo, inboxConfigJson FROM in_app_messages WHERE inboxConfigJson IS NOT NULL  AND (datetime('now') BETWEEN IFNULL(inboxFrom, '1970-01-01') AND IFNULL(inboxTo, '3970-01-01')) ORDER BY " + InAppContract.DESC_SORT_ORDER, new String[0]);
                    while (cursorRawQuery.moveToNext()) {
                        int i10 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("inAppId"));
                        JSONObject nullableJsonObject = InAppContract.getNullableJsonObject(cursorRawQuery, "inboxConfigJson");
                        JSONObject nullableJsonObject2 = InAppContract.getNullableJsonObject(cursorRawQuery, "dataJson");
                        Date nullableDate = InAppContract.getNullableDate(cursorRawQuery, "inboxFrom");
                        Date nullableDate2 = InAppContract.getNullableDate(cursorRawQuery, "inboxTo");
                        Date nullableDate3 = InAppContract.getNullableDate(cursorRawQuery, "dismissedAt");
                        Date nullableDate4 = InAppContract.getNullableDate(cursorRawQuery, "readAt");
                        Date nullableDate5 = InAppContract.getNullableDate(cursorRawQuery, "sentAt");
                        Cursor cursor = cursorRawQuery;
                        InAppInboxItem inAppInboxItem = new InAppInboxItem();
                        inAppInboxItem.setId(i10);
                        inAppInboxItem.setDismissedAt(nullableDate3);
                        inAppInboxItem.setReadAt(nullableDate4);
                        inAppInboxItem.setAvailableTo(nullableDate2);
                        inAppInboxItem.setAvailableFrom(nullableDate);
                        inAppInboxItem.setSentAt(nullableDate5);
                        inAppInboxItem.setData(nullableJsonObject2);
                        inAppInboxItem.setMediaBaseUrl(mediaBaseUrl);
                        if (nullableJsonObject != null) {
                            inAppInboxItem.setTitle(nullableJsonObject.getString("title"));
                            inAppInboxItem.setSubtitle(nullableJsonObject.getString("subtitle"));
                            if (!nullableJsonObject.isNull("imagePath")) {
                                inAppInboxItem.setImagePath(nullableJsonObject.getString("imagePath"));
                            }
                        }
                        arrayList.add(inAppInboxItem);
                        cursorRawQuery = cursor;
                    }
                    cursorRawQuery.close();
                    inAppDbHelper.close();
                    return arrayList;
                } catch (Throwable th) {
                    try {
                        inAppDbHelper.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (SQLiteException e10) {
                e10.printStackTrace();
                return arrayList;
            } catch (Exception e11) {
                Optimobile.log(TAG, e11.getMessage());
                return arrayList;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class ReadInAppInboxMessageCallable implements Callable<InAppMessage> {
        private static final String TAG = "com.optimove.android.optimobile.InAppContract$ReadInAppInboxMessageCallable";
        private final Context mContext;
        private final int mId;

        ReadInAppInboxMessageCallable(Context context, int i10) {
            this.mContext = context.getApplicationContext();
            this.mId = i10;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public InAppMessage call() {
            try {
                InAppDbHelper inAppDbHelper = new InAppDbHelper(this.mContext);
                try {
                    Cursor cursorQuery = inAppDbHelper.getReadableDatabase().query("in_app_messages", new String[]{"inAppId", "contentJson", "dataJson", "readAt", "inboxConfigJson"}, "inboxConfigJson IS NOT NULL AND inAppId = ?", new String[]{this.mId + ""}, null, null, null);
                    InAppMessage inAppMessage = cursorQuery.moveToFirst() ? new InAppMessage(this.mId, InAppContract.getNullableJsonObject(cursorQuery, "contentJson"), InAppContract.getNullableJsonObject(cursorQuery, "dataJson"), InAppContract.getNullableJsonObject(cursorQuery, "inboxConfigJson"), InAppContract.getNullableDate(cursorQuery, "readAt")) : null;
                    cursorQuery.close();
                    inAppDbHelper.close();
                    return inAppMessage;
                } catch (Throwable th) {
                    try {
                        inAppDbHelper.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (SQLiteException e10) {
                e10.printStackTrace();
                return null;
            } catch (Exception e11) {
                Optimobile.log(TAG, e11.getMessage());
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class ReadInboxSummaryRunnable implements Runnable {
        private static final String TAG = "com.optimove.android.optimobile.InAppContract$ReadInboxSummaryRunnable";
        private final OptimoveInApp.InAppInboxSummaryHandler callback;
        private final Context mContext;

        ReadInboxSummaryRunnable(Context context, OptimoveInApp.InAppInboxSummaryHandler inAppInboxSummaryHandler) {
            this.mContext = context.getApplicationContext();
            this.callback = inAppInboxSummaryHandler;
        }

        private void fireCallback(final InAppInboxSummary inAppInboxSummary) {
            Optimobile.handler.post(new Runnable() { // from class: com.optimove.android.optimobile.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.f22498a.callback.run(inAppInboxSummary);
                }
            });
        }

        @Override // java.lang.Runnable
        public void run() {
            InAppInboxSummary inAppInboxSummary;
            SQLiteException e10;
            try {
                InAppDbHelper inAppDbHelper = new InAppDbHelper(this.mContext);
                try {
                    Cursor cursorRawQuery = inAppDbHelper.getReadableDatabase().rawQuery("SELECT COUNT(*) as totalCount, SUM(isUnread) as unreadCount FROM (SELECT CASE WHEN readAt IS NULL THEN 1 ELSE 0 END AS isUnread  FROM in_app_messages WHERE inboxConfigJson IS NOT NULL  AND (datetime('now') BETWEEN IFNULL(inboxFrom, '1970-01-01') AND IFNULL(inboxTo, '3970-01-01'))) as sub", new String[0]);
                    cursorRawQuery.moveToNext();
                    int i10 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("totalCount"));
                    int i11 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("unreadCount"));
                    cursorRawQuery.close();
                    inAppInboxSummary = new InAppInboxSummary(i10, i11);
                    try {
                        inAppDbHelper.close();
                    } catch (SQLiteException e11) {
                        e10 = e11;
                        Optimobile.log(TAG, "Failed to read inbox summary");
                        e10.printStackTrace();
                    }
                } catch (Throwable th) {
                    try {
                        inAppDbHelper.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (SQLiteException e12) {
                inAppInboxSummary = null;
                e10 = e12;
            }
            fireCallback(inAppInboxSummary);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class SaveInAppMessagesCallable implements Callable<InAppSaveResult> {
        private static final String TAG = "com.optimove.android.optimobile.InAppContract$SaveInAppMessagesCallable";
        private Context mContext;
        private List<InAppMessage> mInAppMessages;

        SaveInAppMessagesCallable(Context context, List<InAppMessage> list) {
            this.mContext = context.getApplicationContext();
            this.mInAppMessages = list;
        }

        private List<ContentValues> assembleRows() {
            String nullableString;
            String nullableString2;
            ArrayList arrayList = new ArrayList();
            for (InAppMessage inAppMessage : this.mInAppMessages) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("inAppId", Integer.valueOf(inAppMessage.getInAppId()));
                Date inboxDeletedAt = inAppMessage.getInboxDeletedAt();
                Date dismissedAt = inAppMessage.getDismissedAt();
                if (dismissedAt != null || inboxDeletedAt != null) {
                    if (dismissedAt == null) {
                        dismissedAt = inboxDeletedAt;
                    }
                    contentValues.put("dismissedAt", InAppContract.dbDateFormat.format(dismissedAt));
                }
                Date expiresAt = inAppMessage.getExpiresAt();
                if (expiresAt != null) {
                    contentValues.put("expiresAt", InAppContract.dbDateFormat.format(expiresAt));
                }
                contentValues.put("updatedAt", InAppContract.dbDateFormat.format(inAppMessage.getUpdatedAt()));
                contentValues.put("presentedWhen", inAppMessage.getPresentedWhen());
                Date readAt = inAppMessage.getReadAt();
                if (readAt != null) {
                    contentValues.put("readAt", InAppContract.dbDateFormat.format(readAt));
                }
                Date sentAt = inAppMessage.getSentAt();
                if (sentAt != null) {
                    contentValues.put("sentAt", InAppContract.dbDateFormat.format(sentAt));
                }
                String string = null;
                JSONObject inbox = inboxDeletedAt == null ? inAppMessage.getInbox() : null;
                if (inbox != null) {
                    nullableString = getNullableString(inbox, Constants.MessagePayloadKeys.FROM);
                    if (nullableString != null) {
                        nullableString = formatDateForDb(nullableString);
                    }
                    nullableString2 = getNullableString(inbox, "to");
                    if (nullableString2 != null) {
                        nullableString2 = formatDateForDb(nullableString2);
                    }
                } else {
                    nullableString = null;
                    nullableString2 = null;
                }
                contentValues.put("inboxConfigJson", inbox != null ? inbox.toString() : null);
                contentValues.put("inboxFrom", nullableString);
                contentValues.put("inboxTo", nullableString2);
                JSONObject badgeConfig = inAppMessage.getBadgeConfig();
                JSONObject data = inAppMessage.getData();
                contentValues.put("badgeConfigJson", badgeConfig != null ? badgeConfig.toString() : null);
                if (data != null) {
                    string = data.toString();
                }
                contentValues.put("dataJson", string);
                contentValues.put("contentJson", inAppMessage.getContent().toString());
                arrayList.add(contentValues);
            }
            return arrayList;
        }

        private Pair<Boolean, List<Integer>> deleteRows(SQLiteDatabase sQLiteDatabase) {
            String str = String.format("(%s IS NOT NULL AND (DATETIME(%s) <= DATETIME('now'))", "expiresAt", "expiresAt");
            String str2 = String.format("(%s IS NULL AND %s IS NOT NULL AND DATETIME(%s) <= DATETIME('now', '-1 hour'))", "inboxConfigJson", "dismissedAt", "dismissedAt");
            String str3 = String.format("(%s IS NULL AND %s))", "inboxConfigJson", str);
            String str4 = String.format("(%s IS NOT NULL AND (DATETIME('now') > IFNULL(%s, '3970-01-01')) AND (%s IS NOT NULL OR %s)))", "inboxConfigJson", "inboxTo", "dismissedAt", str);
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT inAppId, inboxConfigJson FROM in_app_messages WHERE " + str2 + " OR " + str3 + " OR " + str4 + " UNION " + ("select * from (SELECT inAppId, inboxConfigJson FROM in_app_messages WHERE " + ("(NOT " + str2 + " AND NOT " + str3 + " AND NOT " + str4 + ")") + " ORDER BY " + InAppContract.DESC_SORT_ORDER + " LIMIT -1 OFFSET " + InAppContract.STORED_IN_APP_LIMIT + ")"), new String[0]);
            ArrayList arrayList = new ArrayList();
            boolean z10 = false;
            while (cursorRawQuery.moveToNext()) {
                arrayList.add(Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndexOrThrow("inAppId"))));
                if (!z10) {
                    z10 = !cursorRawQuery.isNull(cursorRawQuery.getColumnIndexOrThrow("inboxConfigJson"));
                }
            }
            cursorRawQuery.close();
            if (arrayList.size() > 0) {
                sQLiteDatabase.execSQL("DELETE FROM in_app_messages WHERE inAppId IN (" + (new String(new char[arrayList.size() - 1]).replace(WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR, "?,") + "?") + ")", arrayList.toArray(new Integer[0]));
            }
            return new Pair<>(Boolean.valueOf(z10), arrayList);
        }

        private String formatDateForDb(String str) {
            return InAppContract.dbDateFormat.format(InAppContract.incomingDateFormat.parse(str));
        }

        private String getNullableString(JSONObject jSONObject, String str) {
            if (!jSONObject.has(str) || jSONObject.isNull(str)) {
                return null;
            }
            return jSONObject.optString(str);
        }

        private List<Integer> insertRows(SQLiteDatabase sQLiteDatabase, List<ContentValues> list) {
            ArrayList arrayList = new ArrayList();
            for (ContentValues contentValues : list) {
                if (((int) sQLiteDatabase.insertWithOnConflict("in_app_messages", null, contentValues, 4)) == -1) {
                    sQLiteDatabase.update("in_app_messages", contentValues, "inAppId=?", new String[]{"" + contentValues.getAsInteger("inAppId")});
                }
                arrayList.add(contentValues.getAsInteger("inAppId"));
            }
            return arrayList;
        }

        private boolean isInboxUpdated(List<InAppMessage> list, boolean z10) {
            Iterator<InAppMessage> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().getInbox() != null) {
                    return true;
                }
            }
            return z10;
        }

        private List<InAppMessage> readRows(SQLiteDatabase sQLiteDatabase) {
            ArrayList arrayList = new ArrayList();
            Cursor cursorQuery = sQLiteDatabase.query("in_app_messages", new String[]{"inAppId", "presentedWhen", "contentJson", "dataJson", "readAt", "inboxConfigJson"}, "dismissedAt IS NULL", null, null, null, InAppContract.ASC_SORT_ORDER);
            while (cursorQuery.moveToNext()) {
                try {
                    arrayList.add(new InAppMessage(cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("inAppId")), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("presentedWhen")), InAppContract.getNullableJsonObject(cursorQuery, "contentJson"), InAppContract.getNullableJsonObject(cursorQuery, "dataJson"), InAppContract.getNullableJsonObject(cursorQuery, "inboxConfigJson"), InAppContract.getNullableDate(cursorQuery, "readAt")));
                } catch (JSONException e10) {
                    Optimobile.log(TAG, e10.getMessage());
                }
            }
            cursorQuery.close();
            return arrayList;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public InAppSaveResult call() throws Throwable {
            List list;
            Throwable th;
            List<InAppMessage> arrayList = new ArrayList<>();
            List<Integer> arrayList2 = new ArrayList<>();
            List arrayList3 = new ArrayList();
            boolean zIsInboxUpdated = false;
            try {
                try {
                    InAppDbHelper inAppDbHelper = new InAppDbHelper(this.mContext);
                    try {
                        List<ContentValues> listAssembleRows = assembleRows();
                        SQLiteDatabase writableDatabase = inAppDbHelper.getWritableDatabase();
                        arrayList2 = insertRows(writableDatabase, listAssembleRows);
                        Pair<Boolean, List<Integer>> pairDeleteRows = deleteRows(writableDatabase);
                        list = (List) pairDeleteRows.second;
                        try {
                            arrayList = readRows(writableDatabase);
                            zIsInboxUpdated = isInboxUpdated(this.mInAppMessages, ((Boolean) pairDeleteRows.first).booleanValue());
                            Optimobile.log(TAG, "Saved messages: " + this.mInAppMessages.size());
                            inAppDbHelper.close();
                        } catch (Throwable th2) {
                            th = th2;
                            try {
                                inAppDbHelper.close();
                            } catch (Throwable th3) {
                                th.addSuppressed(th3);
                            }
                            throw th;
                        }
                    } catch (Throwable th4) {
                        list = arrayList3;
                        th = th4;
                    }
                } catch (SQLiteException e10) {
                    list = arrayList3;
                    e = e10;
                    Optimobile.log(TAG, "Failed to save messages: " + this.mInAppMessages.size());
                    e.printStackTrace();
                } catch (Exception e11) {
                    e = e11;
                    Optimobile.log(TAG, e.getMessage());
                    list = arrayList3;
                }
            } catch (SQLiteException e12) {
                e = e12;
                Optimobile.log(TAG, "Failed to save messages: " + this.mInAppMessages.size());
                e.printStackTrace();
                return new InAppSaveResult(arrayList, arrayList2, list, zIsInboxUpdated);
            } catch (Exception e13) {
                e = e13;
                arrayList3 = list;
                Optimobile.log(TAG, e.getMessage());
                list = arrayList3;
                return new InAppSaveResult(arrayList, arrayList2, list, zIsInboxUpdated);
            }
            return new InAppSaveResult(arrayList, arrayList2, list, zIsInboxUpdated);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class TrackMessageDismissedRunnable implements Runnable {
        private static final String TAG = "com.optimove.android.optimobile.InAppContract$TrackMessageDismissedRunnable";
        private final Context mContext;
        private final InAppMessage mInAppMessage;

        TrackMessageDismissedRunnable(Context context, InAppMessage inAppMessage) {
            this.mContext = context.getApplicationContext();
            this.mInAppMessage = inAppMessage;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                InAppDbHelper inAppDbHelper = new InAppDbHelper(this.mContext);
                try {
                    SQLiteDatabase writableDatabase = inAppDbHelper.getWritableDatabase();
                    String str = InAppContract.dbDateFormat.format(this.mInAppMessage.getDismissedAt());
                    Cursor cursorRawQuery = writableDatabase.rawQuery("UPDATE in_app_messages SET dismissedAt = ?, readAt = IFNULL(readAt, ?) WHERE inAppId = ?;", new String[]{str, str, this.mInAppMessage.getInAppId() + ""});
                    cursorRawQuery.moveToFirst();
                    cursorRawQuery.close();
                    inAppDbHelper.close();
                } catch (Throwable th) {
                    try {
                        inAppDbHelper.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (SQLiteException e10) {
                Optimobile.log(TAG, "Failed to track open for inAppID: " + this.mInAppMessage.getInAppId());
                e10.printStackTrace();
            }
        }
    }

    static {
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        dbDateFormat = simpleDateFormat;
        incomingDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", locale);
        STORED_IN_APP_LIMIT = 50;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    private InAppContract() {
    }

    static Date getNullableDate(Cursor cursor, String str) {
        String string = cursor.getString(cursor.getColumnIndexOrThrow(str));
        if (string == null) {
            return null;
        }
        return dbDateFormat.parse(string);
    }

    static JSONObject getNullableJsonObject(Cursor cursor, String str) {
        String string = cursor.getString(cursor.getColumnIndexOrThrow(str));
        if (string == null) {
            return null;
        }
        return new JSONObject(string);
    }
}
