package p097I0;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.AbstractC3953m;
import androidx.work.EnumC3957q;
import androidx.work.EnumC3963w;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p073G0.C0769i;
import p073G0.InterfaceC0765e;
import p157N0.C1680g;
import p157N0.C1689p;
import p157N0.InterfaceC1690q;
import p169O0.C1768f;

/* JADX INFO: renamed from: I0.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0913c implements InterfaceC0765e {

    /* JADX INFO: renamed from: e */
    private static final String f2911e = AbstractC3953m.m17986f("SystemJobScheduler");

    /* JADX INFO: renamed from: a */
    private final Context f2912a;

    /* JADX INFO: renamed from: b */
    private final JobScheduler f2913b;

    /* JADX INFO: renamed from: c */
    private final C0769i f2914c;

    /* JADX INFO: renamed from: d */
    private final C0912b f2915d;

    public C0913c(Context context, C0769i c0769i) {
        this(context, c0769i, (JobScheduler) context.getSystemService("jobscheduler"), new C0912b(context));
    }

    /* JADX INFO: renamed from: b */
    public static void m3471b(Context context) {
        List listM3474g;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler == null || (listM3474g = m3474g(context, jobScheduler)) == null || listM3474g.isEmpty()) {
            return;
        }
        Iterator it = listM3474g.iterator();
        while (it.hasNext()) {
            m3472d(jobScheduler, ((JobInfo) it.next()).getId());
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m3472d(JobScheduler jobScheduler, int i10) {
        try {
            jobScheduler.cancel(i10);
        } catch (Throwable th) {
            AbstractC3953m.m17984c().mo17988b(f2911e, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i10)), th);
        }
    }

    /* JADX INFO: renamed from: f */
    private static List m3473f(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> listM3474g = m3474g(context, jobScheduler);
        if (listM3474g == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : listM3474g) {
            if (str.equals(m3475h(jobInfo))) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    private static List m3474g(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            AbstractC3953m.m17984c().mo17988b(f2911e, "getAllPendingJobs() is not reliable on this device.", th);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    private static String m3475h(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return extras.getString("EXTRA_WORK_SPEC_ID");
            }
            return null;
        } catch (NullPointerException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m3476i(Context context, C0769i c0769i) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> listM3474g = m3474g(context, jobScheduler);
        List listMo6496a = c0769i.m3058s().mo17858J().mo6496a();
        boolean z10 = false;
        HashSet hashSet = new HashSet(listM3474g != null ? listM3474g.size() : 0);
        if (listM3474g != null && !listM3474g.isEmpty()) {
            for (JobInfo jobInfo : listM3474g) {
                String strM3475h = m3475h(jobInfo);
                if (TextUtils.isEmpty(strM3475h)) {
                    m3472d(jobScheduler, jobInfo.getId());
                } else {
                    hashSet.add(strM3475h);
                }
            }
        }
        Iterator it = listMo6496a.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains((String) it.next())) {
                AbstractC3953m.m17984c().mo17987a(f2911e, "Reconciling jobs", new Throwable[0]);
                z10 = true;
                break;
            }
        }
        if (!z10) {
            return z10;
        }
        WorkDatabase workDatabaseM3058s = c0769i.m3058s();
        workDatabaseM3058s.m37303e();
        try {
            InterfaceC1690q interfaceC1690qMo17861M = workDatabaseM3058s.mo17861M();
            Iterator it2 = listMo6496a.iterator();
            while (it2.hasNext()) {
                interfaceC1690qMo17861M.mo6516c((String) it2.next(), -1L);
            }
            workDatabaseM3058s.m37300B();
            return z10;
        } finally {
            workDatabaseM3058s.m37305i();
        }
    }

    @Override // p073G0.InterfaceC0765e
    /* JADX INFO: renamed from: a */
    public void mo3017a(C1689p... c1689pArr) {
        WorkDatabase workDatabaseM3058s = this.f2914c.m3058s();
        C1768f c1768f = new C1768f(workDatabaseM3058s);
        for (C1689p c1689p : c1689pArr) {
            workDatabaseM3058s.m37303e();
            try {
                C1689p c1689pMo6526m = workDatabaseM3058s.mo17861M().mo6526m(c1689p.f5519a);
                if (c1689pMo6526m == null) {
                    AbstractC3953m.m17984c().mo17991h(f2911e, "Skipping scheduling " + c1689p.f5519a + " because it's no longer in the DB", new Throwable[0]);
                    workDatabaseM3058s.m37300B();
                } else if (c1689pMo6526m.f5520b != EnumC3963w.ENQUEUED) {
                    AbstractC3953m.m17984c().mo17991h(f2911e, "Skipping scheduling " + c1689p.f5519a + " because it is no longer enqueued", new Throwable[0]);
                    workDatabaseM3058s.m37300B();
                } else {
                    C1680g c1680gMo6497b = workDatabaseM3058s.mo17858J().mo6497b(c1689p.f5519a);
                    int iM6997d = c1680gMo6497b != null ? c1680gMo6497b.f5497b : c1768f.m6997d(this.f2914c.m3054m().m17803i(), this.f2914c.m3054m().m17801g());
                    if (c1680gMo6497b == null) {
                        this.f2914c.m3058s().mo17858J().mo6498c(new C1680g(c1689p.f5519a, iM6997d));
                    }
                    m3477j(c1689p, iM6997d);
                    workDatabaseM3058s.m37300B();
                }
                workDatabaseM3058s.m37305i();
            } catch (Throwable th) {
                workDatabaseM3058s.m37305i();
                throw th;
            }
        }
    }

    @Override // p073G0.InterfaceC0765e
    /* JADX INFO: renamed from: c */
    public boolean mo3018c() {
        return true;
    }

    @Override // p073G0.InterfaceC0765e
    /* JADX INFO: renamed from: e */
    public void mo3019e(String str) {
        List listM3473f = m3473f(this.f2912a, this.f2913b, str);
        if (listM3473f == null || listM3473f.isEmpty()) {
            return;
        }
        Iterator it = listM3473f.iterator();
        while (it.hasNext()) {
            m3472d(this.f2913b, ((Integer) it.next()).intValue());
        }
        this.f2914c.m3058s().mo17858J().mo6499d(str);
    }

    /* JADX INFO: renamed from: j */
    public void m3477j(C1689p c1689p, int i10) {
        JobInfo jobInfoM3470a = this.f2915d.m3470a(c1689p, i10);
        AbstractC3953m abstractC3953mM17984c = AbstractC3953m.m17984c();
        String str = f2911e;
        abstractC3953mM17984c.mo17987a(str, String.format("Scheduling work ID %s Job ID %s", c1689p.f5519a, Integer.valueOf(i10)), new Throwable[0]);
        try {
            if (this.f2913b.schedule(jobInfoM3470a) == 0) {
                AbstractC3953m.m17984c().mo17991h(str, String.format("Unable to schedule work ID %s", c1689p.f5519a), new Throwable[0]);
                if (c1689p.f5535q && c1689p.f5536r == EnumC3957q.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    c1689p.f5535q = false;
                    AbstractC3953m.m17984c().mo17987a(str, String.format("Scheduling a non-expedited job (work ID %s)", c1689p.f5519a), new Throwable[0]);
                    m3477j(c1689p, i10);
                }
            }
        } catch (IllegalStateException e10) {
            List listM3474g = m3474g(this.f2912a, this.f2913b);
            String str2 = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(listM3474g != null ? listM3474g.size() : 0), Integer.valueOf(this.f2914c.m3058s().mo17861M().mo6520g().size()), Integer.valueOf(this.f2914c.m3054m().m17802h()));
            AbstractC3953m.m17984c().mo17988b(f2911e, str2, new Throwable[0]);
            throw new IllegalStateException(str2, e10);
        } catch (Throwable th) {
            AbstractC3953m.m17984c().mo17988b(f2911e, String.format("Unable to schedule %s", c1689p), th);
        }
    }

    public C0913c(Context context, C0769i c0769i, JobScheduler jobScheduler, C0912b c0912b) {
        this.f2912a = context;
        this.f2914c = c0769i;
        this.f2913b = jobScheduler;
        this.f2915d = c0912b;
    }
}
