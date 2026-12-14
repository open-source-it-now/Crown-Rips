package io.invertase.firebase.messaging;

import android.util.Log;
import com.facebook.react.bridge.WritableMap;
import com.google.firebase.messaging.RemoteMessage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p435j8.C7786i;
import p435j8.C7787j;
import p435j8.C7788k;
import p435j8.C7794q;

/* JADX INFO: renamed from: io.invertase.firebase.messaging.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6912y implements InterfaceC6910w {

    /* JADX INFO: renamed from: b */
    private static volatile int f27472b = -1;

    /* JADX INFO: renamed from: a */
    private final String f27473a = ",";

    /* JADX INFO: renamed from: d */
    private List m30225d(String str) {
        return str.isEmpty() ? new ArrayList() : new ArrayList(Arrays.asList(str.split(",")));
    }

    /* JADX INFO: renamed from: e */
    private static int m30226e() {
        if (f27472b == -1) {
            f27472b = m30228g();
        }
        return f27472b;
    }

    /* JADX INFO: renamed from: f */
    private String m30227f(String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str2.length());
        for (String str3 : m30225d(str2)) {
            if (!str3.equals(str)) {
                sb2.append(str3);
                sb2.append(",");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: g */
    private static int m30228g() {
        String str;
        int iM33864c;
        C7786i c7786iM33853g = C7786i.m33853g();
        C7787j c7787jM33861e = C7787j.m33861e();
        C7788k c7788kM33866f = C7788k.m33866f();
        try {
            if (c7788kM33866f.m33868b("messaging_max_stored_notifications")) {
                iM33864c = c7788kM33866f.m33870d("messaging_max_stored_notifications", 100);
                str = "SharedPreferences";
            } else if (c7786iM33853g.m33854a("messaging_max_stored_notifications")) {
                iM33864c = c7786iM33853g.m33857d("messaging_max_stored_notifications", 100);
                str = "firebase.json";
            } else if (c7787jM33861e.m33862a("messaging_max_stored_notifications")) {
                iM33864c = c7787jM33861e.m33864c("messaging_max_stored_notifications", 100);
                str = "AndroidManifest";
            } else {
                str = "default";
                iM33864c = 100;
            }
            Log.d("RNFirebaseMsgStore", "messaging_max_stored_notifications: " + iM33864c + " (from " + str + ")");
            return iM33864c;
        } catch (Exception e10) {
            Log.w("RNFirebaseMsgStore", "Error resolving max notification size, using default: 100", e10);
            return 100;
        }
    }

    @Override // io.invertase.firebase.messaging.InterfaceC6910w
    /* JADX INFO: renamed from: a */
    public WritableMap mo30220a(String str) {
        String strM33896c = C7794q.m33895b().m33896c(str, null);
        if (strM33896c != null) {
            try {
                return AbstractC6888a.m30209b(new JSONObject(strM33896c));
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
        return null;
    }

    @Override // io.invertase.firebase.messaging.InterfaceC6910w
    /* JADX INFO: renamed from: b */
    public void mo30221b(String str) {
        C7794q c7794qM33895b = C7794q.m33895b();
        c7794qM33895b.m33897d(str).apply();
        String strM33896c = c7794qM33895b.m33896c("all_notification_ids", "");
        if (strM33896c.isEmpty()) {
            return;
        }
        c7794qM33895b.m33898e("all_notification_ids", m30227f(str, strM33896c));
    }

    @Override // io.invertase.firebase.messaging.InterfaceC6910w
    /* JADX INFO: renamed from: c */
    public void mo30222c(RemoteMessage remoteMessage) {
        C7794q c7794qM33895b = C7794q.m33895b();
        int iM30226e = m30226e();
        List listM30225d = m30225d(c7794qM33895b.m33896c("all_notification_ids", ""));
        int i10 = iM30226e > 0 ? iM30226e - 1 : 0;
        while (!listM30225d.isEmpty() && listM30225d.size() > i10) {
            mo30221b((String) listM30225d.get(0));
            listM30225d.remove(0);
        }
        if (iM30226e <= 0) {
            return;
        }
        try {
            String string = AbstractC6888a.m30211d(AbstractC6909v.m30219e(remoteMessage)).toString();
            String strM33896c = c7794qM33895b.m33896c("all_notification_ids", "");
            c7794qM33895b.m33898e(remoteMessage.getMessageId(), string);
            c7794qM33895b.m33898e("all_notification_ids", strM33896c + remoteMessage.getMessageId() + ",");
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }
}
