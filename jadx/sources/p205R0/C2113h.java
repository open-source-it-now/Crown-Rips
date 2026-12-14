package p205R0;

import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import cl.json.C4168e;
import cl.json.NativeRNShareSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: renamed from: R0.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2113h extends AbstractC2120o {
    public C2113h(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    /* JADX INFO: renamed from: q */
    private String m8129q(String str) {
        String[] strArrSplit = str.split("/");
        return strArrSplit[strArrSplit.length - 1];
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
        if (!AbstractC2119n.m8135j("type", readableMap)) {
            Log.e(NativeRNShareSpec.NAME, "No type provided");
            return;
        }
        String string = readableMap.getString("type");
        if (string.startsWith("text")) {
            m8131s(this.f7259c);
            return;
        }
        if (!AbstractC2119n.m8135j(ImagesContract.URL, readableMap)) {
            Log.e(NativeRNShareSpec.NAME, "No url provided");
            return;
        }
        String string2 = readableMap.getString(ImagesContract.URL);
        if (string2.startsWith("instagram://")) {
            m8132t(string2);
            return;
        }
        String strM8129q = m8129q(string);
        m8130r(string2, this.f7259c, Boolean.valueOf(string.startsWith("image")), strM8129q);
    }

    /* JADX INFO: renamed from: r */
    protected void m8130r(String str, String str2, Boolean bool, String str3) {
        C4168e c4168e;
        Boolean boolValueOf = Boolean.valueOf(AbstractC2119n.m8135j("useInternalStorage", this.f7261e) && this.f7261e.getBoolean("useInternalStorage"));
        if (bool.booleanValue()) {
            c4168e = new C4168e(str, "image/" + str3, "image", boolValueOf, this.f7257a);
        } else {
            c4168e = new C4168e(str, "video/" + str3, "video", boolValueOf, this.f7257a);
        }
        Uri uriM18738d = c4168e.m18738d();
        Intent intent = new Intent("android.intent.action.SEND");
        if (bool.booleanValue()) {
            intent.setType("image/*");
        } else {
            intent.setType("video/*");
        }
        intent.putExtra("android.intent.extra.STREAM", uriM18738d);
        intent.setPackage("com.instagram.android");
        Intent intent2 = new Intent("com.instagram.share.ADD_TO_STORY");
        intent2.setDataAndType(uriM18738d, str3);
        intent2.addFlags(1);
        intent2.setPackage("com.instagram.android");
        Intent intentCreateChooser = Intent.createChooser(intent, str2);
        intentCreateChooser.addFlags(268435456);
        intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent2});
        this.f7257a.getCurrentActivity().grantUriPermission("com.instagram.android", uriM18738d, 1);
        this.f7257a.startActivity(intentCreateChooser);
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean(FirebaseAnalytics.Param.SUCCESS, true);
        writableMapCreateMap.putString("message", m8141f().getPackage());
        C2122q.m8147b(writableMapCreateMap);
    }

    /* JADX INFO: renamed from: s */
    protected void m8131s(String str) {
        m8141f().setPackage("com.instagram.android");
        m8141f().setType("text/plain");
        m8141f().setAction("android.intent.action.SEND");
        super.mo8143m();
    }

    /* JADX INFO: renamed from: t */
    protected void m8132t(String str) {
        Uri uri = Uri.parse(str);
        m8141f().setAction("android.intent.action.VIEW");
        m8141f().setData(uri);
        super.mo8143m();
    }
}
