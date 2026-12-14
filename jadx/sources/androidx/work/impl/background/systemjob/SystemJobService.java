package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.AbstractC3953m;
import androidx.work.WorkerParameters;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import p073G0.C0769i;
import p073G0.InterfaceC0762b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements InterfaceC0762b {

    /* JADX INFO: renamed from: c */
    private static final String f16155c = AbstractC3953m.m17986f("SystemJobService");

    /* JADX INFO: renamed from: a */
    private C0769i f16156a;

    /* JADX INFO: renamed from: b */
    private final Map f16157b = new HashMap();

    /* JADX INFO: renamed from: a */
    private static String m17924a(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return extras.getString("EXTRA_WORK_SPEC_ID");
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // p073G0.InterfaceC0762b
    /* JADX INFO: renamed from: d */
    public void mo3001d(String str, boolean z10) {
        JobParameters jobParameters;
        AbstractC3953m.m17984c().mo17987a(f16155c, String.format("%s executed on JobScheduler", str), new Throwable[0]);
        synchronized (this.f16157b) {
            jobParameters = (JobParameters) this.f16157b.remove(str);
        }
        if (jobParameters != null) {
            jobFinished(jobParameters, z10);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            C0769i c0769iM3042o = C0769i.m3042o(getApplicationContext());
            this.f16156a = c0769iM3042o;
            c0769iM3042o.m3056q().m3007c(this);
        } catch (IllegalStateException unused) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
            }
            AbstractC3953m.m17984c().mo17991h(f16155c, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.", new Throwable[0]);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        C0769i c0769i = this.f16156a;
        if (c0769i != null) {
            c0769i.m3056q().m3011i(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        if (this.f16156a == null) {
            AbstractC3953m.m17984c().mo17987a(f16155c, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            jobFinished(jobParameters, true);
            return false;
        }
        String strM17924a = m17924a(jobParameters);
        if (TextUtils.isEmpty(strM17924a)) {
            AbstractC3953m.m17984c().mo17988b(f16155c, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        synchronized (this.f16157b) {
            try {
                if (this.f16157b.containsKey(strM17924a)) {
                    AbstractC3953m.m17984c().mo17987a(f16155c, String.format("Job is already being executed by SystemJobService: %s", strM17924a), new Throwable[0]);
                    return false;
                }
                AbstractC3953m.m17984c().mo17987a(f16155c, String.format("onStartJob for %s", strM17924a), new Throwable[0]);
                this.f16157b.put(strM17924a, jobParameters);
                WorkerParameters.C3921a c3921a = new WorkerParameters.C3921a();
                if (jobParameters.getTriggeredContentUris() != null) {
                    c3921a.f16026b = Arrays.asList(jobParameters.getTriggeredContentUris());
                }
                if (jobParameters.getTriggeredContentAuthorities() != null) {
                    c3921a.f16025a = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
                }
                c3921a.f16027c = jobParameters.getNetwork();
                this.f16156a.m3064z(strM17924a, c3921a);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        if (this.f16156a == null) {
            AbstractC3953m.m17984c().mo17987a(f16155c, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            return true;
        }
        String strM17924a = m17924a(jobParameters);
        if (TextUtils.isEmpty(strM17924a)) {
            AbstractC3953m.m17984c().mo17988b(f16155c, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        AbstractC3953m.m17984c().mo17987a(f16155c, String.format("onStopJob for %s", strM17924a), new Throwable[0]);
        synchronized (this.f16157b) {
            this.f16157b.remove(strM17924a);
        }
        this.f16156a.m3045B(strM17924a);
        return !this.f16156a.m3056q().m3008f(strM17924a);
    }
}
