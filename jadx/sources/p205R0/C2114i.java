package p205R0;

import android.app.Activity;
import android.content.Intent;
import cl.json.C4168e;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.modules.appstate.AppStateModule;

/* JADX INFO: renamed from: R0.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2114i extends AbstractC2120o {
    public C2114i(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        m8144n(new Intent("com.instagram.share.ADD_TO_STORY"));
    }

    /* JADX INFO: renamed from: q */
    private void m8133q(ReadableMap readableMap) {
        String string;
        if (!AbstractC2119n.m8135j("backgroundImage", readableMap) && !AbstractC2119n.m8135j("backgroundVideo", readableMap) && !AbstractC2119n.m8135j("stickerImage", readableMap)) {
            throw new IllegalArgumentException("Invalid background or sticker assets provided.");
        }
        Activity currentActivity = this.f7257a.getCurrentActivity();
        if (currentActivity == null) {
            C2122q.m8146a("Something went wrong");
            return;
        }
        this.f7258b.putExtra("source_application", readableMap.getString("appId"));
        this.f7258b.putExtra("bottom_background_color", "#906df4");
        this.f7258b.putExtra("top_background_color", "#837DF4");
        if (AbstractC2119n.m8135j("attributionURL", readableMap)) {
            this.f7258b.putExtra("content_url", readableMap.getString("attributionURL"));
        }
        if (AbstractC2119n.m8135j("backgroundTopColor", readableMap)) {
            this.f7258b.putExtra("top_background_color", readableMap.getString("backgroundTopColor"));
        }
        if (AbstractC2119n.m8135j("backgroundBottomColor", readableMap)) {
            this.f7258b.putExtra("bottom_background_color", readableMap.getString("backgroundBottomColor"));
        }
        Boolean boolValueOf = Boolean.FALSE;
        if (AbstractC2119n.m8135j("useInternalStorage", readableMap)) {
            boolValueOf = Boolean.valueOf(readableMap.getBoolean("useInternalStorage"));
        }
        Boolean bool = boolValueOf;
        if (AbstractC2119n.m8135j("linkUrl", readableMap)) {
            this.f7258b.putExtra("link_url", readableMap.getString("linkUrl"));
        }
        if (AbstractC2119n.m8135j("linkText", readableMap)) {
            this.f7258b.putExtra("link_text", readableMap.getString("linkText"));
        }
        boolean z10 = AbstractC2119n.m8135j("backgroundImage", readableMap) || AbstractC2119n.m8135j("backgroundVideo", readableMap);
        if (z10) {
            String str = "image/jpeg";
            if (AbstractC2119n.m8135j("backgroundImage", readableMap)) {
                string = readableMap.getString("backgroundImage");
            } else if (AbstractC2119n.m8135j("backgroundVideo", readableMap)) {
                string = readableMap.getString("backgroundVideo");
                str = "video/*";
            } else {
                string = "";
            }
            C4168e c4168e = new C4168e(string, str, AppStateModule.APP_STATE_BACKGROUND, bool, this.f7257a);
            this.f7258b.setDataAndType(c4168e.m18738d(), c4168e.m18737c());
            this.f7258b.setFlags(1);
        }
        if (AbstractC2119n.m8135j("stickerImage", readableMap)) {
            C4168e c4168e2 = new C4168e(readableMap.getString("stickerImage"), "image/png", "sticker", bool, this.f7257a);
            if (!z10) {
                this.f7258b.setType("image/*");
            }
            this.f7258b.putExtra("interactive_asset_uri", c4168e2.m18738d());
            currentActivity.grantUriPermission("com.instagram.android", c4168e2.m18738d(), 1);
        }
    }

    @Override // p205R0.AbstractC2119n
    /* JADX INFO: renamed from: b */
    protected String mo8124b() {
        return null;
    }

    @Override // p205R0.AbstractC2119n
    /* JADX INFO: renamed from: h */
    protected String mo8125h() {
        return "com.instagram.android";
    }

    @Override // p205R0.AbstractC2119n
    /* JADX INFO: renamed from: i */
    protected String mo8126i() {
        return "https://play.google.com/store/apps/details?id=com.instagram.android";
    }

    @Override // p205R0.AbstractC2120o, p205R0.AbstractC2119n
    /* JADX INFO: renamed from: l */
    public void mo8127l(ReadableMap readableMap) {
        super.mo8127l(readableMap);
        m8133q(readableMap);
        m8145p(readableMap);
    }
}
