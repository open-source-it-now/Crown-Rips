package p139L6;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.filesystem.FileSystemPath;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p151M6.C1530d;

/* JADX INFO: renamed from: L6.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1347o {
    /* JADX INFO: renamed from: a */
    public static final C1530d m5143a(FileSystemPath fileSystemPath, boolean z10) {
        Intrinsics.checkNotNullParameter(fileSystemPath, "<this>");
        return new C1530d(fileSystemPath.m26785v1(), z10, fileSystemPath instanceof FileSystemDirectory);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m5144b(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        return Intrinsics.m34617b(uri.getScheme(), "asset");
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m5145c(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        return Intrinsics.m34617b(uri.getScheme(), FirebaseAnalytics.Param.CONTENT);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m5146d(Uri uri, Context context) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (m5145c(uri)) {
            return DocumentsContract.isDocumentUri(context, uri) || DocumentsContract.isTreeUri(uri);
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static final String m5147e(String str) {
        if (str == null) {
            return null;
        }
        return StringsKt.m35015K(str, "file:///", false, 2, null) ? str : Pattern.compile("^file:/*").matcher(str).replaceAll("file:///");
    }

    /* JADX INFO: renamed from: f */
    public static final void m5148f(String name) throws C1321C {
        Intrinsics.checkNotNullParameter(name, "name");
        if (name.length() != 0 && !Intrinsics.m34617b(name, ".") && !Intrinsics.m34617b(name, "..")) {
            for (int i10 = 0; i10 < name.length(); i10++) {
                char cCharAt = name.charAt(i10);
                if (cCharAt != '/' && cCharAt != '\\') {
                }
            }
            return;
        }
        throw new C1321C("child name must be a single path segment");
    }
}
