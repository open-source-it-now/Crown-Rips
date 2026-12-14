package p300Z;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import p012B.AbstractC0094e;

/* JADX INFO: renamed from: Z.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3098b {
    /* JADX INFO: renamed from: a */
    public static boolean m12106a(Context context, Uri uri) {
        return context.checkCallingOrSelfUriPermission(uri, 1) == 0 && !TextUtils.isEmpty(m12111f(context, uri));
    }

    /* JADX INFO: renamed from: b */
    public static boolean m12107b(Context context, Uri uri) {
        if (context.checkCallingOrSelfUriPermission(uri, 2) != 0) {
            return false;
        }
        String strM12111f = m12111f(context, uri);
        int iM12117l = m12117l(context, uri, "flags", 0);
        if (TextUtils.isEmpty(strM12111f)) {
            return false;
        }
        if ((iM12117l & 4) != 0) {
            return true;
        }
        if (!"vnd.android.document/directory".equals(strM12111f) || (iM12117l & 8) == 0) {
            return (TextUtils.isEmpty(strM12111f) || (iM12117l & 2) == 0) ? false : true;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private static void m12108c(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                AbstractC0094e.m401a(autoCloseable);
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m12109d(Context context, Uri uri) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = context.getContentResolver().query(uri, new String[]{"document_id"}, null, null, null);
            return cursorQuery.getCount() > 0;
        } catch (Exception e10) {
            Log.w("DocumentFile", "Failed query: " + e10);
            return false;
        } finally {
            m12108c(cursorQuery);
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m12110e(Context context, Uri uri) {
        return m12119n(context, uri, "_display_name", null);
    }

    /* JADX INFO: renamed from: f */
    private static String m12111f(Context context, Uri uri) {
        return m12119n(context, uri, "mime_type", null);
    }

    /* JADX INFO: renamed from: g */
    public static String m12112g(Context context, Uri uri) {
        String strM12111f = m12111f(context, uri);
        if ("vnd.android.document/directory".equals(strM12111f)) {
            return null;
        }
        return strM12111f;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m12113h(Context context, Uri uri) {
        return "vnd.android.document/directory".equals(m12111f(context, uri));
    }

    /* JADX INFO: renamed from: i */
    public static boolean m12114i(Context context, Uri uri) {
        String strM12111f = m12111f(context, uri);
        return ("vnd.android.document/directory".equals(strM12111f) || TextUtils.isEmpty(strM12111f)) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public static long m12115j(Context context, Uri uri) {
        return m12118m(context, uri, "last_modified", 0L);
    }

    /* JADX INFO: renamed from: k */
    public static long m12116k(Context context, Uri uri) {
        return m12118m(context, uri, "_size", 0L);
    }

    /* JADX INFO: renamed from: l */
    private static int m12117l(Context context, Uri uri, String str, int i10) {
        return (int) m12118m(context, uri, str, i10);
    }

    /* JADX INFO: renamed from: m */
    private static long m12118m(Context context, Uri uri, String str, long j10) {
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, new String[]{str}, null, null, null);
            return (!cursorQuery.moveToFirst() || cursorQuery.isNull(0)) ? j10 : cursorQuery.getLong(0);
        } catch (Exception e10) {
            Log.w("DocumentFile", "Failed query: " + e10);
            return j10;
        } finally {
            m12108c(cursorQuery);
        }
    }

    /* JADX INFO: renamed from: n */
    private static String m12119n(Context context, Uri uri, String str, String str2) {
        ContentResolver contentResolver = context.getContentResolver();
        Cursor cursorQuery = null;
        try {
            cursorQuery = contentResolver.query(uri, new String[]{str}, null, null, null);
            return (!cursorQuery.moveToFirst() || cursorQuery.isNull(0)) ? str2 : cursorQuery.getString(0);
        } catch (Exception e10) {
            Log.w("DocumentFile", "Failed query: " + e10);
            return str2;
        } finally {
            m12108c(cursorQuery);
        }
    }
}
