package p205R0;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: renamed from: R0.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2120o extends AbstractC2119n {

    /* JADX INFO: renamed from: f */
    protected String f7262f;

    /* JADX INFO: renamed from: g */
    protected String f7263g;

    public AbstractC2120o(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.f7262f = null;
        this.f7263g = null;
    }

    @Override // p205R0.AbstractC2119n
    /* JADX INFO: renamed from: l */
    public void mo8127l(ReadableMap readableMap) {
        String strMo8126i;
        System.out.println(mo8125h());
        if (mo8125h() != null || mo8124b() != null || mo8126i() != null) {
            if (AbstractC2119n.m8136k(mo8125h(), this.f7257a)) {
                System.out.println("INSTALLED");
                if (mo8138a() != null) {
                    m8141f().setComponent(new ComponentName(mo8125h(), mo8138a()));
                } else {
                    m8141f().setPackage(mo8125h());
                }
                super.mo8127l(readableMap);
                return;
            }
            System.out.println("NOT INSTALLED");
            if (mo8124b() != null) {
                strMo8126i = mo8124b().replace("{url}", AbstractC2119n.m8137o(readableMap.getString(ImagesContract.URL))).replace("{message}", AbstractC2119n.m8137o(readableMap.getString("message")));
            } else {
                strMo8126i = mo8126i() != null ? mo8126i() : "";
            }
            m8144n(new Intent(new Intent("android.intent.action.VIEW", Uri.parse(strMo8126i))));
        }
        super.mo8127l(readableMap);
    }

    @Override // p205R0.AbstractC2119n
    /* JADX INFO: renamed from: m */
    protected void mo8143m() {
        m8145p(null);
    }

    /* JADX INFO: renamed from: p */
    protected void m8145p(ReadableMap readableMap) {
        if (!this.f7261e.hasKey("forceDialog") || !this.f7261e.getBoolean("forceDialog")) {
            m8141f().addFlags(268435456);
            this.f7257a.startActivity(m8141f());
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putBoolean(FirebaseAnalytics.Param.SUCCESS, true);
            writableMapCreateMap.putString("message", m8141f().getPackage());
            C2122q.m8147b(writableMapCreateMap);
            return;
        }
        Activity currentActivity = this.f7257a.getCurrentActivity();
        if (currentActivity == null) {
            C2122q.m8146a("Something went wrong");
            return;
        }
        if (readableMap != null && !AbstractC2119n.m8135j("social", readableMap)) {
            throw new IllegalArgumentException("social is empty");
        }
        if (C2122q.m8149d()) {
            Intent intentCreateChooser = Intent.createChooser(m8141f(), this.f7259c, C2122q.m8148c(this.f7257a));
            intentCreateChooser.addFlags(1073741824);
            currentActivity.startActivityForResult(intentCreateChooser, 16845);
            return;
        }
        Intent intentCreateChooser2 = Intent.createChooser(m8141f(), this.f7259c);
        intentCreateChooser2.addFlags(1073741824);
        currentActivity.startActivityForResult(intentCreateChooser2, 16845);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putBoolean(FirebaseAnalytics.Param.SUCCESS, true);
        writableMapCreateMap2.putString("message", "OK");
        C2122q.m8147b(writableMapCreateMap2);
    }
}
