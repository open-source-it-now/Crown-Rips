package p544s3;

import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s3.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8932a extends C8957z {

    /* JADX INFO: renamed from: i */
    private final C8949r f33478i;

    /* JADX INFO: renamed from: j */
    private final int[] f33479j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8932a(ReadableMap config, C8949r nativeAnimatedNodesManager) {
        int[] iArr;
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(nativeAnimatedNodesManager, "nativeAnimatedNodesManager");
        this.f33478i = nativeAnimatedNodesManager;
        ReadableArray array = config.getArray("input");
        if (array == null) {
            iArr = new int[0];
        } else {
            int size = array.size();
            int[] iArr2 = new int[size];
            for (int i10 = 0; i10 < size; i10++) {
                iArr2[i10] = array.getInt(i10);
            }
            iArr = iArr2;
        }
        this.f33479j = iArr;
    }

    @Override // p544s3.C8957z, p544s3.AbstractC8933b
    /* JADX INFO: renamed from: e */
    public String mo38209e() {
        return "AdditionAnimatedNode[" + this.f33484d + "]: input nodes: " + AbstractC7967j.m34495k0(this.f33479j, null, null, null, 0, null, null, 63, null) + " - super: " + super.mo38209e();
    }

    @Override // p544s3.AbstractC8933b
    /* JADX INFO: renamed from: h */
    public void mo38210h() {
        this.f33603f = 0.0d;
        double dM38296l = 0.0d;
        for (int i10 : this.f33479j) {
            AbstractC8933b abstractC8933bM38258l = this.f33478i.m38258l(i10);
            if (!(abstractC8933bM38258l instanceof C8957z)) {
                throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.Add node");
            }
            dM38296l += ((C8957z) abstractC8933bM38258l).m38296l();
        }
        this.f33603f = 0.0d + dM38296l;
    }
}
