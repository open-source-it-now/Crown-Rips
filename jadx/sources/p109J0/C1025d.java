package p109J0;

import android.content.Context;
import androidx.work.AbstractC3953m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p121K0.AbstractC1173c;
import p121K0.C1171a;
import p121K0.C1172b;
import p121K0.C1174d;
import p121K0.C1175e;
import p121K0.C1176f;
import p121K0.C1177g;
import p121K0.C1178h;
import p181P0.InterfaceC1894a;

/* JADX INFO: renamed from: J0.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1025d implements AbstractC1173c.a {

    /* JADX INFO: renamed from: d */
    private static final String f3385d = AbstractC3953m.m17986f("WorkConstraintsTracker");

    /* JADX INFO: renamed from: a */
    private final InterfaceC1024c f3386a;

    /* JADX INFO: renamed from: b */
    private final AbstractC1173c[] f3387b;

    /* JADX INFO: renamed from: c */
    private final Object f3388c;

    public C1025d(Context context, InterfaceC1894a interfaceC1894a, InterfaceC1024c interfaceC1024c) {
        Context applicationContext = context.getApplicationContext();
        this.f3386a = interfaceC1024c;
        this.f3387b = new AbstractC1173c[]{new C1171a(applicationContext, interfaceC1894a), new C1172b(applicationContext, interfaceC1894a), new C1178h(applicationContext, interfaceC1894a), new C1174d(applicationContext, interfaceC1894a), new C1177g(applicationContext, interfaceC1894a), new C1176f(applicationContext, interfaceC1894a), new C1175e(applicationContext, interfaceC1894a)};
        this.f3388c = new Object();
    }

    @Override // p121K0.AbstractC1173c.a
    /* JADX INFO: renamed from: a */
    public void mo3934a(List list) {
        synchronized (this.f3388c) {
            try {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (m3936c(str)) {
                        AbstractC3953m.m17984c().mo17987a(f3385d, String.format("Constraints met for %s", str), new Throwable[0]);
                        arrayList.add(str);
                    }
                }
                InterfaceC1024c interfaceC1024c = this.f3386a;
                if (interfaceC1024c != null) {
                    interfaceC1024c.mo3298f(arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p121K0.AbstractC1173c.a
    /* JADX INFO: renamed from: b */
    public void mo3935b(List list) {
        synchronized (this.f3388c) {
            try {
                InterfaceC1024c interfaceC1024c = this.f3386a;
                if (interfaceC1024c != null) {
                    interfaceC1024c.mo3297b(list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m3936c(String str) {
        synchronized (this.f3388c) {
            try {
                for (AbstractC1173c abstractC1173c : this.f3387b) {
                    if (abstractC1173c.m4398d(str)) {
                        AbstractC3953m.m17984c().mo17987a(f3385d, String.format("Work %s constrained by %s", str, abstractC1173c.getClass().getSimpleName()), new Throwable[0]);
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m3937d(Iterable iterable) {
        synchronized (this.f3388c) {
            try {
                for (AbstractC1173c abstractC1173c : this.f3387b) {
                    abstractC1173c.m4401g(null);
                }
                for (AbstractC1173c abstractC1173c2 : this.f3387b) {
                    abstractC1173c2.m4399e(iterable);
                }
                for (AbstractC1173c abstractC1173c3 : this.f3387b) {
                    abstractC1173c3.m4401g(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m3938e() {
        synchronized (this.f3388c) {
            try {
                for (AbstractC1173c abstractC1173c : this.f3387b) {
                    abstractC1173c.m4400f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
