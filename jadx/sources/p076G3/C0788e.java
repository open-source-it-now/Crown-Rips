package p076G3;

import com.facebook.react.bridge.ReadableArray;
import kotlin.jvm.internal.Intrinsics;
import p064F3.C0609h;

/* JADX INFO: renamed from: G3.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0788e extends AbstractC0786c {

    /* JADX INFO: renamed from: b */
    private final int f2581b;

    /* JADX INFO: renamed from: c */
    private final int f2582c;

    /* JADX INFO: renamed from: d */
    private final String f2583d;

    /* JADX INFO: renamed from: e */
    private final ReadableArray f2584e;

    public C0788e(int i10, int i11, String commandId, ReadableArray commandArgs) {
        Intrinsics.checkNotNullParameter(commandId, "commandId");
        Intrinsics.checkNotNullParameter(commandArgs, "commandArgs");
        this.f2581b = i10;
        this.f2582c = i11;
        this.f2583d = commandId;
        this.f2584e = commandArgs;
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public void execute(C0609h mountingManager) {
        Intrinsics.checkNotNullParameter(mountingManager, "mountingManager");
        mountingManager.m2439n(this.f2581b, this.f2582c, this.f2583d, this.f2584e);
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public int getSurfaceId() {
        return this.f2581b;
    }

    public String toString() {
        return "DispatchStringCommandMountItem [" + this.f2582c + "] " + this.f2583d;
    }
}
