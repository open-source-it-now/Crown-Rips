package p169O0;

import android.content.Context;
import androidx.work.AbstractC3953m;
import androidx.work.C3926e;
import androidx.work.EnumC3963w;
import androidx.work.InterfaceC3959s;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.futures.C3947c;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;
import p157N0.C1686m;
import p157N0.C1689p;
import p181P0.InterfaceC1894a;

/* JADX INFO: renamed from: O0.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1778p implements InterfaceC3959s {

    /* JADX INFO: renamed from: c */
    static final String f5875c = AbstractC3953m.m17986f("WorkProgressUpdater");

    /* JADX INFO: renamed from: a */
    final WorkDatabase f5876a;

    /* JADX INFO: renamed from: b */
    final InterfaceC1894a f5877b;

    /* JADX INFO: renamed from: O0.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ UUID f5878a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C3926e f5879b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C3947c f5880c;

        a(UUID uuid, C3926e c3926e, C3947c c3947c) {
            this.f5878a = uuid;
            this.f5879b = c3926e;
            this.f5880c = c3947c;
        }

        @Override // java.lang.Runnable
        public void run() {
            String string = this.f5878a.toString();
            AbstractC3953m abstractC3953mM17984c = AbstractC3953m.m17984c();
            String str = C1778p.f5875c;
            abstractC3953mM17984c.mo17987a(str, String.format("Updating progress for %s (%s)", this.f5878a, this.f5879b), new Throwable[0]);
            C1778p.this.f5876a.m37303e();
            try {
                C1689p c1689pMo6526m = C1778p.this.f5876a.mo17861M().mo6526m(string);
                if (c1689pMo6526m == null) {
                    throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                }
                if (c1689pMo6526m.f5520b == EnumC3963w.RUNNING) {
                    C1778p.this.f5876a.mo17860L().mo6505b(new C1686m(string, this.f5879b));
                } else {
                    AbstractC3953m.m17984c().mo17991h(str, String.format("Ignoring setProgressAsync(...). WorkSpec (%s) is not in a RUNNING state.", string), new Throwable[0]);
                }
                this.f5880c.mo17963o(null);
                C1778p.this.f5876a.m37300B();
            } catch (Throwable th) {
                try {
                    AbstractC3953m.m17984c().mo17988b(C1778p.f5875c, "Error updating Worker progress", th);
                    this.f5880c.mo17964p(th);
                } finally {
                    C1778p.this.f5876a.m37305i();
                }
            }
        }
    }

    public C1778p(WorkDatabase workDatabase, InterfaceC1894a interfaceC1894a) {
        this.f5876a = workDatabase;
        this.f5877b = interfaceC1894a;
    }

    @Override // androidx.work.InterfaceC3959s
    /* JADX INFO: renamed from: a */
    public ListenableFuture mo7010a(Context context, UUID uuid, C3926e c3926e) {
        C3947c c3947cM17973s = C3947c.m17973s();
        this.f5877b.mo7360b(new a(uuid, c3926e, c3947cM17973s));
        return c3947cM17973s;
    }
}
