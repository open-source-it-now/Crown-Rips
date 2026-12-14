package p108J;

import android.graphics.Typeface;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: J.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C1011a {

    /* JADX INFO: renamed from: a */
    private final AbstractC1020j.c f3325a;

    /* JADX INFO: renamed from: b */
    private final Executor f3326b;

    /* JADX INFO: renamed from: J.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC1020j.c f3327a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Typeface f3328b;

        a(AbstractC1020j.c cVar, Typeface typeface) {
            this.f3327a = cVar;
            this.f3328b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3327a.mo933b(this.f3328b);
        }
    }

    /* JADX INFO: renamed from: J.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC1020j.c f3330a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f3331b;

        b(AbstractC1020j.c cVar, int i10) {
            this.f3330a = cVar;
            this.f3331b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f3330a.mo932a(this.f3331b);
        }
    }

    C1011a(AbstractC1020j.c cVar, Executor executor) {
        this.f3325a = cVar;
        this.f3326b = executor;
    }

    /* JADX INFO: renamed from: a */
    private void m3867a(int i10) {
        this.f3326b.execute(new b(this.f3325a, i10));
    }

    /* JADX INFO: renamed from: c */
    private void m3868c(Typeface typeface) {
        this.f3326b.execute(new a(this.f3325a, typeface));
    }

    /* JADX INFO: renamed from: b */
    void m3869b(AbstractC1019i.e eVar) {
        if (eVar.m3906a()) {
            m3868c(eVar.f3361a);
        } else {
            m3867a(eVar.f3362b);
        }
    }
}
