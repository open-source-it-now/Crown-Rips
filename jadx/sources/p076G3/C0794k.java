package p076G3;

import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import kotlin.jvm.internal.Intrinsics;
import p064F3.C0609h;

/* JADX INFO: renamed from: G3.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0794k implements MountItem {

    /* JADX INFO: renamed from: a */
    private final int f2604a;

    /* JADX INFO: renamed from: b */
    private final int f2605b;

    /* JADX INFO: renamed from: c */
    private final int f2606c;

    public C0794k(int i10, int i11, int i12) {
        this.f2604a = i10;
        this.f2605b = i11;
        this.f2606c = i12;
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public void execute(C0609h mountingManager) {
        Intrinsics.checkNotNullParameter(mountingManager, "mountingManager");
        try {
            mountingManager.m2440o(this.f2604a, this.f2605b, this.f2606c);
        } catch (RetryableMountingLayerException e10) {
            ReactSoftExceptionLogger.logSoftException("SendAccessibilityEventMountItem", new ReactNoCrashSoftException(e10));
        }
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public int getSurfaceId() {
        return this.f2604a;
    }

    public String toString() {
        return "SendAccessibilityEventMountItem [" + this.f2605b + "] " + this.f2606c;
    }
}
