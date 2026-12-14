package p169O0;

import android.content.Context;
import androidx.work.AbstractC3953m;
import androidx.work.C3929h;
import androidx.work.InterfaceC3930i;
import androidx.work.ListenableWorker;
import androidx.work.impl.utils.futures.C3947c;
import com.google.common.util.concurrent.ListenableFuture;
import p096I.C0896a;
import p157N0.C1689p;
import p181P0.InterfaceC1894a;

/* JADX INFO: renamed from: O0.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC1776n implements Runnable {

    /* JADX INFO: renamed from: i */
    static final String f5855i = AbstractC3953m.m17986f("WorkForegroundRunnable");

    /* JADX INFO: renamed from: a */
    final C3947c f5856a = C3947c.m17973s();

    /* JADX INFO: renamed from: b */
    final Context f5857b;

    /* JADX INFO: renamed from: c */
    final C1689p f5858c;

    /* JADX INFO: renamed from: d */
    final ListenableWorker f5859d;

    /* JADX INFO: renamed from: e */
    final InterfaceC3930i f5860e;

    /* JADX INFO: renamed from: f */
    final InterfaceC1894a f5861f;

    /* JADX INFO: renamed from: O0.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C3947c f5862a;

        a(C3947c c3947c) {
            this.f5862a = c3947c;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5862a.mo17965q(RunnableC1776n.this.f5859d.getForegroundInfoAsync());
        }
    }

    /* JADX INFO: renamed from: O0.n$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C3947c f5864a;

        b(C3947c c3947c) {
            this.f5864a = c3947c;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C3929h c3929h = (C3929h) this.f5864a.get();
                if (c3929h == null) {
                    throw new IllegalStateException(String.format("Worker was marked important (%s) but did not provide ForegroundInfo", RunnableC1776n.this.f5858c.f5521c));
                }
                AbstractC3953m.m17984c().mo17987a(RunnableC1776n.f5855i, String.format("Updating notification for %s", RunnableC1776n.this.f5858c.f5521c), new Throwable[0]);
                RunnableC1776n.this.f5859d.setRunInForeground(true);
                RunnableC1776n runnableC1776n = RunnableC1776n.this;
                runnableC1776n.f5856a.mo17965q(runnableC1776n.f5860e.mo7009a(runnableC1776n.f5857b, runnableC1776n.f5859d.getId(), c3929h));
            } catch (Throwable th) {
                RunnableC1776n.this.f5856a.mo17964p(th);
            }
        }
    }

    public RunnableC1776n(Context context, C1689p c1689p, ListenableWorker listenableWorker, InterfaceC3930i interfaceC3930i, InterfaceC1894a interfaceC1894a) {
        this.f5857b = context;
        this.f5858c = c1689p;
        this.f5859d = listenableWorker;
        this.f5860e = interfaceC3930i;
        this.f5861f = interfaceC1894a;
    }

    /* JADX INFO: renamed from: a */
    public ListenableFuture m7008a() {
        return this.f5856a;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!this.f5858c.f5535q || C0896a.m3434c()) {
            this.f5856a.mo17963o(null);
            return;
        }
        C3947c c3947cM17973s = C3947c.m17973s();
        this.f5861f.mo7359a().execute(new a(c3947cM17973s));
        c3947cM17973s.addListener(new b(c3947cM17973s), this.f5861f.mo7359a());
    }
}
