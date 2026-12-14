package cl.json;

import android.net.Uri;
import android.os.Environment;
import android.util.Base64;
import android.webkit.MimeTypeMap;
import com.facebook.react.bridge.ReactApplicationContext;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: renamed from: cl.json.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4168e {

    /* JADX INFO: renamed from: a */
    private final ReactApplicationContext f16953a;

    /* JADX INFO: renamed from: b */
    private String f16954b;

    /* JADX INFO: renamed from: c */
    private Uri f16955c;

    /* JADX INFO: renamed from: d */
    private String f16956d;

    /* JADX INFO: renamed from: e */
    private String f16957e;

    /* JADX INFO: renamed from: f */
    private Boolean f16958f;

    public C4168e(String str, String str2, String str3, Boolean bool, ReactApplicationContext reactApplicationContext) {
        this(str, str3, bool, reactApplicationContext);
        this.f16956d = str2;
    }

    /* JADX INFO: renamed from: a */
    private String m18733a(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (fileExtensionFromUrl != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private String m18734b(Uri uri) {
        return AbstractC4167d.m18728d(this.f16953a, uri, this.f16958f);
    }

    /* JADX INFO: renamed from: e */
    private boolean m18735e() {
        if (this.f16955c.getScheme() == null || !this.f16955c.getScheme().equals(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        for (char c10 : this.f16955c.toString().substring(5).toCharArray()) {
            if (c10 == ';') {
                break;
            }
            sb2.append(c10);
        }
        this.f16956d = sb2.toString();
        return true;
    }

    /* JADX INFO: renamed from: g */
    private boolean m18736g() {
        if (this.f16955c.getScheme() == null || !(this.f16955c.getScheme().equals(FirebaseAnalytics.Param.CONTENT) || this.f16955c.getScheme().equals("file"))) {
            return false;
        }
        if (this.f16956d != null) {
            return true;
        }
        String strM18733a = m18733a(this.f16955c.toString());
        this.f16956d = strM18733a;
        if (strM18733a == null) {
            String strM18734b = m18734b(this.f16955c);
            if (strM18734b == null) {
                return false;
            }
            this.f16956d = m18733a(strM18734b);
        }
        if (this.f16956d == null) {
            this.f16956d = "*/*";
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public String m18737c() {
        String str = this.f16956d;
        return str == null ? "*/*" : str;
    }

    /* JADX INFO: renamed from: d */
    public Uri m18738d() {
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(m18737c());
        if (m18735e()) {
            String strSubstring = this.f16955c.toString().substring(this.f16956d.length() + 13);
            String str = this.f16957e;
            if (str == null) {
                str = System.nanoTime() + "";
            }
            try {
                File file = new File(this.f16958f.booleanValue() ? this.f16953a.getCacheDir() : this.f16953a.getExternalCacheDir(), Environment.DIRECTORY_DOWNLOADS);
                if (!file.exists() && !file.mkdirs()) {
                    throw new IOException("mkdirs failed on " + file.getAbsolutePath());
                }
                File file2 = new File(file, str + "." + extensionFromMimeType);
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                fileOutputStream.write(Base64.decode(strSubstring, 0));
                fileOutputStream.flush();
                fileOutputStream.close();
                return AbstractC4167d.m18725a(this.f16953a, file2);
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        } else if (m18736g()) {
            Uri uri = Uri.parse(this.f16954b);
            if (uri.getPath() == null) {
                return null;
            }
            return AbstractC4167d.m18725a(this.f16953a, new File(uri.getPath()));
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public boolean m18739f() {
        return m18735e() || m18736g();
    }

    public C4168e(String str, String str2, Boolean bool, ReactApplicationContext reactApplicationContext) {
        this.f16954b = str;
        this.f16955c = Uri.parse(str);
        this.f16957e = str2;
        this.f16958f = bool;
        this.f16953a = reactApplicationContext;
    }
}
