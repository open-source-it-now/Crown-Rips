package io.invertase.firebase.messaging;

import android.content.Intent;
import com.facebook.react.AbstractServiceC4675g;
import com.google.firebase.messaging.RemoteMessage;
import p148M3.C1517a;
import p435j8.C7786i;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class ReactNativeFirebaseMessagingHeadlessService extends AbstractServiceC4675g {
    @Override // com.facebook.react.AbstractServiceC4675g
    /* JADX INFO: renamed from: l */
    protected C1517a mo20551l(Intent intent) {
        if (intent.getExtras() == null) {
            return null;
        }
        return new C1517a("ReactNativeFirebaseMessagingHeadlessTask", AbstractC6909v.m30219e((RemoteMessage) intent.getParcelableExtra("message")), C7786i.m33853g().m33858e("messaging_android_headless_task_timeout", 60000L), true);
    }
}
