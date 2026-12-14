package com.optimove.android.optimobile;

import android.app.Activity;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class RequestNotificationPermissionActivity extends Activity {
    private static final int REQ_CODE = 1;
    private static final String TAG = "com.optimove.android.optimobile.RequestNotificationPermissionActivity";

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i10, strArr, iArr);
        finish();
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        if (Build.VERSION.SDK_INT < 33) {
            finish();
            return;
        }
        boolean zShouldShowRequestPermissionRationale = shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS");
        String str = TAG;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Should show perms req rationale? ");
        sb2.append(zShouldShowRequestPermissionRationale ? "YES" : "NO");
        Optimobile.log(str, sb2.toString());
        requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 1);
    }
}
