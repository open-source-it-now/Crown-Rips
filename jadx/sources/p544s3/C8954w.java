package p544s3;

import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s3.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8954w extends C8957z {

    /* JADX INFO: renamed from: i */
    private final C8949r f33588i;

    /* JADX INFO: renamed from: j */
    private final int[] f33589j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8954w(ReadableMap config, C8949r nativeAnimatedNodesManager) {
        int[] iArr;
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(nativeAnimatedNodesManager, "nativeAnimatedNodesManager");
        this.f33588i = nativeAnimatedNodesManager;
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
        this.f33589j = iArr;
    }

    @Override // p544s3.C8957z, p544s3.AbstractC8933b
    /* JADX INFO: renamed from: e */
    public String mo38209e() {
        return "SubtractionAnimatedNode[" + this.f33484d + "]: input nodes: " + this.f33589j + " - super: " + super.mo38209e();
    }

    @Override // p544s3.AbstractC8933b
    /* JADX INFO: renamed from: h */
    public void mo38210h() {
        int length = this.f33589j.length;
        for (int i10 = 0; i10 < length; i10++) {
            AbstractC8933b abstractC8933bM38258l = this.f33588i.m38258l(this.f33589j[i10]);
            if (abstractC8933bM38258l == null || !(abstractC8933bM38258l instanceof C8957z)) {
                throw new JSApplicationCausedNativeException("Illegal node ID set as an input for Animated.subtract node");
            }
            double dM38296l = ((C8957z) abstractC8933bM38258l).m38296l();
            if (i10 == 0) {
                this.f33603f = dM38296l;
            } else {
                this.f33603f -= dM38296l;
            }
        }
    }
}
