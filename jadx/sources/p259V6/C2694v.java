package p259V6;

import android.app.Activity;
import android.content.Intent;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.LifecycleEventListener;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: V6.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2694v implements LifecycleEventListener, ActivityEventListener {

    /* JADX INFO: renamed from: a */
    private final WeakReference f9509a;

    public C2694v(C2676d appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.f9509a = new WeakReference(appContext);
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i10, int i11, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C2676d c2676d = (C2676d) this.f9509a.get();
        if (c2676d != null) {
            c2676d.m10351H(activity, i10, i11, intent);
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        C2676d c2676d = (C2676d) this.f9509a.get();
        if (c2676d != null) {
            c2676d.m10354K();
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        C2676d c2676d = (C2676d) this.f9509a.get();
        if (c2676d != null) {
            c2676d.m10355L();
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        C2676d c2676d = (C2676d) this.f9509a.get();
        if (c2676d != null) {
            c2676d.m10356M();
        }
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        C2676d c2676d = (C2676d) this.f9509a.get();
        if (c2676d != null) {
            c2676d.m10357N(intent);
        }
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onUserLeaveHint(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C2676d c2676d = (C2676d) this.f9509a.get();
        if (c2676d != null) {
            c2676d.m10358O();
        }
    }
}
