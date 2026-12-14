package p076G3;

import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import kotlin.jvm.internal.Intrinsics;
import p064F3.C0609h;
import p064F3.C0614m;

/* JADX INFO: renamed from: G3.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0793j implements MountItem {

    /* JADX INFO: renamed from: a */
    private final int f2601a;

    /* JADX INFO: renamed from: b */
    private final String f2602b;

    /* JADX INFO: renamed from: c */
    private final ReadableMapBuffer f2603c;

    public C0793j(int i10, String componentName, ReadableMapBuffer params) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.f2601a = i10;
        this.f2602b = componentName;
        this.f2603c = params;
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public void execute(C0609h mountingManager) {
        Intrinsics.checkNotNullParameter(mountingManager, "mountingManager");
        C0614m c0614mM2431e = mountingManager.m2431e(this.f2601a);
        if (c0614mM2431e != null) {
            c0614mM2431e.m2494r(this.f2601a, this.f2602b, this.f2603c);
        }
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public int getSurfaceId() {
        return this.f2601a;
    }

    public String toString() {
        return "PrefetchResourcesMountItem";
    }
}
