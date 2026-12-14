package com.optimove.android.optimobile;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Icon;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.AsyncTask;
import androidx.core.app.C3550n;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p246U5.C2506e;
import p246U5.C2507f;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class PushBroadcastReceiver extends BroadcastReceiver {
    public static String ACTION_BUTTON_CLICKED = "com.optimove.push.BUTTON_CLICKED";
    public static String ACTION_PUSH_DISMISSED = "com.optimove.push.DISMISSED";
    public static String ACTION_PUSH_OPENED = "com.optimove.push.OPENED";
    public static String ACTION_PUSH_RECEIVED = "com.optimove.push.RECEIVED";
    static final String DEFAULT_CHANNEL_ID = "optimobile_ch_general";
    static final String EXTRAS_KEY_BUTTON_ID = "com.optimove.push.message.button.id";
    static final String EXTRAS_KEY_TICKLE_ID = "com.optimove.inapp.tickle.id";
    static final String IMPORTANT_CHANNEL_ID = "optimobile_ch_important";
    protected static final String OPTIMOBILE_NOTIFICATION_TAG = "optimobile";
    public static final String TAG = "com.optimove.android.optimobile.PushBroadcastReceiver";

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class LoadNotificationPicture extends AsyncTask<Void, Void, Bitmap> {
        private final Notification.Builder builder;
        private final Context context;
        private final BroadcastReceiver.PendingResult pendingResult;
        private final PushMessage pushMessage;
        private final int READ_TIMEOUT = 24000;
        private final int CONNECTION_TIMEOUT = 6000;

        LoadNotificationPicture(Context context, BroadcastReceiver.PendingResult pendingResult, Notification.Builder builder, PushMessage pushMessage) {
            this.builder = builder;
            this.pushMessage = pushMessage;
            this.context = context;
            this.pendingResult = pendingResult;
        }

        private URL getPictureUrl() {
            String pictureUrl = this.pushMessage.getPictureUrl();
            if (pictureUrl == null) {
                throw new RuntimeException("Optimobile: pictureUrl cannot be null at this point");
            }
            return MediaHelper.getCompletePictureUrl(Optimobile.getMediaBaseUrl(this.context), pictureUrl, Resources.getSystem().getDisplayMetrics().widthPixels);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Bitmap doInBackground(Void... voidArr) {
            try {
                URL pictureUrl = getPictureUrl();
                if (pictureUrl == null) {
                    return null;
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) pictureUrl.openConnection();
                httpURLConnection.setDoInput(true);
                httpURLConnection.setConnectTimeout(6000);
                httpURLConnection.setReadTimeout(24000);
                httpURLConnection.connect();
                return BitmapFactory.decodeStream(httpURLConnection.getInputStream());
            } catch (MalformedURLException e10) {
                e10.printStackTrace();
                return null;
            } catch (SocketTimeoutException e11) {
                e11.printStackTrace();
                return null;
            } catch (IOException e12) {
                e12.printStackTrace();
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Bitmap bitmap) {
            super.onPostExecute(bitmap);
            if (bitmap == null) {
                PushBroadcastReceiver.this.showNotification(this.context, this.pushMessage, this.builder.build());
                PushBroadcastReceiver.this.finishPendingResultSafely(this.pendingResult);
            } else {
                PushBroadcastReceiver.this.showNotification(this.context, this.pushMessage, this.builder.setLargeIcon(bitmap).setStyle(new Notification.BigPictureStyle().bigPicture(bitmap).bigLargeIcon((Bitmap) null)).build());
                PushBroadcastReceiver.this.finishPendingResultSafely(this.pendingResult);
            }
        }
    }

    protected static void addDeepLinkExtras(PushMessage pushMessage, Intent intent) {
        int tickleId;
        if (OptimoveInApp.getInstance().isInAppEnabled() && (tickleId = pushMessage.getTickleId()) != -1) {
            intent.putExtra(EXTRAS_KEY_TICKLE_ID, tickleId);
        }
    }

    private void attachButtons(Context context, PushMessage pushMessage, Notification.Builder builder, JSONArray jSONArray) {
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i10);
                String string = jSONObject.getString("text");
                String string2 = jSONObject.getString("id");
                Intent intent = new Intent(context, (Class<?>) PushOpenInvisibleActivity.class);
                intent.putExtra(PushMessage.EXTRAS_KEY, pushMessage);
                intent.putExtra(EXTRAS_KEY_BUTTON_ID, string2);
                intent.setPackage(context.getPackageName());
                intent.addFlags(402653184);
                builder.addAction(new Notification.Action.Builder((Icon) null, string, PendingIntent.getActivity(context, ((int) pushMessage.getTimeSent()) + i10 + 1, intent, 1140850688)).build());
            } catch (JSONException e10) {
                Optimobile.log(e10.toString());
            }
        }
    }

    private void channelSetup(NotificationManager notificationManager) {
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel(DEFAULT_CHANNEL_ID);
        NotificationChannel notificationChannel2 = notificationManager.getNotificationChannel(IMPORTANT_CHANNEL_ID);
        if (notificationChannel == null) {
            NotificationChannel notificationChannel3 = new NotificationChannel(DEFAULT_CHANNEL_ID, "General", 3);
            notificationChannel3.setSound(null, null);
            notificationChannel3.setVibrationPattern(new long[]{0, 250, 250, 250});
            notificationManager.createNotificationChannel(notificationChannel3);
        }
        if (notificationChannel2 == null) {
            NotificationChannel notificationChannel4 = new NotificationChannel(IMPORTANT_CHANNEL_ID, "Important", 4);
            notificationChannel4.setSound(null, null);
            notificationChannel4.setVibrationPattern(new long[]{0, 250, 250, 250});
            notificationManager.createNotificationChannel(notificationChannel4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishPendingResultSafely(BroadcastReceiver.PendingResult pendingResult) {
        try {
            pendingResult.finish();
        } catch (IllegalStateException unused) {
            Optimobile.log(TAG, "PushBroadcastReceiver Broadcast already finished");
        }
    }

    private Intent getLaunchIntent(Context context, PushMessage pushMessage) {
        Class clsAsSubclass;
        Intent pushOpenActivityIntent = getPushOpenActivityIntent(context, pushMessage);
        if (pushOpenActivityIntent == null) {
            return null;
        }
        ComponentName component = pushOpenActivityIntent.getComponent();
        if (component == null) {
            Optimobile.log(TAG, "Intent to handle push notification open does not specify a component, ignoring. Override PushBroadcastReceiver#getPushOpenActivityIntent to change this behaviour.");
            return null;
        }
        try {
            clsAsSubclass = Class.forName(component.getClassName()).asSubclass(Activity.class);
        } catch (ClassNotFoundException unused) {
            Optimobile.log(TAG, "Activity intent to handle a content push open was provided, but it is not for an Activity, check: " + component.getClassName());
            clsAsSubclass = null;
        }
        if (clsAsSubclass == null) {
            return null;
        }
        if (pushMessage.getUrl() != null) {
            pushOpenActivityIntent = new Intent("android.intent.action.VIEW", pushMessage.getUrl());
        }
        addDeepLinkExtras(pushMessage, pushOpenActivityIntent);
        return pushOpenActivityIntent;
    }

    private int getNotificationId(PushMessage pushMessage) {
        int tickleId = pushMessage.getTickleId();
        return tickleId == -1 ? (int) pushMessage.getTimeSent() : tickleId;
    }

    private PendingIntent getPendingDismissedIntent(Context context, PushMessage pushMessage) {
        Intent intent = new Intent(ACTION_PUSH_DISMISSED);
        intent.putExtra(PushMessage.EXTRAS_KEY, pushMessage);
        intent.setPackage(context.getPackageName());
        return PendingIntent.getBroadcast(context, ((int) pushMessage.getTimeSent()) - 1, intent, 1275068416);
    }

    private PendingIntent getPendingOpenIntent(Context context, PushMessage pushMessage) {
        ArrayList arrayList = new ArrayList();
        Intent launchIntent = getLaunchIntent(context, pushMessage);
        if (launchIntent != null) {
            arrayList.add(launchIntent);
        }
        Intent intent = new Intent(context, (Class<?>) PushOpenInvisibleActivity.class);
        intent.putExtra(PushMessage.EXTRAS_KEY, pushMessage);
        intent.setPackage(context.getPackageName());
        if (launchIntent == null || pushMessage.getUrl() != null) {
            intent.addFlags(402653184);
        }
        if (isMIUI(context)) {
            intent.setFlags(268435456);
            intent.putExtra("MIUI_LAUNCH_INTENT", launchIntent);
            return PendingIntent.getActivity(context, (int) pushMessage.getTimeSent(), intent, 201326592);
        }
        arrayList.add(intent);
        Intent[] intentArr = new Intent[arrayList.size()];
        arrayList.toArray(intentArr);
        return PendingIntent.getActivities(context, (int) pushMessage.getTimeSent(), intentArr, 201326592);
    }

    private void handleButtonClick(Context context, PushMessage pushMessage, String str) {
        try {
            Optimobile.pushTrackOpen(context, pushMessage.getId());
        } catch (Optimobile.UninitializedException unused) {
            Optimobile.log(TAG, "Failed to track the push opening won button click -- Optimobile is not initialised.");
        }
        PushActionHandlerInterface pushActionHandlerInterface = Optimobile.pushActionHandler;
        if (pushActionHandlerInterface != null) {
            pushActionHandlerInterface.handle(context, pushMessage, str);
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager == null) {
            return;
        }
        notificationManager.cancel(OPTIMOBILE_NOTIFICATION_TAG, getNotificationId(pushMessage));
    }

    private static boolean isIntentResolved(Context context, Intent intent) {
        return (intent == null || context.getPackageManager().resolveActivity(intent, 65536) == null) ? false : true;
    }

    private static boolean isMIUI(Context context) {
        return isIntentResolved(context, new Intent("miui.intent.action.OP_AUTO_START").addCategory("android.intent.category.DEFAULT")) || isIntentResolved(context, new Intent().setComponent(new ComponentName("com.miui.securitycenter", "com.miui.permcenter.autostart.AutoStartManagementActivity"))) || isIntentResolved(context, new Intent("miui.intent.action.POWER_HIDE_MODE_APP_LIST").addCategory("android.intent.category.DEFAULT")) || isIntentResolved(context, new Intent().setComponent(new ComponentName("com.miui.securitycenter", "com.miui.powercenter.PowerSettings")));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0065  */
    private void maybeAddSound(Context context, Notification.Builder builder, NotificationManager notificationManager, PushMessage pushMessage) {
        String sound = pushMessage.getSound();
        Uri defaultUri = RingtoneManager.getDefaultUri(2);
        if (sound != null && context.getResources().getIdentifier(sound, "raw", context.getPackageName()) != 0) {
            defaultUri = Uri.parse("android.resource://" + context.getPackageName() + "/raw/" + sound);
        }
        if (notificationManager == null) {
            return;
        }
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel(DEFAULT_CHANNEL_ID);
        if (notificationChannel.getSound() == null && notificationChannel.getImportance() > 2) {
            int currentInterruptionFilter = notificationManager.getCurrentInterruptionFilter();
            boolean zCanBypassDnd = true;
            if (currentInterruptionFilter != 0) {
                if (currentInterruptionFilter == 1) {
                    zCanBypassDnd = false;
                } else if (currentInterruptionFilter == 2) {
                    zCanBypassDnd = true ^ notificationChannel.canBypassDnd();
                } else if (currentInterruptionFilter != 3 && currentInterruptionFilter != 4) {
                    zCanBypassDnd = false;
                }
            }
            if (zCanBypassDnd) {
                return;
            }
            try {
                RingtoneManager.getRingtone(context, defaultUri).play();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    private void processPushMessage(Context context, PushMessage pushMessage) {
        Notification.Builder notificationBuilder = getNotificationBuilder(context, pushMessage);
        if (notificationBuilder == null) {
            return;
        }
        if (pushMessage.getPictureUrl() != null) {
            new LoadNotificationPicture(context, goAsync(), notificationBuilder, pushMessage).execute(new Void[0]);
        } else {
            showNotification(context, pushMessage, notificationBuilder.build());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showNotification(Context context, PushMessage pushMessage, Notification notification) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager == null) {
            return;
        }
        notificationManager.notify(OPTIMOBILE_NOTIFICATION_TAG, getNotificationId(pushMessage), notification);
    }

    protected Notification.Builder getNotificationBuilder(Context context, PushMessage pushMessage) {
        PendingIntent pendingOpenIntent = getPendingOpenIntent(context, pushMessage);
        PendingIntent pendingDismissedIntent = getPendingDismissedIntent(context, pushMessage);
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        if (notificationManager == null) {
            return null;
        }
        channelSetup(notificationManager);
        Notification.Builder builder = notificationManager.getNotificationChannel(pushMessage.getChannel()) == null ? new Notification.Builder(context, DEFAULT_CHANNEL_ID) : new Notification.Builder(context, pushMessage.getChannel());
        C2507f c2507fM9655g = C2506e.m9655g();
        int iM9714A = c2507fM9655g != null ? c2507fM9655g.m9714A() : C2507f.f8837w;
        Integer numM9741z = c2507fM9655g != null ? c2507fM9655g.m9741z() : null;
        builder.setSmallIcon(iM9714A).setContentTitle(pushMessage.getTitle()).setContentText(pushMessage.getMessage()).setAutoCancel(true).setContentIntent(pendingOpenIntent).setDeleteIntent(pendingDismissedIntent);
        if (numM9741z != null) {
            builder.setColor(numM9741z.intValue());
        }
        maybeAddSound(context, builder, notificationManager, pushMessage);
        builder.setShowWhen(true);
        builder.setStyle(new Notification.BigTextStyle().bigText(pushMessage.getMessage()));
        JSONArray buttons = pushMessage.getButtons();
        if (buttons != null) {
            attachButtons(context, pushMessage, builder, buttons);
        }
        return builder;
    }

    protected Intent getPushOpenActivityIntent(Context context, PushMessage pushMessage) {
        try {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage == null) {
                return null;
            }
            launchIntentForPackage.putExtra(PushMessage.EXTRAS_KEY, pushMessage);
            launchIntentForPackage.setFlags(268468224);
            return launchIntentForPackage;
        } catch (RuntimeException unused) {
            return null;
        }
    }

    protected void maybeTriggerInAppSync(final Context context, PushMessage pushMessage) {
        if (OptimoveInApp.getInstance().isInAppEnabled() && pushMessage.getTickleId() != -1) {
            Optimobile.executorService.submit(new Runnable() { // from class: com.optimove.android.optimobile.PushBroadcastReceiver.1
                @Override // java.lang.Runnable
                public void run() {
                    InAppMessageService.fetch(context, false);
                }
            });
        }
    }

    protected void maybeTriggerOverlayMessagingSync(Context context, PushMessage pushMessage) {
        if (C2506e.m9655g().m9725M() && pushMessage.isOverlayMessagingTrigger()) {
            Optimobile.handler.post(new Runnable() { // from class: com.optimove.android.optimobile.F
                @Override // java.lang.Runnable
                public final void run() {
                    OptimoveOverlayMessaging.getInstance().onPushTriggerReceived();
                }
            });
        }
    }

    protected void onPushDismissed(Context context, PushMessage pushMessage) {
        Optimobile.log(TAG, "Push dismissed");
        try {
            Optimobile.pushTrackDismissed(context, pushMessage.getId());
        } catch (Optimobile.UninitializedException unused) {
            Optimobile.log(TAG, "Failed to track the push dismissal -- Optimobile is not initialised.");
        }
    }

    protected void onPushOpened(Context context, PushMessage pushMessage) {
        Optimobile.log(TAG, "Push opened");
        try {
            Optimobile.pushTrackOpen(context, pushMessage.getId());
        } catch (Optimobile.UninitializedException unused) {
            Optimobile.log(TAG, "Failed to track the push opening -- Optimobile is not initialised.");
        }
    }

    protected void onPushReceived(Context context, PushMessage pushMessage) {
        Optimobile.log(TAG, "Push received");
        pushTrackDelivered(context, pushMessage);
        maybeTriggerOverlayMessagingSync(context, pushMessage);
        maybeTriggerInAppSync(context, pushMessage);
        if (pushMessage.runBackgroundHandler()) {
            onBackgroundPush(context, pushMessage);
        }
        if (pushMessage.hasTitleAndMessage() && C3550n.m14603d(context).m14604a()) {
            processPushMessage(context, pushMessage);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        PushMessage pushMessage = (PushMessage) intent.getParcelableExtra(PushMessage.EXTRAS_KEY);
        if (action == null || pushMessage == null) {
            return;
        }
        if (action.equals(ACTION_PUSH_RECEIVED)) {
            onPushReceived(context, pushMessage);
            return;
        }
        if (action.equals(ACTION_PUSH_OPENED)) {
            onPushOpened(context, pushMessage);
        } else if (action.equals(ACTION_PUSH_DISMISSED)) {
            onPushDismissed(context, pushMessage);
        } else if (action.equals(ACTION_BUTTON_CLICKED)) {
            handleButtonClick(context, pushMessage, intent.getStringExtra(EXTRAS_KEY_BUTTON_ID));
        }
    }

    protected void pushTrackDelivered(Context context, PushMessage pushMessage) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 1);
            jSONObject.put("id", pushMessage.getId());
            Optimobile.trackEvent(context, "k.message.delivered", jSONObject);
        } catch (JSONException e10) {
            Optimobile.log(TAG, e10.toString());
        }
    }

    protected void onBackgroundPush(Context context, PushMessage pushMessage) {
    }
}
