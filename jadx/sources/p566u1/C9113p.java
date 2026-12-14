package p566u1;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.facebook.C4322M;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: u1.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9113p {

    /* JADX INFO: renamed from: c */
    public static final a f34267c = new a(null);

    /* JADX INFO: renamed from: a */
    private final String f34268a;

    /* JADX INFO: renamed from: b */
    private final boolean f34269b;

    /* JADX INFO: renamed from: u1.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m39215a() {
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(C4322M.m19014m()).edit();
            editorEdit.remove("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage");
            editorEdit.remove("com.facebook.appevents.SourceApplicationInfo.openedByApplink");
            editorEdit.apply();
        }

        /* JADX INFO: renamed from: b */
        public final C9113p m39216b() {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(C4322M.m19014m());
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (defaultSharedPreferences.contains("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage")) {
                return new C9113p(defaultSharedPreferences.getString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", null), defaultSharedPreferences.getBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", false), defaultConstructorMarker);
            }
            return null;
        }

        private a() {
        }
    }

    public /* synthetic */ C9113p(String str, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z10);
    }

    /* JADX INFO: renamed from: a */
    public final void m39214a() {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(C4322M.m19014m()).edit();
        editorEdit.putString("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage", this.f34268a);
        editorEdit.putBoolean("com.facebook.appevents.SourceApplicationInfo.openedByApplink", this.f34269b);
        editorEdit.apply();
    }

    public String toString() {
        String str = this.f34269b ? "Applink" : "Unclassified";
        if (this.f34268a == null) {
            return str;
        }
        return str + '(' + this.f34268a + ')';
    }

    private C9113p(String str, boolean z10) {
        this.f34268a = str;
        this.f34269b = z10;
    }
}
