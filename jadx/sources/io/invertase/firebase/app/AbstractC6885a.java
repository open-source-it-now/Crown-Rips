package io.invertase.firebase.app;

import android.content.Context;
import android.util.Log;

/* JADX INFO: renamed from: io.invertase.firebase.app.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6885a {

    /* JADX INFO: renamed from: a */
    private static Context f27448a;

    /* JADX INFO: renamed from: a */
    public static Context m30188a() {
        return f27448a;
    }

    /* JADX INFO: renamed from: b */
    public static void m30189b(Context context) {
        Log.d("ReactNativeFirebaseApp", "received application context.");
        f27448a = context;
    }
}
