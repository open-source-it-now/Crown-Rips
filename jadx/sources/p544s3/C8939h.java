package p544s3;

import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s3.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8939h extends C8957z {

    /* JADX INFO: renamed from: i */
    private final C8949r f33505i;

    /* JADX INFO: renamed from: j */
    private final int f33506j;

    /* JADX INFO: renamed from: k */
    private final double f33507k;

    /* JADX INFO: renamed from: l */
    private final double f33508l;

    /* JADX INFO: renamed from: m */
    private double f33509m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8939h(ReadableMap config, C8949r nativeAnimatedNodesManager) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(nativeAnimatedNodesManager, "nativeAnimatedNodesManager");
        this.f33505i = nativeAnimatedNodesManager;
        this.f33506j = config.getInt("input");
        this.f33507k = config.getDouble("min");
        this.f33508l = config.getDouble("max");
        this.f33603f = this.f33509m;
    }

    /* JADX INFO: renamed from: o */
    private final double m38225o() {
        AbstractC8933b abstractC8933bM38258l = this.f33505i.m38258l(this.f33506j);
        if (abstractC8933bM38258l == null || !(abstractC8933bM38258l instanceof C8957z)) {
            throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.DiffClamp node");
        }
        return ((C8957z) abstractC8933bM38258l).m38296l();
    }

    @Override // p544s3.C8957z, p544s3.AbstractC8933b
    /* JADX INFO: renamed from: e */
    public String mo38209e() {
        return "DiffClampAnimatedNode[" + this.f33484d + "]: InputNodeTag: " + this.f33506j + " min: " + this.f33507k + " max: " + this.f33508l + " lastValue: " + this.f33509m + " super: " + super.mo38209e();
    }

    @Override // p544s3.AbstractC8933b
    /* JADX INFO: renamed from: h */
    public void mo38210h() {
        double dM38225o = m38225o();
        double d10 = dM38225o - this.f33509m;
        this.f33509m = dM38225o;
        this.f33603f = Math.min(Math.max(this.f33603f + d10, this.f33507k), this.f33508l);
    }
}
