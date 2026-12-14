package p101I4;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.zip.Adler32;
import p017B4.AbstractC0165o;
import p065F4.AbstractC0616a;
import p113J4.InterfaceC1062d;
import p149M4.AbstractC1525a;

/* JADX INFO: renamed from: I4.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0938d implements InterfaceC0958x {

    /* JADX INFO: renamed from: a */
    private final Context f2954a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1062d f2955b;

    /* JADX INFO: renamed from: c */
    private final AbstractC0940f f2956c;

    public C0938d(Context context, InterfaceC1062d interfaceC1062d, AbstractC0940f abstractC0940f) {
        this.f2954a = context;
        this.f2955b = interfaceC1062d;
        this.f2956c = abstractC0940f;
    }

    /* JADX INFO: renamed from: d */
    private boolean m3546d(JobScheduler jobScheduler, int i10, int i11) {
        for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
            int i12 = jobInfo.getExtras().getInt("attemptNumber");
            if (jobInfo.getId() == i10) {
                if (i12 >= i11) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p101I4.InterfaceC0958x
    /* JADX INFO: renamed from: a */
    public void mo3547a(AbstractC0165o abstractC0165o, int i10) {
        mo3548b(abstractC0165o, i10, false);
    }

    @Override // p101I4.InterfaceC0958x
    /* JADX INFO: renamed from: b */
    public void mo3548b(AbstractC0165o abstractC0165o, int i10, boolean z10) {
        ComponentName componentName = new ComponentName(this.f2954a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f2954a.getSystemService("jobscheduler");
        int iM3549c = m3549c(abstractC0165o);
        if (!z10 && m3546d(jobScheduler, iM3549c, i10)) {
            AbstractC0616a.m2528a("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", abstractC0165o);
            return;
        }
        long jMo4060b1 = this.f2955b.mo4060b1(abstractC0165o);
        JobInfo.Builder builderM3556c = this.f2956c.m3556c(new JobInfo.Builder(iM3549c, componentName), abstractC0165o.mo652d(), jMo4060b1, i10);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i10);
        persistableBundle.putString("backendName", abstractC0165o.mo650b());
        persistableBundle.putInt("priority", AbstractC1525a.m5784a(abstractC0165o.mo652d()));
        if (abstractC0165o.mo651c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(abstractC0165o.mo651c(), 0));
        }
        builderM3556c.setExtras(persistableBundle);
        AbstractC0616a.m2529b("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", abstractC0165o, Integer.valueOf(iM3549c), Long.valueOf(this.f2956c.m3557g(abstractC0165o.mo652d(), jMo4060b1, i10)), Long.valueOf(jMo4060b1), Integer.valueOf(i10));
        jobScheduler.schedule(builderM3556c.build());
    }

    /* JADX INFO: renamed from: c */
    int m3549c(AbstractC0165o abstractC0165o) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f2954a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(abstractC0165o.mo650b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(AbstractC1525a.m5784a(abstractC0165o.mo652d())).array());
        if (abstractC0165o.mo651c() != null) {
            adler32.update(abstractC0165o.mo651c());
        }
        return (int) adler32.getValue();
    }
}
