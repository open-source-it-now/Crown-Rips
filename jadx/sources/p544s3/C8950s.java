package p544s3;

import com.facebook.react.bridge.JavaOnlyArray;
import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8206k;

/* JADX INFO: renamed from: s3.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8950s extends AbstractC8933b {

    /* JADX INFO: renamed from: h */
    public static final a f33558h = new a(null);

    /* JADX INFO: renamed from: f */
    private final C8949r f33559f;

    /* JADX INFO: renamed from: g */
    private final JavaOnlyMap f33560g;

    /* JADX INFO: renamed from: s3.s$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: s3.s$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f33561a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Null.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReadableType.Boolean.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ReadableType.Number.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ReadableType.String.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ReadableType.Map.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ReadableType.Array.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f33561a = iArr;
        }
    }

    public C8950s(ReadableMap config, C8949r nativeAnimatedNodesManager) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(nativeAnimatedNodesManager, "nativeAnimatedNodesManager");
        this.f33559f = nativeAnimatedNodesManager;
        this.f33560g = JavaOnlyMap.INSTANCE.deepClone(config);
    }

    /* JADX INFO: renamed from: j */
    private final JavaOnlyArray m38270j(ReadableArray readableArray) {
        if (readableArray == null) {
            return null;
        }
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int size = readableArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            switch (b.f33561a[readableArray.getType(i10).ordinal()]) {
                case 1:
                    javaOnlyArray.pushNull();
                    break;
                case 2:
                    javaOnlyArray.pushBoolean(readableArray.getBoolean(i10));
                    break;
                case 3:
                    javaOnlyArray.pushDouble(readableArray.getDouble(i10));
                    break;
                case 4:
                    javaOnlyArray.pushString(readableArray.getString(i10));
                    break;
                case 5:
                    ReadableMap map = readableArray.getMap(i10);
                    if (map != null && map.hasKey("nodeTag") && map.getType("nodeTag") == ReadableType.Number) {
                        AbstractC8933b abstractC8933bM38258l = this.f33559f.m38258l(map.getInt("nodeTag"));
                        if (abstractC8933bM38258l == null) {
                            throw new IllegalArgumentException("Mapped value node does not exist");
                        }
                        if (abstractC8933bM38258l instanceof C8957z) {
                            C8957z c8957z = (C8957z) abstractC8933bM38258l;
                            Object objMo38227k = c8957z.mo38227k();
                            if (objMo38227k instanceof Integer) {
                                javaOnlyArray.pushInt(((Number) objMo38227k).intValue());
                            } else if (objMo38227k instanceof String) {
                                javaOnlyArray.pushString((String) objMo38227k);
                            } else {
                                javaOnlyArray.pushDouble(c8957z.m38296l());
                            }
                        } else if (abstractC8933bM38258l instanceof C8937f) {
                            javaOnlyArray.pushInt(((C8937f) abstractC8933bM38258l).m38222i());
                        }
                    } else {
                        javaOnlyArray.pushMap(m38271k(readableArray.getMap(i10)));
                    }
                    break;
                case 6:
                    javaOnlyArray.pushArray(m38270j(readableArray.getArray(i10)));
                    break;
                default:
                    throw new C8206k();
            }
        }
        return javaOnlyArray;
    }

    /* JADX INFO: renamed from: k */
    private final JavaOnlyMap m38271k(ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            switch (b.f33561a[readableMap.getType(strNextKey).ordinal()]) {
                case 1:
                    javaOnlyMap.putNull(strNextKey);
                    break;
                case 2:
                    javaOnlyMap.putBoolean(strNextKey, readableMap.getBoolean(strNextKey));
                    break;
                case 3:
                    javaOnlyMap.putDouble(strNextKey, readableMap.getDouble(strNextKey));
                    break;
                case 4:
                    javaOnlyMap.putString(strNextKey, readableMap.getString(strNextKey));
                    break;
                case 5:
                    ReadableMap map = readableMap.getMap(strNextKey);
                    if (map != null && map.hasKey("nodeTag") && map.getType("nodeTag") == ReadableType.Number) {
                        AbstractC8933b abstractC8933bM38258l = this.f33559f.m38258l(map.getInt("nodeTag"));
                        if (abstractC8933bM38258l == null) {
                            throw new IllegalArgumentException("Mapped value node does not exist");
                        }
                        if (abstractC8933bM38258l instanceof C8957z) {
                            C8957z c8957z = (C8957z) abstractC8933bM38258l;
                            Object objMo38227k = c8957z.mo38227k();
                            if (objMo38227k instanceof Integer) {
                                javaOnlyMap.putInt(strNextKey, ((Number) objMo38227k).intValue());
                            } else if (!(objMo38227k instanceof String)) {
                                javaOnlyMap.putDouble(strNextKey, c8957z.m38296l());
                            } else {
                                javaOnlyMap.putString(strNextKey, (String) objMo38227k);
                            }
                        } else if (abstractC8933bM38258l instanceof C8937f) {
                            javaOnlyMap.putInt(strNextKey, ((C8937f) abstractC8933bM38258l).m38222i());
                        }
                    } else {
                        javaOnlyMap.putMap(strNextKey, m38271k(map));
                    }
                    break;
                case 6:
                    javaOnlyMap.putArray(strNextKey, m38270j(readableMap.getArray(strNextKey)));
                    break;
                default:
                    throw new C8206k();
            }
        }
        return javaOnlyMap;
    }

    @Override // p544s3.AbstractC8933b
    /* JADX INFO: renamed from: e */
    public String mo38209e() {
        return "ObjectAnimatedNode[" + this.f33484d + "]: mConfig: " + this.f33560g;
    }

    /* JADX INFO: renamed from: i */
    public final void m38272i(String propKey, JavaOnlyMap propsMap) {
        Intrinsics.checkNotNullParameter(propKey, "propKey");
        Intrinsics.checkNotNullParameter(propsMap, "propsMap");
        ReadableType type = this.f33560g.getType("value");
        if (type == ReadableType.Map) {
            propsMap.putMap(propKey, m38271k(this.f33560g.getMap("value")));
        } else {
            if (type != ReadableType.Array) {
                throw new IllegalArgumentException("Invalid value type for ObjectAnimatedNode");
            }
            propsMap.putArray(propKey, m38270j(this.f33560g.getArray("value")));
        }
    }
}
