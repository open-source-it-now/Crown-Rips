package com.crownrips.app;

import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import androidx.core.app.C3546j;
import androidx.core.app.C3550n;
import com.crownrips.app.MainApplication;
import com.facebook.react.AbstractC4483J;
import com.facebook.react.C4677i;
import com.facebook.react.InterfaceC4799u;
import com.facebook.react.InterfaceC5016x;
import com.facebook.react.defaults.C4549a;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p246U5.C2507f;
import p402h1.AbstractC6703b;
import p433j6.AbstractC7768i;
import p433j6.C7761b;
import p433j6.C7763d;
import p462l8.AbstractC8202g;
import p555t3.EnumC9038d;
import p571u6.C9128a;
import p571u6.C9135h;
import p605x3.C9327a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34230d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u000f\u001a\u00020\u000b8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u0010"}, m34231d2 = {"Lcom/crownrips/app/MainApplication;", "Landroid/app/Application;", "Lcom/facebook/react/u;", "<init>", "()V", "", "onCreate", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Lcom/facebook/react/x;", "a", "Lkotlin/Lazy;", "()Lcom/facebook/react/x;", "reactHost", "app_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public class MainApplication extends Application implements InterfaceC4799u {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Lazy reactHost = AbstractC8202g.m35228a(new Function0() { // from class: h1.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return MainApplication.m18934d(this.f26529a);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final InterfaceC5016x m18934d(MainApplication mainApplication) {
        Context applicationContext = mainApplication.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        ArrayList arrayListM20559a = new C4677i(mainApplication).m20559a();
        Intrinsics.checkNotNullExpressionValue(arrayListM20559a, "apply(...)");
        return C9135h.m39263a(applicationContext, arrayListM20559a, (252 & 4) != 0 ? ".expo/.virtual-metro-entry" : null, (252 & 8) != 0 ? "index.android.bundle" : null, (252 & 16) != 0 ? null : null, (252 & 32) != 0 ? null : null, (252 & 64) != 0 ? C9327a.f34962b : false, (252 & 128) != 0 ? null : null);
    }

    @Override // com.facebook.react.InterfaceC4799u
    /* JADX INFO: renamed from: a */
    public InterfaceC5016x mo18935a() {
        return (InterfaceC5016x) this.reactHost.getValue();
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C9128a.m39256c(this, newConfig);
    }

    @Override // android.app.Application
    public void onCreate() {
        EnumC9038d enumC9038dValueOf;
        super.onCreate();
        C4549a c4549a = C4549a.f18402a;
        try {
            String upperCase = "stable".toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            enumC9038dValueOf = EnumC9038d.valueOf(upperCase);
        } catch (IllegalArgumentException unused) {
            enumC9038dValueOf = EnumC9038d.STABLE;
        }
        c4549a.m20195e(enumC9038dValueOf);
        AbstractC4483J.m20070a(this);
        C7763d.m33809f();
        AbstractC7768i.m33817d(C7761b.m33795g().mo33802a("WzEsIjY0MDFmMzk1NDcxNzQ5ODA4YzJlYzljYjMzOWYyMjFjIiwibW9iaWxlLWNvbmZpZ3VyYXRpb24uMS4wLjAiXQ==").mo33804c("WzEsInVzLWVhc3QtMSIsIjkyZDRiNWRmLWE4OWMtNDE3ZS04YWFiLTZkMWZjMWIzN2JlMSIsImYwZGxXaXJTQjBkYTBWUGVubFRQeFBYRXFkNnlIWXJDT04veCJd").mo33806e(false).mo33805d(C2507f.d.AUTO_ENROLL).mo33803b(Integer.valueOf(AbstractC6703b.f26530a)).build(), getApplicationContext());
        C3550n.m14603d(this).m14606c(new C3546j.c("sunrise", 3).m14502b("Promotions").m14501a());
        C9128a.m39255b(this);
    }
}
