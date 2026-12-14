package p544s3;

import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s3.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8956y extends AbstractC8933b {

    /* JADX INFO: renamed from: f */
    private final C8949r f33595f;

    /* JADX INFO: renamed from: g */
    private final List f33596g;

    /* JADX INFO: renamed from: s3.y$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class a extends c {

        /* JADX INFO: renamed from: c */
        private int f33597c;

        public a() {
            super();
        }

        /* JADX INFO: renamed from: c */
        public final int m38288c() {
            return this.f33597c;
        }

        /* JADX INFO: renamed from: d */
        public final void m38289d(int i10) {
            this.f33597c = i10;
        }
    }

    /* JADX INFO: renamed from: s3.y$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class b extends c {

        /* JADX INFO: renamed from: c */
        private double f33599c;

        public b() {
            super();
        }

        /* JADX INFO: renamed from: c */
        public final double m38290c() {
            return this.f33599c;
        }

        /* JADX INFO: renamed from: d */
        public final void m38291d(double d10) {
            this.f33599c = d10;
        }
    }

    /* JADX INFO: renamed from: s3.y$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class c {

        /* JADX INFO: renamed from: a */
        private String f33601a;

        public c() {
        }

        /* JADX INFO: renamed from: a */
        public final String m38292a() {
            return this.f33601a;
        }

        /* JADX INFO: renamed from: b */
        public final void m38293b(String str) {
            this.f33601a = str;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [s3.y$b, s3.y$c] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [s3.y$a, s3.y$c] */
    public C8956y(ReadableMap config, C8949r nativeAnimatedNodesManager) {
        List listM;
        ?? bVar;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(nativeAnimatedNodesManager, "nativeAnimatedNodesManager");
        this.f33595f = nativeAnimatedNodesManager;
        ReadableArray array = config.getArray("transforms");
        if (array == null) {
            listM = CollectionsKt.m34527m();
        } else {
            int size = array.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                ReadableMap map = array.getMap(i10);
                if (map == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                String string = map.getString("property");
                if (Intrinsics.m34617b(map.getString("type"), "animated")) {
                    bVar = new a();
                    bVar.m38293b(string);
                    bVar.m38289d(map.getInt("nodeTag"));
                } else {
                    bVar = new b();
                    bVar.m38293b(string);
                    bVar.m38291d(map.getDouble("value"));
                }
                arrayList.add(bVar);
            }
            listM = arrayList;
        }
        this.f33596g = listM;
    }

    @Override // p544s3.AbstractC8933b
    /* JADX INFO: renamed from: e */
    public String mo38209e() {
        return "TransformAnimatedNode[" + this.f33484d + "]: transformConfigs: " + this.f33596g;
    }

    /* JADX INFO: renamed from: i */
    public final void m38287i(JavaOnlyMap propsMap) {
        double dM38290c;
        Intrinsics.checkNotNullParameter(propsMap, "propsMap");
        int size = this.f33596g.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            c cVar = (c) this.f33596g.get(i10);
            if (cVar instanceof a) {
                AbstractC8933b abstractC8933bM38258l = this.f33595f.m38258l(((a) cVar).m38288c());
                if (abstractC8933bM38258l == null) {
                    throw new IllegalArgumentException("Mapped style node does not exist");
                }
                if (!(abstractC8933bM38258l instanceof C8957z)) {
                    throw new IllegalArgumentException("Unsupported type of node used as a transform child node " + abstractC8933bM38258l.getClass());
                }
                dM38290c = ((C8957z) abstractC8933bM38258l).m38296l();
            } else {
                Intrinsics.m34620e(cVar, "null cannot be cast to non-null type com.facebook.react.animated.TransformAnimatedNode.StaticTransformConfig");
                dM38290c = ((b) cVar).m38290c();
            }
            arrayList.add(JavaOnlyMap.INSTANCE.m20137of(cVar.m38292a(), Double.valueOf(dM38290c)));
        }
        propsMap.putArray("transform", JavaOnlyArray.INSTANCE.from(arrayList));
    }
}
