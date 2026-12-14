package p544s3;

import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s3.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8953v extends AbstractC8933b {

    /* JADX INFO: renamed from: f */
    private final C8949r f33586f;

    /* JADX INFO: renamed from: g */
    private final Map f33587g;

    public C8953v(ReadableMap config, C8949r nativeAnimatedNodesManager) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(nativeAnimatedNodesManager, "nativeAnimatedNodesManager");
        this.f33586f = nativeAnimatedNodesManager;
        ReadableMap map = config.getMap("style");
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map != null ? map.keySetIterator() : null;
        Map mapC = AbstractC7944L.m34327c();
        while (readableMapKeySetIteratorKeySetIterator != null && readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            mapC.put(strNextKey, Integer.valueOf(map.getInt(strNextKey)));
        }
        this.f33587g = AbstractC7944L.m34326b(mapC);
    }

    @Override // p544s3.AbstractC8933b
    /* JADX INFO: renamed from: e */
    public String mo38209e() {
        return "StyleAnimatedNode[" + this.f33484d + "] mPropMapping: " + this.f33587g;
    }

    /* JADX INFO: renamed from: i */
    public final void m38286i(JavaOnlyMap propsMap) {
        Intrinsics.checkNotNullParameter(propsMap, "propsMap");
        for (Map.Entry entry : this.f33587g.entrySet()) {
            String str = (String) entry.getKey();
            AbstractC8933b abstractC8933bM38258l = this.f33586f.m38258l(((Number) entry.getValue()).intValue());
            if (abstractC8933bM38258l == null) {
                throw new IllegalArgumentException("Mapped style node does not exist");
            }
            if (abstractC8933bM38258l instanceof C8956y) {
                ((C8956y) abstractC8933bM38258l).m38287i(propsMap);
            } else if (abstractC8933bM38258l instanceof C8957z) {
                C8957z c8957z = (C8957z) abstractC8933bM38258l;
                Object objMo38227k = c8957z.mo38227k();
                if (objMo38227k instanceof Integer) {
                    propsMap.putInt(str, ((Number) objMo38227k).intValue());
                } else if (objMo38227k instanceof String) {
                    propsMap.putString(str, (String) objMo38227k);
                } else {
                    propsMap.putDouble(str, c8957z.m38296l());
                }
            } else if (abstractC8933bM38258l instanceof C8937f) {
                propsMap.putInt(str, ((C8937f) abstractC8933bM38258l).m38222i());
            } else {
                if (!(abstractC8933bM38258l instanceof C8950s)) {
                    throw new IllegalArgumentException("Unsupported type of node used in property node " + abstractC8933bM38258l.getClass());
                }
                ((C8950s) abstractC8933bM38258l).m38272i(str, propsMap);
            }
        }
    }
}
