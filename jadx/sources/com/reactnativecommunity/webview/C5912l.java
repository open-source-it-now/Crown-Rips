package com.reactnativecommunity.webview;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Environment;
import android.os.Parcelable;
import android.util.Log;
import android.webkit.MimeTypeMap;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.widget.Toast;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import p144M.C1452c;
import p627z.AbstractC9471b;
import p627z.AbstractC9472c;

/* JADX INFO: renamed from: com.reactnativecommunity.webview.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C5912l implements ActivityEventListener {

    /* JADX INFO: renamed from: i */
    protected static final c f22673i = new c();

    /* JADX INFO: renamed from: a */
    private final ReactApplicationContext f22674a;

    /* JADX INFO: renamed from: b */
    private DownloadManager.Request f22675b;

    /* JADX INFO: renamed from: c */
    private ValueCallback f22676c;

    /* JADX INFO: renamed from: d */
    private ValueCallback f22677d;

    /* JADX INFO: renamed from: e */
    private File f22678e;

    /* JADX INFO: renamed from: f */
    private File f22679f;

    /* JADX INFO: renamed from: com.reactnativecommunity.webview.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f22680a;

        static {
            int[] iArr = new int[b.values().length];
            f22680a = iArr;
            try {
                iArr[b.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22680a[b.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.reactnativecommunity.webview.l$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private enum b {
        DEFAULT("*/*"),
        IMAGE("image"),
        VIDEO("video");


        /* JADX INFO: renamed from: a */
        private final String f22685a;

        b(String str) {
            this.f22685a = str;
        }
    }

    /* JADX INFO: renamed from: com.reactnativecommunity.webview.l$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected static class c {

        /* JADX INFO: renamed from: a */
        private double f22686a = 1.0d;

        /* JADX INFO: renamed from: b */
        private final HashMap f22687b = new HashMap();

        /* JADX INFO: renamed from: com.reactnativecommunity.webview.l$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        protected enum a {
            UNDECIDED,
            SHOULD_OVERRIDE,
            DO_NOT_OVERRIDE
        }

        protected c() {
        }

        /* JADX INFO: renamed from: a */
        public synchronized AtomicReference m25328a(Double d10) {
            return (AtomicReference) this.f22687b.get(d10);
        }

        /* JADX INFO: renamed from: b */
        public synchronized C1452c m25329b() {
            double d10;
            AtomicReference atomicReference;
            d10 = this.f22686a;
            this.f22686a = 1.0d + d10;
            atomicReference = new AtomicReference(a.UNDECIDED);
            this.f22687b.put(Double.valueOf(d10), atomicReference);
            return new C1452c(Double.valueOf(d10), atomicReference);
        }

        /* JADX INFO: renamed from: c */
        public synchronized void m25330c(Double d10) {
            this.f22687b.remove(d10);
        }
    }

    public C5912l(ReactApplicationContext reactApplicationContext) {
        this.f22674a = reactApplicationContext;
        reactApplicationContext.addActivityEventListener(this);
    }

    /* JADX INFO: renamed from: a */
    private Boolean m25303a(String str) {
        if (str.matches("\\.\\w+")) {
            str = m25311k(str.replace(".", ""));
        }
        return Boolean.valueOf(str.isEmpty() || str.toLowerCase().contains(b.IMAGE.f22685a));
    }

    /* JADX INFO: renamed from: b */
    private Boolean m25304b(String[] strArr) {
        String[] strArrM25308g = m25308g(strArr);
        return Boolean.valueOf(m25307e(strArrM25308g, b.DEFAULT.f22685a).booleanValue() || m25307e(strArrM25308g, b.IMAGE.f22685a).booleanValue());
    }

    /* JADX INFO: renamed from: c */
    private Boolean m25305c(String str) {
        if (str.matches("\\.\\w+")) {
            str = m25311k(str.replace(".", ""));
        }
        return Boolean.valueOf(str.isEmpty() || str.toLowerCase().contains(b.VIDEO.f22685a));
    }

    /* JADX INFO: renamed from: d */
    private Boolean m25306d(String[] strArr) {
        String[] strArrM25308g = m25308g(strArr);
        return Boolean.valueOf(m25307e(strArrM25308g, b.DEFAULT.f22685a).booleanValue() || m25307e(strArrM25308g, b.VIDEO.f22685a).booleanValue());
    }

    /* JADX INFO: renamed from: e */
    private Boolean m25307e(String[] strArr, String str) {
        for (String str2 : strArr) {
            if (str2.contains(str)) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    /* JADX INFO: renamed from: g */
    private String[] m25308g(String[] strArr) {
        if (m25312s(strArr).booleanValue()) {
            return new String[]{b.DEFAULT.f22685a};
        }
        String[] strArr2 = new String[strArr.length];
        for (int i10 = 0; i10 < strArr.length; i10++) {
            String str = strArr[i10];
            if (str.matches("\\.\\w+")) {
                String strM25311k = m25311k(str.replace(".", ""));
                if (strM25311k != null) {
                    strArr2[i10] = strM25311k;
                } else {
                    strArr2[i10] = str;
                }
            } else {
                strArr2[i10] = str;
            }
        }
        return strArr2;
    }

    /* JADX INFO: renamed from: i */
    private Intent m25309i(String str) {
        String strM25311k = str.isEmpty() ? b.DEFAULT.f22685a : str;
        if (str.matches("\\.\\w+")) {
            strM25311k = m25311k(str.replace(".", ""));
        }
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType(strM25311k);
        return intent;
    }

    /* JADX INFO: renamed from: j */
    private Intent m25310j(String[] strArr, boolean z10) {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType(b.DEFAULT.f22685a);
        intent.putExtra("android.intent.extra.MIME_TYPES", m25308g(strArr));
        intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", z10);
        return intent;
    }

    /* JADX INFO: renamed from: k */
    private String m25311k(String str) {
        if (str != null) {
            return MimeTypeMap.getSingleton().getMimeTypeFromExtension(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    private Boolean m25312s(String[] strArr) {
        String str;
        boolean z10 = true;
        if (strArr.length != 0 && (strArr.length != 1 || (str = strArr[0]) == null || str.length() != 0)) {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    /* JADX INFO: renamed from: f */
    public void m25313f(String str) {
        try {
            ((DownloadManager) this.f22674a.getSystemService("download")).enqueue(this.f22675b);
            Toast.makeText(this.f22674a, str, 1).show();
        } catch (IllegalArgumentException | SecurityException e10) {
            Log.w(NativeRNCWebViewModuleSpec.NAME, "Unsupported URI, aborting download", e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public File m25314h(b bVar) {
        String str;
        String str2;
        int i10 = a.f22680a[bVar.ordinal()];
        if (i10 == 1) {
            String str3 = Environment.DIRECTORY_PICTURES;
            str = "image-";
            str2 = ".jpg";
        } else if (i10 != 2) {
            str = "";
            str2 = "";
        } else {
            String str4 = Environment.DIRECTORY_MOVIES;
            str = "video-";
            str2 = ".mp4";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(String.valueOf(System.currentTimeMillis()));
        sb2.append(str2);
        return File.createTempFile(str, str2, this.f22674a.getExternalFilesDir(null));
    }

    /* JADX INFO: renamed from: l */
    public Uri m25315l(File file) {
        String packageName = this.f22674a.getPackageName();
        return AbstractC9472c.m40286h(this.f22674a, packageName + ".fileprovider", file);
    }

    /* JADX INFO: renamed from: m */
    public Intent m25316m() {
        Intent intent = null;
        try {
            File fileM25314h = m25314h(b.IMAGE);
            this.f22678e = fileM25314h;
            Uri uriM25315l = m25315l(fileM25314h);
            Intent intent2 = new Intent("android.media.action.IMAGE_CAPTURE");
            try {
                intent2.putExtra("output", uriM25315l);
                return intent2;
            } catch (IOException | IllegalArgumentException e10) {
                e = e10;
                intent = intent2;
                Log.e("CREATE FILE", "Error occurred while creating the File", e);
                e.printStackTrace();
                return intent;
            }
        } catch (IOException | IllegalArgumentException e11) {
            e = e11;
        }
    }

    /* JADX INFO: renamed from: n */
    public Uri[] m25317n(Intent intent, int i10) {
        if (intent == null) {
            return null;
        }
        if (intent.getClipData() == null) {
            if (intent.getData() == null || i10 != -1) {
                return null;
            }
            return WebChromeClient.FileChooserParams.parseResult(i10, intent);
        }
        int itemCount = intent.getClipData().getItemCount();
        Uri[] uriArr = new Uri[itemCount];
        for (int i11 = 0; i11 < itemCount; i11++) {
            uriArr[i11] = intent.getClipData().getItemAt(i11).getUri();
        }
        return uriArr;
    }

    /* JADX INFO: renamed from: o */
    public Intent m25318o() {
        Intent intent = null;
        try {
            File fileM25314h = m25314h(b.VIDEO);
            this.f22679f = fileM25314h;
            Uri uriM25315l = m25315l(fileM25314h);
            Intent intent2 = new Intent("android.media.action.VIDEO_CAPTURE");
            try {
                intent2.putExtra("output", uriM25315l);
                return intent2;
            } catch (IOException | IllegalArgumentException e10) {
                e = e10;
                intent = intent2;
                Log.e("CREATE FILE", "Error occurred while creating the File", e);
                e.printStackTrace();
                return intent;
            }
        } catch (IOException | IllegalArgumentException e11) {
            e = e11;
        }
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i10, int i11, Intent intent) {
        if (this.f22677d == null && this.f22676c == null) {
            return;
        }
        File file = this.f22678e;
        boolean z10 = false;
        boolean z11 = file != null && file.length() > 0;
        File file2 = this.f22679f;
        if (file2 != null && file2.length() > 0) {
            z10 = true;
        }
        if (i10 != 1) {
            if (i10 == 3) {
                if (i11 != -1) {
                    this.f22676c.onReceiveValue(null);
                } else if (z11) {
                    this.f22676c.onReceiveValue(m25315l(this.f22678e));
                } else if (z10) {
                    this.f22676c.onReceiveValue(m25315l(this.f22679f));
                } else {
                    this.f22676c.onReceiveValue(intent.getData());
                }
            }
        } else if (i11 != -1) {
            ValueCallback valueCallback = this.f22677d;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
            }
        } else if (z11) {
            this.f22677d.onReceiveValue(new Uri[]{m25315l(this.f22678e)});
        } else if (z10) {
            this.f22677d.onReceiveValue(new Uri[]{m25315l(this.f22679f)});
        } else {
            this.f22677d.onReceiveValue(m25317n(intent, i11));
        }
        File file3 = this.f22678e;
        if (file3 != null && !z11) {
            file3.delete();
        }
        File file4 = this.f22679f;
        if (file4 != null && !z10) {
            file4.delete();
        }
        this.f22677d = null;
        this.f22676c = null;
        this.f22678e = null;
        this.f22679f = null;
    }

    /* JADX INFO: renamed from: p */
    public boolean m25319p(String str, String str2) {
        this.f22674a.getCurrentActivity();
        return true;
    }

    /* JADX INFO: renamed from: q */
    public boolean m25320q() {
        return true;
    }

    /* JADX INFO: renamed from: r */
    protected boolean m25321r() {
        Activity currentActivity = this.f22674a.getCurrentActivity();
        try {
            return Arrays.asList(currentActivity.getPackageManager().getPackageInfo(currentActivity.getApplicationContext().getPackageName(), 4096).requestedPermissions).contains("android.permission.CAMERA") && AbstractC9471b.m40252a(currentActivity, "android.permission.CAMERA") != 0;
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: t */
    public void m25322t(DownloadManager.Request request) {
        this.f22675b = request;
    }

    /* JADX INFO: renamed from: u */
    public void m25323u(boolean z10, double d10) {
        AtomicReference atomicReferenceM25328a = f22673i.m25328a(Double.valueOf(d10));
        if (atomicReferenceM25328a != null) {
            synchronized (atomicReferenceM25328a) {
                try {
                    atomicReferenceM25328a.set(z10 ? c.a.DO_NOT_OVERRIDE : c.a.SHOULD_OVERRIDE);
                    atomicReferenceM25328a.notify();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public void m25324v(String str, ValueCallback valueCallback) {
        Intent intentM25318o;
        Intent intentM25316m;
        this.f22676c = valueCallback;
        Activity currentActivity = this.f22674a.getCurrentActivity();
        Intent intentCreateChooser = Intent.createChooser(m25309i(str), "");
        ArrayList arrayList = new ArrayList();
        if (m25303a(str).booleanValue() && (intentM25316m = m25316m()) != null) {
            arrayList.add(intentM25316m);
        }
        if (m25305c(str).booleanValue() && (intentM25318o = m25318o()) != null) {
            arrayList.add(intentM25318o);
        }
        intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Parcelable[0]));
        if (intentCreateChooser.resolveActivity(currentActivity.getPackageManager()) != null) {
            currentActivity.startActivityForResult(intentCreateChooser, 3);
        } else {
            Log.w(NativeRNCWebViewModuleSpec.NAME, "there is no Activity to handle this Intent");
        }
    }

    /* JADX INFO: renamed from: w */
    public boolean m25325w(String[] strArr, boolean z10, ValueCallback valueCallback, boolean z11) {
        Intent intentM25318o;
        this.f22677d = valueCallback;
        Activity currentActivity = this.f22674a.getCurrentActivity();
        ArrayList arrayList = new ArrayList();
        Intent intentM25316m = null;
        if (!m25321r()) {
            if (m25304b(strArr).booleanValue() && (intentM25316m = m25316m()) != null) {
                arrayList.add(intentM25316m);
            }
            if (m25306d(strArr).booleanValue() && (intentM25318o = m25318o()) != null) {
                arrayList.add(intentM25318o);
            }
        }
        Intent intent = new Intent("android.intent.action.CHOOSER");
        if (!z11) {
            intent.putExtra("android.intent.extra.INTENT", m25310j(strArr, z10));
            intent.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Parcelable[0]));
            intentM25316m = intent;
        }
        if (intentM25316m == null) {
            Log.w(NativeRNCWebViewModuleSpec.NAME, "there is no Camera permission");
        } else if (intentM25316m.resolveActivity(currentActivity.getPackageManager()) != null) {
            currentActivity.startActivityForResult(intentM25316m, 1);
        } else {
            Log.w(NativeRNCWebViewModuleSpec.NAME, "there is no Activity to handle this Intent");
        }
        return true;
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
    }
}
