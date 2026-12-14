package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.work.AbstractC3953m;
import androidx.work.C3929h;
import androidx.work.impl.WorkDatabase;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import p073G0.C0769i;
import p073G0.InterfaceC0762b;
import p109J0.C1025d;
import p109J0.InterfaceC1024c;
import p157N0.C1689p;
import p181P0.InterfaceC1894a;

/* JADX INFO: renamed from: androidx.work.impl.foreground.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3944a implements InterfaceC1024c, InterfaceC0762b {

    /* JADX INFO: renamed from: q */
    static final String f16174q = AbstractC3953m.m17986f("SystemFgDispatcher");

    /* JADX INFO: renamed from: a */
    private Context f16175a;

    /* JADX INFO: renamed from: b */
    private C0769i f16176b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1894a f16177c;

    /* JADX INFO: renamed from: d */
    final Object f16178d = new Object();

    /* JADX INFO: renamed from: e */
    String f16179e;

    /* JADX INFO: renamed from: f */
    final Map f16180f;

    /* JADX INFO: renamed from: i */
    final Map f16181i;

    /* JADX INFO: renamed from: n */
    final Set f16182n;

    /* JADX INFO: renamed from: o */
    final C1025d f16183o;

    /* JADX INFO: renamed from: p */
    private b f16184p;

    /* JADX INFO: renamed from: androidx.work.impl.foreground.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ WorkDatabase f16185a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f16186b;

        a(WorkDatabase workDatabase, String str) {
            this.f16185a = workDatabase;
            this.f16186b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C1689p c1689pMo6526m = this.f16185a.mo17861M().mo6526m(this.f16186b);
            if (c1689pMo6526m == null || !c1689pMo6526m.m6509b()) {
                return;
            }
            synchronized (C3944a.this.f16178d) {
                C3944a.this.f16181i.put(this.f16186b, c1689pMo6526m);
                C3944a.this.f16182n.add(c1689pMo6526m);
                C3944a c3944a = C3944a.this;
                c3944a.f16183o.m3937d(c3944a.f16182n);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.foreground.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface b {
        /* JADX INFO: renamed from: b */
        void mo17926b(int i10, int i11, Notification notification);

        /* JADX INFO: renamed from: c */
        void mo17927c(int i10, Notification notification);

        /* JADX INFO: renamed from: d */
        void mo17928d(int i10);

        void stop();
    }

    C3944a(Context context) {
        this.f16175a = context;
        C0769i c0769iM3042o = C0769i.m3042o(context);
        this.f16176b = c0769iM3042o;
        InterfaceC1894a interfaceC1894aM3059t = c0769iM3042o.m3059t();
        this.f16177c = interfaceC1894aM3059t;
        this.f16179e = null;
        this.f16180f = new LinkedHashMap();
        this.f16182n = new HashSet();
        this.f16181i = new HashMap();
        this.f16183o = new C1025d(this.f16175a, interfaceC1894aM3059t, this);
        this.f16176b.m3056q().m3007c(this);
    }

    /* JADX INFO: renamed from: a */
    public static Intent m17929a(Context context, String str, C3929h c3929h) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", c3929h.m17851c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c3929h.m17849a());
        intent.putExtra("KEY_NOTIFICATION", c3929h.m17850b());
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    /* JADX INFO: renamed from: c */
    public static Intent m17930c(Context context, String str, C3929h c3929h) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NOTIFICATION_ID", c3929h.m17851c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c3929h.m17849a());
        intent.putExtra("KEY_NOTIFICATION", c3929h.m17850b());
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    /* JADX INFO: renamed from: e */
    public static Intent m17931e(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    /* JADX INFO: renamed from: g */
    private void m17932g(Intent intent) {
        AbstractC3953m.m17984c().mo17989d(f16174q, String.format("Stopping foreground work for %s", intent), new Throwable[0]);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f16176b.m3050i(UUID.fromString(stringExtra));
    }

    /* JADX INFO: renamed from: h */
    private void m17933h(Intent intent) {
        int iM17849a = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        AbstractC3953m.m17984c().mo17987a(f16174q, String.format("Notifying with (id: %s, workSpecId: %s, notificationType: %s)", Integer.valueOf(intExtra), stringExtra, Integer.valueOf(intExtra2)), new Throwable[0]);
        if (notification == null || this.f16184p == null) {
            return;
        }
        this.f16180f.put(stringExtra, new C3929h(intExtra, notification, intExtra2));
        if (TextUtils.isEmpty(this.f16179e)) {
            this.f16179e = stringExtra;
            this.f16184p.mo17926b(intExtra, intExtra2, notification);
            return;
        }
        this.f16184p.mo17927c(intExtra, notification);
        if (intExtra2 != 0) {
            Iterator it = this.f16180f.entrySet().iterator();
            while (it.hasNext()) {
                iM17849a |= ((C3929h) ((Map.Entry) it.next()).getValue()).m17849a();
            }
            C3929h c3929h = (C3929h) this.f16180f.get(this.f16179e);
            if (c3929h != null) {
                this.f16184p.mo17926b(c3929h.m17851c(), iM17849a, c3929h.m17850b());
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private void m17934i(Intent intent) {
        AbstractC3953m.m17984c().mo17989d(f16174q, String.format("Started foreground service %s", intent), new Throwable[0]);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        this.f16177c.mo7360b(new a(this.f16176b.m3058s(), stringExtra));
    }

    @Override // p109J0.InterfaceC1024c
    /* JADX INFO: renamed from: b */
    public void mo3297b(List list) {
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            AbstractC3953m.m17984c().mo17987a(f16174q, String.format("Constraints unmet for WorkSpec %s", str), new Throwable[0]);
            this.f16176b.m3044A(str);
        }
    }

    @Override // p073G0.InterfaceC0762b
    /* JADX INFO: renamed from: d */
    public void mo3001d(String str, boolean z10) {
        Map.Entry entry;
        synchronized (this.f16178d) {
            try {
                C1689p c1689p = (C1689p) this.f16181i.remove(str);
                if (c1689p != null ? this.f16182n.remove(c1689p) : false) {
                    this.f16183o.m3937d(this.f16182n);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C3929h c3929h = (C3929h) this.f16180f.remove(str);
        if (str.equals(this.f16179e) && this.f16180f.size() > 0) {
            Iterator it = this.f16180f.entrySet().iterator();
            Object next = it.next();
            while (true) {
                entry = (Map.Entry) next;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            }
            this.f16179e = (String) entry.getKey();
            if (this.f16184p != null) {
                C3929h c3929h2 = (C3929h) entry.getValue();
                this.f16184p.mo17926b(c3929h2.m17851c(), c3929h2.m17849a(), c3929h2.m17850b());
                this.f16184p.mo17928d(c3929h2.m17851c());
            }
        }
        b bVar = this.f16184p;
        if (c3929h == null || bVar == null) {
            return;
        }
        AbstractC3953m.m17984c().mo17987a(f16174q, String.format("Removing Notification (id: %s, workSpecId: %s ,notificationType: %s)", Integer.valueOf(c3929h.m17851c()), str, Integer.valueOf(c3929h.m17849a())), new Throwable[0]);
        bVar.mo17928d(c3929h.m17851c());
    }

    /* JADX INFO: renamed from: j */
    void m17935j(Intent intent) {
        AbstractC3953m.m17984c().mo17989d(f16174q, "Stopping foreground service", new Throwable[0]);
        b bVar = this.f16184p;
        if (bVar != null) {
            bVar.stop();
        }
    }

    /* JADX INFO: renamed from: k */
    void m17936k() {
        this.f16184p = null;
        synchronized (this.f16178d) {
            this.f16183o.m3938e();
        }
        this.f16176b.m3056q().m3011i(this);
    }

    /* JADX INFO: renamed from: l */
    void m17937l(Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            m17934i(intent);
            m17933h(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            m17933h(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            m17932g(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            m17935j(intent);
        }
    }

    /* JADX INFO: renamed from: m */
    void m17938m(b bVar) {
        if (this.f16184p != null) {
            AbstractC3953m.m17984c().mo17988b(f16174q, "A callback already exists.", new Throwable[0]);
        } else {
            this.f16184p = bVar;
        }
    }

    @Override // p109J0.InterfaceC1024c
    /* JADX INFO: renamed from: f */
    public void mo3298f(List list) {
    }
}
