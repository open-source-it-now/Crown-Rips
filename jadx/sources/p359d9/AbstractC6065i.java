package p359d9;

import kotlin.jvm.internal.Intrinsics;
import p022B9.InterfaceC0205n;
import p141L8.C1372M;
import p141L8.InterfaceC1367H;
import p410h9.C6768c;

/* JADX INFO: renamed from: d9.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6065i {
    /* JADX INFO: renamed from: a */
    public static final C6064h m25733a(InterfaceC1367H module, C1372M notFoundClasses, InterfaceC0205n storageManager, InterfaceC6078v kotlinClassFinder, C6768c metadataVersion) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(notFoundClasses, "notFoundClasses");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        C6064h c6064h = new C6064h(module, notFoundClasses, storageManager, kotlinClassFinder);
        c6064h.m25717S(metadataVersion);
        return c6064h;
    }
}
