package p544s3;

import com.facebook.react.bridge.JavaOnlyMap;
import com.facebook.react.bridge.ReadableMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s3.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8955x extends AbstractC8933b {

    /* JADX INFO: renamed from: f */
    private final C8949r f33590f;

    /* JADX INFO: renamed from: g */
    private final JavaOnlyMap f33591g;

    /* JADX INFO: renamed from: h */
    private final int f33592h;

    /* JADX INFO: renamed from: i */
    private final int f33593i;

    /* JADX INFO: renamed from: j */
    private final int f33594j;

    public C8955x(ReadableMap config, C8949r nativeAnimatedNodesManager) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(nativeAnimatedNodesManager, "nativeAnimatedNodesManager");
        this.f33590f = nativeAnimatedNodesManager;
        this.f33591g = JavaOnlyMap.INSTANCE.deepClone(config.getMap("animationConfig"));
        this.f33592h = config.getInt("animationId");
        this.f33593i = config.getInt("toValue");
        this.f33594j = config.getInt("value");
    }

    @Override // p544s3.AbstractC8933b
    /* JADX INFO: renamed from: e */
    public String mo38209e() {
        return "TrackingAnimatedNode[" + this.f33484d + "]: animationID: " + this.f33592h + " toValueNode: " + this.f33593i + " valueNode: " + this.f33594j + " animationConfig: " + this.f33591g;
    }

    @Override // p544s3.AbstractC8933b
    /* JADX INFO: renamed from: h */
    public void mo38210h() {
        AbstractC8933b abstractC8933bM38258l = this.f33590f.m38258l(this.f33593i);
        C8957z c8957z = abstractC8933bM38258l instanceof C8957z ? (C8957z) abstractC8933bM38258l : null;
        if (c8957z != null) {
            this.f33591g.putDouble("toValue", c8957z.m38296l());
        } else {
            AbstractC8933b abstractC8933bM38258l2 = this.f33590f.m38258l(this.f33594j);
            C8957z c8957z2 = abstractC8933bM38258l2 instanceof C8957z ? (C8957z) abstractC8933bM38258l2 : null;
            if (c8957z2 == null) {
                return;
            } else {
                this.f33591g.putDouble("toValue", c8957z2.m38296l());
            }
        }
        this.f33590f.m38268y(this.f33592h, this.f33594j, this.f33591g, null);
    }
}
