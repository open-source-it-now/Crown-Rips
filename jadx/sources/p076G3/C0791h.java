package p076G3;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.facebook.react.uimanager.InterfaceC4830W;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: G3.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0791h {

    /* JADX INFO: renamed from: a */
    public static final C0791h f2594a = new C0791h();

    private C0791h() {
    }

    /* JADX INFO: renamed from: a */
    public static final MountItem m3138a(int i10, int i11) {
        return new C0785b(i10, i11);
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC0786c m3139b(int i10, int i11, int i12, ReadableArray commandArgs) {
        Intrinsics.checkNotNullParameter(commandArgs, "commandArgs");
        return new C0787d(i10, i11, i12, commandArgs);
    }

    /* JADX INFO: renamed from: c */
    public static final AbstractC0786c m3140c(int i10, int i11, String commandId, ReadableArray commandArgs) {
        Intrinsics.checkNotNullParameter(commandId, "commandId");
        Intrinsics.checkNotNullParameter(commandArgs, "commandArgs");
        return new C0788e(i10, i11, commandId, commandArgs);
    }

    /* JADX INFO: renamed from: d */
    public static final MountItem m3141d(int i10, int[] intBuf, Object[] objBuf, int i11) {
        Intrinsics.checkNotNullParameter(intBuf, "intBuf");
        Intrinsics.checkNotNullParameter(objBuf, "objBuf");
        return new C0790g(i10, intBuf, objBuf, i11);
    }

    /* JADX INFO: renamed from: e */
    public static final MountItem m3142e(int i10, int i11, String component, ReadableMap props, InterfaceC4830W interfaceC4830W, boolean z10) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(props, "props");
        return new C0792i(i10, i11, component, props, interfaceC4830W, z10);
    }

    /* JADX INFO: renamed from: f */
    public static final MountItem m3143f(int i10, int i11, int i12) {
        return new C0794k(i10, i11, i12);
    }
}
