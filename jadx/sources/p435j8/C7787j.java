package p435j8;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import io.invertase.firebase.app.AbstractC6885a;

/* JADX INFO: renamed from: j8.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7787j {

    /* JADX INFO: renamed from: a */
    private static C7787j f30132a = new C7787j();

    /* JADX INFO: renamed from: d */
    private Bundle m33860d() {
        ApplicationInfo applicationInfo;
        try {
            Context contextM30188a = AbstractC6885a.m30188a();
            PackageManager packageManager = contextM30188a.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(contextM30188a.getPackageName(), 128)) == null) {
                return null;
            }
            return applicationInfo.metaData;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static C7787j m33861e() {
        return f30132a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m33862a(String str) {
        Bundle bundleM33860d = m33860d();
        if (bundleM33860d == null) {
            return false;
        }
        return bundleM33860d.containsKey("rnfirebase_" + str);
    }

    /* JADX INFO: renamed from: b */
    public WritableMap m33863b() {
        Bundle bundleM33860d = m33860d();
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (bundleM33860d != null) {
            for (String str : bundleM33860d.keySet()) {
                if (str.startsWith("rnfirebase_")) {
                    Object obj = bundleM33860d.get(str);
                    if (obj == null) {
                        writableMapCreateMap.putNull(str);
                    } else if (obj instanceof String) {
                        writableMapCreateMap.putString(str, (String) obj);
                    } else if (obj instanceof Boolean) {
                        writableMapCreateMap.putBoolean(str, ((Boolean) obj).booleanValue());
                    } else if (obj instanceof Integer) {
                        writableMapCreateMap.putInt(str, ((Integer) obj).intValue());
                    }
                }
            }
        }
        return writableMapCreateMap;
    }

    /* JADX INFO: renamed from: c */
    public int m33864c(String str, int i10) {
        Bundle bundleM33860d = m33860d();
        if (bundleM33860d == null) {
            return i10;
        }
        return bundleM33860d.getInt("rnfirebase_" + str, i10);
    }
}
