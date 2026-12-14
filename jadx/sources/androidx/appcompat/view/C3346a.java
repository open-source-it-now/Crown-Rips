package androidx.appcompat.view;

import android.content.Context;
import android.content.res.Configuration;
import p376f.AbstractC6391b;

/* JADX INFO: renamed from: androidx.appcompat.view.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3346a {

    /* JADX INFO: renamed from: a */
    private Context f11975a;

    private C3346a(Context context) {
        this.f11975a = context;
    }

    /* JADX INFO: renamed from: b */
    public static C3346a m13051b(Context context) {
        return new C3346a(context);
    }

    /* JADX INFO: renamed from: a */
    public boolean m13052a() {
        return this.f11975a.getApplicationInfo().targetSdkVersion < 14;
    }

    /* JADX INFO: renamed from: c */
    public int m13053c() {
        return this.f11975a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    /* JADX INFO: renamed from: d */
    public int m13054d() {
        Configuration configuration = this.f11975a.getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i10 > 600) {
            return 5;
        }
        if (i10 > 960 && i11 > 720) {
            return 5;
        }
        if (i10 > 720 && i11 > 960) {
            return 5;
        }
        if (i10 >= 500) {
            return 4;
        }
        if (i10 > 640 && i11 > 480) {
            return 4;
        }
        if (i10 <= 480 || i11 <= 640) {
            return i10 >= 360 ? 3 : 2;
        }
        return 4;
    }

    /* JADX INFO: renamed from: e */
    public boolean m13055e() {
        return this.f11975a.getResources().getBoolean(AbstractC6391b.f24294a);
    }

    /* JADX INFO: renamed from: f */
    public boolean m13056f() {
        return true;
    }
}
