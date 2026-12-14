package com.google.firebase.installations;

import com.google.android.gms.tasks.Task;
import com.google.firebase.installations.internal.FidListener;
import com.google.firebase.installations.internal.FidListenerHandle;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface FirebaseInstallationsApi {
    void clearFidCache();

    Task<Void> delete();

    Task<String> getId();

    Task<InstallationTokenResult> getToken(boolean z10);

    FidListenerHandle registerFidListener(FidListener fidListener);
}
