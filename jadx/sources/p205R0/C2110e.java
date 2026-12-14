package p205R0;

import android.app.Activity;
import android.content.Intent;
import cl.json.C4168e;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.modules.appstate.AppStateModule;

/* JADX INFO: renamed from: R0.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2110e extends AbstractC2120o {
    public C2110e(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        m8144n(new Intent("com.facebook.stories.ADD_TO_STORY"));
    }

    /* JADX INFO: renamed from: q */
    private void m8128q(ReadableMap readableMap) {
        String string;
        if (!AbstractC2119n.m8135j("appId", readableMap)) {
            throw new IllegalArgumentException("appId was not provided.");
        }
        if (!AbstractC2119n.m8135j("backgroundImage", readableMap) && !AbstractC2119n.m8135j("backgroundVideo", readableMap) && !AbstractC2119n.m8135j("stickerImage", readableMap)) {
            throw new IllegalArgumentException("Invalid background or sticker assets provided.");
        }
        Activity currentActivity = this.f7257a.getCurrentActivity();
        if (currentActivity == null) {
            C2122q.m8146a("Something went wrong");
            return;
        }
        this.f7258b.putExtra("com.facebook.platform.extra.APPLICATION_ID", readableMap.getString("appId"));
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
        boolean z10 = AbstractC2119n.m8135j("backgroundImage", readableMap) || AbstractC2119n.m8135j("backgroundVideo", readableMap);
        if (z10) {
            if (AbstractC2119n.m8135j("backgroundImage", readableMap)) {
                string = readableMap.getString("backgroundImage");
            } else {
                string = AbstractC2119n.m8135j("backgroundVideo", readableMap) ? readableMap.getString("backgroundVideo") : "";
            }
            C4168e c4168e = new C4168e(string, "image/jpeg", AppStateModule.APP_STATE_BACKGROUND, bool, this.f7257a);
            this.f7258b.setDataAndType(c4168e.m18738d(), c4168e.m18737c());
            this.f7258b.setFlags(1);
        }
        if (AbstractC2119n.m8135j("stickerImage", readableMap)) {
            C4168e c4168e2 = new C4168e(readableMap.getString("stickerImage"), "image/png", "sticker", bool, this.f7257a);
            if (!z10) {
                this.f7258b.setType("image/*");
            }
            this.f7258b.putExtra("interactive_asset_uri", c4168e2.m18738d());
            currentActivity.grantUriPermission("com.facebook.katana", c4168e2.m18738d(), 1);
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
        return "com.facebook.katana";
    }

    @Override // p205R0.AbstractC2119n
    /* JADX INFO: renamed from: i */
    protected String mo8126i() {
        return "market://details?id=com.facebook.katana";
    }

    @Override // p205R0.AbstractC2120o, p205R0.AbstractC2119n
    /* JADX INFO: renamed from: l */
    public void mo8127l(ReadableMap readableMap) {
        super.mo8127l(readableMap);
        m8128q(readableMap);
        m8145p(readableMap);
    }
}
