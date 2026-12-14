package p022B9;

import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: B9.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC0202k {

    /* JADX INFO: renamed from: a */
    public static final a f729a = a.f730a;

    /* JADX INFO: renamed from: B9.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ a f730a = new a();

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final C0195d m805a(Runnable runnable, Function1 function1) {
            return (runnable == null || function1 == null) ? new C0195d(null, 1, null) : new C0194c(runnable, function1);
        }
    }

    void lock();

    void unlock();
}
