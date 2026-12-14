package p076G3;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import kotlin.jvm.internal.Intrinsics;
import p064F3.C0609h;

/* JADX INFO: renamed from: G3.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0795l implements MountItem {

    /* JADX INFO: renamed from: a */
    private final int f2607a;

    /* JADX INFO: renamed from: b */
    private final ReadableMap f2608b;

    public C0795l(int i10, ReadableMap props) {
        Intrinsics.checkNotNullParameter(props, "props");
        this.f2607a = i10;
        this.f2608b = props;
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public void execute(C0609h mountingManager) {
        Intrinsics.checkNotNullParameter(mountingManager, "mountingManager");
        try {
            mountingManager.m2443r(this.f2607a, this.f2608b);
            mountingManager.m2445t(this.f2607a, this.f2608b);
        } catch (Exception unused) {
        }
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public int getSurfaceId() {
        return -1;
    }

    public String toString() {
        String string = FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT ? this.f2608b.toHashMap().toString() : "<hidden>";
        Intrinsics.m34619d(string);
        return "SYNC UPDATE PROPS [" + this.f2607a + "]: " + string;
    }
}
