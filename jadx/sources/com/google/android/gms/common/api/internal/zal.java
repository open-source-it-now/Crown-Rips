package com.google.android.gms.common.api.internal;

import androidx.collection.C3487a;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zal {
    private int zad;
    private final C3487a zab = new C3487a();
    private final TaskCompletionSource zac = new TaskCompletionSource();
    private boolean zae = false;
    private final C3487a zaa = new C3487a();

    public zal(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.zaa.put(((HasApiKey) it.next()).getApiKey(), null);
        }
        this.zad = this.zaa.size();
    }

    public final Set zaa() {
        return this.zaa.keySet();
    }

    public final Task zab() {
        return this.zac.getTask();
    }

    public final void zac(ApiKey apiKey, ConnectionResult connectionResult, String str) {
        C3487a c3487a = this.zaa;
        c3487a.put(apiKey, connectionResult);
        C3487a c3487a2 = this.zab;
        c3487a2.put(apiKey, str);
        this.zad--;
        if (!connectionResult.isSuccess()) {
            this.zae = true;
        }
        if (this.zad == 0) {
            if (!this.zae) {
                this.zac.setResult(c3487a2);
            } else {
                this.zac.setException(new AvailabilityException(c3487a));
            }
        }
    }
}
