package expo.modules.kotlin.jni;

import com.facebook.jni.HybridData;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.WritableNativeMap;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.util.Collection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p259V6.AbstractC2678f;
import p523q7.AbstractC8750H;
import p523q7.C8751I;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0082 ¢\u0006\u0004\b\u0007\u0010\u000bJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\fH\u0082 ¢\u0006\u0004\b\u0007\u0010\rJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000eH\u0082 ¢\u0006\u0004\b\u0007\u0010\u000fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0010H\u0082 ¢\u0006\u0004\b\u0007\u0010\u0011J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0012H\u0082 ¢\u0006\u0004\b\u0007\u0010\u0013J \u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014H\u0082 ¢\u0006\u0004\b\u0007\u0010\u0016J&\u0010\u0007\u001a\u00020\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0017H\u0082 ¢\u0006\u0004\b\u0007\u0010\u0018J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0019H\u0082 ¢\u0006\u0004\b\u0007\u0010\u001aJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u001bH\u0082 ¢\u0006\u0004\b\u0007\u0010\u001cJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u001dH\u0082 ¢\u0006\u0004\b\u0007\u0010\u001eJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u001fH\u0082 ¢\u0006\u0004\b\u0007\u0010 J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020!H\u0082 ¢\u0006\u0004\b\u0007\u0010\"J\"\u0010\u0007\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\u00122\u0006\u0010$\u001a\u00020\u0012H\u0082 ¢\u0006\u0004\b\u0007\u0010%J\u0018\u0010'\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020&H\u0082 ¢\u0006\u0004\b'\u0010(J\u0018\u0010*\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020)H\u0082 ¢\u0006\u0004\b*\u0010+J\u0018\u0010-\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020,H\u0082 ¢\u0006\u0004\b-\u0010.J\u0018\u00100\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020/H\u0082 ¢\u0006\u0004\b0\u00101J\u001a\u00103\u001a\u00020\u00062\b\u00102\u001a\u0004\u0018\u00010\u0015H\u0086\u0002¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b5\u0010\bJ\u0018\u00106\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0086\u0002¢\u0006\u0004\b6\u0010\u000bJ\u0018\u00107\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\fH\u0086\u0002¢\u0006\u0004\b7\u0010\rJ\u0018\u00108\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000eH\u0086\u0002¢\u0006\u0004\b8\u0010\u000fJ\u0018\u00109\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0010H\u0086\u0002¢\u0006\u0004\b9\u0010\u0011J\u0018\u0010:\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0012H\u0086\u0002¢\u0006\u0004\b:\u0010\u0013J&\u0010;\u001a\u00020\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0017H\u0086\u0002¢\u0006\u0004\b;\u0010\u0018J\"\u0010<\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\u00122\u0006\u0010$\u001a\u00020\u0012H\u0086\u0002¢\u0006\u0004\b<\u0010%J\u000f\u0010=\u001a\u00020\u0006H\u0004¢\u0006\u0004\b=\u0010\bJ\u000f\u0010>\u001a\u00020\u0002H\u0016¢\u0006\u0004\b>\u0010?R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010@¨\u0006A"}, m34231d2 = {"Lexpo/modules/kotlin/jni/JavaCallback;", "Lexpo/modules/kotlin/jni/Destructible;", "Lcom/facebook/jni/HybridData;", "mHybridData", "<init>", "(Lcom/facebook/jni/HybridData;)V", "", "invokeNative", "()V", "", "result", "(I)V", "", "(Z)V", "", "(D)V", "", "(F)V", "", "(Ljava/lang/String;)V", "", "", "(Ljava/util/Collection;)V", "", "(Ljava/util/Map;)V", "Lcom/facebook/react/bridge/WritableNativeArray;", "(Lcom/facebook/react/bridge/WritableNativeArray;)V", "Lcom/facebook/react/bridge/WritableNativeMap;", "(Lcom/facebook/react/bridge/WritableNativeMap;)V", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "(Lexpo/modules/kotlin/sharedobjects/SharedObject;)V", "Lexpo/modules/kotlin/jni/JavaScriptArrayBuffer;", "(Lexpo/modules/kotlin/jni/JavaScriptArrayBuffer;)V", "Lexpo/modules/kotlin/jni/NativeArrayBuffer;", "(Lexpo/modules/kotlin/jni/NativeArrayBuffer;)V", "code", "errorMessage", "(Ljava/lang/String;Ljava/lang/String;)V", "", "invokeIntArray", "([I)V", "", "invokeLongArray", "([J)V", "", "invokeFloatArray", "([F)V", "", "invokeDoubleArray", "([D)V", "value", "f", "(Ljava/lang/Object;)V", "a", "e", "j", "b", "d", "g", "i", "h", "finalize", "c", "()Lcom/facebook/jni/HybridData;", "Lcom/facebook/jni/HybridData;", "expo-modules-core_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class JavaCallback implements Destructible {
    private final HybridData mHybridData;

    public JavaCallback(HybridData mHybridData) {
        Intrinsics.checkNotNullParameter(mHybridData, "mHybridData");
        this.mHybridData = mHybridData;
    }

    private final native void invokeDoubleArray(double[] result);

    private final native void invokeFloatArray(float[] result);

    private final native void invokeIntArray(int[] result);

    private final native void invokeLongArray(long[] result);

    private final native void invokeNative();

    private final native void invokeNative(double result);

    private final native void invokeNative(float result);

    private final native void invokeNative(int result);

    private final native void invokeNative(WritableNativeArray result);

    private final native void invokeNative(WritableNativeMap result);

    private final native void invokeNative(JavaScriptArrayBuffer result);

    private final native void invokeNative(NativeArrayBuffer result);

    private final native void invokeNative(SharedObject result);

    private final native void invokeNative(String result);

    private final native void invokeNative(String code, String errorMessage);

    private final native void invokeNative(Collection<? extends Object> result);

    private final native void invokeNative(Map<String, ? extends Object> result);

    private final native void invokeNative(boolean result);

    /* JADX INFO: renamed from: a */
    public final void m26870a() {
        try {
            invokeNative();
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            AbstractC2678f.m10379a().m2549b("Invalidated JavaCallback was invoked", th);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m26871b(double result) {
        try {
            invokeNative(result);
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            AbstractC2678f.m10379a().m2549b("Invalidated JavaCallback was invoked", th);
        }
    }

    @Override // expo.modules.kotlin.jni.Destructible
    /* JADX INFO: renamed from: c, reason: from getter */
    public HybridData getMHybridData() {
        return this.mHybridData;
    }

    /* JADX INFO: renamed from: d */
    public final void m26872d(float result) {
        try {
            invokeNative(result);
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            AbstractC2678f.m10379a().m2549b("Invalidated JavaCallback was invoked", th);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m26873e(int result) {
        try {
            invokeNative(result);
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            AbstractC2678f.m10379a().m2549b("Invalidated JavaCallback was invoked", th);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m26874f(Object value) {
        try {
            Object objM37501b = C8751I.m37501b(C8751I.f32801a, value, null, true, 2, null);
            if (objM37501b == null) {
                invokeNative();
                return;
            }
            if (objM37501b instanceof Integer) {
                invokeNative(((Number) objM37501b).intValue());
                return;
            }
            if (objM37501b instanceof Boolean) {
                invokeNative(((Boolean) objM37501b).booleanValue());
                return;
            }
            if (objM37501b instanceof Double) {
                invokeNative(((Number) objM37501b).doubleValue());
                return;
            }
            if (objM37501b instanceof Float) {
                invokeNative(((Number) objM37501b).floatValue());
                return;
            }
            if (objM37501b instanceof String) {
                invokeNative((String) objM37501b);
                return;
            }
            if (objM37501b instanceof Collection) {
                invokeNative((Collection<? extends Object>) objM37501b);
                return;
            }
            if (objM37501b instanceof Map) {
                invokeNative((Map<String, ? extends Object>) objM37501b);
                return;
            }
            if (objM37501b instanceof WritableNativeArray) {
                invokeNative((WritableNativeArray) objM37501b);
                return;
            }
            if (objM37501b instanceof WritableNativeMap) {
                invokeNative((WritableNativeMap) objM37501b);
                return;
            }
            if (objM37501b instanceof SharedObject) {
                invokeNative((SharedObject) objM37501b);
                return;
            }
            if (objM37501b instanceof JavaScriptArrayBuffer) {
                invokeNative((JavaScriptArrayBuffer) objM37501b);
                return;
            }
            if (objM37501b instanceof NativeArrayBuffer) {
                invokeNative((NativeArrayBuffer) objM37501b);
                return;
            }
            if (objM37501b instanceof int[]) {
                invokeIntArray((int[]) objM37501b);
                return;
            }
            if (objM37501b instanceof long[]) {
                invokeLongArray((long[]) objM37501b);
                return;
            }
            if (objM37501b instanceof float[]) {
                invokeFloatArray((float[]) objM37501b);
                return;
            }
            if (objM37501b instanceof double[]) {
                invokeDoubleArray((double[]) objM37501b);
                return;
            }
            throw new UnexpectedException("Unknown type: " + objM37501b.getClass());
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            AbstractC2678f.m10379a().m2549b("Invalidated JavaCallback was invoked", th);
        }
    }

    protected final void finalize() {
        this.mHybridData.resetNative();
    }

    /* JADX INFO: renamed from: g */
    public final void m26875g(String result) {
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            invokeNative(result);
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            AbstractC2678f.m10379a().m2549b("Invalidated JavaCallback was invoked", th);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m26876h(String code, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        try {
            invokeNative(code, errorMessage);
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            AbstractC2678f.m10379a().m2549b("Invalidated JavaCallback was invoked", th);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m26877i(Map result) {
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            invokeNative(AbstractC8750H.m37499x(result));
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            AbstractC2678f.m10379a().m2549b("Invalidated JavaCallback was invoked", th);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m26878j(boolean result) {
        try {
            invokeNative(result);
        } catch (Throwable th) {
            if (this.mHybridData.isValid()) {
                throw th;
            }
            AbstractC2678f.m10379a().m2549b("Invalidated JavaCallback was invoked", th);
        }
    }
}
