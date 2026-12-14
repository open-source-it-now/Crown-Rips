package com.google.android.gms.internal.internal;

import android.os.IInterface;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.recaptchabase.ExecuteResult;
import com.google.android.gms.recaptchabase.InitResult;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface zze extends IInterface {
    void zzb(Status status, ExecuteResult executeResult);

    void zzc(Status status, InitResult initResult);
}
