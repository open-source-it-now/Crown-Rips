package com.google.android.play.integrity.internal;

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

/* JADX INFO: renamed from: com.google.android.play.integrity.internal.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5406f {

    /* JADX INFO: renamed from: o */
    private static final Map f21597o = new HashMap();

    /* JADX INFO: renamed from: a */
    private final Context f21598a;

    /* JADX INFO: renamed from: b */
    private final C5393W f21599b;

    /* JADX INFO: renamed from: c */
    private final String f21600c;

    /* JADX INFO: renamed from: g */
    private boolean f21604g;

    /* JADX INFO: renamed from: h */
    private final Intent f21605h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC5404d0 f21606i;

    /* JADX INFO: renamed from: m */
    private ServiceConnection f21610m;

    /* JADX INFO: renamed from: n */
    private IInterface f21611n;

    /* JADX INFO: renamed from: d */
    private final List f21601d = new ArrayList();

    /* JADX INFO: renamed from: e */
    private final Set f21602e = new HashSet();

    /* JADX INFO: renamed from: f */
    private final Object f21603f = new Object();

    /* JADX INFO: renamed from: k */
    private final IBinder.DeathRecipient f21608k = new IBinder.DeathRecipient() { // from class: com.google.android.play.integrity.internal.Y
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            C5406f.m23850k(this.f21584a);
        }
    };

    /* JADX INFO: renamed from: l */
    private final AtomicInteger f21609l = new AtomicInteger(0);

    /* JADX INFO: renamed from: j */
    private final WeakReference f21607j = new WeakReference(null);

    public C5406f(Context context, C5393W c5393w, String str, Intent intent, InterfaceC5404d0 interfaceC5404d0, InterfaceC5402c0 interfaceC5402c0) {
        this.f21598a = context;
        this.f21599b = c5393w;
        this.f21600c = str;
        this.f21605h = intent;
        this.f21606i = interfaceC5404d0;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m23850k(C5406f c5406f) {
        c5406f.f21599b.m23837d("reportBinderDeath", new Object[0]);
        AbstractC3267b.m12643a(c5406f.f21607j.get());
        c5406f.f21599b.m23837d("%s : Binder has died.", c5406f.f21600c);
        Iterator it = c5406f.f21601d.iterator();
        while (it.hasNext()) {
            ((AbstractRunnableC5394X) it.next()).mo23762a(c5406f.m23859w());
        }
        c5406f.f21601d.clear();
        synchronized (c5406f.f21603f) {
            c5406f.m23860x();
        }
    }

    /* JADX INFO: renamed from: o */
    static /* bridge */ /* synthetic */ void m23854o(final C5406f c5406f, final TaskCompletionSource taskCompletionSource) {
        c5406f.f21602e.add(taskCompletionSource);
        taskCompletionSource.getTask().addOnCompleteListener(new OnCompleteListener() { // from class: com.google.android.play.integrity.internal.Z
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f21585a.m23864u(taskCompletionSource, task);
            }
        });
    }

    /* JADX INFO: renamed from: q */
    static /* bridge */ /* synthetic */ void m23856q(C5406f c5406f, AbstractRunnableC5394X abstractRunnableC5394X) {
        if (c5406f.f21611n != null || c5406f.f21604g) {
            if (!c5406f.f21604g) {
                abstractRunnableC5394X.run();
                return;
            } else {
                c5406f.f21599b.m23837d("Waiting to bind to the service.", new Object[0]);
                c5406f.f21601d.add(abstractRunnableC5394X);
                return;
            }
        }
        c5406f.f21599b.m23837d("Initiate binding to the service.", new Object[0]);
        c5406f.f21601d.add(abstractRunnableC5394X);
        ServiceConnectionC5405e serviceConnectionC5405e = new ServiceConnectionC5405e(c5406f, null);
        c5406f.f21610m = serviceConnectionC5405e;
        c5406f.f21604g = true;
        if (c5406f.f21598a.bindService(c5406f.f21605h, serviceConnectionC5405e, 1)) {
            return;
        }
        c5406f.f21599b.m23837d("Failed to bind to the service.", new Object[0]);
        c5406f.f21604g = false;
        Iterator it = c5406f.f21601d.iterator();
        while (it.hasNext()) {
            ((AbstractRunnableC5394X) it.next()).mo23762a(new C5407g());
        }
        c5406f.f21601d.clear();
    }

    /* JADX INFO: renamed from: r */
    static /* bridge */ /* synthetic */ void m23857r(C5406f c5406f) {
        c5406f.f21599b.m23837d("linkToDeath", new Object[0]);
        try {
            c5406f.f21611n.asBinder().linkToDeath(c5406f.f21608k, 0);
        } catch (RemoteException e10) {
            c5406f.f21599b.m23836c(e10, "linkToDeath failed", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: s */
    static /* bridge */ /* synthetic */ void m23858s(C5406f c5406f) {
        c5406f.f21599b.m23837d("unlinkToDeath", new Object[0]);
        c5406f.f21611n.asBinder().unlinkToDeath(c5406f.f21608k, 0);
    }

    /* JADX INFO: renamed from: w */
    private final RemoteException m23859w() {
        return new RemoteException(String.valueOf(this.f21600c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public final void m23860x() {
        Iterator it = this.f21602e.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(m23859w());
        }
        this.f21602e.clear();
    }

    /* JADX INFO: renamed from: c */
    public final Handler m23861c() {
        Handler handler;
        Map map = f21597o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f21600c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f21600c, 10);
                    handlerThread.start();
                    map.put(this.f21600c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f21600c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    /* JADX INFO: renamed from: e */
    public final IInterface m23862e() {
        return this.f21611n;
    }

    /* JADX INFO: renamed from: t */
    public final void m23863t(AbstractRunnableC5394X abstractRunnableC5394X, TaskCompletionSource taskCompletionSource) {
        m23861c().post(new C5398a0(this, abstractRunnableC5394X.m23839c(), taskCompletionSource, abstractRunnableC5394X));
    }

    /* JADX INFO: renamed from: u */
    final /* synthetic */ void m23864u(TaskCompletionSource taskCompletionSource, Task task) {
        synchronized (this.f21603f) {
            this.f21602e.remove(taskCompletionSource);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m23865v(TaskCompletionSource taskCompletionSource) {
        synchronized (this.f21603f) {
            this.f21602e.remove(taskCompletionSource);
        }
        m23861c().post(new C5400b0(this));
    }
}
