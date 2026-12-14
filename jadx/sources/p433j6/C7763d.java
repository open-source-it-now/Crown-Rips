package p433j6;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.util.ArrayList;
import java.util.HashMap;
import p446k6.InterfaceC7905g;

/* JADX INFO: renamed from: j6.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7763d {

    /* JADX INFO: renamed from: e */
    private static C7763d f30093e;

    /* JADX INFO: renamed from: b */
    private ReactContext f30095b;

    /* JADX INFO: renamed from: a */
    private final Object f30094a = new Object();

    /* JADX INFO: renamed from: c */
    private final ArrayList f30096c = new ArrayList();

    /* JADX INFO: renamed from: d */
    private final HashMap f30097d = new HashMap();

    /* JADX INFO: renamed from: c */
    private void m33807c() {
        if (this.f30095b == null) {
            return;
        }
        synchronized (this.f30094a) {
            try {
                ArrayList arrayList = new ArrayList();
                for (InterfaceC7905g interfaceC7905g : this.f30096c) {
                    if (this.f30097d.containsKey(interfaceC7905g.getEventType())) {
                        ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.f30095b.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(interfaceC7905g.getEventType(), interfaceC7905g.getData());
                    } else {
                        arrayList.add(interfaceC7905g);
                    }
                }
                this.f30096c.clear();
                this.f30096c.addAll(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static C7763d m33808d() {
        C7763d c7763d = f30093e;
        if (c7763d != null) {
            return c7763d;
        }
        throw new IllegalStateException("OptimoveReactNativeEmitter.initialize() must be called");
    }

    /* JADX INFO: renamed from: f */
    public static synchronized void m33809f() {
        if (f30093e != null) {
            return;
        }
        f30093e = new C7763d();
    }

    /* JADX INFO: renamed from: a */
    public void m33810a(String str) {
        this.f30097d.put(str, Boolean.TRUE);
        m33807c();
    }

    /* JADX INFO: renamed from: b */
    public void m33811b(InterfaceC7905g interfaceC7905g) {
        if (this.f30095b != null && this.f30097d.containsKey(interfaceC7905g.getEventType())) {
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.f30095b.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(interfaceC7905g.getEventType(), interfaceC7905g.getData());
        } else if (interfaceC7905g.mo34103a()) {
            synchronized (this.f30094a) {
                this.f30096c.add(interfaceC7905g);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public ReactContext m33812e() {
        return this.f30095b;
    }

    /* JADX INFO: renamed from: g */
    public void m33813g(ReactContext reactContext) {
        this.f30095b = reactContext;
        m33807c();
    }
}
