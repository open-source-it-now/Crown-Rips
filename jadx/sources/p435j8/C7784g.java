package p435j8;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.facebook.react.AbstractC4485L;
import com.facebook.react.InterfaceC4799u;
import com.facebook.react.InterfaceC5016x;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import io.invertase.firebase.app.AbstractC6885a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p448k8.InterfaceC7916a;

/* JADX INFO: renamed from: j8.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7784g {

    /* JADX INFO: renamed from: m */
    private static C7784g f30117m = new C7784g();

    /* JADX INFO: renamed from: g */
    private HashMap f30124g;

    /* JADX INFO: renamed from: h */
    private boolean f30125h;

    /* JADX INFO: renamed from: i */
    private int f30126i;

    /* JADX INFO: renamed from: j */
    private boolean f30127j;

    /* JADX INFO: renamed from: l */
    private int f30129l;

    /* JADX INFO: renamed from: a */
    private final Handler f30118a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: b */
    private final List f30119b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private final HashMap f30120c = new HashMap();

    /* JADX INFO: renamed from: d */
    private WeakReference f30121d = new WeakReference(null);

    /* JADX INFO: renamed from: e */
    private WeakReference f30122e = new WeakReference(null);

    /* JADX INFO: renamed from: f */
    private WeakReference f30123f = new WeakReference(null);

    /* JADX INFO: renamed from: k */
    private boolean f30128k = false;

    /* JADX INFO: renamed from: d */
    private void m33832d(ReactContext reactContext, boolean z10) {
        ReactContext reactContext2 = (ReactContext) this.f30121d.get();
        if (reactContext2 != reactContext) {
            Log.i("RNFB_EMITTER", "ReactContext changed: @" + System.identityHashCode(reactContext2) + " -> @" + System.identityHashCode(reactContext));
            this.f30121d = new WeakReference(reactContext);
            this.f30127j = false;
            if (z10) {
                m33834i();
                m33839q();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m33833g() {
        this.f30122e = new WeakReference(null);
        this.f30123f = new WeakReference(null);
    }

    /* JADX INFO: renamed from: i */
    private void m33834i() {
        this.f30124g = null;
        this.f30125h = false;
        this.f30126i = 0;
    }

    /* JADX INFO: renamed from: j */
    private boolean m33835j(InterfaceC7916a interfaceC7916a) {
        synchronized (this.f30120c) {
            try {
                if (!this.f30128k) {
                    return false;
                }
                ReactContext reactContext = (ReactContext) this.f30121d.get();
                if (reactContext == null) {
                    reactContext = (ReactContext) this.f30122e.get();
                }
                ReactContext reactContextM33836k = m33836k(reactContext);
                synchronized (this.f30120c) {
                    try {
                        if (!this.f30128k) {
                            return false;
                        }
                        m33845x(reactContextM33836k);
                        ReactContext reactContextM33840r = m33840r((ReactContext) this.f30121d.get(), reactContextM33836k);
                        if (reactContextM33840r != null && reactContextM33840r.hasActiveReactInstance()) {
                            try {
                                ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactContextM33840r.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("rnfb_" + interfaceC7916a.mo33828b(), interfaceC7916a.mo33827a());
                                return true;
                            } catch (Exception e10) {
                                Log.wtf("RNFB_EMITTER", "Error sending Event " + interfaceC7916a.mo33828b(), e10);
                            }
                        }
                        return false;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v9, types: [android.content.Context] */
    /* JADX INFO: renamed from: k */
    private static ReactContext m33836k(ReactContext reactContext) {
        ?? applicationContext = reactContext != null ? reactContext.getApplicationContext() : AbstractC6885a.m30188a();
        if (applicationContext != 0) {
            applicationContext = applicationContext.getApplicationContext();
        }
        ReactContext reactContextMo20873j = null;
        if (!(applicationContext instanceof InterfaceC4799u)) {
            return null;
        }
        InterfaceC4799u interfaceC4799u = (InterfaceC4799u) applicationContext;
        try {
            InterfaceC5016x interfaceC5016xMo18935a = interfaceC4799u.mo18935a();
            if (interfaceC5016xMo18935a != null && (reactContextMo20873j = interfaceC5016xMo18935a.mo20873j()) != null) {
                return reactContextMo20873j;
            }
        } catch (LinkageError | RuntimeException e10) {
            Log.d("RNFB_EMITTER", "Failed to resolve current ReactContext via ReactHost", e10);
        }
        try {
            AbstractC4485L abstractC4485LM20947b = interfaceC4799u.m20947b();
            if (abstractC4485LM20947b != null && abstractC4485LM20947b.m20077g()) {
                return abstractC4485LM20947b.m20073c().m20043z();
            }
        } catch (LinkageError | RuntimeException e11) {
            Log.d("RNFB_EMITTER", "Failed to resolve current ReactContext via ReactNativeHost", e11);
        }
        return reactContextMo20873j;
    }

    /* JADX INFO: renamed from: m */
    public static C7784g m33837m() {
        return f30117m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public /* synthetic */ void m33838n(InterfaceC7916a interfaceC7916a) {
        synchronized (this.f30120c) {
            try {
                if (!this.f30120c.containsKey(interfaceC7916a.mo33828b())) {
                    this.f30119b.add(interfaceC7916a);
                } else {
                    if (m33835j(interfaceC7916a)) {
                        return;
                    }
                    synchronized (this.f30120c) {
                        this.f30119b.add(interfaceC7916a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    private void m33839q() {
        this.f30128k = false;
        this.f30120c.clear();
        this.f30129l = 0;
    }

    /* JADX INFO: renamed from: r */
    private ReactContext m33840r(ReactContext reactContext, ReactContext reactContext2) {
        ReactContext reactContext3 = (ReactContext) this.f30122e.get();
        ReactContext reactContext4 = (ReactContext) this.f30123f.get();
        if (reactContext3 != null) {
            return reactContext3;
        }
        if (reactContext2 == null) {
            return reactContext;
        }
        if (reactContext == null || reactContext == reactContext2) {
            if (reactContext == reactContext2) {
                m33833g();
                this.f30127j = false;
            }
        } else if ((reactContext4 != null && reactContext4 == reactContext2) || this.f30127j) {
            return reactContext;
        }
        return reactContext2;
    }

    /* JADX INFO: renamed from: s */
    private void m33841s() {
        if (this.f30124g == null) {
            m33839q();
            this.f30127j = false;
            return;
        }
        this.f30120c.clear();
        this.f30120c.putAll(this.f30124g);
        this.f30128k = this.f30125h;
        this.f30129l = this.f30126i;
        m33834i();
        this.f30127j = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public void m33842u() {
        ArrayList arrayList;
        synchronized (this.f30120c) {
            try {
                arrayList = new ArrayList();
                for (InterfaceC7916a interfaceC7916a : new ArrayList(this.f30119b)) {
                    if (this.f30120c.containsKey(interfaceC7916a.mo33828b())) {
                        this.f30119b.remove(interfaceC7916a);
                        arrayList.add(interfaceC7916a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m33852t((InterfaceC7916a) it.next());
        }
    }

    /* JADX INFO: renamed from: v */
    private void m33843v() {
        if (this.f30124g != null) {
            return;
        }
        this.f30124g = new HashMap(this.f30120c);
        this.f30125h = this.f30128k;
        this.f30126i = this.f30129l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m33844w() {
        ReactContext reactContext;
        synchronized (this.f30120c) {
            reactContext = (ReactContext) this.f30122e.get();
        }
        if (reactContext == null) {
            return;
        }
        ReactContext reactContextM33836k = m33836k(reactContext);
        synchronized (this.f30120c) {
            try {
                if (m33845x(reactContextM33836k)) {
                    this.f30118a.post(new RunnableC7781d(this));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    private boolean m33845x(ReactContext reactContext) {
        ReactContext reactContext2 = (ReactContext) this.f30122e.get();
        if (reactContext2 == null || reactContext != reactContext2) {
            return false;
        }
        if (((ReactContext) this.f30121d.get()) == reactContext2) {
            m33833g();
            return false;
        }
        Log.i("RNFB_EMITTER", "Host caught up; attaching pending ReactContext@" + System.identityHashCode(reactContext2));
        m33832d(reactContext2, false);
        m33833g();
        m33834i();
        return true;
    }

    /* JADX INFO: renamed from: e */
    public void m33846e(String str) {
        synchronized (this.f30120c) {
            try {
                this.f30129l++;
                if (this.f30120c.containsKey(str)) {
                    this.f30120c.put(str, Integer.valueOf(((Integer) this.f30120c.get(str)).intValue() + 1));
                } else {
                    this.f30120c.put(str, 1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f30118a.post(new RunnableC7781d(this));
    }

    /* JADX INFO: renamed from: f */
    public void m33847f(ReactContext reactContext) {
        ReactContext reactContext2;
        ReactContext reactContextM33836k = m33836k(reactContext);
        synchronized (this.f30120c) {
            try {
                ReactContext reactContext3 = (ReactContext) this.f30121d.get();
                if (reactContext3 == null || reactContext3 == reactContext) {
                    if (reactContext3 != reactContext) {
                        m33832d(reactContext, false);
                        m33833g();
                    } else if (reactContextM33836k == reactContext && ((reactContext2 = (ReactContext) this.f30122e.get()) == null || reactContext2 == reactContext)) {
                        m33833g();
                    }
                } else {
                    if (reactContextM33836k == null) {
                        Log.w("RNFB_EMITTER", "Ignoring attach of ReactContext@" + System.identityHashCode(reactContext) + " while host current is null; keeping @" + System.identityHashCode(reactContext3));
                        return;
                    }
                    ReactContext reactContext4 = (ReactContext) this.f30123f.get();
                    if (reactContextM33836k != reactContext) {
                        if (reactContextM33836k != reactContext3) {
                            Log.w("RNFB_EMITTER", "Ignoring attach of non-current ReactContext@" + System.identityHashCode(reactContext) + ", current is @" + System.identityHashCode(reactContextM33836k));
                            return;
                        }
                        boolean z10 = ((ReactContext) this.f30122e.get()) != reactContext;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Host still on @");
                        sb2.append(System.identityHashCode(reactContext3));
                        sb2.append("; pending attach of @");
                        sb2.append(System.identityHashCode(reactContext));
                        sb2.append(z10 ? "" : " (idempotent)");
                        Log.i("RNFB_EMITTER", sb2.toString());
                        this.f30122e = new WeakReference(reactContext);
                        this.f30123f = new WeakReference(reactContext3);
                        if (z10) {
                            m33843v();
                            m33839q();
                        }
                        this.f30118a.post(new Runnable() { // from class: j8.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f30114a.m33844w();
                            }
                        });
                        return;
                    }
                    if (reactContext4 != null && reactContext4 == reactContext) {
                        Log.w("RNFB_EMITTER", "Ignoring attach of host-lag ReactContext@" + System.identityHashCode(reactContext) + "; keeping live @" + System.identityHashCode(reactContext3));
                        return;
                    }
                    m33832d(reactContext, this.f30122e.get() != reactContext);
                    m33833g();
                    m33834i();
                }
                this.f30118a.post(new RunnableC7781d(this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public void m33848h(ReactContext reactContext) {
        synchronized (this.f30120c) {
            try {
                ReactContext reactContext2 = (ReactContext) this.f30122e.get();
                if (reactContext2 == reactContext && this.f30121d.get() != reactContext) {
                    Log.i("RNFB_EMITTER", "Cancelled pending ReactContext@" + System.identityHashCode(reactContext) + "; attached remains @" + System.identityHashCode(this.f30121d.get()));
                    m33833g();
                    m33841s();
                    this.f30118a.post(new RunnableC7781d(this));
                    return;
                }
                if (this.f30121d.get() != reactContext) {
                    return;
                }
                if (reactContext2 == null || reactContext2 == reactContext) {
                    Log.i("RNFB_EMITTER", "Detached ReactContext@" + System.identityHashCode(reactContext));
                    this.f30121d = new WeakReference(null);
                    m33839q();
                    m33833g();
                    m33834i();
                    this.f30127j = false;
                    return;
                }
                Log.i("RNFB_EMITTER", "Detached ReactContext@" + System.identityHashCode(reactContext) + "; promoting pending @" + System.identityHashCode(reactContext2));
                this.f30121d = new WeakReference(reactContext2);
                this.f30122e = new WeakReference(null);
                m33834i();
                this.f30127j = false;
                this.f30118a.post(new RunnableC7781d(this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public WritableMap m33849l() {
        ReactContext reactContext;
        ReactContext reactContext2;
        ReactContext reactContext3;
        WritableMap writableMapCreateMap = Arguments.createMap();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        synchronized (this.f30120c) {
            reactContext = (ReactContext) this.f30122e.get();
            reactContext2 = (ReactContext) this.f30121d.get();
        }
        if (reactContext == null) {
            reactContext = reactContext2;
        }
        ReactContext reactContextM33836k = m33836k(reactContext);
        synchronized (this.f30120c) {
            try {
                m33845x(reactContextM33836k);
                reactContext3 = (ReactContext) this.f30121d.get();
                writableMapCreateMap.putInt("listeners", this.f30129l);
                writableMapCreateMap.putInt("queued", this.f30119b.size());
                writableMapCreateMap.putBoolean("jsReady", this.f30128k);
                writableMapCreateMap.putInt("attachedContextHash", reactContext3 == null ? 0 : System.identityHashCode(reactContext3));
                for (Map.Entry entry : this.f30120c.entrySet()) {
                    writableMapCreateMap2.putInt((String) entry.getKey(), ((Integer) entry.getValue()).intValue());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ReactContext reactContextM33836k2 = m33836k(reactContext3);
        writableMapCreateMap.putInt("currentContextHash", reactContextM33836k2 != null ? System.identityHashCode(reactContextM33836k2) : 0);
        writableMapCreateMap.putMap("events", writableMapCreateMap2);
        return writableMapCreateMap;
    }

    /* JADX INFO: renamed from: o */
    public void m33850o(Boolean bool) {
        synchronized (this.f30120c) {
            this.f30128k = bool.booleanValue();
        }
        this.f30118a.post(new RunnableC7781d(this));
    }

    /* JADX INFO: renamed from: p */
    public void m33851p(String str, Boolean bool) {
        synchronized (this.f30120c) {
            try {
                if (this.f30120c.containsKey(str)) {
                    int iIntValue = ((Integer) this.f30120c.get(str)).intValue();
                    if (iIntValue <= 1 || bool.booleanValue()) {
                        this.f30120c.remove(str);
                    } else {
                        this.f30120c.put(str, Integer.valueOf(iIntValue - 1));
                    }
                    int i10 = this.f30129l;
                    if (!bool.booleanValue()) {
                        iIntValue = 1;
                    }
                    this.f30129l = i10 - iIntValue;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public void m33852t(final InterfaceC7916a interfaceC7916a) {
        this.f30118a.post(new Runnable() { // from class: j8.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f30115a.m33838n(interfaceC7916a);
            }
        });
    }
}
