package androidx.browser.customtabs;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.core.app.AbstractC3541e;
import java.util.ArrayList;
import p627z.AbstractC9471b;

/* JADX INFO: renamed from: androidx.browser.customtabs.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3478d {

    /* JADX INFO: renamed from: a */
    public final Intent f12952a;

    /* JADX INFO: renamed from: b */
    public final Bundle f12953b;

    /* JADX INFO: renamed from: androidx.browser.customtabs.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a {
        /* JADX INFO: renamed from: a */
        static String m14069a() {
            LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
            if (adjustedDefault.size() > 0) {
                return adjustedDefault.get(0).toLanguageTag();
            }
            return null;
        }
    }

    C3478d(Intent intent, Bundle bundle) {
        this.f12952a = intent;
        this.f12953b = bundle;
    }

    /* JADX INFO: renamed from: a */
    public void m14068a(Context context, Uri uri) {
        this.f12952a.setData(uri);
        AbstractC9471b.m40267p(context, this.f12952a, this.f12953b);
    }

    /* JADX INFO: renamed from: androidx.browser.customtabs.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: c */
        private ArrayList f12956c;

        /* JADX INFO: renamed from: d */
        private Bundle f12957d;

        /* JADX INFO: renamed from: e */
        private ArrayList f12958e;

        /* JADX INFO: renamed from: f */
        private SparseArray f12959f;

        /* JADX INFO: renamed from: g */
        private Bundle f12960g;

        /* JADX INFO: renamed from: a */
        private final Intent f12954a = new Intent("android.intent.action.VIEW");

        /* JADX INFO: renamed from: b */
        private final C3475a.a f12955b = new C3475a.a();

        /* JADX INFO: renamed from: h */
        private int f12961h = 0;

        /* JADX INFO: renamed from: i */
        private boolean f12962i = true;

        public b() {
        }

        /* JADX INFO: renamed from: b */
        private void m14070b() {
            String strM14069a = a.m14069a();
            if (TextUtils.isEmpty(strM14069a)) {
                return;
            }
            Bundle bundleExtra = this.f12954a.hasExtra("com.android.browser.headers") ? this.f12954a.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (bundleExtra.containsKey("Accept-Language")) {
                return;
            }
            bundleExtra.putString("Accept-Language", strM14069a);
            this.f12954a.putExtra("com.android.browser.headers", bundleExtra);
        }

        /* JADX INFO: renamed from: e */
        private void m14071e(IBinder iBinder, PendingIntent pendingIntent) {
            Bundle bundle = new Bundle();
            AbstractC3541e.m14480a(bundle, "android.support.customtabs.extra.SESSION", iBinder);
            if (pendingIntent != null) {
                bundle.putParcelable("android.support.customtabs.extra.SESSION_ID", pendingIntent);
            }
            this.f12954a.putExtras(bundle);
        }

        /* JADX INFO: renamed from: a */
        public C3478d m14072a() {
            if (!this.f12954a.hasExtra("android.support.customtabs.extra.SESSION")) {
                m14071e(null, null);
            }
            ArrayList<? extends Parcelable> arrayList = this.f12956c;
            if (arrayList != null) {
                this.f12954a.putParcelableArrayListExtra("android.support.customtabs.extra.MENU_ITEMS", arrayList);
            }
            ArrayList<? extends Parcelable> arrayList2 = this.f12958e;
            if (arrayList2 != null) {
                this.f12954a.putParcelableArrayListExtra("android.support.customtabs.extra.TOOLBAR_ITEMS", arrayList2);
            }
            this.f12954a.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f12962i);
            this.f12954a.putExtras(this.f12955b.m14050a().m14049a());
            Bundle bundle = this.f12960g;
            if (bundle != null) {
                this.f12954a.putExtras(bundle);
            }
            if (this.f12959f != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putSparseParcelableArray("androidx.browser.customtabs.extra.COLOR_SCHEME_PARAMS", this.f12959f);
                this.f12954a.putExtras(bundle2);
            }
            this.f12954a.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", this.f12961h);
            m14070b();
            return new C3478d(this.f12954a, this.f12957d);
        }

        /* JADX INFO: renamed from: c */
        public b m14073c(C3475a c3475a) {
            this.f12960g = c3475a.m14049a();
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m14074d(C3480f c3480f) {
            this.f12954a.setPackage(c3480f.m14082d().getPackageName());
            m14071e(c3480f.m14081c(), c3480f.m14083e());
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m14075f(int i10) {
            if (i10 < 0 || i10 > 2) {
                throw new IllegalArgumentException("Invalid value for the shareState argument");
            }
            this.f12961h = i10;
            if (i10 == 1) {
                this.f12954a.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", true);
                return this;
            }
            if (i10 == 2) {
                this.f12954a.putExtra("android.support.customtabs.extra.SHARE_MENU_ITEM", false);
                return this;
            }
            this.f12954a.removeExtra("android.support.customtabs.extra.SHARE_MENU_ITEM");
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m14076g(boolean z10) {
            this.f12954a.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", z10 ? 1 : 0);
            return this;
        }

        /* JADX INFO: renamed from: h */
        public b m14077h(boolean z10) {
            this.f12954a.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", z10);
            return this;
        }

        public b(C3480f c3480f) {
            if (c3480f != null) {
                m14074d(c3480f);
            }
        }
    }
}
