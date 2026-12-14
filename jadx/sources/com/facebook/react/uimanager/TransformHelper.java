package com.facebook.react.uimanager;

import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.ReactNativeJNISoLoader;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p110J1.AbstractC1026a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ9\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001a\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ:\u0010\u001d\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u001cH\u0083 ¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010 ¨\u0006\""}, m34231d2 = {"Lcom/facebook/react/uimanager/TransformHelper;", "", "<init>", "()V", "Lcom/facebook/react/bridge/ReadableMap;", "transformMap", "", "key", "", "a", "(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)D", "Lcom/facebook/react/bridge/ReadableArray;", "transforms", "", "result", "", "viewWidth", "viewHeight", "transformOrigin", "", "d", "(Lcom/facebook/react/bridge/ReadableArray;[DFFLcom/facebook/react/bridge/ReadableArray;)V", "stringValue", "dimension", "c", "(Ljava/lang/String;D)D", "b", "(FFLcom/facebook/react/bridge/ReadableArray;)[D", "Lcom/facebook/react/bridge/NativeArray;", "nativeProcessTransform", "(Lcom/facebook/react/bridge/NativeArray;[DFFLcom/facebook/react/bridge/NativeArray;)V", "Ljava/lang/ThreadLocal;", "Ljava/lang/ThreadLocal;", "helperMatrix", "ReactAndroid_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class TransformHelper {

    /* JADX INFO: renamed from: a */
    public static final TransformHelper f19266a = new TransformHelper();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final ThreadLocal helperMatrix;

    /* JADX INFO: renamed from: com.facebook.react.uimanager.TransformHelper$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class C4822a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f19268a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Number.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReadableType.String.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f19268a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.TransformHelper$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4823b extends ThreadLocal {
        C4823b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public double[] initialValue() {
            return new double[16];
        }
    }

    static {
        ReactNativeJNISoLoader.staticInit();
        helperMatrix = new C4823b();
    }

    private TransformHelper() {
    }

    /* JADX INFO: renamed from: a */
    private final double m21047a(ReadableMap transformMap, String key) {
        double d10;
        boolean z10 = true;
        if (transformMap.getType(key) == ReadableType.String) {
            String string = transformMap.getString(key);
            Intrinsics.m34619d(string);
            if (StringsKt.m35021v(string, "rad", false, 2, null)) {
                string = StringsKt.m35027h1(string, 3);
            } else if (StringsKt.m35021v(string, "deg", false, 2, null)) {
                string = StringsKt.m35027h1(string, 3);
                z10 = false;
            }
            d10 = Double.parseDouble(string);
        } else {
            d10 = transformMap.getDouble(key);
        }
        return z10 ? d10 : C4876x.m21260l(d10);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0043  */
    /* JADX INFO: renamed from: b */
    private final double[] m21048b(float viewWidth, float viewHeight, ReadableArray transformOrigin) {
        if (transformOrigin == null || (viewHeight == 0.0f && viewWidth == 0.0f)) {
            return null;
        }
        double d10 = ((double) viewWidth) / 2.0d;
        double d11 = ((double) viewHeight) / 2.0d;
        double[] dArr = new double[3];
        boolean z10 = false;
        dArr[0] = d10;
        int i10 = 1;
        dArr[1] = d11;
        dArr[2] = 0.0d;
        int iMin = Math.min(transformOrigin.size(), 3);
        int i11 = 0;
        while (i11 < iMin) {
            int i12 = C4822a.f19268a[transformOrigin.getType(i11).ordinal()];
            if (i12 == i10) {
                dArr[i11] = transformOrigin.getDouble(i11);
            } else if (i12 == 2) {
                String string = transformOrigin.getString(i11);
                Intrinsics.m34619d(string);
                if (StringsKt.m35021v(string, "%", z10, 2, null)) {
                    dArr[i11] = (((double) (i11 == 0 ? viewWidth : viewHeight)) * Double.parseDouble(StringsKt.m35027h1(string, i10))) / 100.0d;
                }
            }
            i11++;
            z10 = z10;
            i10 = i10;
        }
        boolean z11 = z10;
        int i13 = i10;
        double d12 = (-d10) + dArr[z11 ? 1 : 0];
        double d13 = (-d11) + dArr[i13];
        double d14 = dArr[2];
        double[] dArr2 = new double[3];
        dArr2[z11 ? 1 : 0] = d12;
        dArr2[i13] = d13;
        dArr2[2] = d14;
        return dArr2;
    }

    /* JADX INFO: renamed from: c */
    private final double m21049c(String stringValue, double dimension) {
        try {
            return StringsKt.m35021v(stringValue, "%", false, 2, null) ? (Double.parseDouble(StringsKt.m35027h1(stringValue, 1)) * dimension) / 100.0d : Double.parseDouble(stringValue);
        } catch (NumberFormatException unused) {
            AbstractC1026a.m3944F("ReactNative", "Invalid translate value: " + stringValue);
            return 0.0d;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:104:0x024c A[PHI: r5 r9 r14 r17
  0x024c: PHI (r5v39 int) = (r5v7 int), (r5v8 int), (r5v16 int), (r5v40 int) binds: [B:103:0x024a, B:94:0x021a, B:61:0x0155, B:26:0x009b] A[DONT_GENERATE, DONT_INLINE]
  0x024c: PHI (r9v10 char) = (r9v2 char), (r9v3 char), (r9v5 char), (r9v11 char) binds: [B:103:0x024a, B:94:0x021a, B:61:0x0155, B:26:0x009b] A[DONT_GENERATE, DONT_INLINE]
  0x024c: PHI (r14v22 int) = (r14v2 int), (r14v3 int), (r14v11 int), (r14v23 int) binds: [B:103:0x024a, B:94:0x021a, B:61:0x0155, B:26:0x009b] A[DONT_GENERATE, DONT_INLINE]
  0x024c: PHI (r17v19 int) = (r17v0 int), (r17v1 int), (r17v9 int), (r17v20 int) binds: [B:103:0x024a, B:94:0x021a, B:61:0x0155, B:26:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01dc, code lost:
    
        if (r11.equals("rotate") == false) goto L61;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:104:0x024c, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m21050d(ReadableArray transforms, double[] result, float viewWidth, float viewHeight, ReadableArray transformOrigin) {
        int i10;
        int i11;
        char c10;
        double dM21049c;
        double dM21049c2;
        double dM21049c3;
        double dM21049c4;
        double d10;
        double d11;
        Intrinsics.checkNotNullParameter(transforms, "transforms");
        Intrinsics.checkNotNullParameter(result, "result");
        if (transforms instanceof NativeArray) {
            if (transformOrigin == 0 ? true : transformOrigin instanceof NativeArray) {
                nativeProcessTransform((NativeArray) transforms, result, viewWidth, viewHeight, (NativeArray) transformOrigin);
                return;
            }
        }
        Object obj = helperMatrix.get();
        Intrinsics.m34619d(obj);
        double[] dArr = (double[]) obj;
        C4876x.m21266r(result);
        double[] dArrM21048b = f19266a.m21048b(viewWidth, viewHeight, transformOrigin);
        int i12 = 0;
        if (dArrM21048b != null) {
            C4876x.m21266r(dArr);
            C4876x.m21258j(dArr, dArrM21048b[0], dArrM21048b[1], dArrM21048b[2]);
            C4876x.m21264p(result, result, dArr);
        }
        char c11 = 16;
        if (transforms.size() == 16 && transforms.getType(0) == ReadableType.Number) {
            C4876x.m21266r(dArr);
            int size = transforms.size();
            for (int i13 = 0; i13 < size; i13++) {
                dArr[i13] = transforms.getDouble(i13);
            }
            C4876x.m21264p(result, result, dArr);
        } else {
            int size2 = transforms.size();
            int i14 = 0;
            while (i14 < size2) {
                ReadableMap map = transforms.getMap(i14);
                Intrinsics.m34619d(map);
                String strNextKey = map.keySetIterator().nextKey();
                C4876x.m21266r(dArr);
                switch (strNextKey.hashCode()) {
                    case -1721943862:
                        i10 = size2;
                        i12 = i12;
                        i11 = i14;
                        c10 = c11;
                        if (strNextKey.equals("translateX")) {
                            if (map.getType(strNextKey) == ReadableType.String) {
                                TransformHelper transformHelper = f19266a;
                                String string = map.getString(strNextKey);
                                Intrinsics.m34619d(string);
                                dM21049c = transformHelper.m21049c(string, viewWidth);
                            } else {
                                dM21049c = map.getDouble(strNextKey);
                            }
                            C4876x.m21257i(dArr, dM21049c, 0.0d);
                        } else {
                            AbstractC1026a.m3944F("ReactNative", "Unsupported transform type: " + strNextKey);
                        }
                        break;
                    case -1721943861:
                        i10 = size2;
                        i12 = i12;
                        i11 = i14;
                        c10 = c11;
                        if (strNextKey.equals("translateY")) {
                            if (map.getType(strNextKey) == ReadableType.String) {
                                TransformHelper transformHelper2 = f19266a;
                                String string2 = map.getString(strNextKey);
                                Intrinsics.m34619d(string2);
                                dM21049c2 = transformHelper2.m21049c(string2, viewHeight);
                            } else {
                                dM21049c2 = map.getDouble(strNextKey);
                            }
                            C4876x.m21257i(dArr, 0.0d, dM21049c2);
                        } else {
                            AbstractC1026a.m3944F("ReactNative", "Unsupported transform type: " + strNextKey);
                        }
                        break;
                    case -1081239615:
                        i10 = size2;
                        i12 = i12;
                        i11 = i14;
                        if (strNextKey.equals("matrix")) {
                            ReadableArray array = map.getArray(strNextKey);
                            Intrinsics.m34619d(array);
                            c10 = 16;
                            for (int i15 = i12; i15 < 16; i15++) {
                                dArr[i15] = array.getDouble(i15);
                            }
                        } else {
                            c10 = 16;
                            AbstractC1026a.m3944F("ReactNative", "Unsupported transform type: " + strNextKey);
                        }
                        break;
                    case -925180581:
                        i10 = size2;
                        i12 = i12;
                        i11 = i14;
                        break;
                    case -908189618:
                        i10 = size2;
                        i12 = i12;
                        i11 = i14;
                        if (strNextKey.equals("scaleX")) {
                            C4876x.m21253e(dArr, map.getDouble(strNextKey));
                            c10 = 16;
                        }
                        c10 = 16;
                        AbstractC1026a.m3944F("ReactNative", "Unsupported transform type: " + strNextKey);
                        break;
                    case -908189617:
                        i10 = size2;
                        i12 = i12;
                        i11 = i14;
                        if (strNextKey.equals("scaleY")) {
                            C4876x.m21254f(dArr, map.getDouble(strNextKey));
                            c10 = 16;
                        }
                        c10 = 16;
                        AbstractC1026a.m3944F("ReactNative", "Unsupported transform type: " + strNextKey);
                        break;
                    case 109250890:
                        i10 = size2;
                        i12 = i12;
                        i11 = i14;
                        if (strNextKey.equals("scale")) {
                            double d12 = map.getDouble(strNextKey);
                            C4876x.m21253e(dArr, d12);
                            C4876x.m21254f(dArr, d12);
                            c10 = 16;
                        }
                        c10 = 16;
                        AbstractC1026a.m3944F("ReactNative", "Unsupported transform type: " + strNextKey);
                        break;
                    case 109493390:
                        i10 = size2;
                        i12 = i12;
                        i11 = i14;
                        if (strNextKey.equals("skewX")) {
                            C4876x.m21255g(dArr, f19266a.m21047a(map, strNextKey));
                            c10 = 16;
                        }
                        c10 = 16;
                        AbstractC1026a.m3944F("ReactNative", "Unsupported transform type: " + strNextKey);
                        break;
                    case 109493391:
                        i10 = size2;
                        i12 = i12;
                        i11 = i14;
                        if (strNextKey.equals("skewY")) {
                            C4876x.m21256h(dArr, f19266a.m21047a(map, strNextKey));
                            c10 = 16;
                        }
                        c10 = 16;
                        AbstractC1026a.m3944F("ReactNative", "Unsupported transform type: " + strNextKey);
                        break;
                    case 207960636:
                        i10 = size2;
                        i12 = i12;
                        i11 = i14;
                        if (strNextKey.equals("perspective")) {
                            C4876x.m21249a(dArr, map.getDouble(strNextKey));
                            c10 = 16;
                        }
                        c10 = 16;
                        AbstractC1026a.m3944F("ReactNative", "Unsupported transform type: " + strNextKey);
                        break;
                    case 1052832078:
                        if (strNextKey.equals("translate")) {
                            ReadableArray array2 = map.getArray(strNextKey);
                            Intrinsics.m34619d(array2);
                            ReadableType type = array2.getType(i12);
                            ReadableType readableType = ReadableType.String;
                            if (type == readableType) {
                                TransformHelper transformHelper3 = f19266a;
                                String string3 = array2.getString(i12);
                                Intrinsics.m34619d(string3);
                                dM21049c3 = transformHelper3.m21049c(string3, viewWidth);
                            } else {
                                dM21049c3 = array2.getDouble(i12);
                            }
                            if (array2.getType(1) == readableType) {
                                TransformHelper transformHelper4 = f19266a;
                                String string4 = array2.getString(1);
                                Intrinsics.m34619d(string4);
                                dM21049c4 = transformHelper4.m21049c(string4, viewHeight);
                            } else {
                                dM21049c4 = array2.getDouble(1);
                            }
                            if (array2.size() > 2) {
                                double d13 = dM21049c4;
                                d11 = array2.getDouble(2);
                                d10 = d13;
                            } else {
                                d10 = dM21049c4;
                                d11 = 0.0d;
                            }
                            i11 = i14;
                            double d14 = dM21049c3;
                            i10 = size2;
                            C4876x.m21258j(dArr, d14, d10, d11);
                            c10 = 16;
                        }
                        i10 = size2;
                        i12 = i12;
                        i11 = i14;
                        c10 = c11;
                        AbstractC1026a.m3944F("ReactNative", "Unsupported transform type: " + strNextKey);
                        break;
                    case 1384173149:
                        if (strNextKey.equals("rotateX")) {
                            C4876x.m21250b(dArr, f19266a.m21047a(map, strNextKey));
                            i10 = size2;
                            i12 = i12;
                            i11 = i14;
                            c10 = c11;
                        }
                        i10 = size2;
                        i12 = i12;
                        i11 = i14;
                        c10 = c11;
                        AbstractC1026a.m3944F("ReactNative", "Unsupported transform type: " + strNextKey);
                        break;
                    case 1384173150:
                        if (strNextKey.equals("rotateY")) {
                            C4876x.m21251c(dArr, f19266a.m21047a(map, strNextKey));
                            i10 = size2;
                            i12 = i12;
                            i11 = i14;
                            c10 = c11;
                        }
                        i10 = size2;
                        i12 = i12;
                        i11 = i14;
                        c10 = c11;
                        AbstractC1026a.m3944F("ReactNative", "Unsupported transform type: " + strNextKey);
                        break;
                    case 1384173151:
                        if (strNextKey.equals("rotateZ")) {
                            i10 = size2;
                            i12 = i12;
                            i11 = i14;
                            C4876x.m21252d(dArr, f19266a.m21047a(map, strNextKey));
                            c10 = 16;
                        }
                        i10 = size2;
                        i12 = i12;
                        i11 = i14;
                        c10 = c11;
                        AbstractC1026a.m3944F("ReactNative", "Unsupported transform type: " + strNextKey);
                        break;
                    default:
                        i10 = size2;
                        i12 = i12;
                        i11 = i14;
                        c10 = c11;
                        AbstractC1026a.m3944F("ReactNative", "Unsupported transform type: " + strNextKey);
                        break;
                }
                C4876x.m21264p(result, result, dArr);
                int i16 = i11 + 1;
                size2 = i10;
                c11 = c10;
                i12 = i12;
                i14 = i16;
            }
        }
        int i17 = i12;
        if (dArrM21048b != null) {
            C4876x.m21266r(dArr);
            C4876x.m21258j(dArr, -dArrM21048b[i17], -dArrM21048b[1], -dArrM21048b[2]);
            C4876x.m21264p(result, result, dArr);
        }
    }

    private static final native void nativeProcessTransform(NativeArray transforms, double[] result, float viewWidth, float viewHeight, NativeArray transformOrigin);
}
