package com.optimove.android.optimobile;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class AnalyticsBackgroundEventWorker extends Worker {
    static final String EXTRAS_KEY_TIMESTAMP = "ts";
    static final String TAG = "com.optimove.android.optimobile.AnalyticsBackgroundEventWorker";

    public AnalyticsBackgroundEventWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    public ListenableWorker.AbstractC3919a doWork() {
        Optimobile.executorService.submit(new AnalyticsContract.TrackEventRunnable(getApplicationContext(), "k.bg", getInputData().m17842i(EXTRAS_KEY_TIMESTAMP, System.currentTimeMillis()), null, false));
        SessionHelper.startNewSession.set(true);
        return ListenableWorker.AbstractC3919a.m17778c();
    }
}
