package androidx.work;

import android.content.Context;

/* JADX INFO: renamed from: androidx.work.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3966z {

    /* JADX INFO: renamed from: a */
    private static final String f16266a = AbstractC3953m.m17986f("WorkerFactory");

    /* JADX INFO: renamed from: androidx.work.z$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC3966z {
        a() {
        }

        @Override // androidx.work.AbstractC3966z
        /* JADX INFO: renamed from: a */
        public ListenableWorker mo18014a(Context context, String str, WorkerParameters workerParameters) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC3966z m18013c() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    public abstract ListenableWorker mo18014a(Context context, String str, WorkerParameters workerParameters);

    /* JADX INFO: renamed from: b */
    public final ListenableWorker m18015b(Context context, String str, WorkerParameters workerParameters) {
        Class clsAsSubclass;
        ListenableWorker listenableWorkerMo18014a = mo18014a(context, str, workerParameters);
        if (listenableWorkerMo18014a == null) {
            try {
                clsAsSubclass = Class.forName(str).asSubclass(ListenableWorker.class);
            } catch (Throwable th) {
                AbstractC3953m.m17984c().mo17988b(f16266a, "Invalid class: " + str, th);
                clsAsSubclass = null;
            }
            if (clsAsSubclass != null) {
                try {
                    listenableWorkerMo18014a = (ListenableWorker) clsAsSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
                } catch (Throwable th2) {
                    AbstractC3953m.m17984c().mo17988b(f16266a, "Could not instantiate " + str, th2);
                }
            }
        }
        if (listenableWorkerMo18014a == null || !listenableWorkerMo18014a.isUsed()) {
            return listenableWorkerMo18014a;
        }
        throw new IllegalStateException(String.format("WorkerFactory (%s) returned an instance of a ListenableWorker (%s) which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.", getClass().getName(), str));
    }
}
