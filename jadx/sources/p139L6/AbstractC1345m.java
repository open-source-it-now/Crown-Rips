package p139L6;

import expo.modules.filesystem.FileMode;
import expo.modules.kotlin.services.FilePermissionService;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8206k;

/* JADX INFO: renamed from: L6.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1345m {

    /* JADX INFO: renamed from: L6.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4394a;

        static {
            int[] iArr = new int[FileMode.values().length];
            try {
                iArr[FileMode.READ.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FileMode.WRITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FileMode.APPEND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FileMode.TRUNCATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FileMode.READ_WRITE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f4394a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final List m4964a(FileMode fileMode) {
        Intrinsics.checkNotNullParameter(fileMode, "<this>");
        int i10 = a.f4394a[fileMode.ordinal()];
        if (i10 == 1) {
            return CollectionsKt.m34519e(FilePermissionService.EnumC6290a.READ);
        }
        if (i10 == 2 || i10 == 3 || i10 == 4) {
            return CollectionsKt.m34519e(FilePermissionService.EnumC6290a.WRITE);
        }
        if (i10 == 5) {
            return CollectionsKt.m34530p(FilePermissionService.EnumC6290a.READ, FilePermissionService.EnumC6290a.WRITE);
        }
        throw new C8206k();
    }
}
