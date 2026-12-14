package p205R0;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import cl.json.C4168e;
import cl.json.C4169f;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: R0.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2119n {

    /* JADX INFO: renamed from: a */
    protected final ReactApplicationContext f7257a;

    /* JADX INFO: renamed from: b */
    protected Intent f7258b;

    /* JADX INFO: renamed from: c */
    protected String f7259c = "Share";

    /* JADX INFO: renamed from: d */
    protected C4168e f7260d;

    /* JADX INFO: renamed from: e */
    protected ReadableMap f7261e;

    public AbstractC2119n(ReactApplicationContext reactApplicationContext) {
        this.f7257a = reactApplicationContext;
        m8144n(new Intent("android.intent.action.SEND"));
        m8141f().setType("text/plain");
    }

    /* JADX INFO: renamed from: c */
    private ComponentName[] m8134c(ReadableArray readableArray) {
        if (readableArray == null) {
            return null;
        }
        Intent intent = new Intent(m8141f().getAction());
        intent.setType(m8141f().getType());
        ArrayList arrayList = new ArrayList();
        List<ResolveInfo> listQueryIntentActivities = this.f7257a.getPackageManager().queryIntentActivities(intent, 0);
        for (int i10 = 0; i10 < readableArray.size(); i10++) {
            String string = readableArray.getString(i10);
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                if (resolveInfo.activityInfo.packageName.equals(string)) {
                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                    arrayList.add(new ComponentName(activityInfo.packageName, activityInfo.name));
                }
            }
        }
        return (ComponentName[]) arrayList.toArray(new ComponentName[0]);
    }

    /* JADX INFO: renamed from: j */
    public static boolean m8135j(String str, ReadableMap readableMap) {
        return (readableMap == null || !readableMap.hasKey(str) || readableMap.isNull(str)) ? false : true;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m8136k(String str, Context context) {
        try {
            context.getPackageManager().getPackageInfo(str, 1);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: o */
    protected static String m8137o(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("URLEncoder.encode() failed for " + str);
        }
    }

    /* JADX INFO: renamed from: a */
    protected String mo8138a() {
        return null;
    }

    /* JADX INFO: renamed from: b */
    protected abstract String mo8124b();

    /* JADX INFO: renamed from: d */
    protected C4168e m8139d(ReadableMap readableMap) {
        String string = m8135j("filename", readableMap) ? readableMap.getString("filename") : null;
        Boolean boolValueOf = Boolean.FALSE;
        if (m8135j("useInternalStorage", readableMap)) {
            boolValueOf = Boolean.valueOf(readableMap.getBoolean("useInternalStorage"));
        }
        Boolean bool = boolValueOf;
        return m8135j("type", readableMap) ? new C4168e(readableMap.getString(ImagesContract.URL), readableMap.getString("type"), string, bool, this.f7257a) : new C4168e(readableMap.getString(ImagesContract.URL), string, bool, this.f7257a);
    }

    /* JADX INFO: renamed from: e */
    protected C4169f m8140e(ReadableMap readableMap) {
        ArrayList arrayList = new ArrayList();
        if (m8135j("filenames", readableMap)) {
            ReadableArray array = readableMap.getArray("filenames");
            for (int i10 = 0; i10 < array.size(); i10++) {
                arrayList.add(array.getString(i10));
            }
        }
        Boolean boolValueOf = Boolean.FALSE;
        if (m8135j("useInternalStorage", readableMap)) {
            boolValueOf = Boolean.valueOf(readableMap.getBoolean("useInternalStorage"));
        }
        Boolean bool = boolValueOf;
        return m8135j("type", readableMap) ? new C4169f(readableMap.getArray("urls"), arrayList, readableMap.getString("type"), bool, this.f7257a) : new C4169f(readableMap.getArray("urls"), arrayList, bool, this.f7257a);
    }

    /* JADX INFO: renamed from: f */
    protected Intent m8141f() {
        return this.f7258b;
    }

    /* JADX INFO: renamed from: g */
    protected Intent[] m8142g(Intent intent, Uri uri) {
        List<ResolveInfo> listQueryIntentActivities = this.f7257a.getPackageManager().queryIntentActivities(intent, 0);
        Intent[] intentArr = new Intent[listQueryIntentActivities.size()];
        for (int i10 = 0; i10 < listQueryIntentActivities.size(); i10++) {
            ResolveInfo resolveInfo = listQueryIntentActivities.get(i10);
            String str = resolveInfo.activityInfo.packageName;
            Intent intent2 = new Intent();
            intent2.setComponent(new ComponentName(str, resolveInfo.activityInfo.name));
            intent2.setAction("android.intent.action.VIEW");
            intent2.setDataAndType(uri, intent.getType());
            intent2.addFlags(1);
            intentArr[i10] = new Intent(intent2);
        }
        return intentArr;
    }

    /* JADX INFO: renamed from: h */
    protected abstract String mo8125h();

    /* JADX INFO: renamed from: i */
    protected abstract String mo8126i();

    /* JADX INFO: renamed from: l */
    public void mo8127l(ReadableMap readableMap) {
        this.f7261e = readableMap;
        if (m8135j("isNewTask", readableMap) && readableMap.getBoolean("isNewTask")) {
            m8141f().addFlags(268468224);
        }
        if (m8135j("subject", readableMap)) {
            m8141f().putExtra("android.intent.extra.SUBJECT", readableMap.getString("subject"));
        }
        if (m8135j(Scopes.EMAIL, readableMap)) {
            m8141f().putExtra("android.intent.extra.EMAIL", new String[]{readableMap.getString(Scopes.EMAIL)});
        }
        if (m8135j("title", readableMap)) {
            this.f7259c = readableMap.getString("title");
        }
        String string = m8135j("message", readableMap) ? readableMap.getString("message") : "";
        String string2 = m8135j("social", readableMap) ? readableMap.getString("social") : "";
        if (string2.equals("sms")) {
            String string3 = readableMap.getString("recipient");
            if (!string3.isEmpty()) {
                m8141f().putExtra("address", string3);
            }
        }
        if (string2.equals("whatsapp") && readableMap.hasKey("whatsAppNumber")) {
            m8141f().putExtra("jid", readableMap.getString("whatsAppNumber") + "@s.whatsapp.net");
        }
        if (string2.equals("whatsappbusiness") && readableMap.hasKey("whatsAppNumber")) {
            m8141f().putExtra("jid", readableMap.getString("whatsAppNumber") + "@s.whatsapp.net");
        }
        if (m8135j("urls", readableMap)) {
            C4169f c4169fM8140e = m8140e(readableMap);
            if (!c4169fM8140e.m18746f()) {
                if (TextUtils.isEmpty(string)) {
                    m8141f().putExtra("android.intent.extra.TEXT", readableMap.getArray("urls").getString(0));
                    return;
                }
                m8141f().putExtra("android.intent.extra.TEXT", string + " " + readableMap.getArray("urls").getString(0));
                return;
            }
            ArrayList arrayListM18745d = c4169fM8140e.m18745d();
            ClipData clipData = new ClipData(new ClipDescription("Files", new String[]{c4169fM8140e.m18744c()}), new ClipData.Item((Uri) arrayListM18745d.get(0)));
            for (int i10 = 1; i10 < arrayListM18745d.size(); i10++) {
                clipData.addItem(new ClipData.Item((Uri) arrayListM18745d.get(i10)));
            }
            m8141f().setClipData(clipData);
            m8141f().setAction("android.intent.action.SEND_MULTIPLE");
            m8141f().setType(c4169fM8140e.m18744c());
            m8141f().putParcelableArrayListExtra("android.intent.extra.STREAM", arrayListM18745d);
            m8141f().addFlags(1);
            if (TextUtils.isEmpty(string)) {
                return;
            }
            m8141f().putExtra("android.intent.extra.TEXT", string);
            return;
        }
        if (!m8135j(ImagesContract.URL, readableMap)) {
            if (TextUtils.isEmpty(string)) {
                return;
            }
            m8141f().putExtra("android.intent.extra.TEXT", string);
            return;
        }
        C4168e c4168eM8139d = m8139d(readableMap);
        this.f7260d = c4168eM8139d;
        if (c4168eM8139d.m18739f()) {
            Uri uriM18738d = this.f7260d.m18738d();
            ClipData clipDataNewUri = ClipData.newUri(this.f7257a.getContentResolver(), "File", uriM18738d);
            m8141f().setType(this.f7260d.m18737c());
            m8141f().setClipData(clipDataNewUri);
            m8141f().putExtra("android.intent.extra.STREAM", uriM18738d);
            m8141f().addFlags(1);
            if (TextUtils.isEmpty(string)) {
                return;
            }
            m8141f().putExtra("android.intent.extra.TEXT", string);
            return;
        }
        if (TextUtils.isEmpty(string)) {
            m8141f().putExtra("android.intent.extra.TEXT", readableMap.getString(ImagesContract.URL));
            return;
        }
        m8141f().putExtra("android.intent.extra.TEXT", string + " " + readableMap.getString(ImagesContract.URL));
    }

    /* JADX INFO: renamed from: m */
    protected void mo8143m() {
        Intent intentCreateChooser;
        IntentSender intentSenderM8148c;
        Activity currentActivity = this.f7257a.getCurrentActivity();
        if (currentActivity == null) {
            C2122q.m8146a("Something went wrong");
            return;
        }
        if (C2122q.m8149d()) {
            intentSenderM8148c = C2122q.m8148c(this.f7257a);
            intentCreateChooser = Intent.createChooser(m8141f(), this.f7259c, intentSenderM8148c);
        } else {
            intentCreateChooser = Intent.createChooser(m8141f(), this.f7259c);
            intentSenderM8148c = null;
        }
        intentCreateChooser.addFlags(1073741824);
        if (m8135j("showAppsToView", this.f7261e) && m8135j(ImagesContract.URL, this.f7261e)) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setType(this.f7260d.m18737c());
            intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", m8142g(intent, this.f7260d.m18738d()));
        }
        if (m8135j("excludedActivityTypes", this.f7261e)) {
            intentCreateChooser.putExtra("android.intent.extra.EXCLUDE_COMPONENTS", m8134c(this.f7261e.getArray("excludedActivityTypes")));
            currentActivity.startActivityForResult(intentCreateChooser, 16845);
        } else {
            currentActivity.startActivityForResult(intentCreateChooser, 16845);
        }
        if (intentSenderM8148c == null) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putBoolean(FirebaseAnalytics.Param.SUCCESS, true);
            writableMapCreateMap.putString("message", "OK");
            C2122q.m8147b(writableMapCreateMap);
        }
    }

    /* JADX INFO: renamed from: n */
    protected void m8144n(Intent intent) {
        this.f7258b = intent;
    }
}
