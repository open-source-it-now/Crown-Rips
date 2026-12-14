package com.optimove.reactnative;

import android.app.Activity;
import android.app.TaskStackBuilder;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.optimove.android.optimobile.Optimobile;
import com.optimove.android.optimobile.PushBroadcastReceiver;
import com.optimove.android.optimobile.PushMessage;
import p246U5.C2506e;
import p433j6.C7763d;
import p446k6.C7903e;
import p446k6.C7904f;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class PushReceiver extends PushBroadcastReceiver {
    /* JADX INFO: renamed from: b */
    public static void m25169b(Context context, PushMessage pushMessage, String str) {
        ComponentName component;
        Class<?> cls;
        Intent pushOpenActivityIntent = new PushReceiver().getPushOpenActivityIntent(context, pushMessage);
        if (pushOpenActivityIntent == null || (component = pushOpenActivityIntent.getComponent()) == null) {
            return;
        }
        try {
            cls = Class.forName(component.getClassName());
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        if (cls == null) {
            return;
        }
        Activity currentActivity = C7763d.m33808d().m33812e() != null ? C7763d.m33808d().m33812e().getCurrentActivity() : null;
        if (currentActivity != null) {
            PushBroadcastReceiver.addDeepLinkExtras(pushMessage, currentActivity.getIntent());
        }
        if (pushMessage.getUrl() != null) {
            Intent intent = new Intent("android.intent.action.VIEW", pushMessage.getUrl());
            PushBroadcastReceiver.addDeepLinkExtras(pushMessage, intent);
            TaskStackBuilder taskStackBuilderCreate = TaskStackBuilder.create(context);
            taskStackBuilderCreate.addParentStack(component);
            taskStackBuilderCreate.addNextIntent(intent);
            taskStackBuilderCreate.startActivities();
        } else {
            pushOpenActivityIntent.addFlags(536870912);
            PushBroadcastReceiver.addDeepLinkExtras(pushMessage, pushOpenActivityIntent);
            context.startActivity(pushOpenActivityIntent);
        }
        C7763d.m33808d().m33811b(new C7903e(pushMessage, str));
    }

    @Override // com.optimove.android.optimobile.PushBroadcastReceiver
    protected Intent getPushOpenActivityIntent(Context context, PushMessage pushMessage) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        if (launchIntentForPackage == null) {
            return null;
        }
        launchIntentForPackage.putExtra(PushMessage.EXTRAS_KEY, pushMessage);
        return launchIntentForPackage;
    }

    @Override // com.optimove.android.optimobile.PushBroadcastReceiver
    protected void onPushOpened(Context context, PushMessage pushMessage) {
        try {
            C2506e.m9656h().m9672q(pushMessage.getId());
        } catch (Optimobile.UninitializedException unused) {
        }
        m25169b(context, pushMessage, null);
    }

    @Override // com.optimove.android.optimobile.PushBroadcastReceiver
    protected void onPushReceived(Context context, PushMessage pushMessage) {
        super.onPushReceived(context, pushMessage);
        C7763d.m33808d().m33811b(new C7904f(pushMessage));
    }
}
