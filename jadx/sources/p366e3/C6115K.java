package p366e3;

import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Log;
import com.facebook.AbstractC5079w;
import com.facebook.C4322M;
import com.facebook.C5106z;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p573u8.AbstractC9154i;

/* JADX INFO: renamed from: e3.K */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6115K {

    /* JADX INFO: renamed from: a */
    public static final C6115K f23137a = new C6115K();

    /* JADX INFO: renamed from: b */
    private static final String f23138b = C6115K.class.getName();

    /* JADX INFO: renamed from: c */
    private static File f23139c;

    /* JADX INFO: renamed from: e3.K$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final UUID f23140a;

        /* JADX INFO: renamed from: b */
        private final Bitmap f23141b;

        /* JADX INFO: renamed from: c */
        private final Uri f23142c;

        /* JADX INFO: renamed from: d */
        private final String f23143d;

        /* JADX INFO: renamed from: e */
        private final String f23144e;

        /* JADX INFO: renamed from: f */
        private boolean f23145f;

        /* JADX INFO: renamed from: g */
        private boolean f23146g;

        public a(UUID callId, Bitmap bitmap, Uri uri) {
            Intrinsics.checkNotNullParameter(callId, "callId");
            this.f23140a = callId;
            this.f23141b = bitmap;
            this.f23142c = uri;
            if (uri != null) {
                String scheme = uri.getScheme();
                if (StringsKt.m35022w(FirebaseAnalytics.Param.CONTENT, scheme, true)) {
                    this.f23145f = true;
                    String authority = uri.getAuthority();
                    this.f23146g = (authority == null || StringsKt.m35015K(authority, "media", false, 2, null)) ? false : true;
                } else if (StringsKt.m35022w("file", uri.getScheme(), true)) {
                    this.f23146g = true;
                } else if (!C6124U.m26095g0(uri)) {
                    throw new C5106z("Unsupported scheme for media Uri : " + scheme);
                }
            } else {
                if (bitmap == null) {
                    throw new C5106z("Cannot share media without a bitmap or Uri set");
                }
                this.f23146g = true;
            }
            String string = this.f23146g ? UUID.randomUUID().toString() : null;
            this.f23144e = string;
            this.f23143d = !this.f23146g ? String.valueOf(uri) : AbstractC5079w.f20196a.m22226a(C4322M.m19015n(), callId, string);
        }

        /* JADX INFO: renamed from: a */
        public final String m25963a() {
            return this.f23144e;
        }

        /* JADX INFO: renamed from: b */
        public final String m25964b() {
            return this.f23143d;
        }

        /* JADX INFO: renamed from: c */
        public final Bitmap m25965c() {
            return this.f23141b;
        }

        /* JADX INFO: renamed from: d */
        public final UUID m25966d() {
            return this.f23140a;
        }

        /* JADX INFO: renamed from: e */
        public final Uri m25967e() {
            return this.f23142c;
        }

        /* JADX INFO: renamed from: f */
        public final boolean m25968f() {
            return this.f23146g;
        }

        /* JADX INFO: renamed from: g */
        public final boolean m25969g() {
            return this.f23145f;
        }
    }

    private C6115K() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m25952a(Collection collection) {
        File fileM25958g;
        if (collection == null || collection.isEmpty()) {
            return;
        }
        if (f23139c == null) {
            m25953b();
        }
        m25957f();
        ArrayList<File> arrayList = new ArrayList();
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                if (aVar.m25968f() && (fileM25958g = m25958g(aVar.m25966d(), aVar.m25963a(), true)) != null) {
                    arrayList.add(fileM25958g);
                    if (aVar.m25965c() != null) {
                        f23137a.m25961j(aVar.m25965c(), fileM25958g);
                    } else if (aVar.m25967e() != null) {
                        f23137a.m25962k(aVar.m25967e(), aVar.m25969g(), fileM25958g);
                    }
                }
            }
        } catch (IOException e10) {
            Log.e(f23138b, "Got unexpected exception:" + e10);
            for (File file : arrayList) {
                if (file != null) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
            }
            throw new C5106z(e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m25953b() {
        File fileM25959h = m25959h();
        if (fileM25959h != null) {
            AbstractC9154i.m39345s(fileM25959h);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m25954c(UUID callId) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        File fileM25960i = m25960i(callId, false);
        if (fileM25960i != null) {
            AbstractC9154i.m39345s(fileM25960i);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final a m25955d(UUID callId, Bitmap attachmentBitmap) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(attachmentBitmap, "attachmentBitmap");
        return new a(callId, attachmentBitmap, null);
    }

    /* JADX INFO: renamed from: e */
    public static final a m25956e(UUID callId, Uri attachmentUri) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(attachmentUri, "attachmentUri");
        return new a(callId, null, attachmentUri);
    }

    /* JADX INFO: renamed from: f */
    public static final File m25957f() {
        File fileM25959h = m25959h();
        if (fileM25959h != null) {
            fileM25959h.mkdirs();
        }
        return fileM25959h;
    }

    /* JADX INFO: renamed from: g */
    public static final File m25958g(UUID callId, String str, boolean z10) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        File fileM25960i = m25960i(callId, z10);
        if (fileM25960i == null) {
            return null;
        }
        try {
            return new File(fileM25960i, URLEncoder.encode(str, "UTF-8"));
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static final synchronized File m25959h() {
        try {
            if (f23139c == null) {
                f23139c = new File(C4322M.m19014m().getCacheDir(), "com.facebook.NativeAppCallAttachmentStore.files");
            }
        } catch (Throwable th) {
            throw th;
        }
        return f23139c;
    }

    /* JADX INFO: renamed from: i */
    public static final File m25960i(UUID callId, boolean z10) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        if (f23139c == null) {
            return null;
        }
        File file = new File(f23139c, callId.toString());
        if (z10 && !file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    /* JADX INFO: renamed from: j */
    private final void m25961j(Bitmap bitmap, File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
        } finally {
            C6124U.m26100j(fileOutputStream);
        }
    }

    /* JADX INFO: renamed from: k */
    private final void m25962k(Uri uri, boolean z10, File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            C6124U.m26114q(!z10 ? new FileInputStream(uri.getPath()) : C4322M.m19014m().getContentResolver().openInputStream(uri), fileOutputStream);
            C6124U.m26100j(fileOutputStream);
        } catch (Throwable th) {
            C6124U.m26100j(fileOutputStream);
            throw th;
        }
    }
}
