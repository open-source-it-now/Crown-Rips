package p435j8;

import android.content.SharedPreferences;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import io.invertase.firebase.app.AbstractC6885a;
import java.util.Map;

/* JADX INFO: renamed from: j8.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7788k {

    /* JADX INFO: renamed from: b */
    private static C7788k f30133b = new C7788k();

    /* JADX INFO: renamed from: a */
    private SharedPreferences f30134a;

    /* JADX INFO: renamed from: e */
    private SharedPreferences m33865e() {
        if (this.f30134a == null) {
            this.f30134a = AbstractC6885a.m30188a().getSharedPreferences("io.invertase.firebase", 0);
        }
        return this.f30134a;
    }

    /* JADX INFO: renamed from: f */
    public static C7788k m33866f() {
        return f30133b;
    }

    /* JADX INFO: renamed from: a */
    public void m33867a() {
        m33865e().edit().clear().apply();
    }

    /* JADX INFO: renamed from: b */
    public boolean m33868b(String str) {
        return m33865e().contains(str);
    }

    /* JADX INFO: renamed from: c */
    public WritableMap m33869c() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        for (Map.Entry<String, ?> entry : m33865e().getAll().entrySet()) {
            AbstractC7789l.m33879g(entry.getKey(), entry.getValue(), writableMapCreateMap);
        }
        return writableMapCreateMap;
    }

    /* JADX INFO: renamed from: d */
    public int m33870d(String str, int i10) {
        return m33865e().getInt(str, i10);
    }

    /* JADX INFO: renamed from: g */
    public void m33871g(String str, boolean z10) {
        m33865e().edit().putBoolean(str, z10).apply();
    }

    /* JADX INFO: renamed from: h */
    public void m33872h(String str, String str2) {
        m33865e().edit().putString(str, str2).apply();
    }
}
