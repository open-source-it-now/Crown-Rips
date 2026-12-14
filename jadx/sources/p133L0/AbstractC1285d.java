package p133L0;

import android.content.Context;
import androidx.work.AbstractC3953m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p109J0.InterfaceC1022a;
import p181P0.InterfaceC1894a;

/* JADX INFO: renamed from: L0.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1285d {

    /* JADX INFO: renamed from: f */
    private static final String f4255f = AbstractC3953m.m17986f("ConstraintTracker");

    /* JADX INFO: renamed from: a */
    protected final InterfaceC1894a f4256a;

    /* JADX INFO: renamed from: b */
    protected final Context f4257b;

    /* JADX INFO: renamed from: c */
    private final Object f4258c = new Object();

    /* JADX INFO: renamed from: d */
    private final Set f4259d = new LinkedHashSet();

    /* JADX INFO: renamed from: e */
    Object f4260e;

    /* JADX INFO: renamed from: L0.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ List f4261a;

        a(List list) {
            this.f4261a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f4261a.iterator();
            while (it.hasNext()) {
                ((InterfaceC1022a) it.next()).mo3929a(AbstractC1285d.this.f4260e);
            }
        }
    }

    AbstractC1285d(Context context, InterfaceC1894a interfaceC1894a) {
        this.f4257b = context.getApplicationContext();
        this.f4256a = interfaceC1894a;
    }

    /* JADX INFO: renamed from: a */
    public void m4831a(InterfaceC1022a interfaceC1022a) {
        synchronized (this.f4258c) {
            try {
                if (this.f4259d.add(interfaceC1022a)) {
                    if (this.f4259d.size() == 1) {
                        this.f4260e = mo4824b();
                        AbstractC3953m.m17984c().mo17987a(f4255f, String.format("%s: initial state = %s", getClass().getSimpleName(), this.f4260e), new Throwable[0]);
                        mo4829e();
                    }
                    interfaceC1022a.mo3929a(this.f4260e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract Object mo4824b();

    /* JADX INFO: renamed from: c */
    public void m4832c(InterfaceC1022a interfaceC1022a) {
        synchronized (this.f4258c) {
            try {
                if (this.f4259d.remove(interfaceC1022a) && this.f4259d.isEmpty()) {
                    mo4830f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m4833d(Object obj) {
        synchronized (this.f4258c) {
            try {
                Object obj2 = this.f4260e;
                if (obj2 != obj && (obj2 == null || !obj2.equals(obj))) {
                    this.f4260e = obj;
                    this.f4256a.mo7359a().execute(new a(new ArrayList(this.f4259d)));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo4829e();

    /* JADX INFO: renamed from: f */
    public abstract void mo4830f();
}
