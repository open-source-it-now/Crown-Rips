package p283X6;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import androidx.activity.result.C3312a;
import androidx.activity.result.C3316e;
import androidx.activity.result.InterfaceC3313b;
import androidx.appcompat.app.AbstractActivityC3325c;
import androidx.core.app.AbstractC3537a;
import androidx.lifecycle.AbstractC3745f;
import androidx.lifecycle.InterfaceC3748i;
import androidx.lifecycle.InterfaceC3752m;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p434j7.InterfaceC7777b;

/* JADX INFO: renamed from: X6.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2839k {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7777b f10176a;

    /* JADX INFO: renamed from: b */
    private Random f10177b;

    /* JADX INFO: renamed from: c */
    private final Map f10178c;

    /* JADX INFO: renamed from: d */
    private final Map f10179d;

    /* JADX INFO: renamed from: e */
    private final Map f10180e;

    /* JADX INFO: renamed from: f */
    private ArrayList f10181f;

    /* JADX INFO: renamed from: g */
    private final Map f10182g;

    /* JADX INFO: renamed from: h */
    private final Map f10183h;

    /* JADX INFO: renamed from: i */
    private final Bundle f10184i;

    /* JADX INFO: renamed from: X6.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final InterfaceC2833e f10185a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC3313b f10186b;

        /* JADX INFO: renamed from: c */
        private final InterfaceC2832d f10187c;

        public a(InterfaceC2833e fallbackCallback, InterfaceC3313b interfaceC3313b, InterfaceC2832d contract) {
            Intrinsics.checkNotNullParameter(fallbackCallback, "fallbackCallback");
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.f10185a = fallbackCallback;
            this.f10186b = interfaceC3313b;
            this.f10187c = contract;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC2832d m11101a() {
            return this.f10187c;
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC2833e m11102b() {
            return this.f10185a;
        }

        /* JADX INFO: renamed from: c */
        public final InterfaceC3313b m11103c() {
            return this.f10186b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m34617b(this.f10185a, aVar.f10185a) && Intrinsics.m34617b(this.f10186b, aVar.f10186b) && Intrinsics.m34617b(this.f10187c, aVar.f10187c);
        }

        public int hashCode() {
            int iHashCode = this.f10185a.hashCode() * 31;
            InterfaceC3313b interfaceC3313b = this.f10186b;
            return ((iHashCode + (interfaceC3313b == null ? 0 : interfaceC3313b.hashCode())) * 31) + this.f10187c.hashCode();
        }

        public String toString() {
            return "CallbacksAndContract(fallbackCallback=" + this.f10185a + ", mainCallback=" + this.f10186b + ", contract=" + this.f10187c + ")";
        }
    }

    /* JADX INFO: renamed from: X6.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final AbstractC3745f f10188a;

        /* JADX INFO: renamed from: b */
        private final ArrayList f10189b;

        public b(AbstractC3745f lifecycle) {
            Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
            this.f10188a = lifecycle;
            this.f10189b = new ArrayList();
        }

        /* JADX INFO: renamed from: a */
        public final void m11104a(InterfaceC3748i observer) {
            Intrinsics.checkNotNullParameter(observer, "observer");
            this.f10188a.mo16258a(observer);
            this.f10189b.add(observer);
        }

        /* JADX INFO: renamed from: b */
        public final void m11105b() {
            Iterator it = this.f10189b.iterator();
            while (it.hasNext()) {
                this.f10188a.mo16261d((InterfaceC3748i) it.next());
            }
            this.f10189b.clear();
        }

        /* JADX INFO: renamed from: c */
        public final AbstractC3745f m11106c() {
            return this.f10188a;
        }
    }

    /* JADX INFO: renamed from: X6.k$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10190a;

        static {
            int[] iArr = new int[AbstractC3745f.a.values().length];
            try {
                iArr[AbstractC3745f.a.ON_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC3745f.a.ON_DESTROY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f10190a = iArr;
        }
    }

    /* JADX INFO: renamed from: X6.k$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends AbstractC2834f {

        /* JADX INFO: renamed from: a */
        private final InterfaceC2832d f10191a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC2832d f10192b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C2839k f10193c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f10194d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ InterfaceC2833e f10195e;

        d(InterfaceC2832d interfaceC2832d, C2839k c2839k, String str, InterfaceC2833e interfaceC2833e) {
            this.f10192b = interfaceC2832d;
            this.f10193c = c2839k;
            this.f10194d = str;
            this.f10195e = interfaceC2833e;
            this.f10191a = interfaceC2832d;
        }

        @Override // p283X6.AbstractC2834f
        /* JADX INFO: renamed from: b */
        public void mo11080b(Serializable input, InterfaceC3313b callback) throws Exception {
            Intrinsics.checkNotNullParameter(input, "input");
            Intrinsics.checkNotNullParameter(callback, "callback");
            Integer num = (Integer) this.f10193c.f10179d.get(this.f10194d);
            if (num == null) {
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.f10192b + " and input " + input + ". You must ensure the ActivityResultLauncher is registered before calling launch()");
            }
            int iIntValue = num.intValue();
            this.f10193c.f10182g.put(this.f10194d, new a(this.f10195e, callback, this.f10192b));
            this.f10193c.f10183h.put(this.f10194d, input);
            this.f10193c.f10181f.add(this.f10194d);
            try {
                this.f10193c.m11096k(iIntValue, this.f10192b, input);
            } catch (Exception e10) {
                this.f10193c.f10181f.remove(this.f10194d);
                throw e10;
            }
        }
    }

    public C2839k(InterfaceC7777b currentActivityProvider) {
        Intrinsics.checkNotNullParameter(currentActivityProvider, "currentActivityProvider");
        this.f10176a = currentActivityProvider;
        this.f10177b = new Random();
        this.f10178c = new HashMap();
        this.f10179d = new HashMap();
        this.f10180e = new HashMap();
        this.f10181f = new ArrayList();
        this.f10182g = new HashMap();
        this.f10183h = new HashMap();
        this.f10184i = new Bundle();
    }

    /* JADX INFO: renamed from: h */
    private final void m11090h(String str, int i10, Intent intent, a aVar) {
        AbstractC3745f abstractC3745fM11106c;
        b bVar = (b) this.f10180e.get(str);
        AbstractC3745f.b bVarMo16259b = (bVar == null || (abstractC3745fM11106c = bVar.m11106c()) == null) ? null : abstractC3745fM11106c.mo16259b();
        if ((aVar != null ? aVar.m11103c() : null) != null && this.f10181f.contains(str)) {
            Object obj = this.f10183h.get(str);
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type I of expo.modules.kotlin.activityresult.AppContextActivityResultRegistry.doDispatch");
            aVar.m11103c().mo11081a(aVar.m11101a().mo4945a((Serializable) obj, i10, intent));
            this.f10181f.remove(str);
            return;
        }
        if (bVarMo16259b == null || !bVarMo16259b.m16270b(AbstractC3745f.b.STARTED) || aVar == null || !this.f10181f.contains(str)) {
            this.f10184i.putParcelable(str, new C3312a(i10, intent));
            return;
        }
        Object obj2 = this.f10183h.get(str);
        Intrinsics.m34620e(obj2, "null cannot be cast to non-null type I of expo.modules.kotlin.activityresult.AppContextActivityResultRegistry.doDispatch");
        Serializable serializable = (Serializable) obj2;
        aVar.m11102b().mo11075a(serializable, aVar.m11101a().mo4945a(serializable, i10, intent));
        this.f10181f.remove(str);
    }

    /* JADX INFO: renamed from: i */
    private final int m11091i() {
        int iNextInt = this.f10177b.nextInt(2147418112);
        while (true) {
            int i10 = iNextInt + 65536;
            if (!this.f10178c.containsKey(Integer.valueOf(i10))) {
                return i10;
            }
            iNextInt = this.f10177b.nextInt(2147418112);
        }
    }

    /* JADX INFO: renamed from: j */
    private final AbstractActivityC3325c m11092j() {
        Activity activityMo10360a = this.f10176a.mo10360a();
        AbstractActivityC3325c abstractActivityC3325c = activityMo10360a instanceof AbstractActivityC3325c ? (AbstractActivityC3325c) activityMo10360a : null;
        if (abstractActivityC3325c != null) {
            return abstractActivityC3325c;
        }
        throw new IllegalArgumentException("Current Activity is not available at the moment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final void m11093l(C2839k c2839k, int i10, IntentSender.SendIntentException sendIntentException) {
        c2839k.m11095g(i10, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", sendIntentException));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m11094o(C2839k c2839k, String str, InterfaceC3752m interfaceC3752m, AbstractC3745f.a event) {
        Intrinsics.checkNotNullParameter(interfaceC3752m, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        int i10 = c.f10190a[event.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            }
            c2839k.m11100q(str);
            return;
        }
        a aVar = (a) c2839k.f10182g.get(str);
        if (aVar == null) {
            return;
        }
        Bundle bundle = c2839k.f10184i;
        C3312a c3312a = (C3312a) (Build.VERSION.SDK_INT >= 33 ? (Parcelable) bundle.getParcelable(str, C3312a.class) : bundle.getParcelable(str));
        if (c3312a != null) {
            c2839k.f10184i.remove(str);
            Object obj = c2839k.f10183h.get(str);
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type I of expo.modules.kotlin.activityresult.AppContextActivityResultRegistry.register");
            Serializable serializable = (Serializable) obj;
            Object objMo4945a = aVar.m11101a().mo4945a(serializable, c3312a.m12729b(), c3312a.m12728a());
            if (aVar.m11103c() != null) {
                aVar.m11103c().mo11081a(objMo4945a);
            } else {
                aVar.m11102b().mo11075a(serializable, objMo4945a);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m11095g(int i10, int i11, Intent intent) {
        String str = (String) this.f10178c.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        m11090h(str, i11, intent, (a) this.f10182g.get(str));
        return true;
    }

    /* JADX INFO: renamed from: k */
    public final void m11096k(int i10, InterfaceC2832d contract, Serializable input) {
        Bundle bundleExtra;
        int i11;
        final int i12;
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(input, "input");
        Intent intentMo4946b = contract.mo4946b(m11092j(), input);
        if (intentMo4946b.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            bundleExtra = intentMo4946b.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentMo4946b.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
        } else {
            bundleExtra = null;
        }
        Bundle bundle = bundleExtra;
        String action = intentMo4946b.getAction();
        if (action == null) {
            i11 = i10;
        } else {
            int iHashCode = action.hashCode();
            if (iHashCode != -1837081951) {
                if (iHashCode == -591152331 && action.equals("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST")) {
                    Parcelable parcelableExtra = Build.VERSION.SDK_INT >= 33 ? (Parcelable) intentMo4946b.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", C3316e.class) : intentMo4946b.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
                    Intrinsics.m34619d(parcelableExtra);
                    C3316e c3316e = (C3316e) parcelableExtra;
                    try {
                        i12 = i10;
                        try {
                            AbstractC3537a.m14449A(m11092j(), c3316e.m12736d(), i12, c3316e.m12733a(), c3316e.m12734b(), c3316e.m12735c(), 0, bundle);
                            Unit unit = Unit.f30640a;
                            return;
                        } catch (IntentSender.SendIntentException e10) {
                            e = e10;
                            final IntentSender.SendIntentException sendIntentException = e;
                            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: X6.j
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C2839k.m11093l(this.f10173a, i12, sendIntentException);
                                }
                            });
                            return;
                        }
                    } catch (IntentSender.SendIntentException e11) {
                        e = e11;
                        i12 = i10;
                    }
                }
                i11 = i10;
            } else {
                i11 = i10;
                if (action.equals("androidx.activity.result.contract.action.REQUEST_PERMISSIONS")) {
                    String[] stringArrayExtra = intentMo4946b.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    if (stringArrayExtra == null) {
                        stringArrayExtra = new String[0];
                    }
                    AbstractC3537a.m14455v(m11092j(), stringArrayExtra, i11);
                    return;
                }
            }
        }
        AbstractC3537a.m14459z(m11092j(), intentMo4946b, i11, bundle);
    }

    /* JADX INFO: renamed from: m */
    public final void m11097m(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C2842n c2842nM11115e = new C2842n(context).m11114d("launchedKeys", this.f10181f).m11115e("keyToRequestCode", this.f10179d);
        Map map = this.f10183h;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (this.f10181f.contains((String) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        c2842nM11115e.m11116f("keyToParamsForFallbackCallback", linkedHashMap).m11112b("pendingResult", this.f10184i).m11113c("random", this.f10177b).m11117h();
    }

    /* JADX INFO: renamed from: n */
    public final AbstractC2834f m11098n(final String key, InterfaceC3752m lifecycleOwner, InterfaceC2832d contract, InterfaceC2833e fallbackCallback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(contract, "contract");
        Intrinsics.checkNotNullParameter(fallbackCallback, "fallbackCallback");
        AbstractC3745f lifecycle = lifecycleOwner.getLifecycle();
        this.f10182g.put(key, new a(fallbackCallback, null, contract));
        if (this.f10179d.get(key) == null) {
            int iM11091i = m11091i();
            this.f10178c.put(Integer.valueOf(iM11091i), key);
            this.f10179d.put(key, Integer.valueOf(iM11091i));
            Unit unit = Unit.f30640a;
        }
        InterfaceC3748i interfaceC3748i = new InterfaceC3748i() { // from class: X6.i
            @Override // androidx.lifecycle.InterfaceC3748i
            /* JADX INFO: renamed from: a */
            public final void mo6378a(InterfaceC3752m interfaceC3752m, AbstractC3745f.a aVar) {
                C2839k.m11094o(this.f10171a, key, interfaceC3752m, aVar);
            }
        };
        b bVar = (b) this.f10180e.get(key);
        if (bVar == null) {
            bVar = new b(lifecycle);
        }
        bVar.m11104a(interfaceC3748i);
        this.f10180e.put(key, bVar);
        return new d(contract, this, key, fallbackCallback);
    }

    /* JADX INFO: renamed from: p */
    public final void m11099p(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C2842n c2842n = new C2842n(context);
        ArrayList arrayListM11120l = c2842n.m11120l("launchedKeys");
        if (arrayListM11120l != null) {
            this.f10181f = arrayListM11120l;
        }
        Map mapM11122n = c2842n.m11122n("keyToParamsForFallbackCallback");
        if (mapM11122n != null) {
            this.f10183h.putAll(mapM11122n);
        }
        Bundle bundleM11118i = c2842n.m11118i("pendingResult");
        if (bundleM11118i != null) {
            this.f10184i.putAll(bundleM11118i);
        }
        Serializable serializableM11119k = c2842n.m11119k("random");
        if (serializableM11119k != null) {
            this.f10177b = (Random) serializableM11119k;
        }
        Map mapM11121m = c2842n.m11121m("keyToRequestCode");
        if (mapM11121m != null) {
            for (Map.Entry entry : mapM11121m.entrySet()) {
                String str = (String) entry.getKey();
                int iIntValue = ((Number) entry.getValue()).intValue();
                this.f10179d.put(str, Integer.valueOf(iIntValue));
                this.f10178c.put(Integer.valueOf(iIntValue), str);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m11100q(String key) {
        Integer num;
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.f10181f.contains(key) && (num = (Integer) this.f10179d.remove(key)) != null) {
        }
        this.f10182g.remove(key);
        if (this.f10184i.containsKey(key)) {
            Bundle bundle = this.f10184i;
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + key + " : " + (Build.VERSION.SDK_INT >= 33 ? (Parcelable) bundle.getParcelable(key, C3312a.class) : bundle.getParcelable(key)));
            this.f10184i.remove(key);
        }
        b bVar = (b) this.f10180e.get(key);
        if (bVar != null) {
            bVar.m11105b();
        }
    }
}
