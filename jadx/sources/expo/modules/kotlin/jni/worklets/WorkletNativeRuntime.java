package expo.modules.kotlin.jni.worklets;

import com.facebook.jni.HybridData;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\b\u001a\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0003H\u0086 R\u0010\u0010\u0006\u001a\u00020\u00078\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m34231d2 = {"Lexpo/modules/kotlin/jni/worklets/WorkletNativeRuntime;", "", "jsRuntimePointer", "", "<init>", "(J)V", "mHybridData", "Lcom/facebook/jni/HybridData;", "initHybrid", "expo-modules-core_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class WorkletNativeRuntime {
    private final HybridData mHybridData;

    public WorkletNativeRuntime(long j10) {
        this.mHybridData = initHybrid(j10);
    }

    public final native HybridData initHybrid(long jsRuntimePointer);
}
