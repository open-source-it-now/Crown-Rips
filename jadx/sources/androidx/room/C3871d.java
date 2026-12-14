package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.C3871d;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.room.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3871d {

    /* JADX INFO: renamed from: a */
    private final String f15618a;

    /* JADX INFO: renamed from: b */
    private final C3870c f15619b;

    /* JADX INFO: renamed from: c */
    private final Executor f15620c;

    /* JADX INFO: renamed from: d */
    private final Context f15621d;

    /* JADX INFO: renamed from: e */
    private int f15622e;

    /* JADX INFO: renamed from: f */
    public C3870c.c f15623f;

    /* JADX INFO: renamed from: g */
    private InterfaceC3869b f15624g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC3868a f15625h;

    /* JADX INFO: renamed from: i */
    private final AtomicBoolean f15626i;

    /* JADX INFO: renamed from: j */
    private final ServiceConnection f15627j;

    /* JADX INFO: renamed from: k */
    private final Runnable f15628k;

    /* JADX INFO: renamed from: l */
    private final Runnable f15629l;

    /* JADX INFO: renamed from: androidx.room.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends C3870c.c {
        a(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.C3870c.c
        /* JADX INFO: renamed from: b */
        public boolean mo17423b() {
            return true;
        }

        @Override // androidx.room.C3870c.c
        /* JADX INFO: renamed from: c */
        public void mo17424c(Set tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            if (C3871d.this.m17440j().get()) {
                return;
            }
            try {
                InterfaceC3869b interfaceC3869bM17438h = C3871d.this.m17438h();
                if (interfaceC3869bM17438h != null) {
                    interfaceC3869bM17438h.mo17389t(C3871d.this.m17433c(), (String[]) tables.toArray(new String[0]));
                }
            } catch (RemoteException e10) {
                Log.w("ROOM", "Cannot broadcast invalidation", e10);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.room.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends InterfaceC3868a.a {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: A */
        public static final void m17443A(C3871d this$0, String[] tables) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(tables, "$tables");
            this$0.m17435e().m17409k((String[]) Arrays.copyOf(tables, tables.length));
        }

        @Override // androidx.room.InterfaceC3868a
        /* JADX INFO: renamed from: c */
        public void mo17392c(final String[] tables) {
            Intrinsics.checkNotNullParameter(tables, "tables");
            Executor executorM17434d = C3871d.this.m17434d();
            final C3871d c3871d = C3871d.this;
            executorM17434d.execute(new Runnable() { // from class: q0.o
                @Override // java.lang.Runnable
                public final void run() {
                    C3871d.b.m17443A(c3871d, tables);
                }
            });
        }
    }

    /* JADX INFO: renamed from: androidx.room.d$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements ServiceConnection {
        c() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(service, "service");
            C3871d.this.m17442m(InterfaceC3869b.a.m17394y(service));
            C3871d.this.m17434d().execute(C3871d.this.m17439i());
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            Intrinsics.checkNotNullParameter(name, "name");
            C3871d.this.m17434d().execute(C3871d.this.m17437g());
            C3871d.this.m17442m(null);
        }
    }

    public C3871d(Context context, String name, Intent serviceIntent, C3870c invalidationTracker, Executor executor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(serviceIntent, "serviceIntent");
        Intrinsics.checkNotNullParameter(invalidationTracker, "invalidationTracker");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.f15618a = name;
        this.f15619b = invalidationTracker;
        this.f15620c = executor;
        Context applicationContext = context.getApplicationContext();
        this.f15621d = applicationContext;
        this.f15625h = new b();
        this.f15626i = new AtomicBoolean(false);
        c cVar = new c();
        this.f15627j = cVar;
        this.f15628k = new Runnable() { // from class: q0.m
            @Override // java.lang.Runnable
            public final void run() {
                C3871d.m17432n(this.f32579a);
            }
        };
        this.f15629l = new Runnable() { // from class: q0.n
            @Override // java.lang.Runnable
            public final void run() {
                C3871d.m17431k(this.f32580a);
            }
        };
        m17441l(new a((String[]) invalidationTracker.m17407i().keySet().toArray(new String[0])));
        applicationContext.bindService(serviceIntent, cVar, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m17431k(C3871d this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.f15619b.m17411n(this$0.m17436f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final void m17432n(C3871d this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            InterfaceC3869b interfaceC3869b = this$0.f15624g;
            if (interfaceC3869b != null) {
                this$0.f15622e = interfaceC3869b.mo17388e(this$0.f15625h, this$0.f15618a);
                this$0.f15619b.m17401c(this$0.m17436f());
            }
        } catch (RemoteException e10) {
            Log.w("ROOM", "Cannot register multi-instance invalidation callback", e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m17433c() {
        return this.f15622e;
    }

    /* JADX INFO: renamed from: d */
    public final Executor m17434d() {
        return this.f15620c;
    }

    /* JADX INFO: renamed from: e */
    public final C3870c m17435e() {
        return this.f15619b;
    }

    /* JADX INFO: renamed from: f */
    public final C3870c.c m17436f() {
        C3870c.c cVar = this.f15623f;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.m34635t("observer");
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final Runnable m17437g() {
        return this.f15629l;
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC3869b m17438h() {
        return this.f15624g;
    }

    /* JADX INFO: renamed from: i */
    public final Runnable m17439i() {
        return this.f15628k;
    }

    /* JADX INFO: renamed from: j */
    public final AtomicBoolean m17440j() {
        return this.f15626i;
    }

    /* JADX INFO: renamed from: l */
    public final void m17441l(C3870c.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.f15623f = cVar;
    }

    /* JADX INFO: renamed from: m */
    public final void m17442m(InterfaceC3869b interfaceC3869b) {
        this.f15624g = interfaceC3869b;
    }
}
