package expo.modules.kotlin.views;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2684l;
import p259V6.InterfaceC2683k;

/* JADX INFO: renamed from: expo.modules.kotlin.views.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6313l implements ReadableMap {

    /* JADX INFO: renamed from: a */
    private final ReadableMap f23971a;

    /* JADX INFO: renamed from: b */
    private final List f23972b;

    /* JADX INFO: renamed from: c */
    private final C2684l f23973c;

    public C6313l(ReadableMap backingMap, List filteredKeys) {
        Intrinsics.checkNotNullParameter(backingMap, "backingMap");
        Intrinsics.checkNotNullParameter(filteredKeys, "filteredKeys");
        this.f23971a = backingMap;
        this.f23972b = filteredKeys;
        this.f23973c = new C2684l(backingMap.getEntryIterator(), new InterfaceC2683k() { // from class: expo.modules.kotlin.views.k
            @Override // p259V6.InterfaceC2683k
            public final boolean apply(Object obj) {
                return C6313l.m26987c(this.f23970a, (Map.Entry) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final boolean m26987c(C6313l c6313l, Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !c6313l.f23972b.contains(it.getKey());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final boolean m26988e(C6313l c6313l, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !c6313l.f23972b.contains(it);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C2684l getEntryIterator() {
        return this.f23973c;
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public ReadableArray getArray(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f23971a.getArray(name);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public boolean getBoolean(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f23971a.getBoolean(name);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public double getDouble(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f23971a.getDouble(name);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public Dynamic getDynamic(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f23971a.getDynamic(name);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public int getInt(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f23971a.getInt(name);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public long getLong(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f23971a.getLong(name);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public ReadableMap getMap(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f23971a.getMap(name);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public String getString(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f23971a.getString(name);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public ReadableType getType(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f23971a.getType(name);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public boolean hasKey(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f23971a.hasKey(name);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public boolean isNull(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f23971a.isNull(name);
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public ReadableMapKeySetIterator keySetIterator() {
        return new C6314m(this.f23971a.keySetIterator(), new InterfaceC2683k() { // from class: expo.modules.kotlin.views.j
            @Override // p259V6.InterfaceC2683k
            public final boolean apply(Object obj) {
                return C6313l.m26988e(this.f23969a, (String) obj);
            }
        });
    }

    @Override // com.facebook.react.bridge.ReadableMap
    public HashMap toHashMap() {
        return this.f23971a.toHashMap();
    }
}
