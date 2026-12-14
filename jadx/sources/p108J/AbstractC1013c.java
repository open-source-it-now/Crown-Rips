package p108J;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;

/* JADX INFO: renamed from: J.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1013c {

    /* JADX INFO: renamed from: J.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a {
        /* JADX INFO: renamed from: a */
        static Uri m3875a(Uri uri, String str) {
            return DocumentsContract.buildDocumentUriUsingTree(uri, str);
        }

        /* JADX INFO: renamed from: b */
        static String m3876b(Uri uri) {
            return DocumentsContract.getTreeDocumentId(uri);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Uri m3871a(Uri uri, String str) {
        return a.m3875a(uri, str);
    }

    /* JADX INFO: renamed from: b */
    public static String m3872b(Uri uri) {
        return DocumentsContract.getDocumentId(uri);
    }

    /* JADX INFO: renamed from: c */
    public static String m3873c(Uri uri) {
        return a.m3876b(uri);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m3874d(Context context, Uri uri) {
        return DocumentsContract.isDocumentUri(context, uri);
    }
}
