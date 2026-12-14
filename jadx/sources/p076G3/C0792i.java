package p076G3;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.facebook.react.uimanager.InterfaceC4830W;
import kotlin.jvm.internal.Intrinsics;
import p064F3.C0609h;
import p064F3.C0614m;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: G3.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0792i implements MountItem {

    /* JADX INFO: renamed from: a */
    private final int f2595a;

    /* JADX INFO: renamed from: b */
    private final int f2596b;

    /* JADX INFO: renamed from: c */
    private final ReadableMap f2597c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC4830W f2598d;

    /* JADX INFO: renamed from: e */
    private final boolean f2599e;

    /* JADX INFO: renamed from: f */
    private final String f2600f;

    public C0792i(int i10, int i11, String component, ReadableMap props, InterfaceC4830W interfaceC4830W, boolean z10) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(props, "props");
        this.f2595a = i10;
        this.f2596b = i11;
        this.f2597c = props;
        this.f2598d = interfaceC4830W;
        this.f2599e = z10;
        this.f2600f = C0789f.m3133a(component);
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public void execute(C0609h mountingManager) {
        Intrinsics.checkNotNullParameter(mountingManager, "mountingManager");
        C0614m c0614mM2431e = mountingManager.m2431e(this.f2595a);
        if (c0614mM2431e != null) {
            c0614mM2431e.m2470D(this.f2600f, this.f2596b, this.f2597c, this.f2598d, this.f2599e);
            return;
        }
        AbstractC1026a.m3959j(FabricUIManager.TAG, "Skipping View PreAllocation; no SurfaceMountingManager found for [" + this.f2595a + "]");
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public int getSurfaceId() {
        return this.f2595a;
    }

    public String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder("PreAllocateViewMountItem [");
        sb2.append(this.f2596b);
        sb2.append("] - component: ");
        sb2.append(this.f2600f);
        sb2.append(" surfaceId: ");
        sb2.append(this.f2595a);
        sb2.append(" isLayoutable: ");
        sb2.append(this.f2599e);
        if (FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT) {
            sb2.append(" props: ");
            String string2 = this.f2597c.toString();
            String str = "<null>";
            if (string2 == null) {
                string2 = "<null>";
            }
            sb2.append(string2);
            sb2.append(" state: ");
            InterfaceC4830W interfaceC4830W = this.f2598d;
            if (interfaceC4830W != null && (string = interfaceC4830W.toString()) != null) {
                str = string;
            }
            sb2.append(str);
        }
        String string3 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        return string3;
    }
}
