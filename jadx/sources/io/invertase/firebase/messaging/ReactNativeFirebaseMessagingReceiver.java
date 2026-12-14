package io.invertase.firebase.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.facebook.react.AbstractServiceC4675g;
import com.google.firebase.messaging.Constants;
import com.google.firebase.messaging.RemoteMessage;
import io.invertase.firebase.app.AbstractC6885a;
import p435j8.AbstractC7789l;
import p435j8.C7784g;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class ReactNativeFirebaseMessagingReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    static final C6907t f27450a = new C6907t();

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Log.d("RNFirebaseMsgReceiver", "broadcast received for message");
        if (AbstractC6885a.m30188a() == null) {
            AbstractC6885a.m30189b(context.getApplicationContext());
        }
        if (intent.getExtras() == null) {
            Log.e("RNFirebaseMsgReceiver", "broadcast intent received with no extras");
            return;
        }
        String stringExtra = intent.getStringExtra(Constants.MessagePayloadKeys.MESSAGE_TYPE);
        if (stringExtra != null && !Constants.MessageTypes.MESSAGE.equals(stringExtra)) {
            Log.d("RNFirebaseMsgReceiver", "broadcast ignored, non-message type: " + stringExtra);
            return;
        }
        if (intent.getStringExtra(Constants.MessagePayloadKeys.MSGID) == null) {
            Log.d("RNFirebaseMsgReceiver", "broadcast ignored, no google.message_id (not an FCM message)");
            return;
        }
        RemoteMessage remoteMessage = new RemoteMessage(intent.getExtras());
        C7784g c7784gM33837m = C7784g.m33837m();
        if (remoteMessage.getNotification() != null) {
            f27450a.m30213b(remoteMessage.getMessageId(), remoteMessage);
            C6911x.m30223a().m30224b().mo30222c(remoteMessage);
        }
        if (AbstractC7789l.m33875c(context)) {
            c7784gM33837m.m33852t(AbstractC6909v.m30218d(remoteMessage, Boolean.FALSE));
            return;
        }
        try {
            Intent intent2 = new Intent(context, (Class<?>) ReactNativeFirebaseMessagingHeadlessService.class);
            intent2.putExtra("message", remoteMessage);
            if (context.startService(intent2) != null) {
                AbstractServiceC4675g.m20544g(context);
            }
        } catch (IllegalStateException e10) {
            Log.e("RNFirebaseMsgReceiver", "Background messages only work if the message priority is set to 'high'", e10);
        }
    }
}
