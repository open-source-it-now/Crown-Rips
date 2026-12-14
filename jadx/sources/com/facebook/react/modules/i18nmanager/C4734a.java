package com.facebook.react.modules.i18nmanager;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p132L.AbstractC1281e;

/* JADX INFO: renamed from: com.facebook.react.modules.i18nmanager.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4734a {

    /* JADX INFO: renamed from: a */
    public static final a f18910a = new a(null);

    /* JADX INFO: renamed from: b */
    private static final C4734a f18911b = new C4734a();

    /* JADX INFO: renamed from: com.facebook.react.modules.i18nmanager.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4734a m20692a() {
            return m20693b();
        }

        /* JADX INFO: renamed from: b */
        public final C4734a m20693b() {
            return C4734a.f18911b;
        }

        private a() {
        }
    }

    private C4734a() {
    }

    /* JADX INFO: renamed from: c */
    private final boolean m20680c(Context context) {
        return (context.getApplicationInfo().flags & 4194304) != 0;
    }

    /* JADX INFO: renamed from: f */
    public static final C4734a m20681f() {
        return f18910a.m20693b();
    }

    /* JADX INFO: renamed from: g */
    private final boolean m20682g() {
        return AbstractC1281e.m4822a(Locale.getAvailableLocales()[0]) == 1;
    }

    /* JADX INFO: renamed from: h */
    private final boolean m20683h(Context context, String str, boolean z10) {
        return context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).getBoolean(str, z10);
    }

    /* JADX INFO: renamed from: j */
    private final boolean m20684j(Context context) {
        return m20683h(context, "RCTI18nUtil_allowRTL", true);
    }

    /* JADX INFO: renamed from: k */
    private final boolean m20685k(Context context) {
        return m20683h(context, "RCTI18nUtil_forceRTL", false) || StringsKt.m35022w(System.getProperty("FORCE_RTL_FOR_TESTING", "false"), "true", true);
    }

    /* JADX INFO: renamed from: l */
    private final void m20686l(Context context, String str, boolean z10) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.facebook.react.modules.i18nmanager.I18nUtil", 0).edit();
        editorEdit.putBoolean(str, z10);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: b */
    public final void m20687b(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        m20686l(context, "RCTI18nUtil_allowRTL", z10);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m20688d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return m20683h(context, "RCTI18nUtil_makeRTLFlipLeftAndRightStyles", true);
    }

    /* JADX INFO: renamed from: e */
    public final void m20689e(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        m20686l(context, "RCTI18nUtil_forceRTL", z10);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m20690i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!m20680c(context)) {
            return false;
        }
        if (m20685k(context)) {
            return true;
        }
        return m20684j(context) && m20682g();
    }

    /* JADX INFO: renamed from: m */
    public final void m20691m(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        m20686l(context, "RCTI18nUtil_makeRTLFlipLeftAndRightStyles", z10);
    }
}
