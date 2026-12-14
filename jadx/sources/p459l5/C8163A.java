package p459l5;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.support.v4.media.session.AbstractC3267b;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import p445k5.C7889q;

/* JADX INFO: renamed from: l5.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8163A {

    /* JADX INFO: renamed from: o */
    private static final Map f31062o = new HashMap();

    /* JADX INFO: renamed from: a */
    private final Context f31063a;

    /* JADX INFO: renamed from: b */
    private final C8181p f31064b;

    /* JADX INFO: renamed from: g */
    private boolean f31069g;

    /* JADX INFO: renamed from: h */
    private final Intent f31070h;

    /* JADX INFO: renamed from: l */
    private ServiceConnection f31074l;

    /* JADX INFO: renamed from: m */
    private IInterface f31075m;

    /* JADX INFO: renamed from: n */
    private final C7889q f31076n;

    /* JADX INFO: renamed from: d */
    private final List f31066d = new ArrayList();

    /* JADX INFO: renamed from: e */
    private final Set f31067e = new HashSet();

    /* JADX INFO: renamed from: f */
    private final Object f31068f = new Object();

    /* JADX INFO: renamed from: j */
    private final IBinder.DeathRecipient f31072j = new IBinder.DeathRecipient() { // from class: l5.s
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            C8163A.m35179j(this.f31097a);
        }
    };

    /* JADX INFO: renamed from: k */
    private final AtomicInteger f31073k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c */
    private final String f31065c = "AppUpdateService";

    /* JADX INFO: renamed from: i */
    private final WeakReference f31071i = new WeakReference(null);

    public C8163A(Context context, C8181p c8181p, String str, Intent intent, C7889q c7889q, InterfaceC8187v interfaceC8187v) {
        this.f31063a = context;
        this.f31064b = c8181p;
        this.f31070h = intent;
        this.f31076n = c7889q;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m35179j(C8163A c8163a) {
        c8163a.f31064b.m35212c("reportBinderDeath", new Object[0]);
        AbstractC3267b.m12643a(c8163a.f31071i.get());
        c8163a.f31064b.m35212c("%s : Binder has died.", c8163a.f31065c);
        Iterator it = c8163a.f31066d.iterator();
        while (it.hasNext()) {
            ((AbstractRunnableC8182q) it.next()).m35215c(c8163a.m35188v());
        }
        c8163a.f31066d.clear();
        synchronized (c8163a.f31068f) {
            c8163a.m35189w();
        }
    }

    /* JADX INFO: renamed from: n */
    static /* bridge */ /* synthetic */ void m35183n(final C8163A c8163a, final TaskCompletionSource taskCompletionSource) {
        c8163a.f31067e.add(taskCompletionSource);
        taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: l5.r
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f31095a.m35193t(taskCompletionSource, task);
            }
        });
    }

    /* JADX INFO: renamed from: p */
    static /* bridge */ /* synthetic */ void m35185p(C8163A c8163a, AbstractRunnableC8182q abstractRunnableC8182q) {
        if (c8163a.f31075m != null || c8163a.f31069g) {
            if (!c8163a.f31069g) {
                abstractRunnableC8182q.run();
                return;
            } else {
                c8163a.f31064b.m35212c("Waiting to bind to the service.", new Object[0]);
                c8163a.f31066d.add(abstractRunnableC8182q);
                return;
            }
        }
        c8163a.f31064b.m35212c("Initiate binding to the service.", new Object[0]);
        c8163a.f31066d.add(abstractRunnableC8182q);
        ServiceConnectionC8191z serviceConnectionC8191z = new ServiceConnectionC8191z(c8163a, null);
        c8163a.f31074l = serviceConnectionC8191z;
        c8163a.f31069g = true;
        if (c8163a.f31063a.bindService(c8163a.f31070h, serviceConnectionC8191z, 1)) {
            return;
        }
        c8163a.f31064b.m35212c("Failed to bind to the service.", new Object[0]);
        c8163a.f31069g = false;
        Iterator it = c8163a.f31066d.iterator();
        while (it.hasNext()) {
            ((AbstractRunnableC8182q) it.next()).m35215c(new C8164B());
        }
        c8163a.f31066d.clear();
    }

    /* JADX INFO: renamed from: q */
    static /* bridge */ /* synthetic */ void m35186q(C8163A c8163a) {
        c8163a.f31064b.m35212c("linkToDeath", new Object[0]);
        try {
            c8163a.f31075m.asBinder().linkToDeath(c8163a.f31072j, 0);
        } catch (RemoteException e10) {
            c8163a.f31064b.m35211b(e10, "linkToDeath failed", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: r */
    static /* bridge */ /* synthetic */ void m35187r(C8163A c8163a) {
        c8163a.f31064b.m35212c("unlinkToDeath", new Object[0]);
        c8163a.f31075m.asBinder().unlinkToDeath(c8163a.f31072j, 0);
    }

    /* JADX INFO: renamed from: v */
    private final RemoteException m35188v() {
        return new RemoteException(String.valueOf(this.f31065c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public final void m35189w() {
        Iterator it = this.f31067e.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(m35188v());
        }
        this.f31067e.clear();
    }

    /* JADX INFO: renamed from: c */
    public final Handler m35190c() {
        Handler handler;
        Map map = f31062o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f31065c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f31065c, 10);
                    handlerThread.start();
                    map.put(this.f31065c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f31065c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    /* JADX INFO: renamed from: e */
    public final IInterface m35191e() {
        return this.f31075m;
    }

    /* JADX INFO: renamed from: s */
    public final void m35192s(AbstractRunnableC8182q abstractRunnableC8182q, TaskCompletionSource taskCompletionSource) {
        m35190c().post(new C8185t(this, abstractRunnableC8182q.m35214b(), taskCompletionSource, abstractRunnableC8182q));
    }

    /* JADX INFO: renamed from: t */
    final /* synthetic */ void m35193t(TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (this.f31068f) {
            this.f31067e.remove(taskCompletionSource);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m35194u(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f31068f) {
            this.f31067e.remove(taskCompletionSource);
        }
        m35190c().post(new C8186u(this));
    }
}
