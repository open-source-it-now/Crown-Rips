package p627z;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParserException;
import p144M.AbstractC1451b;

/* JADX INFO: renamed from: z.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9472c extends ContentProvider {

    /* JADX INFO: renamed from: e */
    private static final String[] f35448e = {"_display_name", "_size"};

    /* JADX INFO: renamed from: f */
    private static final File f35449f = new File("/");

    /* JADX INFO: renamed from: i */
    private static final HashMap f35450i = new HashMap();

    /* JADX INFO: renamed from: a */
    private final Object f35451a;

    /* JADX INFO: renamed from: b */
    private final int f35452b;

    /* JADX INFO: renamed from: c */
    private String f35453c;

    /* JADX INFO: renamed from: d */
    private b f35454d;

    /* JADX INFO: renamed from: z.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        static File[] m40290a(Context context) {
            return context.getExternalMediaDirs();
        }
    }

    /* JADX INFO: renamed from: z.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface b {
        /* JADX INFO: renamed from: a */
        File mo40291a(Uri uri);

        /* JADX INFO: renamed from: b */
        Uri mo40292b(File file);
    }

    /* JADX INFO: renamed from: z.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class c implements b {

        /* JADX INFO: renamed from: a */
        private final String f35455a;

        /* JADX INFO: renamed from: b */
        private final HashMap f35456b = new HashMap();

        c(String str) {
            this.f35455a = str;
        }

        /* JADX INFO: renamed from: d */
        private boolean m40293d(String str, String str2) {
            return AbstractC9472c.m40289k(str).startsWith(AbstractC9472c.m40289k(str2) + '/');
        }

        @Override // p627z.AbstractC9472c.b
        /* JADX INFO: renamed from: a */
        public File mo40291a(Uri uri) {
            String encodedPath = uri.getEncodedPath();
            int iIndexOf = encodedPath.indexOf(47, 1);
            if (iIndexOf == -1) {
                throw new IllegalArgumentException("Unable to find path from root: " + uri);
            }
            String strDecode = Uri.decode(encodedPath.substring(1, iIndexOf));
            String strDecode2 = Uri.decode(encodedPath.substring(iIndexOf + 1));
            File file = (File) this.f35456b.get(strDecode);
            if (file == null) {
                throw new IllegalArgumentException("Unable to find configured root for " + uri);
            }
            File file2 = new File(file, strDecode2);
            try {
                File canonicalFile = file2.getCanonicalFile();
                if (m40293d(canonicalFile.getPath(), file.getPath())) {
                    return canonicalFile;
                }
                throw new SecurityException("Resolved path jumped beyond configured root");
            } catch (IOException unused) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file2);
            }
        }

        @Override // p627z.AbstractC9472c.b
        /* JADX INFO: renamed from: b */
        public Uri mo40292b(File file) {
            try {
                String canonicalPath = file.getCanonicalPath();
                Map.Entry entry = null;
                for (Map.Entry entry2 : this.f35456b.entrySet()) {
                    String path = ((File) entry2.getValue()).getPath();
                    if (m40293d(canonicalPath, path) && (entry == null || path.length() > ((File) entry.getValue()).getPath().length())) {
                        entry = entry2;
                    }
                }
                if (entry == null) {
                    throw new IllegalArgumentException("Failed to find configured root that contains " + canonicalPath);
                }
                String path2 = ((File) entry.getValue()).getPath();
                return new Uri.Builder().scheme(FirebaseAnalytics.Param.CONTENT).authority(this.f35455a).encodedPath(Uri.encode((String) entry.getKey()) + '/' + Uri.encode(path2.endsWith("/") ? canonicalPath.substring(path2.length()) : canonicalPath.substring(path2.length() + 1), "/")).build();
            } catch (IOException unused) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file);
            }
        }

        /* JADX INFO: renamed from: c */
        void m40294c(String str, File file) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Name must not be empty");
            }
            try {
                this.f35456b.put(str, file.getCanonicalFile());
            } catch (IOException e10) {
                throw new IllegalArgumentException("Failed to resolve canonical path for " + file, e10);
            }
        }
    }

    public AbstractC9472c() {
        this(0);
    }

    /* JADX INFO: renamed from: b */
    private static File m40280b(File file, String... strArr) {
        for (String str : strArr) {
            if (str != null) {
                file = new File(file, str);
            }
        }
        return file;
    }

    /* JADX INFO: renamed from: c */
    private static Object[] m40281c(Object[] objArr, int i10) {
        Object[] objArr2 = new Object[i10];
        System.arraycopy(objArr, 0, objArr2, 0, i10);
        return objArr2;
    }

    /* JADX INFO: renamed from: d */
    private static String[] m40282d(String[] strArr, int i10) {
        String[] strArr2 = new String[i10];
        System.arraycopy(strArr, 0, strArr2, 0, i10);
        return strArr2;
    }

    /* JADX INFO: renamed from: e */
    static XmlResourceParser m40283e(Context context, String str, ProviderInfo providerInfo, int i10) {
        if (providerInfo == null) {
            throw new IllegalArgumentException("Couldn't find meta-data for provider with authority " + str);
        }
        if (providerInfo.metaData == null && i10 != 0) {
            Bundle bundle = new Bundle(1);
            providerInfo.metaData = bundle;
            bundle.putInt("android.support.FILE_PROVIDER_PATHS", i10);
        }
        XmlResourceParser xmlResourceParserLoadXmlMetaData = providerInfo.loadXmlMetaData(context.getPackageManager(), "android.support.FILE_PROVIDER_PATHS");
        if (xmlResourceParserLoadXmlMetaData != null) {
            return xmlResourceParserLoadXmlMetaData;
        }
        throw new IllegalArgumentException("Missing android.support.FILE_PROVIDER_PATHS meta-data");
    }

    /* JADX INFO: renamed from: f */
    private b m40284f() {
        b bVar;
        synchronized (this.f35451a) {
            try {
                AbstractC1451b.m5368d(this.f35453c, "mAuthority is null. Did you override attachInfo and did not call super.attachInfo()?");
                if (this.f35454d == null) {
                    this.f35454d = m40285g(getContext(), this.f35453c, this.f35452b);
                }
                bVar = this.f35454d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    /* JADX INFO: renamed from: g */
    private static b m40285g(Context context, String str, int i10) {
        b bVarM40288j;
        HashMap map = f35450i;
        synchronized (map) {
            try {
                bVarM40288j = (b) map.get(str);
                if (bVarM40288j == null) {
                    try {
                        try {
                            bVarM40288j = m40288j(context, str, i10);
                            map.put(str, bVarM40288j);
                        } catch (IOException e10) {
                            throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e10);
                        }
                    } catch (XmlPullParserException e11) {
                        throw new IllegalArgumentException("Failed to parse android.support.FILE_PROVIDER_PATHS meta-data", e11);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVarM40288j;
    }

    /* JADX INFO: renamed from: h */
    public static Uri m40286h(Context context, String str, File file) {
        return m40285g(context, str, 0).mo40292b(file);
    }

    /* JADX INFO: renamed from: i */
    private static int m40287i(String str) {
        if ("r".equals(str)) {
            return 268435456;
        }
        if ("w".equals(str) || "wt".equals(str)) {
            return 738197504;
        }
        if ("wa".equals(str)) {
            return 704643072;
        }
        if ("rw".equals(str)) {
            return 939524096;
        }
        if ("rwt".equals(str)) {
            return 1006632960;
        }
        throw new IllegalArgumentException("Invalid mode: " + str);
    }

    /* JADX INFO: renamed from: j */
    private static b m40288j(Context context, String str, int i10) throws XmlPullParserException, IOException {
        c cVar = new c(str);
        XmlResourceParser xmlResourceParserM40283e = m40283e(context, str, context.getPackageManager().resolveContentProvider(str, 128), i10);
        while (true) {
            int next = xmlResourceParserM40283e.next();
            if (next == 1) {
                return cVar;
            }
            if (next == 2) {
                String name = xmlResourceParserM40283e.getName();
                File externalStorageDirectory = null;
                String attributeValue = xmlResourceParserM40283e.getAttributeValue(null, AppMeasurementSdk.ConditionalUserProperty.NAME);
                String attributeValue2 = xmlResourceParserM40283e.getAttributeValue(null, "path");
                if ("root-path".equals(name)) {
                    externalStorageDirectory = f35449f;
                } else if ("files-path".equals(name)) {
                    externalStorageDirectory = context.getFilesDir();
                } else if ("cache-path".equals(name)) {
                    externalStorageDirectory = context.getCacheDir();
                } else if ("external-path".equals(name)) {
                    externalStorageDirectory = Environment.getExternalStorageDirectory();
                } else if ("external-files-path".equals(name)) {
                    File[] fileArrM40259h = AbstractC9471b.m40259h(context, null);
                    if (fileArrM40259h.length > 0) {
                        externalStorageDirectory = fileArrM40259h[0];
                    }
                } else if ("external-cache-path".equals(name)) {
                    File[] fileArrM40258g = AbstractC9471b.m40258g(context);
                    if (fileArrM40258g.length > 0) {
                        externalStorageDirectory = fileArrM40258g[0];
                    }
                } else if ("external-media-path".equals(name)) {
                    File[] fileArrM40290a = a.m40290a(context);
                    if (fileArrM40290a.length > 0) {
                        externalStorageDirectory = fileArrM40290a[0];
                    }
                }
                if (externalStorageDirectory != null) {
                    cVar.m40294c(attributeValue, m40280b(externalStorageDirectory, attributeValue2));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static String m40289k(String str) {
        return (str.length() <= 0 || str.charAt(str.length() + (-1)) != '/') ? str : str.substring(0, str.length() - 1);
    }

    @Override // android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (providerInfo.exported) {
            throw new SecurityException("Provider must not be exported");
        }
        if (!providerInfo.grantUriPermissions) {
            throw new SecurityException("Provider must grant uri permissions");
        }
        String str = providerInfo.authority;
        if (str == null || str.trim().isEmpty()) {
            throw new SecurityException("Provider must have a non-empty authority");
        }
        String str2 = providerInfo.authority.split(";")[0];
        synchronized (this.f35451a) {
            this.f35453c = str2;
        }
        HashMap map = f35450i;
        synchronized (map) {
            map.remove(str2);
        }
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return m40284f().mo40291a(uri).delete() ? 1 : 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        File fileMo40291a = m40284f().mo40291a(uri);
        int iLastIndexOf = fileMo40291a.getName().lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return "application/octet-stream";
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileMo40291a.getName().substring(iLastIndexOf + 1));
        return mimeTypeFromExtension != null ? mimeTypeFromExtension : "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public String getTypeAnonymous(Uri uri) {
        return "application/octet-stream";
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external inserts");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) {
        return ParcelFileDescriptor.open(m40284f().mo40291a(uri), m40287i(str));
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        int i10;
        File fileMo40291a = m40284f().mo40291a(uri);
        String queryParameter = uri.getQueryParameter("displayName");
        if (strArr == null) {
            strArr = f35448e;
        }
        String[] strArr3 = new String[strArr.length];
        Object[] objArr = new Object[strArr.length];
        int i11 = 0;
        for (String str3 : strArr) {
            if ("_display_name".equals(str3)) {
                strArr3[i11] = "_display_name";
                i10 = i11 + 1;
                objArr[i11] = queryParameter == null ? fileMo40291a.getName() : queryParameter;
            } else {
                if ("_size".equals(str3)) {
                    strArr3[i11] = "_size";
                    i10 = i11 + 1;
                    objArr[i11] = Long.valueOf(fileMo40291a.length());
                }
            }
            i11 = i10;
        }
        String[] strArrM40282d = m40282d(strArr3, i11);
        Object[] objArrM40281c = m40281c(objArr, i11);
        MatrixCursor matrixCursor = new MatrixCursor(strArrM40282d, 1);
        matrixCursor.addRow(objArrM40281c);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external updates");
    }

    protected AbstractC9472c(int i10) {
        this.f35451a = new Object();
        this.f35452b = i10;
    }
}
