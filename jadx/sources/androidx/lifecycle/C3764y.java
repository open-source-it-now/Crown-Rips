package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.savedstate.C3874a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p096I.AbstractC0898c;
import p226S9.InterfaceC2334n;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: androidx.lifecycle.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3764y {

    /* JADX INFO: renamed from: f */
    public static final a f14960f = new a(null);

    /* JADX INFO: renamed from: g */
    private static final Class[] f14961g = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* JADX INFO: renamed from: a */
    private final Map f14962a;

    /* JADX INFO: renamed from: b */
    private final Map f14963b;

    /* JADX INFO: renamed from: c */
    private final Map f14964c;

    /* JADX INFO: renamed from: d */
    private final Map f14965d;

    /* JADX INFO: renamed from: e */
    private final C3874a.c f14966e;

    /* JADX INFO: renamed from: androidx.lifecycle.y$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C3764y m16309a(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                if (bundle2 == null) {
                    return new C3764y();
                }
                HashMap map = new HashMap();
                for (String key : bundle2.keySet()) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    map.put(key, bundle2.get(key));
                }
                return new C3764y(map);
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
            if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
                throw new IllegalStateException("Invalid bundle passed as restored state");
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = parcelableArrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = parcelableArrayList.get(i10);
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.String");
                linkedHashMap.put((String) obj, parcelableArrayList2.get(i10));
            }
            return new C3764y(linkedHashMap);
        }

        /* JADX INFO: renamed from: b */
        public final boolean m16310b(Object obj) {
            if (obj == null) {
                return true;
            }
            for (Class cls : C3764y.f14961g) {
                Intrinsics.m34619d(cls);
                if (cls.isInstance(obj)) {
                    return true;
                }
            }
            return false;
        }

        private a() {
        }
    }

    public C3764y(Map initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f14962a = linkedHashMap;
        this.f14963b = new LinkedHashMap();
        this.f14964c = new LinkedHashMap();
        this.f14965d = new LinkedHashMap();
        this.f14966e = new C3874a.c() { // from class: androidx.lifecycle.x
            @Override // androidx.savedstate.C3874a.c
            /* JADX INFO: renamed from: a */
            public final Bundle mo12689a() {
                return C3764y.m16306d(this.f14959a);
            }
        };
        linkedHashMap.putAll(initialState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Bundle m16306d(C3764y this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        for (Map.Entry entry : AbstractC7944L.m34344t(this$0.f14963b).entrySet()) {
            this$0.m16308e((String) entry.getKey(), ((C3874a.c) entry.getValue()).mo12689a());
        }
        Set<String> setKeySet = this$0.f14962a.keySet();
        ArrayList arrayList = new ArrayList(setKeySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str : setKeySet) {
            arrayList.add(str);
            arrayList2.add(this$0.f14962a.get(str));
        }
        return AbstractC0898c.m3439a(AbstractC8213r.m35247a("keys", arrayList), AbstractC8213r.m35247a("values", arrayList2));
    }

    /* JADX INFO: renamed from: c */
    public final C3874a.c m16307c() {
        return this.f14966e;
    }

    /* JADX INFO: renamed from: e */
    public final void m16308e(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!f14960f.m16310b(obj)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Can't put value with type ");
            Intrinsics.m34619d(obj);
            sb2.append(obj.getClass());
            sb2.append(" into saved state");
            throw new IllegalArgumentException(sb2.toString());
        }
        Object obj2 = this.f14964c.get(key);
        C3758s c3758s = obj2 instanceof C3758s ? (C3758s) obj2 : null;
        if (c3758s != null) {
            c3758s.mo16224n(obj);
        } else {
            this.f14962a.put(key, obj);
        }
        InterfaceC2334n interfaceC2334n = (InterfaceC2334n) this.f14965d.get(key);
        if (interfaceC2334n == null) {
            return;
        }
        interfaceC2334n.setValue(obj);
    }

    public C3764y() {
        this.f14962a = new LinkedHashMap();
        this.f14963b = new LinkedHashMap();
        this.f14964c = new LinkedHashMap();
        this.f14965d = new LinkedHashMap();
        this.f14966e = new C3874a.c() { // from class: androidx.lifecycle.x
            @Override // androidx.savedstate.C3874a.c
            /* JADX INFO: renamed from: a */
            public final Bundle mo12689a() {
                return C3764y.m16306d(this.f14959a);
            }
        };
    }
}
