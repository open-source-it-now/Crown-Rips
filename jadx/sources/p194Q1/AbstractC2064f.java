package p194Q1;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.io.FileNotFoundException;
import java.net.MalformedURLException;
import java.net.URL;
import p098I1.AbstractC0924k;
import p353d3.AbstractC6007a;

/* JADX INFO: renamed from: Q1.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2064f {

    /* JADX INFO: renamed from: a */
    private static final Uri f7122a = Uri.withAppendedPath((Uri) AbstractC6007a.m25539e(ContactsContract.AUTHORITY_URI), "display_photo");

    /* JADX INFO: renamed from: a */
    public static AssetFileDescriptor m7932a(ContentResolver contentResolver, Uri uri) {
        if (m7942k(uri)) {
            try {
                return contentResolver.openAssetFileDescriptor(uri, "r");
            } catch (FileNotFoundException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static String m7933b(boolean z10) {
        return "_data";
    }

    /* JADX INFO: renamed from: c */
    private static Uri m7934c(boolean z10) {
        return z10 ? MediaStore.Video.Media.EXTERNAL_CONTENT_URI : MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
    }

    /* JADX INFO: renamed from: d */
    private static String m7935d(boolean z10) {
        return "_id";
    }

    /* JADX INFO: renamed from: e */
    public static String m7936e(ContentResolver contentResolver, Uri uri) {
        Uri uri2;
        String str;
        String[] strArr;
        int columnIndexOrThrow;
        String type = contentResolver.getType(uri);
        String string = null;
        if (!m7942k(uri)) {
            if (m7943l(uri)) {
                return uri.getPath();
            }
            return null;
        }
        boolean z10 = type != null && type.startsWith("video/");
        if ("com.android.providers.media.documents".equals(uri.getAuthority())) {
            String documentId = DocumentsContract.getDocumentId(uri);
            AbstractC0924k.m3502g(documentId);
            uri2 = (Uri) AbstractC0924k.m3502g(m7934c(z10));
            str = m7935d(z10) + "=?";
            strArr = new String[]{documentId.split(":")[1]};
        } else {
            uri2 = uri;
            str = null;
            strArr = null;
        }
        Cursor cursorQuery = contentResolver.query(uri2, new String[]{m7933b(z10)}, str, strArr, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToFirst() && (columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow(m7933b(z10))) != -1) {
                    string = cursorQuery.getString(columnIndexOrThrow);
                }
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return string;
    }

    /* JADX INFO: renamed from: f */
    public static String m7937f(Uri uri) {
        if (uri == null) {
            return null;
        }
        return uri.getScheme();
    }

    /* JADX INFO: renamed from: g */
    public static boolean m7938g(Uri uri) {
        return Constants.ScionAnalytics.MessageType.DATA_MESSAGE.equals(m7937f(uri));
    }

    /* JADX INFO: renamed from: h */
    public static boolean m7939h(Uri uri) {
        return "asset".equals(m7937f(uri));
    }

    /* JADX INFO: renamed from: i */
    public static boolean m7940i(Uri uri) {
        String string = uri.toString();
        return string.startsWith(MediaStore.Images.Media.EXTERNAL_CONTENT_URI.toString()) || string.startsWith(MediaStore.Images.Media.INTERNAL_CONTENT_URI.toString());
    }

    /* JADX INFO: renamed from: j */
    public static boolean m7941j(Uri uri) {
        return uri.getPath() != null && m7942k(uri) && "com.android.contacts".equals(uri.getAuthority()) && !uri.getPath().startsWith((String) AbstractC6007a.m25539e(f7122a.getPath()));
    }

    /* JADX INFO: renamed from: k */
    public static boolean m7942k(Uri uri) {
        return FirebaseAnalytics.Param.CONTENT.equals(m7937f(uri));
    }

    /* JADX INFO: renamed from: l */
    public static boolean m7943l(Uri uri) {
        return "file".equals(m7937f(uri));
    }

    /* JADX INFO: renamed from: m */
    public static boolean m7944m(Uri uri) {
        return "res".equals(m7937f(uri));
    }

    /* JADX INFO: renamed from: n */
    public static boolean m7945n(Uri uri) {
        String strM7937f = m7937f(uri);
        return "https".equals(strM7937f) || "http".equals(strM7937f);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m7946o(Uri uri) {
        return "android.resource".equals(m7937f(uri));
    }

    /* JADX INFO: renamed from: p */
    public static URL m7947p(Uri uri) {
        if (uri == null) {
            return null;
        }
        try {
            return new URL(uri.toString());
        } catch (MalformedURLException e10) {
            throw new RuntimeException(e10);
        }
    }
}
