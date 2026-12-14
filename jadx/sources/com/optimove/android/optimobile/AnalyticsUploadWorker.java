package com.optimove.android.optimobile;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class AnalyticsUploadWorker extends Worker {
    static final String TAG = "com.optimove.android.optimobile.AnalyticsUploadWorker";

    public AnalyticsUploadWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    public ListenableWorker.AbstractC3919a doWork() {
        return new AnalyticsUploadHelper().flushEvents(getApplicationContext()) == AnalyticsUploadHelper.Result.FAILED_RETRY_LATER ? ListenableWorker.AbstractC3919a.m17777b() : ListenableWorker.AbstractC3919a.m17778c();
    }
}
