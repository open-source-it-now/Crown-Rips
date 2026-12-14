package com.optimove.android.optimobile;

import android.app.Application;
import android.content.Context;
import androidx.work.AbstractC3964x;
import androidx.work.C3924c;
import androidx.work.C3958r;
import androidx.work.EnumC3927f;
import androidx.work.EnumC3954n;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class InAppSyncWorker extends Worker {
    private static final String TAG = "com.optimove.android.optimobile.InAppSyncWorker";

    public InAppSyncWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    static void cancelPeriodicFetches(final Application application) {
        Optimobile.executorService.submit(new Runnable() { // from class: com.optimove.android.optimobile.InAppSyncWorker.2
            @Override // java.lang.Runnable
            public void run() {
                AbstractC3964x.m18001g(application).mo3046a(InAppSyncWorker.TAG);
            }
        });
    }

    static void startPeriodicFetches(final Context context) {
        C3924c c3924cM17826a = new C3924c.a().m17827b(EnumC3954n.CONNECTED).m17826a();
        TimeUnit timeUnit = TimeUnit.HOURS;
        final C3958r c3958r = (C3958r) ((C3958r.a) ((C3958r.a) new C3958r.a(InAppSyncWorker.class, 1L, timeUnit, 1L, timeUnit).m18010e(c3924cM17826a)).m18011f(1L, timeUnit)).m18009b();
        Optimobile.executorService.submit(new Runnable() { // from class: com.optimove.android.optimobile.InAppSyncWorker.1
            @Override // java.lang.Runnable
            public void run() {
                AbstractC3964x.m18001g(context).mo3048d(InAppSyncWorker.TAG, EnumC3927f.REPLACE, c3958r);
            }
        });
    }

    @Override // androidx.work.Worker
    public ListenableWorker.AbstractC3919a doWork() {
        return !InAppMessageService.fetch(getApplicationContext(), false) ? ListenableWorker.AbstractC3919a.m17777b() : ListenableWorker.AbstractC3919a.m17778c();
    }
}
