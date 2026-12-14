package com.google.android.recaptcha.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import p190P9.AbstractC2037z;
import p190P9.InterfaceC1931B0;
import p190P9.InterfaceC1971W;
import p190P9.InterfaceC2033x;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdf {
    public static final InterfaceC1971W zza(Task task) {
        final InterfaceC2033x interfaceC2033xM7851b = AbstractC2037z.m7851b(null, 1, null);
        task.addOnCompleteListener(zzdd.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzdc
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                InterfaceC2033x interfaceC2033x = interfaceC2033xM7851b;
                Exception exception = task2.getException();
                if (exception != null) {
                    interfaceC2033x.mo7849p(exception);
                } else if (task2.isCanceled()) {
                    InterfaceC1931B0.a.m7488b(interfaceC2033x, null, 1, null);
                } else {
                    interfaceC2033x.mo7848A(task2.getResult());
                }
            }
        });
        return new zzde(interfaceC2033xM7851b);
    }
}
