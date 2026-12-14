package p076G3;

import com.facebook.react.bridge.ReadableArray;
import kotlin.jvm.internal.Intrinsics;
import p064F3.C0609h;

/* JADX INFO: renamed from: G3.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0787d extends AbstractC0786c {

    /* JADX INFO: renamed from: b */
    private final int f2577b;

    /* JADX INFO: renamed from: c */
    private final int f2578c;

    /* JADX INFO: renamed from: d */
    private final int f2579d;

    /* JADX INFO: renamed from: e */
    private final ReadableArray f2580e;

    public C0787d(int i10, int i11, int i12, ReadableArray commandArgs) {
        Intrinsics.checkNotNullParameter(commandArgs, "commandArgs");
        this.f2577b = i10;
        this.f2578c = i11;
        this.f2579d = i12;
        this.f2580e = commandArgs;
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public void execute(C0609h mountingManager) {
        Intrinsics.checkNotNullParameter(mountingManager, "mountingManager");
        mountingManager.m2438m(this.f2577b, this.f2578c, this.f2579d, this.f2580e);
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public int getSurfaceId() {
        return this.f2577b;
    }

    public String toString() {
        return "DispatchIntCommandMountItem [" + this.f2578c + "] " + this.f2579d;
    }
}
