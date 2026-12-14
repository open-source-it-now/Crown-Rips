package p147M2;

import android.util.Log;
import java.io.Closeable;
import p110J1.AbstractC1026a;
import p146M1.AbstractC1460a;
import p146M1.C1468i;
import p146M1.InterfaceC1467h;
import p171O2.InterfaceC1782a;

/* JADX INFO: renamed from: M2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1491a {

    /* JADX INFO: renamed from: a */
    private final AbstractC1460a.c f4810a;

    /* JADX INFO: renamed from: M2.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements AbstractC1460a.c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC1782a f4811a;

        a(InterfaceC1782a interfaceC1782a) {
            this.f4811a = interfaceC1782a;
        }

        @Override // p146M1.AbstractC1460a.c
        /* JADX INFO: renamed from: a */
        public void mo5398a(C1468i c1468i, Throwable th) {
            this.f4811a.mo7017b(c1468i, th);
            Object objM5410f = c1468i.m5410f();
            AbstractC1026a.m3946H("Fresco", "Finalized without closing: %x %x (type = %s).\nStack:\n%s", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(c1468i)), objM5410f != null ? objM5410f.getClass().getName() : "<value is null>", C1491a.m5522d(th));
        }

        @Override // p146M1.AbstractC1460a.c
        /* JADX INFO: renamed from: b */
        public boolean mo5399b() {
            return this.f4811a.mo7016a();
        }
    }

    public C1491a(InterfaceC1782a interfaceC1782a) {
        this.f4810a = new a(interfaceC1782a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static String m5522d(Throwable th) {
        return th == null ? "" : Log.getStackTraceString(th);
    }

    /* JADX INFO: renamed from: b */
    public AbstractC1460a m5523b(Closeable closeable) {
        return AbstractC1460a.m5383Y0(closeable, this.f4810a);
    }

    /* JADX INFO: renamed from: c */
    public AbstractC1460a m5524c(Object obj, InterfaceC1467h interfaceC1467h) {
        return AbstractC1460a.m5386g1(obj, interfaceC1467h, this.f4810a);
    }
}
