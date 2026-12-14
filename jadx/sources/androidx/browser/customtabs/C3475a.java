package androidx.browser.customtabs;

import android.os.Bundle;

/* JADX INFO: renamed from: androidx.browser.customtabs.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3475a {

    /* JADX INFO: renamed from: a */
    public final Integer f12938a;

    /* JADX INFO: renamed from: b */
    public final Integer f12939b;

    /* JADX INFO: renamed from: c */
    public final Integer f12940c;

    /* JADX INFO: renamed from: d */
    public final Integer f12941d;

    /* JADX INFO: renamed from: androidx.browser.customtabs.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private Integer f12942a;

        /* JADX INFO: renamed from: b */
        private Integer f12943b;

        /* JADX INFO: renamed from: c */
        private Integer f12944c;

        /* JADX INFO: renamed from: d */
        private Integer f12945d;

        /* JADX INFO: renamed from: a */
        public C3475a m14050a() {
            return new C3475a(this.f12942a, this.f12943b, this.f12944c, this.f12945d);
        }

        /* JADX INFO: renamed from: b */
        public a m14051b(int i10) {
            this.f12943b = Integer.valueOf(i10);
            return this;
        }
    }

    C3475a(Integer num, Integer num2, Integer num3, Integer num4) {
        this.f12938a = num;
        this.f12939b = num2;
        this.f12940c = num3;
        this.f12941d = num4;
    }

    /* JADX INFO: renamed from: a */
    Bundle m14049a() {
        Bundle bundle = new Bundle();
        Integer num = this.f12938a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.f12939b;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = this.f12940c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = this.f12941d;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }
}
