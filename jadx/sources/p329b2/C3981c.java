package p329b2;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;

/* JADX INFO: renamed from: b2.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3981c {

    /* JADX INFO: renamed from: b */
    private static final C3981c f16475b = new C3981c();

    /* JADX INFO: renamed from: c */
    private static boolean f16476c = true;

    /* JADX INFO: renamed from: a */
    private final Queue f16477a = new ArrayBlockingQueue(20);

    /* JADX INFO: renamed from: b2.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        ON_SET_HIERARCHY,
        ON_CLEAR_HIERARCHY,
        ON_SET_CONTROLLER,
        ON_CLEAR_OLD_CONTROLLER,
        ON_CLEAR_CONTROLLER,
        ON_INIT_CONTROLLER,
        ON_ATTACH_CONTROLLER,
        ON_DETACH_CONTROLLER,
        ON_RELEASE_CONTROLLER,
        ON_DATASOURCE_SUBMIT,
        ON_DATASOURCE_RESULT,
        ON_DATASOURCE_RESULT_INT,
        ON_DATASOURCE_FAILURE,
        ON_DATASOURCE_FAILURE_INT,
        ON_HOLDER_ATTACH,
        ON_HOLDER_DETACH,
        ON_DRAWABLE_SHOW,
        ON_DRAWABLE_HIDE,
        ON_ACTIVITY_START,
        ON_ACTIVITY_STOP,
        ON_RUN_CLEAR_CONTROLLER,
        ON_SCHEDULE_CLEAR_CONTROLLER,
        ON_SAME_CONTROLLER_SKIPPED,
        ON_SUBMIT_CACHE_HIT
    }

    private C3981c() {
    }

    /* JADX INFO: renamed from: a */
    public static C3981c m18186a() {
        return f16476c ? new C3981c() : f16475b;
    }

    /* JADX INFO: renamed from: b */
    public void m18187b(a aVar) {
        if (f16476c) {
            for (int i10 = 5; !this.f16477a.offer(aVar) && i10 > 0; i10--) {
                this.f16477a.poll();
            }
        }
    }

    public String toString() {
        return this.f16477a.toString();
    }
}
