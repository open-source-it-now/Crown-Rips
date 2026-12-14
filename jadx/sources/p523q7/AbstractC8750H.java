package p523q7;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import java.io.File;
import java.lang.annotation.Annotation;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8067g;
import kotlin.reflect.InterfaceC8070j;
import kotlin.reflect.InterfaceC8073m;
import p045D8.AbstractC0464c;
import p057E8.AbstractC0549a;
import p409h8.C6750h;
import p409h8.C6753k;
import p409h8.C6755m;
import p409h8.InterfaceC6754l;
import p447k7.InterfaceC7906a;
import p447k7.InterfaceC7910e;
import p462l8.AbstractC8213r;
import p597w8.AbstractC9303a;

/* JADX INFO: renamed from: q7.H */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8750H {
    /* JADX INFO: renamed from: a */
    private static final String m37476a(C6755m c6755m) {
        C6750h c6750h;
        C6750h[] c6750hArrM29596b = c6755m.m29596b();
        int length = c6750hArrM29596b.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                c6750h = null;
                break;
            }
            c6750h = c6750hArrM29596b[i10];
            if (Intrinsics.m34617b(c6750h.m29593b(), InterfaceC7906a.class)) {
                break;
            }
            i10++;
        }
        if (c6750h == null) {
            return null;
        }
        Object orDefault = c6750h.m29592a().getOrDefault("key", c6755m.m29597c());
        Intrinsics.m34620e(orDefault, "null cannot be cast to non-null type kotlin.String");
        String str = (String) orDefault;
        return str.length() == 0 ? c6755m.m29597c() : str;
    }

    /* JADX INFO: renamed from: b */
    private static final C6753k m37477b(InterfaceC7910e interfaceC7910e) {
        C6753k introspectionData;
        if (!(interfaceC7910e instanceof InterfaceC6754l) || (introspectionData = ((InterfaceC6754l) interfaceC7910e).getIntrospectionData()) == null) {
            return null;
        }
        return introspectionData;
    }

    /* JADX INFO: renamed from: c */
    public static final void m37478c(WritableArray writableArray, Object obj) {
        Intrinsics.checkNotNullParameter(writableArray, "<this>");
        if (obj == null || (obj instanceof Unit)) {
            writableArray.pushNull();
            return;
        }
        if (obj instanceof ReadableArray) {
            writableArray.pushArray((ReadableArray) obj);
            return;
        }
        if (obj instanceof ReadableMap) {
            writableArray.pushMap((ReadableMap) obj);
            return;
        }
        if (obj instanceof String) {
            writableArray.pushString((String) obj);
            return;
        }
        if (obj instanceof Integer) {
            writableArray.pushInt(((Number) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            writableArray.pushLong(((Number) obj).longValue());
            return;
        }
        if (obj instanceof Number) {
            writableArray.pushDouble(((Number) obj).doubleValue());
            return;
        }
        if (obj instanceof Boolean) {
            writableArray.pushBoolean(((Boolean) obj).booleanValue());
            return;
        }
        throw new IllegalArgumentException("Could not put '" + obj.getClass() + "' to WritableArray");
    }

    /* JADX INFO: renamed from: d */
    public static final void m37479d(WritableMap writableMap, String key, Object obj) {
        Intrinsics.checkNotNullParameter(writableMap, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj == null || (obj instanceof Unit)) {
            writableMap.putNull(key);
            return;
        }
        if (obj instanceof ReadableArray) {
            writableMap.putArray(key, (ReadableArray) obj);
            return;
        }
        if (obj instanceof ReadableMap) {
            writableMap.putMap(key, (ReadableMap) obj);
            return;
        }
        if (obj instanceof String) {
            writableMap.putString(key, (String) obj);
            return;
        }
        if (obj instanceof Integer) {
            writableMap.putInt(key, ((Number) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            writableMap.putLong(key, ((Number) obj).longValue());
            return;
        }
        if (obj instanceof Number) {
            writableMap.putDouble(key, ((Number) obj).doubleValue());
            return;
        }
        if (obj instanceof Boolean) {
            writableMap.putBoolean(key, ((Boolean) obj).booleanValue());
            return;
        }
        throw new IllegalArgumentException("Could not put '" + obj.getClass() + "' to WritableMap");
    }

    /* JADX INFO: renamed from: e */
    public static final WritableArray m37480e(Collection collection, C8751I.a containerProvider) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        WritableArray writableArrayMo37505a = containerProvider.mo37505a();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            m37478c(writableArrayMo37505a, C8751I.f32801a.m37504c(it.next(), containerProvider));
        }
        return writableArrayMo37505a;
    }

    /* JADX INFO: renamed from: f */
    public static final WritableArray m37481f(Pair pair, C8751I.a containerProvider) {
        Intrinsics.checkNotNullParameter(pair, "<this>");
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        WritableArray writableArrayMo37505a = containerProvider.mo37505a();
        C8751I c8751i = C8751I.f32801a;
        Object objM37504c = c8751i.m37504c(pair.m34239c(), containerProvider);
        Object objM37504c2 = c8751i.m37504c(pair.m34240d(), containerProvider);
        m37478c(writableArrayMo37505a, objM37504c);
        m37478c(writableArrayMo37505a, objM37504c2);
        return writableArrayMo37505a;
    }

    /* JADX INFO: renamed from: g */
    public static final WritableArray m37482g(double[] dArr, C8751I.a containerProvider) {
        Intrinsics.checkNotNullParameter(dArr, "<this>");
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        WritableArray writableArrayMo37505a = containerProvider.mo37505a();
        for (double d10 : dArr) {
            writableArrayMo37505a.pushDouble(d10);
        }
        return writableArrayMo37505a;
    }

    /* JADX INFO: renamed from: h */
    public static final WritableArray m37483h(float[] fArr, C8751I.a containerProvider) {
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        WritableArray writableArrayMo37505a = containerProvider.mo37505a();
        for (float f10 : fArr) {
            writableArrayMo37505a.pushDouble(f10);
        }
        return writableArrayMo37505a;
    }

    /* JADX INFO: renamed from: i */
    public static final WritableArray m37484i(int[] iArr, C8751I.a containerProvider) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        WritableArray writableArrayMo37505a = containerProvider.mo37505a();
        for (int i10 : iArr) {
            writableArrayMo37505a.pushInt(i10);
        }
        return writableArrayMo37505a;
    }

    /* JADX INFO: renamed from: j */
    public static final WritableArray m37485j(long[] jArr, C8751I.a containerProvider) {
        Intrinsics.checkNotNullParameter(jArr, "<this>");
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        WritableArray writableArrayMo37505a = containerProvider.mo37505a();
        for (long j10 : jArr) {
            writableArrayMo37505a.pushLong(j10);
        }
        return writableArrayMo37505a;
    }

    /* JADX INFO: renamed from: k */
    public static final WritableArray m37486k(Object[] objArr, C8751I.a containerProvider) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        WritableArray writableArrayMo37505a = containerProvider.mo37505a();
        for (Object obj : objArr) {
            m37478c(writableArrayMo37505a, C8751I.f32801a.m37504c(obj, containerProvider));
        }
        return writableArrayMo37505a;
    }

    /* JADX INFO: renamed from: l */
    public static final WritableArray m37487l(boolean[] zArr, C8751I.a containerProvider) {
        Intrinsics.checkNotNullParameter(zArr, "<this>");
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        WritableArray writableArrayMo37505a = containerProvider.mo37505a();
        for (boolean z10 : zArr) {
            writableArrayMo37505a.pushBoolean(z10);
        }
        return writableArrayMo37505a;
    }

    /* JADX INFO: renamed from: m */
    public static final WritableMap m37488m(Bundle bundle, C8751I.a containerProvider) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        WritableMap writableMapMo37506b = containerProvider.mo37506b();
        for (String str : bundle.keySet()) {
            Object objM37504c = C8751I.f32801a.m37504c(bundle.get(str), containerProvider);
            Intrinsics.m34619d(str);
            m37479d(writableMapMo37506b, str, objM37504c);
        }
        return writableMapMo37506b;
    }

    /* JADX INFO: renamed from: n */
    public static final WritableMap m37489n(Map map, C8751I.a containerProvider) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        WritableMap writableMapMo37506b = containerProvider.mo37506b();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            m37479d(writableMapMo37506b, String.valueOf(key), C8751I.f32801a.m37504c(entry.getValue(), containerProvider));
        }
        return writableMapMo37506b;
    }

    /* JADX INFO: renamed from: o */
    public static final WritableMap m37490o(InterfaceC7910e interfaceC7910e, C8751I.a containerProvider, C6753k c6753k) {
        Object next;
        Intrinsics.checkNotNullParameter(interfaceC7910e, "<this>");
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        WritableMap writableMapMo37506b = containerProvider.mo37506b();
        if (c6753k == null) {
            for (InterfaceC8073m interfaceC8073m : AbstractC0464c.m1768b(AbstractC9303a.m39845e(interfaceC7910e.getClass()))) {
                Iterator it = interfaceC8073m.getAnnotations().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((Annotation) next) instanceof InterfaceC7906a));
                InterfaceC7906a interfaceC7906a = (InterfaceC7906a) next;
                if (interfaceC7906a != null) {
                    String strKey = interfaceC7906a.key();
                    String name = Intrinsics.m34617b(strKey, "") ? null : strKey;
                    if (name == null) {
                        name = interfaceC8073m.getName();
                    }
                    AbstractC0549a.m2219b(interfaceC8073m, true);
                    m37479d(writableMapMo37506b, name, C8751I.f32801a.m37504c(interfaceC8073m.get(interfaceC7910e), containerProvider));
                }
            }
        } else {
            for (C6755m c6755m : c6753k.m29594a()) {
                String strM37476a = m37476a(c6755m);
                if (strM37476a != null) {
                    m37479d(writableMapMo37506b, strM37476a, C8751I.f32801a.m37504c(c6755m.m29595a(interfaceC7910e), containerProvider));
                }
            }
        }
        return writableMapMo37506b;
    }

    /* JADX INFO: renamed from: p */
    public static final Object m37491p(Enum r10) {
        Intrinsics.checkNotNullParameter(r10, "<this>");
        InterfaceC8067g interfaceC8067gM1769c = AbstractC0464c.m1769c(C8010F.m34599b(r10.getClass()));
        if (interfaceC8067gM1769c == null) {
            throw new IllegalArgumentException("Cannot convert enum without the primary constructor to js value");
        }
        if (interfaceC8067gM1769c.getParameters().isEmpty()) {
            return r10.name();
        }
        if (interfaceC8067gM1769c.getParameters().size() != 1) {
            throw new IllegalStateException("Enum '" + r10.getClass() + "' cannot be used as return type (incompatible with JS)");
        }
        String name = ((InterfaceC8070j) CollectionsKt.m34288j0(interfaceC8067gM1769c.getParameters())).getName();
        Intrinsics.m34619d(name);
        for (Object obj : AbstractC0464c.m1767a(C8010F.m34599b(r10.getClass()))) {
            if (Intrinsics.m34617b(((InterfaceC8073m) obj).getName(), name)) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.reflect.KProperty1<kotlin.Enum<*>, *>");
                return ((InterfaceC8073m) obj).get(r10);
            }
        }
        obj = null;
        Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.reflect.KProperty1<kotlin.Enum<*>, *>");
        return ((InterfaceC8073m) obj).get(r10);
    }

    /* JADX INFO: renamed from: q */
    public static final String m37492q(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: r */
    public static final String m37493r(File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    /* JADX INFO: renamed from: s */
    public static final String m37494s(URI uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: t */
    public static final String m37495t(URL url) {
        Intrinsics.checkNotNullParameter(url, "<this>");
        String string = url.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: u */
    public static /* synthetic */ WritableMap m37496u(InterfaceC7910e interfaceC7910e, C8751I.a aVar, C6753k c6753k, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            c6753k = m37477b(interfaceC7910e);
        }
        return m37490o(interfaceC7910e, aVar, c6753k);
    }

    /* JADX INFO: renamed from: v */
    public static final Collection m37497v(Collection collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(C8751I.m37501b(C8751I.f32801a, it.next(), null, true, 2, null));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: w */
    public static final Map m37498w(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : bundle.keySet()) {
            linkedHashMap.put(str, C8751I.m37501b(C8751I.f32801a, bundle.get(str), null, true, 2, null));
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: x */
    public static final Map m37499x(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(AbstractC8213r.m35247a(String.valueOf(entry.getKey()), C8751I.m37501b(C8751I.f32801a, entry.getValue(), null, true, 2, null)));
        }
        return AbstractC7944L.m34342r(arrayList);
    }

    /* JADX INFO: renamed from: y */
    public static final Map m37500y(InterfaceC7910e interfaceC7910e, C6753k c6753k) {
        Object next;
        Intrinsics.checkNotNullParameter(interfaceC7910e, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (c6753k == null) {
            for (InterfaceC8073m interfaceC8073m : AbstractC0464c.m1768b(AbstractC9303a.m39845e(interfaceC7910e.getClass()))) {
                Iterator it = interfaceC8073m.getAnnotations().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((Annotation) next) instanceof InterfaceC7906a));
                InterfaceC7906a interfaceC7906a = (InterfaceC7906a) next;
                if (interfaceC7906a != null) {
                    String strKey = interfaceC7906a.key();
                    String name = Intrinsics.m34617b(strKey, "") ? null : strKey;
                    if (name == null) {
                        name = interfaceC8073m.getName();
                    }
                    AbstractC0549a.m2219b(interfaceC8073m, true);
                    linkedHashMap.put(name, C8751I.m37501b(C8751I.f32801a, interfaceC8073m.get(interfaceC7910e), null, true, 2, null));
                }
            }
        } else {
            for (C6755m c6755m : c6753k.m29594a()) {
                String strM37476a = m37476a(c6755m);
                if (strM37476a != null) {
                    linkedHashMap.put(strM37476a, C8751I.m37501b(C8751I.f32801a, c6755m.m29595a(interfaceC7910e), null, true, 2, null));
                }
            }
        }
        return linkedHashMap;
    }
}
