package expo.modules.kotlin.services;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p524q8.AbstractC8800a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34231d2 = {"Lexpo/modules/kotlin/services/FilePermissionService;", "Lexpo/modules/kotlin/services/Service;", "<init>", "()V", "", "path", "Landroid/content/Context;", "context", "Ljava/util/EnumSet;", "Lexpo/modules/kotlin/services/FilePermissionService$a;", "b", "(Ljava/lang/String;Landroid/content/Context;)Ljava/util/EnumSet;", "", "c", "(Landroid/content/Context;)Ljava/util/List;", "d", "(Landroid/content/Context;Ljava/lang/String;)Ljava/util/EnumSet;", "a", "(Ljava/lang/String;)Ljava/util/EnumSet;", "expo-modules-core_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public class FilePermissionService implements Service {

    /* JADX INFO: renamed from: expo.modules.kotlin.services.FilePermissionService$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum EnumC6290a {
        READ,
        WRITE;


        /* JADX INFO: renamed from: d */
        private static final /* synthetic */ EnumEntries f23939d = AbstractC8800a.m37687a(m26932a());
    }

    /* JADX INFO: renamed from: b */
    private final EnumSet m26928b(String path, Context context) {
        Object next;
        String str;
        try {
            String canonicalPath = new File(path).getCanonicalPath();
            Iterator it = m26929c(context).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                str = (String) next;
                Intrinsics.m34619d(canonicalPath);
                if (StringsKt.m35015K(canonicalPath, str + "/", false, 2, null)) {
                    break;
                }
            } while (!Intrinsics.m34617b(str, canonicalPath));
            if (((String) next) != null) {
                return EnumSet.of(EnumC6290a.READ, EnumC6290a.WRITE);
            }
            return null;
        } catch (IOException unused) {
            return EnumSet.noneOf(EnumC6290a.class);
        }
    }

    /* JADX INFO: renamed from: c */
    private final List m26929c(Context context) {
        return CollectionsKt.m34530p(context.getFilesDir().getCanonicalPath(), context.getCacheDir().getCanonicalPath());
    }

    /* JADX INFO: renamed from: a */
    protected EnumSet m26930a(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        File file = new File(path);
        EnumSet enumSetNoneOf = EnumSet.noneOf(EnumC6290a.class);
        if (file.canRead()) {
            enumSetNoneOf.add(EnumC6290a.READ);
        }
        if (file.canWrite()) {
            enumSetNoneOf.add(EnumC6290a.WRITE);
        }
        Intrinsics.checkNotNullExpressionValue(enumSetNoneOf, "apply(...)");
        return enumSetNoneOf;
    }

    /* JADX INFO: renamed from: d */
    public EnumSet m26931d(Context context, String path) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        EnumSet enumSetM26928b = m26928b(path, context);
        return enumSetM26928b == null ? m26930a(path) : enumSetM26928b;
    }
}
