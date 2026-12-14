package p139L6;

import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.services.FilePermissionService;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L6.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1353u extends CodedException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1353u(FilePermissionService.EnumC6290a permission) {
        super("Missing '" + permission.name() + "' permission for accessing the file.", null, 2, null);
        Intrinsics.checkNotNullParameter(permission, "permission");
    }
}
