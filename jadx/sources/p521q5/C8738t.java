package p521q5;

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
import p509p5.C8604i;

/* JADX INFO: renamed from: q5.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8738t {

    /* JADX INFO: renamed from: o */
    private static final Map f32716o = new HashMap();

    /* JADX INFO: renamed from: a */
    private final Context f32717a;

    /* JADX INFO: renamed from: b */
    private final C8727i f32718b;

    /* JADX INFO: renamed from: g */
    private boolean f32723g;

    /* JADX INFO: renamed from: h */
    private final Intent f32724h;

    /* JADX INFO: renamed from: l */
    private ServiceConnection f32728l;

    /* JADX INFO: renamed from: m */
    private IInterface f32729m;

    /* JADX INFO: renamed from: n */
    private final C8604i f32730n;

    /* JADX INFO: renamed from: d */
    private final List f32720d = new ArrayList();

    /* JADX INFO: renamed from: e */
    private final Set f32721e = new HashSet();

    /* JADX INFO: renamed from: f */
    private final Object f32722f = new Object();

    /* JADX INFO: renamed from: j */
    private final IBinder.DeathRecipient f32726j = new IBinder.DeathRecipient() { // from class: q5.l
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            C8738t.m37439h(this.f32708a);
        }
    };

    /* JADX INFO: renamed from: k */
    private final AtomicInteger f32727k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c */
    private final String f32719c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* JADX INFO: renamed from: i */
    private final WeakReference f32725i = new WeakReference(null);

    public C8738t(Context context, C8727i c8727i, String str, Intent intent, C8604i c8604i, InterfaceC8733o interfaceC8733o, byte[] bArr) {
        this.f32717a = context;
        this.f32718b = c8727i;
        this.f32724h = intent;
        this.f32730n = c8604i;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m37439h(C8738t c8738t) {
        c8738t.f32718b.m37430d("reportBinderDeath", new Object[0]);
        AbstractC3267b.m12643a(c8738t.f32725i.get());
        c8738t.f32718b.m37430d("%s : Binder has died.", c8738t.f32719c);
        Iterator it = c8738t.f32720d.iterator();
        while (it.hasNext()) {
            ((AbstractRunnableC8728j) it.next()).m37433c(c8738t.m37447s());
        }
        c8738t.f32720d.clear();
        c8738t.m37448t();
    }

    /* JADX INFO: renamed from: m */
    static /* bridge */ /* synthetic */ void m37444m(C8738t c8738t, AbstractRunnableC8728j abstractRunnableC8728j) {
        if (c8738t.f32729m != null || c8738t.f32723g) {
            if (!c8738t.f32723g) {
                abstractRunnableC8728j.run();
                return;
            } else {
                c8738t.f32718b.m37430d("Waiting to bind to the service.", new Object[0]);
                c8738t.f32720d.add(abstractRunnableC8728j);
                return;
            }
        }
        c8738t.f32718b.m37430d("Initiate binding to the service.", new Object[0]);
        c8738t.f32720d.add(abstractRunnableC8728j);
        ServiceConnectionC8737s serviceConnectionC8737s = new ServiceConnectionC8737s(c8738t, null);
        c8738t.f32728l = serviceConnectionC8737s;
        c8738t.f32723g = true;
        if (c8738t.f32717a.bindService(c8738t.f32724h, serviceConnectionC8737s, 1)) {
            return;
        }
        c8738t.f32718b.m37430d("Failed to bind to the service.", new Object[0]);
        c8738t.f32723g = false;
        Iterator it = c8738t.f32720d.iterator();
        while (it.hasNext()) {
            ((AbstractRunnableC8728j) it.next()).m37433c(new C8739u());
        }
        c8738t.f32720d.clear();
    }

    /* JADX INFO: renamed from: n */
    static /* bridge */ /* synthetic */ void m37445n(C8738t c8738t) {
        c8738t.f32718b.m37430d("linkToDeath", new Object[0]);
        try {
            c8738t.f32729m.asBinder().linkToDeath(c8738t.f32726j, 0);
        } catch (RemoteException e10) {
            c8738t.f32718b.m37429c(e10, "linkToDeath failed", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: o */
    static /* bridge */ /* synthetic */ void m37446o(C8738t c8738t) {
        c8738t.f32718b.m37430d("unlinkToDeath", new Object[0]);
        c8738t.f32729m.asBinder().unlinkToDeath(c8738t.f32726j, 0);
    }

    /* JADX INFO: renamed from: s */
    private final RemoteException m37447s() {
        return new RemoteException(String.valueOf(this.f32719c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public final void m37448t() {
        synchronized (this.f32722f) {
            try {
                Iterator it = this.f32721e.iterator();
                while (it.hasNext()) {
                    ((TaskCompletionSource) it.next()).trySetException(m37447s());
                }
                this.f32721e.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final Handler m37449c() {
        Handler handler;
        Map map = f32716o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f32719c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f32719c, 10);
                    handlerThread.start();
                    map.put(this.f32719c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f32719c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    /* JADX INFO: renamed from: e */
    public final IInterface m37450e() {
        return this.f32729m;
    }

    /* JADX INFO: renamed from: p */
    public final void m37451p(AbstractRunnableC8728j abstractRunnableC8728j, final TaskCompletionSource taskCompletionSource) {
        synchronized (this.f32722f) {
            this.f32721e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: q5.k
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    this.f32706a.m37452q(taskCompletionSource, task);
                }
            });
        }
        synchronized (this.f32722f) {
            try {
                if (this.f32727k.getAndIncrement() > 0) {
                    this.f32718b.m37427a("Already connected to the service.", new Object[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        m37449c().post(new C8731m(this, abstractRunnableC8728j.m37432b(), abstractRunnableC8728j));
    }

    /* JADX INFO: renamed from: q */
    final /* synthetic */ void m37452q(TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (this.f32722f) {
            this.f32721e.remove(taskCompletionSource);
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m37453r(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f32722f) {
            this.f32721e.remove(taskCompletionSource);
        }
        synchronized (this.f32722f) {
            try {
                if (this.f32727k.get() > 0 && this.f32727k.decrementAndGet() > 0) {
                    this.f32718b.m37430d("Leaving the connection open for other ongoing calls.", new Object[0]);
                } else {
                    m37449c().post(new C8732n(this));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
