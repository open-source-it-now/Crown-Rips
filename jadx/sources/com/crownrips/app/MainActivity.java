package com.crownrips.app;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.facebook.react.AbstractActivityC4776p;
import com.facebook.react.C4797s;
import com.facebook.react.defaults.AbstractC4550b;
import com.facebook.react.defaults.C4549a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p068F7.C0636d;
import p156N.AbstractC1641j0;
import p547s6.C8997d;
import p571u6.C9142o;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003¨\u0006\u0014"}, m34231d2 = {"Lcom/crownrips/app/MainActivity;", "Lcom/facebook/react/p;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "onNewIntent", "(Landroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "F", "()Ljava/lang/String;", "Lcom/facebook/react/s;", "D", "()Lcom/facebook/react/s;", "a", "app_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class MainActivity extends AbstractActivityC4776p {

    /* JADX INFO: renamed from: com.crownrips.app.MainActivity$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4302a extends AbstractC4550b {
        C4302a(MainActivity mainActivity, String str, boolean z10) {
            super(mainActivity, str, z10);
        }
    }

    @Override // com.facebook.react.AbstractActivityC4776p
    /* JADX INFO: renamed from: D */
    protected C4797s mo18931D() {
        return new C9142o(this, true, new C4302a(this, m18932F(), C4549a.m20191a()));
    }

    /* JADX INFO: renamed from: F */
    protected String m18932F() {
        return "main";
    }

    @Override // com.facebook.react.AbstractActivityC4776p, p208R3.InterfaceC2147a
    /* JADX INFO: renamed from: a */
    public void mo8222a() {
        if (Build.VERSION.SDK_INT > 30) {
            super.mo8222a();
        } else {
            if (moveTaskToBack(false)) {
                return;
            }
            super.mo8222a();
        }
    }

    @Override // com.facebook.react.AbstractActivityC4776p, androidx.fragment.app.AbstractActivityC3701j, androidx.activity.ComponentActivity, androidx.core.app.AbstractActivityC3542f, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C8997d.m38559i(applicationContext);
        C0636d.f2153a.m2585k(this);
        super.onCreate(null);
        getWindow().addFlags(128);
        AbstractC1641j0.m6299a(getWindow(), getWindow().getDecorView()).m6015f(2);
    }

    @Override // com.facebook.react.AbstractActivityC4776p, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
    }
}
