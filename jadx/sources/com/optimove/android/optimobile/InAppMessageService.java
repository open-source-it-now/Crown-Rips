package com.optimove.android.optimobile;

import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import org.json.JSONException;
import org.json.JSONObject;
import p246U5.C2507f;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class InAppMessageService {
    private static final String PRESENTED_WHEN_IMMEDIATELY = "immediately";
    private static final String PRESENTED_WHEN_NEXT_OPEN = "next-open";
    private static final String TAG = "com.optimove.android.optimobile.InAppMessageService";
    private static final List<Integer> pendingTickleIds = new ArrayList();

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class ReadAndPresentMessagesRunnable implements Runnable {
        private static final String TAG = "com.optimove.android.optimobile.InAppMessageService$ReadAndPresentMessagesRunnable";
        private final boolean fromBackground;
        private final Context mContext;
        private final Integer tickleId;

        ReadAndPresentMessagesRunnable(Context context, boolean z10, Integer num) {
            this.mContext = context.getApplicationContext();
            this.fromBackground = z10;
            this.tickleId = num;
        }

        private List<InAppMessage> getMessagesToPresent() {
            ArrayList arrayList = new ArrayList();
            try {
                InAppDbHelper inAppDbHelper = new InAppDbHelper(this.mContext);
                try {
                    Cursor cursorQuery = inAppDbHelper.getReadableDatabase().query("in_app_messages", new String[]{"inAppId", "presentedWhen", "contentJson", "dataJson", "readAt", "inboxConfigJson"}, String.format("%s IS NULL AND (%s IS NULL OR (DATETIME(%s) > DATETIME('now')))", "dismissedAt", "expiresAt", "expiresAt"), null, null, null, "updatedAt ASC");
                    while (cursorQuery.moveToNext()) {
                        int i10 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("inAppId"));
                        String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("contentJson"));
                        JSONObject nullableJsonObject = InAppContract.getNullableJsonObject(cursorQuery, "dataJson");
                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("presentedWhen"));
                        Date nullableDate = InAppContract.getNullableDate(cursorQuery, "readAt");
                        arrayList.add(new InAppMessage(i10, string2, new JSONObject(string), nullableJsonObject, InAppContract.getNullableJsonObject(cursorQuery, "inboxConfigJson"), nullableDate));
                    }
                    cursorQuery.close();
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

        @Override // java.lang.Runnable
        public void run() {
            List<InAppMessage> messagesToPresent = getMessagesToPresent();
            ArrayList arrayList = new ArrayList();
            for (InAppMessage inAppMessage : messagesToPresent) {
                if (inAppMessage.getPresentedWhen().equals(InAppMessageService.PRESENTED_WHEN_IMMEDIATELY) || ((this.fromBackground && inAppMessage.getPresentedWhen().equals(InAppMessageService.PRESENTED_WHEN_NEXT_OPEN)) || Integer.valueOf(inAppMessage.getInAppId()).equals(this.tickleId))) {
                    arrayList.add(inAppMessage);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            if (this.tickleId != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((InAppMessage) it.next()).getInAppId() == this.tickleId.intValue()) {
                        arrayList2.add(this.tickleId);
                    }
                }
                InAppMessageService.pendingTickleIds.add(this.tickleId);
            }
            OptimoveInApp.presenter.presentMessages(arrayList, arrayList2);
            InAppMessageService.maybeDoExtraFetch(this.mContext, this.fromBackground);
        }
    }

    InAppMessageService() {
    }

    static void clearAllMessages(Context context) {
        Optimobile.executorService.submit(new InAppContract.ClearDbRunnable(context));
    }

    private static void clearNotification(Context context, int i10) {
        ((NotificationManager) context.getSystemService("notification")).cancel("optimobile", i10);
    }

    static boolean deleteMessageFromInbox(Context context, int i10) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 2);
            jSONObject.put("id", i10);
            Optimobile.trackEvent(context, "k.message.inbox.deleted", jSONObject);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        clearNotification(context, i10);
        Future futureSubmit = Optimobile.executorService.submit(new InAppContract.DeleteInAppInboxMessageCallable(context, i10));
        Boolean bool = Boolean.FALSE;
        try {
            bool = (Boolean) futureSubmit.get();
        } catch (InterruptedException | ExecutionException e11) {
            Optimobile.log(TAG, e11.getMessage());
        }
        OptimoveInApp.getInstance().maybeRunInboxUpdatedHandler(bool.booleanValue());
        return bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean fetch(Context context, boolean z10) {
        long j10 = context.getSharedPreferences("optimobile_prefs", 0).getLong("in_app_last_sync_time", 0L);
        List<InAppMessage> inAppMessages = InAppRequestService.readInAppMessages(context, j10 == 0 ? null : new Date(j10));
        if (inAppMessages == null) {
            return false;
        }
        showFetchedMessages(context, inAppMessages, z10);
        return true;
    }

    static void handleMessageClosed(Context context, InAppMessage inAppMessage) {
        updateDismissedAt(context, inAppMessage);
        trackDismissedEvent(context, inAppMessage.getInAppId());
        clearNotification(context, inAppMessage.getInAppId());
    }

    static void handleMessageOpened(Context context, InAppMessage inAppMessage) {
        int inAppId = inAppMessage.getInAppId();
        boolean zMarkInboxItemRead = inAppMessage.getReadAt() == null ? markInboxItemRead(context, inAppId, false) : false;
        if (inAppMessage.getInbox() != null) {
            OptimoveInApp.getInstance().maybeRunInboxUpdatedHandler(zMarkInboxItemRead);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 2);
            jSONObject.put("id", inAppId);
            Optimobile.trackEvent(context, "k.message.opened", jSONObject);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    static void handleMessageSuppressed(Context context, InAppMessage inAppMessage) {
        updateDismissedAt(context, inAppMessage);
        clearNotification(context, inAppMessage.getInAppId());
    }

    static boolean markAllInboxItemsAsRead(Context context) {
        boolean z10 = true;
        boolean z11 = false;
        for (InAppInboxItem inAppInboxItem : readInboxItems(context)) {
            if (!inAppInboxItem.isRead()) {
                boolean zMarkInboxItemRead = markInboxItemRead(context, inAppInboxItem.getId(), true);
                if (zMarkInboxItemRead && !z11) {
                    z11 = true;
                }
                if (!zMarkInboxItemRead) {
                    z10 = false;
                }
            }
        }
        OptimoveInApp.getInstance().maybeRunInboxUpdatedHandler(z11);
        return z10;
    }

    static boolean markInboxItemRead(Context context, int i10, boolean z10) {
        Future futureSubmit = Optimobile.executorService.submit(new InAppContract.MarkInAppInboxMessageAsReadCallable(context, i10));
        Boolean bool = Boolean.TRUE;
        if (z10) {
            try {
                bool = (Boolean) futureSubmit.get();
            } catch (InterruptedException | ExecutionException e10) {
                Optimobile.log(TAG, e10.getMessage());
            }
        }
        if (!bool.booleanValue()) {
            return bool.booleanValue();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 2);
            jSONObject.put("id", i10);
            Optimobile.trackEvent(context, "k.message.read", jSONObject);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        clearNotification(context, i10);
        return bool.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void maybeDoExtraFetch(final Context context, final boolean z10) {
        long j10 = context.getSharedPreferences("optimobile_prefs", 0).getLong("in_app_last_sync_time", 0L);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        if (j10 == 0 || j10 + 3600000 >= calendar.getTimeInMillis()) {
            return;
        }
        Optimobile.executorService.submit(new Runnable() { // from class: com.optimove.android.optimobile.r
            @Override // java.lang.Runnable
            public final void run() {
                InAppMessageService.fetch(context, z10);
            }
        });
    }

    static OptimoveInApp.InboxMessagePresentationResult presentMessage(Context context, InAppInboxItem inAppInboxItem) {
        if (OptimoveInApp.presenter.getDisplayMode() == C2507f.e.PAUSED) {
            return OptimoveInApp.InboxMessagePresentationResult.PAUSED;
        }
        try {
            InAppMessage inAppMessage = (InAppMessage) Optimobile.executorService.submit(new InAppContract.ReadInAppInboxMessageCallable(context, inAppInboxItem.getId())).get();
            if (inAppMessage == null) {
                return OptimoveInApp.InboxMessagePresentationResult.FAILED;
            }
            if (inAppInboxItem.getAvailableTo() != null && inAppInboxItem.getAvailableTo().getTime() < new Date().getTime()) {
                return OptimoveInApp.InboxMessagePresentationResult.FAILED_EXPIRED;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(inAppMessage);
            OptimoveInApp.presenter.presentMessages(arrayList, null);
            return OptimoveInApp.InboxMessagePresentationResult.PRESENTED;
        } catch (InterruptedException | ExecutionException unused) {
            return OptimoveInApp.InboxMessagePresentationResult.FAILED;
        }
    }

    static void readAndPresentMessages(Context context, boolean z10, Integer num) {
        Optimobile.executorService.submit(new ReadAndPresentMessagesRunnable(context, z10, num));
    }

    static List<InAppInboxItem> readInboxItems(Context context) {
        try {
            return (List) Optimobile.executorService.submit(new InAppContract.ReadInAppInboxCallable(context)).get();
        } catch (InterruptedException | ExecutionException unused) {
            return new ArrayList();
        }
    }

    private static void showFetchedMessages(Context context, List<InAppMessage> list, boolean z10) {
        boolean z11;
        if (list.isEmpty()) {
            return;
        }
        for (InAppMessage inAppMessage : list) {
            if (inAppMessage.getDismissedAt() != null || inAppMessage.getInboxDeletedAt() != null) {
                clearNotification(context, inAppMessage.getInAppId());
            }
        }
        try {
            InAppSaveResult inAppSaveResultCall = new InAppContract.SaveInAppMessagesCallable(context, list).call();
            List<InAppMessage> itemsToPresent = inAppSaveResultCall.getItemsToPresent();
            List<Integer> deliveredIds = inAppSaveResultCall.getDeliveredIds();
            List<Integer> deletedIds = inAppSaveResultCall.getDeletedIds();
            boolean zWasInboxUpdated = inAppSaveResultCall.wasInboxUpdated();
            Iterator<Integer> it = deletedIds.iterator();
            while (it.hasNext()) {
                clearNotification(context, it.next().intValue());
            }
            OptimoveInApp.getInstance().maybeRunInboxUpdatedHandler(zWasInboxUpdated);
            storeLastSyncTime(context, list);
            trackDeliveredEvents(context, deliveredIds);
            ArrayList arrayList = new ArrayList();
            for (InAppMessage inAppMessage2 : itemsToPresent) {
                Iterator<Integer> it2 = pendingTickleIds.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z11 = false;
                        break;
                    }
                    if (inAppMessage2.getInAppId() == it2.next().intValue()) {
                        z11 = true;
                        break;
                    }
                }
                if (inAppMessage2.getPresentedWhen().equals(PRESENTED_WHEN_IMMEDIATELY) || ((z10 && inAppMessage2.getPresentedWhen().equals(PRESENTED_WHEN_NEXT_OPEN)) || z11)) {
                    arrayList.add(inAppMessage2);
                }
            }
            InAppMessagePresenter inAppMessagePresenter = OptimoveInApp.presenter;
            List<Integer> list2 = pendingTickleIds;
            inAppMessagePresenter.presentMessages(arrayList, new ArrayList(list2));
            list2.clear();
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    private static void storeLastSyncTime(Context context, List<InAppMessage> list) {
        Date updatedAt = list.get(0).getUpdatedAt();
        for (int i10 = 1; i10 < list.size(); i10++) {
            Date updatedAt2 = list.get(i10).getUpdatedAt();
            if (updatedAt2.after(updatedAt)) {
                updatedAt = updatedAt2;
            }
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("optimobile_prefs", 0).edit();
        editorEdit.putLong("in_app_last_sync_time", updatedAt.getTime());
        editorEdit.apply();
    }

    private static void trackDeliveredEvents(Context context, List<Integer> list) {
        for (Integer num : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", 2);
                jSONObject.put("id", num);
                Optimobile.trackEvent(context, "k.message.delivered", jSONObject);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
    }

    private static void trackDismissedEvent(Context context, int i10) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 2);
            jSONObject.put("id", i10);
            Optimobile.trackEvent(context, "k.message.dismissed", jSONObject);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    private static void updateDismissedAt(Context context, InAppMessage inAppMessage) {
        inAppMessage.setDismissedAt(new Date());
        Optimobile.executorService.submit(new InAppContract.TrackMessageDismissedRunnable(context, inAppMessage));
    }
}
