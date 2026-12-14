package p544s3;

import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s3.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8943l extends C8957z {

    /* JADX INFO: renamed from: i */
    private final C8949r f33536i;

    /* JADX INFO: renamed from: j */
    private final int f33537j;

    /* JADX INFO: renamed from: k */
    private final double f33538k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8943l(ReadableMap config, C8949r nativeAnimatedNodesManager) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(nativeAnimatedNodesManager, "nativeAnimatedNodesManager");
        this.f33536i = nativeAnimatedNodesManager;
        this.f33537j = config.getInt("input");
        this.f33538k = config.getDouble("modulus");
    }

    @Override // p544s3.C8957z, p544s3.AbstractC8933b
    /* JADX INFO: renamed from: e */
    public String mo38209e() {
        return "NativeAnimatedNodesManager[" + this.f33484d + "] inputNode: " + this.f33537j + " modulus: " + this.f33538k + " super: " + super.mo38209e();
    }

    @Override // p544s3.AbstractC8933b
    /* JADX INFO: renamed from: h */
    public void mo38210h() {
        AbstractC8933b abstractC8933bM38258l = this.f33536i.m38258l(this.f33537j);
        if (!(abstractC8933bM38258l instanceof C8957z)) {
            throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.modulus node");
        }
        double dM38296l = ((C8957z) abstractC8933bM38258l).m38296l();
        double d10 = this.f33538k;
        this.f33603f = ((dM38296l % d10) + d10) % d10;
    }
}
