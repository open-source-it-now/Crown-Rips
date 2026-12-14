package com.facebook.react;

import android.app.Application;
import cl.json.C4166c;
import com.airbnb.android.react.lottie.C4179i;
import com.appsflyer.reactnative.PCAppsFlyerPackage;
import com.appsflyer.reactnative.RNAppsFlyerPackage;
import com.facebook.reactnative.androidsdk.C5031b;
import com.reactnativecommunity.netinfo.C5896f;
import com.reactnativecommunity.webview.C5914n;
import com.reactnativegooglesignin.C5932m;
import com.th3rdwave.safeareacontext.C5945e;
import io.invertase.firebase.app.C6886b;
import io.invertase.firebase.messaging.C6908u;
import io.sentry.react.C7605r;
import java.util.ArrayList;
import java.util.Arrays;
import p317a4.AbstractC3204a;
import p317a4.C3222s;
import p422i8.C6868m;
import p433j6.C7775p;
import p558t6.C9054g;
import p571u6.C9130c;

/* JADX INFO: renamed from: com.facebook.react.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4677i {

    /* JADX INFO: renamed from: a */
    private Application f18770a;

    /* JADX INFO: renamed from: b */
    private AbstractC4485L f18771b;

    public C4677i(Application application) {
        this(application, null);
    }

    /* JADX INFO: renamed from: a */
    public ArrayList m20559a() {
        return new ArrayList(Arrays.asList(new C3222s(null), new C7775p(), new C5896f(), new C6868m(), new C6886b(), new C6908u(), new C5932m(), new C7605r(), new C9130c(), new C4179i(), new RNAppsFlyerPackage(), new PCAppsFlyerPackage(), new C5031b(), new C9054g(), new C5945e(), new C4166c(), new C5914n()));
    }

    public C4677i(Application application, AbstractC3204a abstractC3204a) {
        this.f18771b = null;
        this.f18770a = application;
    }
}
