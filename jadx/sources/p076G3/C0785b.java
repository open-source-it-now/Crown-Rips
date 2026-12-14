package p076G3;

import com.facebook.react.fabric.mounting.mountitems.MountItem;
import kotlin.jvm.internal.Intrinsics;
import p064F3.C0609h;
import p064F3.C0614m;

/* JADX INFO: renamed from: G3.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0785b implements MountItem {

    /* JADX INFO: renamed from: a */
    private final int f2574a;

    /* JADX INFO: renamed from: b */
    private final int f2575b;

    public C0785b(int i10, int i11) {
        this.f2574a = i10;
        this.f2575b = i11;
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public void execute(C0609h mountingManager) {
        Intrinsics.checkNotNullParameter(mountingManager, "mountingManager");
        C0614m c0614mM2431e = mountingManager.m2431e(this.f2574a);
        if (c0614mM2431e == null) {
            return;
        }
        c0614mM2431e.m2492n(this.f2575b);
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public int getSurfaceId() {
        return this.f2574a;
    }
}
