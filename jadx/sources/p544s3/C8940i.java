package p544s3;

import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s3.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8940i extends C8957z {

    /* JADX INFO: renamed from: i */
    private final C8949r f33510i;

    /* JADX INFO: renamed from: j */
    private final int[] f33511j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8940i(ReadableMap config, C8949r nativeAnimatedNodesManager) {
        int[] iArr;
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(nativeAnimatedNodesManager, "nativeAnimatedNodesManager");
        this.f33510i = nativeAnimatedNodesManager;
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
        this.f33511j = iArr;
    }

    @Override // p544s3.C8957z, p544s3.AbstractC8933b
    /* JADX INFO: renamed from: e */
    public String mo38209e() {
        return "DivisionAnimatedNode[" + this.f33484d + "]: input nodes: " + this.f33511j + " - super: " + super.mo38209e();
    }

    @Override // p544s3.AbstractC8933b
    /* JADX INFO: renamed from: h */
    public void mo38210h() {
        int[] iArr = this.f33511j;
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = i11 + 1;
            AbstractC8933b abstractC8933bM38258l = this.f33510i.m38258l(iArr[i10]);
            if (abstractC8933bM38258l == null || !(abstractC8933bM38258l instanceof C8957z)) {
                throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.divide node with Animated ID " + this.f33484d);
            }
            double d10 = ((C8957z) abstractC8933bM38258l).f33603f;
            if (i11 == 0) {
                this.f33603f = d10;
            } else {
                if (d10 == 0.0d) {
                    throw new JSApplicationCausedNativeException("Detected a division by zero in Animated.divide node with Animated ID " + this.f33484d);
                }
                this.f33603f /= d10;
            }
            i10++;
            i11 = i12;
        }
    }
}
