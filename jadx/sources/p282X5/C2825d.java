package p282X5;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: renamed from: X5.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2825d implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    private ArrayList f10134a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private ArrayList f10135b = new ArrayList();

    /* JADX INFO: renamed from: X5.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: b */
        void mo11050b();
    }

    /* JADX INFO: renamed from: X5.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo11051a();
    }

    /* JADX INFO: renamed from: a */
    public void m11048a(a aVar) {
        this.f10135b.add(new WeakReference(aVar));
    }

    /* JADX INFO: renamed from: b */
    public void m11049b(b bVar) {
        this.f10134a.add(new WeakReference(bVar));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        for (WeakReference weakReference : this.f10135b) {
            if (weakReference.get() != null) {
                ((a) weakReference.get()).mo11050b();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        for (WeakReference weakReference : this.f10134a) {
            if (weakReference.get() != null) {
                ((b) weakReference.get()).mo11051a();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }
}
