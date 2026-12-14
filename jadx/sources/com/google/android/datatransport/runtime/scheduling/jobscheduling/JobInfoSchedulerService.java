package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import p017B4.AbstractC0165o;
import p017B4.C0170t;
import p149M4.AbstractC1525a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStartJob(final JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i10 = jobParameters.getExtras().getInt("priority");
        int i11 = jobParameters.getExtras().getInt("attemptNumber");
        C0170t.m695f(getApplicationContext());
        AbstractC0165o.a aVarMo656d = AbstractC0165o.m683a().mo654b(string).mo656d(AbstractC1525a.m5785b(i10));
        if (string2 != null) {
            aVarMo656d.mo655c(Base64.decode(string2, 0));
        }
        C0170t.m693c().m696e().m3574m(aVarMo656d.mo653a(), i11, new Runnable() { // from class: I4.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f2957a.jobFinished(jobParameters, false);
            }
        });
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
