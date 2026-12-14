package p169O0;

import android.content.Context;
import androidx.work.AbstractC3953m;
import androidx.work.C3929h;
import androidx.work.EnumC3963w;
import androidx.work.InterfaceC3930i;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.C3944a;
import androidx.work.impl.utils.futures.C3947c;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;
import p145M0.InterfaceC1459a;
import p157N0.InterfaceC1690q;
import p181P0.InterfaceC1894a;

/* JADX INFO: renamed from: O0.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1777o implements InterfaceC3930i {

    /* JADX INFO: renamed from: d */
    private static final String f5866d = AbstractC3953m.m17986f("WMFgUpdater");

    /* JADX INFO: renamed from: a */
    private final InterfaceC1894a f5867a;

    /* JADX INFO: renamed from: b */
    final InterfaceC1459a f5868b;

    /* JADX INFO: renamed from: c */
    final InterfaceC1690q f5869c;

    /* JADX INFO: renamed from: O0.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C3947c f5870a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ UUID f5871b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C3929h f5872c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Context f5873d;

        a(C3947c c3947c, UUID uuid, C3929h c3929h, Context context) {
            this.f5870a = c3947c;
            this.f5871b = uuid;
            this.f5872c = c3929h;
            this.f5873d = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!this.f5870a.isCancelled()) {
                    String string = this.f5871b.toString();
                    EnumC3963w enumC3963wMo6525l = C1777o.this.f5869c.mo6525l(string);
                    if (enumC3963wMo6525l == null || enumC3963wMo6525l.m18000a()) {
                        throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    C1777o.this.f5868b.mo3005a(string, this.f5872c);
                    this.f5873d.startService(C3944a.m17929a(this.f5873d, string, this.f5872c));
                }
                this.f5870a.mo17963o(null);
            } catch (Throwable th) {
                this.f5870a.mo17964p(th);
            }
        }
    }

    public C1777o(WorkDatabase workDatabase, InterfaceC1459a interfaceC1459a, InterfaceC1894a interfaceC1894a) {
        this.f5868b = interfaceC1459a;
        this.f5867a = interfaceC1894a;
        this.f5869c = workDatabase.mo17861M();
    }

    @Override // androidx.work.InterfaceC3930i
    /* JADX INFO: renamed from: a */
    public ListenableFuture mo7009a(Context context, UUID uuid, C3929h c3929h) {
        C3947c c3947cM17973s = C3947c.m17973s();
        this.f5867a.mo7360b(new a(c3947cM17973s, uuid, c3929h, context));
        return c3947cM17973s;
    }
}
