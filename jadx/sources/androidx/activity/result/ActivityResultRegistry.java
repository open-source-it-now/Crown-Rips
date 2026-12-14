package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.core.app.AbstractC3538b;
import androidx.lifecycle.AbstractC3745f;
import androidx.lifecycle.InterfaceC3748i;
import androidx.lifecycle.InterfaceC3752m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.random.AbstractC8048d;
import p362e.AbstractC6087a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ActivityResultRegistry {

    /* JADX INFO: renamed from: a */
    private final Map f11653a = new HashMap();

    /* JADX INFO: renamed from: b */
    final Map f11654b = new HashMap();

    /* JADX INFO: renamed from: c */
    private final Map f11655c = new HashMap();

    /* JADX INFO: renamed from: d */
    ArrayList f11656d = new ArrayList();

    /* JADX INFO: renamed from: e */
    final transient Map f11657e = new HashMap();

    /* JADX INFO: renamed from: f */
    final Map f11658f = new HashMap();

    /* JADX INFO: renamed from: g */
    final Bundle f11659g = new Bundle();

    /* JADX INFO: renamed from: androidx.activity.result.ActivityResultRegistry$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3308a extends AbstractC3314c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f11664a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC6087a f11665b;

        C3308a(String str, AbstractC6087a abstractC6087a) {
            this.f11664a = str;
            this.f11665b = abstractC6087a;
        }

        @Override // androidx.activity.result.AbstractC3314c
        /* JADX INFO: renamed from: a */
        public AbstractC6087a mo12722a() {
            return this.f11665b;
        }

        @Override // androidx.activity.result.AbstractC3314c
        /* JADX INFO: renamed from: c */
        public void mo12723c(Object obj, AbstractC3538b abstractC3538b) throws Exception {
            Integer num = (Integer) ActivityResultRegistry.this.f11654b.get(this.f11664a);
            if (num != null) {
                ActivityResultRegistry.this.f11656d.add(this.f11664a);
                try {
                    ActivityResultRegistry.this.mo12648f(num.intValue(), this.f11665b, obj, abstractC3538b);
                    return;
                } catch (Exception e10) {
                    ActivityResultRegistry.this.f11656d.remove(this.f11664a);
                    throw e10;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.f11665b + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // androidx.activity.result.AbstractC3314c
        /* JADX INFO: renamed from: d */
        public void mo12724d() {
            ActivityResultRegistry.this.m12721l(this.f11664a);
        }
    }

    /* JADX INFO: renamed from: androidx.activity.result.ActivityResultRegistry$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3309b extends AbstractC3314c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f11667a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC6087a f11668b;

        C3309b(String str, AbstractC6087a abstractC6087a) {
            this.f11667a = str;
            this.f11668b = abstractC6087a;
        }

        @Override // androidx.activity.result.AbstractC3314c
        /* JADX INFO: renamed from: a */
        public AbstractC6087a mo12722a() {
            return this.f11668b;
        }

        @Override // androidx.activity.result.AbstractC3314c
        /* JADX INFO: renamed from: c */
        public void mo12723c(Object obj, AbstractC3538b abstractC3538b) throws Exception {
            Integer num = (Integer) ActivityResultRegistry.this.f11654b.get(this.f11667a);
            if (num != null) {
                ActivityResultRegistry.this.f11656d.add(this.f11667a);
                try {
                    ActivityResultRegistry.this.mo12648f(num.intValue(), this.f11668b, obj, abstractC3538b);
                    return;
                } catch (Exception e10) {
                    ActivityResultRegistry.this.f11656d.remove(this.f11667a);
                    throw e10;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.f11668b + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // androidx.activity.result.AbstractC3314c
        /* JADX INFO: renamed from: d */
        public void mo12724d() {
            ActivityResultRegistry.this.m12721l(this.f11667a);
        }
    }

    /* JADX INFO: renamed from: androidx.activity.result.ActivityResultRegistry$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class C3310c {

        /* JADX INFO: renamed from: a */
        final InterfaceC3313b f11670a;

        /* JADX INFO: renamed from: b */
        final AbstractC6087a f11671b;

        C3310c(InterfaceC3313b interfaceC3313b, AbstractC6087a abstractC6087a) {
            this.f11670a = interfaceC3313b;
            this.f11671b = abstractC6087a;
        }
    }

    /* JADX INFO: renamed from: androidx.activity.result.ActivityResultRegistry$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class C3311d {

        /* JADX INFO: renamed from: a */
        final AbstractC3745f f11672a;

        /* JADX INFO: renamed from: b */
        private final ArrayList f11673b = new ArrayList();

        C3311d(AbstractC3745f abstractC3745f) {
            this.f11672a = abstractC3745f;
        }

        /* JADX INFO: renamed from: a */
        void m12725a(InterfaceC3748i interfaceC3748i) {
            this.f11672a.mo16258a(interfaceC3748i);
            this.f11673b.add(interfaceC3748i);
        }

        /* JADX INFO: renamed from: b */
        void m12726b() {
            Iterator it = this.f11673b.iterator();
            while (it.hasNext()) {
                this.f11672a.mo16261d((InterfaceC3748i) it.next());
            }
            this.f11673b.clear();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m12711a(int i10, String str) {
        this.f11653a.put(Integer.valueOf(i10), str);
        this.f11654b.put(str, Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: d */
    private void m12712d(String str, int i10, Intent intent, C3310c c3310c) {
        if (c3310c == null || c3310c.f11670a == null || !this.f11656d.contains(str)) {
            this.f11658f.remove(str);
            this.f11659g.putParcelable(str, new C3312a(i10, intent));
        } else {
            c3310c.f11670a.mo11081a(c3310c.f11671b.mo16131c(i10, intent));
            this.f11656d.remove(str);
        }
    }

    /* JADX INFO: renamed from: e */
    private int m12713e() {
        int iMo34678e = AbstractC8048d.f30757a.mo34678e(2147418112);
        while (true) {
            int i10 = iMo34678e + 65536;
            if (!this.f11653a.containsKey(Integer.valueOf(i10))) {
                return i10;
            }
            iMo34678e = AbstractC8048d.f30757a.mo34678e(2147418112);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m12714k(String str) {
        if (((Integer) this.f11654b.get(str)) != null) {
            return;
        }
        m12711a(m12713e(), str);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m12715b(int i10, int i11, Intent intent) {
        String str = (String) this.f11653a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        m12712d(str, i11, intent, (C3310c) this.f11657e.get(str));
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m12716c(int i10, Object obj) {
        InterfaceC3313b interfaceC3313b;
        String str = (String) this.f11653a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        C3310c c3310c = (C3310c) this.f11657e.get(str);
        if (c3310c == null || (interfaceC3313b = c3310c.f11670a) == null) {
            this.f11659g.remove(str);
            this.f11658f.put(str, obj);
            return true;
        }
        if (!this.f11656d.remove(str)) {
            return true;
        }
        interfaceC3313b.mo11081a(obj);
        return true;
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo12648f(int i10, AbstractC6087a abstractC6087a, Object obj, AbstractC3538b abstractC3538b);

    /* JADX INFO: renamed from: g */
    public final void m12717g(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        this.f11656d = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        this.f11659g.putAll(bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
        for (int i10 = 0; i10 < stringArrayList.size(); i10++) {
            String str = stringArrayList.get(i10);
            if (this.f11654b.containsKey(str)) {
                Integer num = (Integer) this.f11654b.remove(str);
                if (!this.f11659g.containsKey(str)) {
                    this.f11653a.remove(num);
                }
            }
            m12711a(integerArrayList.get(i10).intValue(), stringArrayList.get(i10));
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m12718h(Bundle bundle) {
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f11654b.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f11654b.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f11656d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) this.f11659g.clone());
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC3314c m12719i(final String str, InterfaceC3752m interfaceC3752m, final AbstractC6087a abstractC6087a, final InterfaceC3313b interfaceC3313b) {
        AbstractC3745f lifecycle = interfaceC3752m.getLifecycle();
        if (lifecycle.mo16259b().m16270b(AbstractC3745f.b.STARTED)) {
            throw new IllegalStateException("LifecycleOwner " + interfaceC3752m + " is attempting to register while current state is " + lifecycle.mo16259b() + ". LifecycleOwners must call register before they are STARTED.");
        }
        m12714k(str);
        C3311d c3311d = (C3311d) this.f11655c.get(str);
        if (c3311d == null) {
            c3311d = new C3311d(lifecycle);
        }
        c3311d.m12725a(new InterfaceC3748i() { // from class: androidx.activity.result.ActivityResultRegistry.1
            @Override // androidx.lifecycle.InterfaceC3748i
            /* JADX INFO: renamed from: a */
            public void mo6378a(InterfaceC3752m interfaceC3752m2, AbstractC3745f.a aVar) {
                if (!AbstractC3745f.a.ON_START.equals(aVar)) {
                    if (AbstractC3745f.a.ON_STOP.equals(aVar)) {
                        ActivityResultRegistry.this.f11657e.remove(str);
                        return;
                    } else {
                        if (AbstractC3745f.a.ON_DESTROY.equals(aVar)) {
                            ActivityResultRegistry.this.m12721l(str);
                            return;
                        }
                        return;
                    }
                }
                ActivityResultRegistry.this.f11657e.put(str, new C3310c(interfaceC3313b, abstractC6087a));
                if (ActivityResultRegistry.this.f11658f.containsKey(str)) {
                    Object obj = ActivityResultRegistry.this.f11658f.get(str);
                    ActivityResultRegistry.this.f11658f.remove(str);
                    interfaceC3313b.mo11081a(obj);
                }
                C3312a c3312a = (C3312a) ActivityResultRegistry.this.f11659g.getParcelable(str);
                if (c3312a != null) {
                    ActivityResultRegistry.this.f11659g.remove(str);
                    interfaceC3313b.mo11081a(abstractC6087a.mo16131c(c3312a.m12729b(), c3312a.m12728a()));
                }
            }
        });
        this.f11655c.put(str, c3311d);
        return new C3308a(str, abstractC6087a);
    }

    /* JADX INFO: renamed from: j */
    public final AbstractC3314c m12720j(String str, AbstractC6087a abstractC6087a, InterfaceC3313b interfaceC3313b) {
        m12714k(str);
        this.f11657e.put(str, new C3310c(interfaceC3313b, abstractC6087a));
        if (this.f11658f.containsKey(str)) {
            Object obj = this.f11658f.get(str);
            this.f11658f.remove(str);
            interfaceC3313b.mo11081a(obj);
        }
        C3312a c3312a = (C3312a) this.f11659g.getParcelable(str);
        if (c3312a != null) {
            this.f11659g.remove(str);
            interfaceC3313b.mo11081a(abstractC6087a.mo16131c(c3312a.m12729b(), c3312a.m12728a()));
        }
        return new C3309b(str, abstractC6087a);
    }

    /* JADX INFO: renamed from: l */
    final void m12721l(String str) {
        Integer num;
        if (!this.f11656d.contains(str) && (num = (Integer) this.f11654b.remove(str)) != null) {
            this.f11653a.remove(num);
        }
        this.f11657e.remove(str);
        if (this.f11658f.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f11658f.get(str));
            this.f11658f.remove(str);
        }
        if (this.f11659g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f11659g.getParcelable(str));
            this.f11659g.remove(str);
        }
        C3311d c3311d = (C3311d) this.f11655c.get(str);
        if (c3311d != null) {
            c3311d.m12726b();
            this.f11655c.remove(str);
        }
    }
}
