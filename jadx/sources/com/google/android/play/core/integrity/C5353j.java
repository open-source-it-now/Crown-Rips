package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.common.api.ApiException;
import com.google.firebase.messaging.Constants;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5353j implements InterfaceC5354k {
    C5353j() {
    }

    @Override // com.google.android.play.core.integrity.InterfaceC5354k
    /* JADX INFO: renamed from: a */
    public final ApiException mo23804a(Bundle bundle) {
        int i10 = bundle.getInt(Constants.IPC_BUNDLE_KEY_SEND_ERROR);
        if (i10 == 0) {
            return null;
        }
        return new StandardIntegrityException(i10, null);
    }
}
