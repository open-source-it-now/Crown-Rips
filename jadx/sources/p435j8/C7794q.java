package p435j8;

import android.content.SharedPreferences;
import io.invertase.firebase.app.AbstractC6885a;

/* JADX INFO: renamed from: j8.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7794q {

    /* JADX INFO: renamed from: b */
    private static C7794q f30145b = new C7794q();

    /* JADX INFO: renamed from: a */
    private SharedPreferences f30146a;

    /* JADX INFO: renamed from: a */
    private SharedPreferences m33894a() {
        if (this.f30146a == null) {
            this.f30146a = AbstractC6885a.m30188a().getSharedPreferences("io.invertase.firebase", 0);
        }
        return this.f30146a;
    }

    /* JADX INFO: renamed from: b */
    public static C7794q m33895b() {
        return f30145b;
    }

    /* JADX INFO: renamed from: c */
    public String m33896c(String str, String str2) {
        return m33894a().getString(str, str2);
    }

    /* JADX INFO: renamed from: d */
    public SharedPreferences.Editor m33897d(String str) {
        return m33894a().edit().remove(str);
    }

    /* JADX INFO: renamed from: e */
    public void m33898e(String str, String str2) {
        m33894a().edit().putString(str, str2).apply();
    }
}
