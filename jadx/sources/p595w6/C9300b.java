package p595w6;

import android.app.Activity;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactContext;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import p043D6.InterfaceC0444a;
import p043D6.InterfaceC0447d;
import p043D6.InterfaceC0448e;
import p043D6.InterfaceC0449f;
import p055E6.InterfaceC0528b;

/* JADX INFO: renamed from: w6.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C9300b implements InterfaceC0444a, InterfaceC0447d, InterfaceC0448e, InterfaceC0528b {

    /* JADX INFO: renamed from: a */
    private ReactContext f34918a;

    /* JADX INFO: renamed from: b */
    private Map f34919b = new WeakHashMap();

    /* JADX INFO: renamed from: c */
    private Map f34920c = new WeakHashMap();

    /* JADX INFO: renamed from: w6.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements LifecycleEventListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ WeakReference f34921a;

        a(WeakReference weakReference) {
            this.f34921a = weakReference;
        }

        @Override // com.facebook.react.bridge.LifecycleEventListener
        public void onHostDestroy() {
            InterfaceC0449f interfaceC0449f = (InterfaceC0449f) this.f34921a.get();
            if (interfaceC0449f != null) {
                interfaceC0449f.onHostDestroy();
            }
        }

        @Override // com.facebook.react.bridge.LifecycleEventListener
        public void onHostPause() {
            InterfaceC0449f interfaceC0449f = (InterfaceC0449f) this.f34921a.get();
            if (interfaceC0449f != null) {
                interfaceC0449f.onHostPause();
            }
        }

        @Override // com.facebook.react.bridge.LifecycleEventListener
        public void onHostResume() {
            InterfaceC0449f interfaceC0449f = (InterfaceC0449f) this.f34921a.get();
            if (interfaceC0449f != null) {
                interfaceC0449f.onHostResume();
            }
        }
    }

    public C9300b(ReactContext reactContext) {
        this.f34918a = reactContext;
    }

    @Override // p043D6.InterfaceC0444a
    /* JADX INFO: renamed from: a */
    public Activity mo1711a() {
        return m39838f().getCurrentActivity();
    }

    @Override // p055E6.InterfaceC0528b
    /* JADX INFO: renamed from: b */
    public void mo2120b(InterfaceC0449f interfaceC0449f) {
        this.f34919b.put(interfaceC0449f, new a(new WeakReference(interfaceC0449f)));
        this.f34918a.addLifecycleEventListener((LifecycleEventListener) this.f34919b.get(interfaceC0449f));
    }

    @Override // p043D6.InterfaceC0447d
    /* JADX INFO: renamed from: c */
    public List mo1713c() {
        return Arrays.asList(InterfaceC0444a.class, InterfaceC0448e.class, InterfaceC0528b.class);
    }

    @Override // p055E6.InterfaceC0528b
    /* JADX INFO: renamed from: d */
    public void mo2121d(Runnable runnable) {
        if (m39838f().isOnUiQueueThread()) {
            runnable.run();
        } else {
            m39838f().runOnUiQueueThread(runnable);
        }
    }

    @Override // p055E6.InterfaceC0528b
    /* JADX INFO: renamed from: e */
    public void mo2122e(Runnable runnable) {
        if (m39838f().isOnJSQueueThread()) {
            runnable.run();
        } else {
            m39838f().runOnJSQueueThread(runnable);
        }
    }

    /* JADX INFO: renamed from: f */
    protected ReactContext m39838f() {
        return this.f34918a;
    }

    @Override // p043D6.InterfaceC0454k
    public void onDestroy() {
        Iterator it = new ArrayList(this.f34919b.values()).iterator();
        while (it.hasNext()) {
            ((LifecycleEventListener) it.next()).onHostDestroy();
        }
        Iterator it2 = this.f34919b.values().iterator();
        while (it2.hasNext()) {
            this.f34918a.removeLifecycleEventListener((LifecycleEventListener) it2.next());
        }
        this.f34919b.clear();
    }
}
