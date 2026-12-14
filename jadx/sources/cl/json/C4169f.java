package cl.json;

import android.net.Uri;
import android.os.Environment;
import android.util.Base64;
import android.webkit.MimeTypeMap;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: renamed from: cl.json.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4169f {

    /* JADX INFO: renamed from: a */
    private final ReactApplicationContext f16959a;

    /* JADX INFO: renamed from: b */
    private ArrayList f16960b;

    /* JADX INFO: renamed from: c */
    private ArrayList f16961c;

    /* JADX INFO: renamed from: d */
    private String f16962d;

    /* JADX INFO: renamed from: e */
    private Boolean f16963e;

    public C4169f(ReadableArray readableArray, ArrayList arrayList, String str, Boolean bool, ReactApplicationContext reactApplicationContext) {
        this(readableArray, arrayList, bool, reactApplicationContext);
        this.f16962d = str;
    }

    /* JADX INFO: renamed from: a */
    private String m18740a(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (fileExtensionFromUrl != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private String m18741b(Uri uri) {
        return AbstractC4167d.m18728d(this.f16959a, uri, this.f16963e);
    }

    /* JADX INFO: renamed from: e */
    private boolean m18742e(Uri uri) {
        if (uri.getScheme() == null || !uri.getScheme().equals(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) {
            return false;
        }
        String strSubstring = uri.getSchemeSpecificPart().substring(0, uri.getSchemeSpecificPart().indexOf(";"));
        String str = this.f16962d;
        if (str == null) {
            this.f16962d = strSubstring;
            return true;
        }
        if (!str.equalsIgnoreCase(strSubstring) && this.f16962d.split("/")[0].equalsIgnoreCase(strSubstring.split("/")[0])) {
            this.f16962d = this.f16962d.split("/")[0].concat("/*");
            return true;
        }
        if (this.f16962d.equalsIgnoreCase(strSubstring)) {
            return true;
        }
        this.f16962d = "*/*";
        return true;
    }

    /* JADX INFO: renamed from: g */
    private boolean m18743g(Uri uri) {
        if ((uri.getScheme() == null || !uri.getScheme().equals(FirebaseAnalytics.Param.CONTENT)) && !"file".equals(uri.getScheme())) {
            return false;
        }
        String strM18740a = m18740a(uri.toString());
        if (strM18740a == null) {
            strM18740a = m18740a(m18741b(uri));
        }
        if (strM18740a == null) {
            strM18740a = "*/*";
        }
        String str = this.f16962d;
        if (str == null) {
            this.f16962d = strM18740a;
            return true;
        }
        if (!str.equalsIgnoreCase(strM18740a) && this.f16962d.split("/")[0].equalsIgnoreCase(strM18740a.split("/")[0])) {
            this.f16962d = this.f16962d.split("/")[0].concat("/*");
            return true;
        }
        if (this.f16962d.equalsIgnoreCase(strM18740a)) {
            return true;
        }
        this.f16962d = "*/*";
        return true;
    }

    /* JADX INFO: renamed from: c */
    public String m18744c() {
        String str = this.f16962d;
        return str == null ? "*/*" : str;
    }

    /* JADX INFO: renamed from: d */
    public ArrayList m18745d() {
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < this.f16960b.size(); i10++) {
            Uri uri = (Uri) this.f16960b.get(i10);
            if (m18742e(uri)) {
                String extensionFromMimeType = singleton.getExtensionFromMimeType(uri.getSchemeSpecificPart().substring(0, uri.getSchemeSpecificPart().indexOf(";")));
                String strSubstring = uri.getSchemeSpecificPart().substring(uri.getSchemeSpecificPart().indexOf(";base64,") + 8);
                String str = this.f16961c.size() >= i10 + 1 ? (String) this.f16961c.get(i10) : System.currentTimeMillis() + "." + extensionFromMimeType;
                try {
                    File file = new File(this.f16963e.booleanValue() ? this.f16959a.getCacheDir() : this.f16959a.getExternalCacheDir(), Environment.DIRECTORY_DOWNLOADS);
                    if (!file.exists() && !file.mkdirs()) {
                        throw new IOException("mkdirs failed on " + file.getAbsolutePath());
                    }
                    File file2 = new File(file, str);
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    fileOutputStream.write(Base64.decode(strSubstring, 0));
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    arrayList.add(AbstractC4167d.m18725a(this.f16959a, file2));
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            } else if (m18743g(uri) && uri.getPath() != null) {
                if (this.f16961c.size() >= i10 + 1) {
                    arrayList.add(AbstractC4167d.m18725a(this.f16959a, new File(uri.getPath(), (String) this.f16961c.get(i10))));
                } else {
                    arrayList.add(AbstractC4167d.m18725a(this.f16959a, new File(uri.getPath())));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public boolean m18746f() {
        boolean z10 = true;
        for (Uri uri : this.f16960b) {
            z10 = m18742e(uri) || m18743g(uri);
            if (!z10) {
                break;
            }
        }
        return z10;
    }

    public C4169f(ReadableArray readableArray, ArrayList arrayList, Boolean bool, ReactApplicationContext reactApplicationContext) {
        this.f16960b = new ArrayList();
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            String string = readableArray.getString(i10);
            if (string != null) {
                this.f16960b.add(Uri.parse(string));
            }
        }
        this.f16961c = arrayList;
        this.f16963e = bool;
        this.f16959a = reactApplicationContext;
    }
}
