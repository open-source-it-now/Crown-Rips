package p583v6;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import androidx.core.app.AbstractC3537a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p007A6.C0030b;
import p007A6.InterfaceC0032d;
import p043D6.InterfaceC0444a;
import p043D6.InterfaceC0447d;
import p043D6.InterfaceC0449f;
import p055E6.InterfaceC0528b;
import p208R3.InterfaceC2152f;
import p208R3.InterfaceC2153g;
import p223S6.C2309b;
import p223S6.EnumC2311d;
import p223S6.InterfaceC2308a;
import p223S6.InterfaceC2310c;
import p462l8.AbstractC8213r;
import p627z.AbstractC9471b;

/* JADX INFO: renamed from: v6.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C9248f implements InterfaceC0447d, InterfaceC2308a, InterfaceC0449f {

    /* JADX INFO: renamed from: a */
    private final Context f34770a;

    /* JADX INFO: renamed from: b */
    private InterfaceC0444a f34771b;

    /* JADX INFO: renamed from: c */
    private boolean f34772c;

    /* JADX INFO: renamed from: d */
    private InterfaceC2310c f34773d;

    /* JADX INFO: renamed from: e */
    private String[] f34774e;

    /* JADX INFO: renamed from: f */
    private final Queue f34775f;

    /* JADX INFO: renamed from: g */
    private InterfaceC2310c f34776g;

    /* JADX INFO: renamed from: h */
    private SharedPreferences f34777h;

    public C9248f(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f34770a = context;
        this.f34775f = new LinkedList();
    }

    /* JADX INFO: renamed from: A */
    private final C2309b m39661A(String str, int i10) {
        EnumC2311d enumC2311d;
        if (i10 == 0) {
            enumC2311d = EnumC2311d.GRANTED;
        } else {
            enumC2311d = m39682x(str) ? EnumC2311d.DENIED : EnumC2311d.UNDETERMINED;
        }
        boolean z10 = true;
        if (enumC2311d == EnumC2311d.DENIED && m39664E(str)) {
            z10 = false;
        }
        return new C2309b(enumC2311d, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final void m39662C(InterfaceC0032d interfaceC0032d, Map permissionsMap) {
        boolean z10;
        boolean z11;
        String strM9056b;
        Intrinsics.checkNotNullParameter(permissionsMap, "permissionsMap");
        boolean z12 = false;
        if (!permissionsMap.isEmpty()) {
            Iterator it = permissionsMap.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = true;
                    break;
                } else if (((C2309b) ((Map.Entry) it.next()).getValue()).m9053b() != EnumC2311d.GRANTED) {
                    z10 = false;
                    break;
                }
            }
        } else {
            z10 = true;
            break;
        }
        if (permissionsMap.isEmpty()) {
            z11 = false;
        } else {
            if (!permissionsMap.isEmpty()) {
                Iterator it2 = permissionsMap.entrySet().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((C2309b) ((Map.Entry) it2.next()).getValue()).m9053b() != EnumC2311d.DENIED) {
                            z11 = false;
                        }
                    }
                }
            }
            z11 = true;
        }
        if (!permissionsMap.isEmpty()) {
            Iterator it3 = permissionsMap.entrySet().iterator();
            do {
                if (!it3.hasNext()) {
                    z12 = true;
                    break;
                }
            } while (((C2309b) ((Map.Entry) it3.next()).getValue()).m9052a());
        } else {
            z12 = true;
            break;
        }
        Bundle bundle = new Bundle();
        bundle.putString("expires", "never");
        if (z10) {
            strM9056b = EnumC2311d.GRANTED.m9056b();
        } else {
            strM9056b = z11 ? EnumC2311d.DENIED.m9056b() : EnumC2311d.UNDETERMINED.m9056b();
        }
        bundle.putString("status", strM9056b);
        bundle.putBoolean("canAskAgain", z12);
        bundle.putBoolean("granted", z10);
        interfaceC0032d.resolve(bundle);
    }

    /* JADX INFO: renamed from: D */
    private final boolean m39663D() {
        return Settings.System.canWrite(this.f34770a.getApplicationContext());
    }

    /* JADX INFO: renamed from: E */
    private final boolean m39664E(String str) {
        SharedPreferences sharedPreferences = this.f34777h;
        if (sharedPreferences == null) {
            Intrinsics.m34635t("mAskedPermissionsCache");
            sharedPreferences = null;
        }
        return sharedPreferences.getBoolean(m39679t(str), false);
    }

    /* JADX INFO: renamed from: F */
    private final boolean m39665F(String str) {
        if (Intrinsics.m34617b(str, "android.permission.WRITE_SETTINGS")) {
            return m39663D();
        }
        return m39683y(str) == 0;
    }

    /* JADX INFO: renamed from: G */
    private final Map m39666G(String[] strArr, int[] iArr) {
        HashMap map = new HashMap();
        for (Pair pair : AbstractC7967j.m34481Y0(iArr, strArr)) {
            int iIntValue = ((Number) pair.getFirst()).intValue();
            String str = (String) pair.getSecond();
            map.put(str, m39661A(str, iIntValue));
        }
        return map;
    }

    /* JADX INFO: renamed from: H */
    private final void m39667H(String str, boolean z10) {
        SharedPreferences sharedPreferences = this.f34777h;
        if (sharedPreferences == null) {
            Intrinsics.m34635t("mAskedPermissionsCache");
            sharedPreferences = null;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean(m39679t(str), z10);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: J */
    private final InterfaceC2310c m39668J(final InterfaceC2310c interfaceC2310c) {
        return new InterfaceC2310c() { // from class: v6.e
            @Override // p223S6.InterfaceC2310c
            /* JADX INFO: renamed from: a */
            public final void mo9054a(Map map) {
                C9248f.m39669K(interfaceC2310c, this, map);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final void m39669K(InterfaceC2310c interfaceC2310c, C9248f c9248f, Map map) {
        Intrinsics.m34619d(map);
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC7944L.m34329e(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            String str = (String) entry.getKey();
            C2309b c2309b = (C2309b) entry.getValue();
            if (c2309b.m9053b() == EnumC2311d.DENIED) {
                Intrinsics.m34619d(str);
                boolean zM39685I = c9248f.m39685I(str);
                c9248f.m39667H(str, !zM39685I);
                c2309b = new C2309b(c2309b.m9053b(), zM39685I);
            } else {
                Intrinsics.m34619d(str);
                c9248f.m39667H(str, false);
            }
            linkedHashMap.put(key, c2309b);
        }
        interfaceC2310c.mo9054a(linkedHashMap);
    }

    /* JADX INFO: renamed from: n */
    private final void m39675n(String[] strArr) {
        SharedPreferences sharedPreferences = this.f34777h;
        if (sharedPreferences == null) {
            Intrinsics.m34635t("mAskedPermissionsCache");
            sharedPreferences = null;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        for (String str : strArr) {
            editorEdit.putBoolean(str, true);
        }
        editorEdit.commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final void m39676q(C9248f c9248f, InterfaceC2310c interfaceC2310c, Map map) {
        int i10 = c9248f.m39663D() ? 0 : -1;
        Intrinsics.m34619d(map);
        map.put("android.permission.WRITE_SETTINGS", c9248f.m39661A("android.permission.WRITE_SETTINGS", i10));
        interfaceC2310c.mo9054a(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final void m39677r(C9248f c9248f, InterfaceC0032d interfaceC0032d, String[] strArr, Map map) {
        c9248f.mo9050d(interfaceC0032d, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    /* JADX INFO: renamed from: s */
    private final void m39678s() {
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse("package:" + this.f34770a.getPackageName()));
        intent.addFlags(268435456);
        this.f34772c = true;
        this.f34770a.startActivity(intent);
    }

    /* JADX INFO: renamed from: t */
    private final String m39679t(String str) {
        return "blocked:" + str;
    }

    /* JADX INFO: renamed from: u */
    private final InterfaceC2153g m39680u() {
        return new InterfaceC2153g() { // from class: v6.b
            @Override // p208R3.InterfaceC2153g
            public final boolean onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
                return C9248f.m39681v(this.f34764a, i10, strArr, iArr);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final boolean m39681v(C9248f c9248f, int i10, String[] receivePermissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(receivePermissions, "receivePermissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (i10 != 13) {
            return false;
        }
        synchronized (c9248f) {
            try {
                InterfaceC2310c interfaceC2310c = c9248f.f34776g;
                if (interfaceC2310c == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                interfaceC2310c.mo9054a(c9248f.m39666G(receivePermissions, grantResults));
                c9248f.f34776g = null;
                Pair pair = (Pair) c9248f.f34775f.poll();
                if (pair != null) {
                    InterfaceC0444a interfaceC0444a = c9248f.f34771b;
                    Activity activityMo1711a = interfaceC0444a != null ? interfaceC0444a.mo1711a() : null;
                    InterfaceC2152f interfaceC2152f = activityMo1711a instanceof InterfaceC2152f ? (InterfaceC2152f) activityMo1711a : null;
                    if (interfaceC2152f != null) {
                        c9248f.f34776g = (InterfaceC2310c) pair.m34240d();
                        interfaceC2152f.mo8223f((String[]) pair.m34239c(), 13, c9248f.m39680u());
                        return false;
                    }
                    InterfaceC2310c interfaceC2310c2 = (InterfaceC2310c) pair.m34240d();
                    String[] strArr = (String[]) pair.m34239c();
                    int length = ((Object[]) pair.m34239c()).length;
                    int[] iArr = new int[length];
                    for (int i11 = 0; i11 < length; i11++) {
                        iArr[i11] = -1;
                    }
                    interfaceC2310c2.mo9054a(c9248f.m39666G(strArr, iArr));
                    for (Pair pair2 : c9248f.f34775f) {
                        InterfaceC2310c interfaceC2310c3 = (InterfaceC2310c) pair2.m34240d();
                        String[] strArr2 = (String[]) pair2.m34239c();
                        int length2 = ((Object[]) pair2.m34239c()).length;
                        int[] iArr2 = new int[length2];
                        for (int i12 = 0; i12 < length2; i12++) {
                            iArr2[i12] = -1;
                        }
                        interfaceC2310c3.mo9054a(c9248f.m39666G(strArr2, iArr2));
                    }
                    c9248f.f34775f.clear();
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    private final boolean m39682x(String str) {
        SharedPreferences sharedPreferences = this.f34777h;
        if (sharedPreferences == null) {
            Intrinsics.m34635t("mAskedPermissionsCache");
            sharedPreferences = null;
        }
        return sharedPreferences.getBoolean(str, false);
    }

    /* JADX INFO: renamed from: y */
    private final int m39683y(String str) {
        Activity activityMo1711a;
        InterfaceC0444a interfaceC0444a = this.f34771b;
        return (interfaceC0444a == null || (activityMo1711a = interfaceC0444a.mo1711a()) == null || !(activityMo1711a instanceof InterfaceC2152f)) ? m39689z(str) : AbstractC9471b.m40252a(activityMo1711a, str);
    }

    /* JADX INFO: renamed from: B */
    public void m39684B(InterfaceC2310c responseListener, String... permissions) {
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        ArrayList arrayList = new ArrayList(permissions.length);
        for (String str : permissions) {
            arrayList.add(Integer.valueOf(m39665F(str) ? 0 : -1));
        }
        responseListener.mo9054a(m39666G(permissions, CollectionsKt.m34261S0(arrayList)));
    }

    /* JADX INFO: renamed from: I */
    protected boolean m39685I(String permission) {
        Activity activityMo1711a;
        Intrinsics.checkNotNullParameter(permission, "permission");
        InterfaceC0444a interfaceC0444a = this.f34771b;
        return (interfaceC0444a == null || (activityMo1711a = interfaceC0444a.mo1711a()) == null || !AbstractC3537a.m14458y(activityMo1711a, permission)) ? false : true;
    }

    @Override // p043D6.InterfaceC0447d
    /* JADX INFO: renamed from: c */
    public List mo1713c() {
        return CollectionsKt.m34519e(InterfaceC2308a.class);
    }

    @Override // p223S6.InterfaceC2308a
    /* JADX INFO: renamed from: d */
    public void mo9050d(final InterfaceC0032d promise, String... permissions) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        m39684B(new InterfaceC2310c() { // from class: v6.c
            @Override // p223S6.InterfaceC2310c
            /* JADX INFO: renamed from: a */
            public final void mo9054a(Map map) {
                C9248f.m39662C(promise, map);
            }
        }, (String[]) Arrays.copyOf(permissions, permissions.length));
    }

    @Override // p223S6.InterfaceC2308a
    /* JADX INFO: renamed from: e */
    public void mo9051e(final InterfaceC0032d promise, final String... permissions) {
        Intrinsics.checkNotNullParameter(promise, "promise");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        m39687p(new InterfaceC2310c() { // from class: v6.a
            @Override // p223S6.InterfaceC2310c
            /* JADX INFO: renamed from: a */
            public final void mo9054a(Map map) {
                C9248f.m39677r(this.f34761a, promise, permissions, map);
            }
        }, (String[]) Arrays.copyOf(permissions, permissions.length));
    }

    @Override // p043D6.InterfaceC0454k
    /* JADX INFO: renamed from: h */
    public void mo1738h(C0030b moduleRegistry) {
        Intrinsics.checkNotNullParameter(moduleRegistry, "moduleRegistry");
        InterfaceC0444a interfaceC0444a = (InterfaceC0444a) moduleRegistry.m114b(InterfaceC0444a.class);
        if (interfaceC0444a == null) {
            throw new IllegalStateException("Couldn't find implementation for ActivityProvider.");
        }
        this.f34771b = interfaceC0444a;
        ((InterfaceC0528b) moduleRegistry.m114b(InterfaceC0528b.class)).mo2120b(this);
        this.f34777h = this.f34770a.getApplicationContext().getSharedPreferences("expo.modules.permissions.asked", 0);
    }

    /* JADX INFO: renamed from: o */
    protected void m39686o(String[] permissions, InterfaceC2310c listener) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(listener, "listener");
        m39688w((String[]) Arrays.copyOf(permissions, permissions.length), listener);
    }

    @Override // p043D6.InterfaceC0449f
    public void onHostResume() {
        if (this.f34772c) {
            this.f34772c = false;
            InterfaceC2310c interfaceC2310c = this.f34773d;
            Intrinsics.m34619d(interfaceC2310c);
            String[] strArr = this.f34774e;
            Intrinsics.m34619d(strArr);
            this.f34773d = null;
            this.f34774e = null;
            if (strArr.length == 0) {
                interfaceC2310c.mo9054a(new LinkedHashMap());
            } else {
                m39686o(strArr, interfaceC2310c);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public void m39687p(final InterfaceC2310c responseListener, String... permissions) {
        Intrinsics.checkNotNullParameter(responseListener, "responseListener");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        if (permissions.length == 0) {
            responseListener.mo9054a(new LinkedHashMap());
            return;
        }
        if (!AbstractC7967j.m34436C(permissions, "android.permission.WRITE_SETTINGS")) {
            m39686o(permissions, m39668J(responseListener));
            return;
        }
        List listR0 = AbstractC7967j.m34467R0(permissions);
        listR0.remove("android.permission.WRITE_SETTINGS");
        String[] strArr = (String[]) listR0.toArray(new String[0]);
        InterfaceC2310c interfaceC2310c = new InterfaceC2310c() { // from class: v6.d
            @Override // p223S6.InterfaceC2310c
            /* JADX INFO: renamed from: a */
            public final void mo9054a(Map map) {
                C9248f.m39676q(this.f34766a, responseListener, map);
            }
        };
        if (m39663D()) {
            if (strArr.length == 0) {
                interfaceC2310c.mo9054a(new LinkedHashMap());
                return;
            } else {
                m39686o(strArr, m39668J(interfaceC2310c));
                return;
            }
        }
        if (this.f34773d != null) {
            throw new IllegalStateException("Another permissions request is in progress. Await the old request and then try again.");
        }
        this.f34773d = interfaceC2310c;
        this.f34774e = strArr;
        m39675n(new String[]{"android.permission.WRITE_SETTINGS"});
        m39678s();
    }

    /* JADX INFO: renamed from: w */
    protected final void m39688w(String[] permissions, InterfaceC2310c listener) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(listener, "listener");
        m39675n(permissions);
        InterfaceC0444a interfaceC0444a = this.f34771b;
        ComponentCallbacks2 componentCallbacks2Mo1711a = interfaceC0444a != null ? interfaceC0444a.mo1711a() : null;
        if (!(componentCallbacks2Mo1711a instanceof InterfaceC2152f)) {
            int length = permissions.length;
            int[] iArr = new int[length];
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = -1;
            }
            listener.mo9054a(m39666G(permissions, iArr));
            return;
        }
        synchronized (this) {
            try {
                if (this.f34776g != null) {
                    this.f34775f.add(AbstractC8213r.m35247a(permissions, listener));
                } else {
                    this.f34776g = listener;
                    ((InterfaceC2152f) componentCallbacks2Mo1711a).mo8223f(permissions, 13, m39680u());
                    Unit unit = Unit.f30640a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: z */
    protected int m39689z(String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        return AbstractC9471b.m40252a(this.f34770a, permission);
    }

    @Override // p043D6.InterfaceC0449f
    public void onHostDestroy() {
    }

    @Override // p043D6.InterfaceC0449f
    public void onHostPause() {
    }
}
