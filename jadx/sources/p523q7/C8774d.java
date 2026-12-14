package p523q7;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import expo.modules.kotlin.exception.DynamicCastException;
import expo.modules.kotlin.jni.ExpectedType;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;
import p357d7.C6039t;
import p384f7.EnumC6485a;
import p462l8.C8206k;

/* JADX INFO: renamed from: q7.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8774d extends AbstractC8792s {

    /* JADX INFO: renamed from: q7.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f32917a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Boolean.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReadableType.Number.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ReadableType.String.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ReadableType.Map.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ReadableType.Array.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ReadableType.Null.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f32917a = iArr;
        }
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: c */
    public ExpectedType mo26963c() {
        return new ExpectedType(EnumC6485a.f25031C);
    }

    @Override // p523q7.AbstractC8792s
    /* JADX INFO: renamed from: e */
    public Object mo34121e(Object value, C2676d c2676d, boolean z10) {
        Intrinsics.checkNotNullParameter(value, "value");
        return value;
    }

    @Override // p523q7.AbstractC8792s
    /* JADX INFO: renamed from: f */
    public Object mo34122f(Dynamic value, C2676d c2676d, boolean z10) throws C6039t, DynamicCastException {
        Intrinsics.checkNotNullParameter(value, "value");
        switch (a.f32917a[value.getType().ordinal()]) {
            case 1:
                return Boolean.valueOf(value.asBoolean());
            case 2:
                return Double.valueOf(value.asDouble());
            case 3:
                String strAsString = value.asString();
                if (strAsString != null) {
                    return strAsString;
                }
                throw new DynamicCastException(C8010F.m34599b(String.class));
            case 4:
                ReadableMap readableMapAsMap = value.asMap();
                if (readableMapAsMap != null) {
                    return readableMapAsMap.toHashMap();
                }
                throw new DynamicCastException(C8010F.m34599b(ReadableMap.class));
            case 5:
                ReadableArray readableArrayAsArray = value.asArray();
                if (readableArrayAsArray != null) {
                    return readableArrayAsArray.toArrayList();
                }
                throw new DynamicCastException(C8010F.m34599b(ReadableArray.class));
            case 6:
                throw new C6039t();
            default:
                throw new C8206k();
        }
    }
}
