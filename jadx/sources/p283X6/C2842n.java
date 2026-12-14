package p283X6;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p096I.AbstractC0898c;
import p462l8.AbstractC8202g;

/* JADX INFO: renamed from: X6.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2842n {

    /* JADX INFO: renamed from: a */
    private final SharedPreferences f10197a;

    /* JADX INFO: renamed from: b */
    private final Bundle f10198b;

    /* JADX INFO: renamed from: c */
    private final Lazy f10199c;

    public C2842n(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("expo.modules.kotlin.PersistentDataManager", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.f10197a = sharedPreferences;
        this.f10198b = new Bundle();
        this.f10199c = AbstractC8202g.m35228a(new Function0() { // from class: X6.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C2842n.m11111o(this.f10196a);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    private final Bundle m11109g() {
        return (Bundle) this.f10199c.getValue();
    }

    /* JADX INFO: renamed from: j */
    private final Bundle m11110j() {
        String string;
        Bundle bundleM11126d;
        Bundle bundle = new Bundle();
        if (this.f10197a.getLong("expire", 0L) > new Date().getTime() && (string = this.f10197a.getString("bundle", null)) != null && (bundleM11126d = AbstractC2843o.m11126d(string)) != null) {
            bundle = bundleM11126d;
        }
        SharedPreferences.Editor editorEdit = this.f10197a.edit();
        editorEdit.clear();
        editorEdit.commit();
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final Bundle m11111o(C2842n c2842n) {
        return c2842n.m11110j();
    }

    /* JADX INFO: renamed from: b */
    public final C2842n m11112b(String key, Bundle value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f10198b.putBundle(key, value);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final C2842n m11113c(String key, Serializable value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f10198b.putSerializable(key, value);
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final C2842n m11114d(String key, ArrayList value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f10198b.putStringArrayList(key, value);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final C2842n m11115e(String key, Map value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Bundle bundle = this.f10198b;
        Pair[] pairArr = (Pair[]) AbstractC7944L.m34347w(value).toArray(new Pair[0]);
        bundle.putBundle(key, AbstractC0898c.m3439a((Pair[]) Arrays.copyOf(pairArr, pairArr.length)));
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final C2842n m11116f(String key, Map value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Bundle bundle = this.f10198b;
        Pair[] pairArr = (Pair[]) AbstractC7944L.m34347w(value).toArray(new Pair[0]);
        bundle.putBundle(key, AbstractC0898c.m3439a((Pair[]) Arrays.copyOf(pairArr, pairArr.length)));
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final void m11117h() {
        SharedPreferences.Editor editorEdit = this.f10197a.edit();
        editorEdit.putString("bundle", AbstractC2843o.m11125c(this.f10198b));
        editorEdit.putLong("expire", new Date().getTime() + 300000);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: i */
    public final Bundle m11118i(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return m11109g().getBundle(key);
    }

    /* JADX INFO: renamed from: k */
    public final Serializable m11119k(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundleM11109g = m11109g();
        return Build.VERSION.SDK_INT >= 33 ? bundleM11109g.getSerializable(key, Serializable.class) : bundleM11109g.getSerializable(key);
    }

    /* JADX INFO: renamed from: l */
    public final ArrayList m11120l(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return m11109g().getStringArrayList(key);
    }

    /* JADX INFO: renamed from: m */
    public final Map m11121m(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundle = m11109g().getBundle(key);
        if (bundle == null) {
            return null;
        }
        Set<String> setKeySet = bundle.keySet();
        Intrinsics.m34619d(setKeySet);
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC8056f.m34708c(AbstractC7944L.m34329e(CollectionsKt.m34538x(setKeySet, 10)), 16));
        for (Object obj : setKeySet) {
            linkedHashMap.put(obj, Integer.valueOf(bundle.getInt((String) obj)));
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: n */
    public final Map m11122n(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundle = m11109g().getBundle(key);
        if (bundle == null) {
            return null;
        }
        Set<String> setKeySet = bundle.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC8056f.m34708c(AbstractC7944L.m34329e(CollectionsKt.m34538x(setKeySet, 10)), 16));
        for (Object obj : setKeySet) {
            String str = (String) obj;
            Serializable serializable = Build.VERSION.SDK_INT >= 33 ? bundle.getSerializable(str, Serializable.class) : bundle.getSerializable(str);
            if (serializable == null) {
                throw new IllegalStateException("For a key '" + str + "' there should be a serializable class available");
            }
            linkedHashMap.put(obj, serializable);
        }
        return linkedHashMap;
    }
}
