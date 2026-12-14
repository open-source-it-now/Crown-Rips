package p108J;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.RemoteException;
import android.util.Log;
import androidx.collection.C3497k;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import p012B.AbstractC0097h;
import p024C.AbstractC0234m;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: J.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1015e {

    /* JADX INFO: renamed from: a */
    private static final C3497k f3333a = new C3497k(2);

    /* JADX INFO: renamed from: b */
    private static final Comparator f3334b = new Comparator() { // from class: J.d
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return AbstractC1015e.m3877a((byte[]) obj, (byte[]) obj2);
        }
    };

    /* JADX INFO: renamed from: J.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private interface a {
        /* JADX INFO: renamed from: a */
        static a m3884a(Context context, Uri uri) {
            return new b(context, uri);
        }

        /* JADX INFO: renamed from: b */
        Cursor mo3885b(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal);

        void close();
    }

    /* JADX INFO: renamed from: J.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b implements a {

        /* JADX INFO: renamed from: a */
        private final ContentProviderClient f3335a;

        b(Context context, Uri uri) {
            this.f3335a = context.getContentResolver().acquireUnstableContentProviderClient(uri);
        }

        @Override // p108J.AbstractC1015e.a
        /* JADX INFO: renamed from: b */
        public Cursor mo3885b(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
            ContentProviderClient contentProviderClient = this.f3335a;
            if (contentProviderClient == null) {
                return null;
            }
            try {
                return contentProviderClient.query(uri, strArr, str, strArr2, str2, cancellationSignal);
            } catch (RemoteException e10) {
                Log.w("FontsProvider", "Unable to query the content provider", e10);
                return null;
            }
        }

        @Override // p108J.AbstractC1015e.a
        public void close() {
            ContentProviderClient contentProviderClient = this.f3335a;
            if (contentProviderClient != null) {
                contentProviderClient.close();
            }
        }
    }

    /* JADX INFO: renamed from: J.e$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c {

        /* JADX INFO: renamed from: a */
        String f3336a;

        /* JADX INFO: renamed from: b */
        String f3337b;

        /* JADX INFO: renamed from: c */
        List f3338c;

        c(String str, String str2, List list) {
            this.f3336a = str;
            this.f3337b = str2;
            this.f3338c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Objects.equals(this.f3336a, cVar.f3336a) && Objects.equals(this.f3337b, cVar.f3337b) && Objects.equals(this.f3338c, cVar.f3338c);
        }

        public int hashCode() {
            return Objects.hash(this.f3336a, this.f3337b, this.f3338c);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m3877a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr[i10];
            byte b11 = bArr2[i10];
            if (b10 != b11) {
                return b10 - b11;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    private static List m3878b(Signature[] signatureArr) {
        ArrayList arrayList = new ArrayList();
        for (Signature signature : signatureArr) {
            arrayList.add(signature.toByteArray());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m3879c(List list, List list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!Arrays.equals((byte[]) list.get(i10), (byte[]) list2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    private static List m3880d(C1016f c1016f, Resources resources) {
        return c1016f.m3887b() != null ? c1016f.m3887b() : AbstractC0097h.m406c(resources, c1016f.m3888c());
    }

    /* JADX INFO: renamed from: e */
    static AbstractC1020j.a m3881e(Context context, List list, CancellationSignal cancellationSignal) {
        String strM3893h;
        Typeface typefaceM929h;
        AbstractC9476a.m40298b("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < list.size(); i10++) {
                C1016f c1016f = (C1016f) list.get(i10);
                if (Build.VERSION.SDK_INT < 31 || (typefaceM929h = AbstractC0234m.m929h((strM3893h = c1016f.m3893h()))) == null || AbstractC0234m.m931j(typefaceM929h) == null) {
                    ProviderInfo providerInfoM3882f = m3882f(context.getPackageManager(), c1016f, context.getResources());
                    if (providerInfoM3882f == null) {
                        return AbstractC1020j.a.m3911b(1, null);
                    }
                    arrayList.add(m3883g(context, c1016f, providerInfoM3882f.authority, cancellationSignal));
                } else {
                    arrayList.add(new AbstractC1020j.b[]{new AbstractC1020j.b(strM3893h, c1016f.m3894i())});
                }
            }
            return AbstractC1020j.a.m3910a(0, arrayList);
        } finally {
            AbstractC9476a.m40300d();
        }
    }

    /* JADX INFO: renamed from: f */
    static ProviderInfo m3882f(PackageManager packageManager, C1016f c1016f, Resources resources) {
        AbstractC9476a.m40298b("FontProvider.getProvider");
        try {
            List listM3880d = m3880d(c1016f, resources);
            c cVar = new c(c1016f.m3890e(), c1016f.m3891f(), listM3880d);
            ProviderInfo providerInfo = (ProviderInfo) f3333a.get(cVar);
            if (providerInfo != null) {
                AbstractC9476a.m40300d();
                return providerInfo;
            }
            String strM3890e = c1016f.m3890e();
            ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(strM3890e, 0);
            if (providerInfoResolveContentProvider == null) {
                throw new PackageManager.NameNotFoundException("No package found for authority: " + strM3890e);
            }
            if (!providerInfoResolveContentProvider.packageName.equals(c1016f.m3891f())) {
                throw new PackageManager.NameNotFoundException("Found content provider " + strM3890e + ", but package was not " + c1016f.m3891f());
            }
            List listM3878b = m3878b(packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures);
            Collections.sort(listM3878b, f3334b);
            for (int i10 = 0; i10 < listM3880d.size(); i10++) {
                ArrayList arrayList = new ArrayList((Collection) listM3880d.get(i10));
                Collections.sort(arrayList, f3334b);
                if (m3879c(listM3878b, arrayList)) {
                    f3333a.put(cVar, providerInfoResolveContentProvider);
                    AbstractC9476a.m40300d();
                    return providerInfoResolveContentProvider;
                }
            }
            AbstractC9476a.m40300d();
            return null;
        } catch (Throwable th) {
            AbstractC9476a.m40300d();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00e1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2, types: [J.e$a] */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX INFO: renamed from: g */
    static AbstractC1020j.b[] m3883g(Context context, C1016f c1016f, String str, CancellationSignal cancellationSignal) {
        ?? r16;
        a aVar;
        boolean z10;
        AbstractC9476a.m40298b("FontProvider.query");
        try {
            ArrayList arrayList = new ArrayList();
            Uri uriBuild = new Uri.Builder().scheme(FirebaseAnalytics.Param.CONTENT).authority(str).build();
            Uri uriBuild2 = new Uri.Builder().scheme(FirebaseAnalytics.Param.CONTENT).authority(str).appendPath("file").build();
            a aVarM3884a = a.m3884a(context, uriBuild);
            Cursor cursorMo3885b = null;
            try {
                String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                AbstractC9476a.m40298b("ContentQueryWrapper.query");
                try {
                    try {
                        cursorMo3885b = aVarM3884a.mo3885b(uriBuild, strArr, "query = ?", new String[]{c1016f.m3892g()}, null, cancellationSignal);
                        AbstractC9476a.m40300d();
                        if (cursorMo3885b == null || cursorMo3885b.getCount() <= 0) {
                            aVar = aVarM3884a;
                        } else {
                            int columnIndex = cursorMo3885b.getColumnIndex("result_code");
                            ArrayList arrayList2 = new ArrayList();
                            int columnIndex2 = cursorMo3885b.getColumnIndex("_id");
                            int columnIndex3 = cursorMo3885b.getColumnIndex("file_id");
                            int columnIndex4 = cursorMo3885b.getColumnIndex("font_ttc_index");
                            int columnIndex5 = cursorMo3885b.getColumnIndex("font_weight");
                            int columnIndex6 = cursorMo3885b.getColumnIndex("font_italic");
                            while (cursorMo3885b.moveToNext()) {
                                int i10 = columnIndex != -1 ? cursorMo3885b.getInt(columnIndex) : 0;
                                int i11 = columnIndex4 != -1 ? cursorMo3885b.getInt(columnIndex4) : 0;
                                Uri uriWithAppendedId = columnIndex3 == -1 ? ContentUris.withAppendedId(uriBuild, cursorMo3885b.getLong(columnIndex2)) : ContentUris.withAppendedId(uriBuild2, cursorMo3885b.getLong(columnIndex3));
                                int i12 = columnIndex5 != -1 ? cursorMo3885b.getInt(columnIndex5) : 400;
                                if (columnIndex6 != -1) {
                                    z10 = true;
                                    if (cursorMo3885b.getInt(columnIndex6) != 1) {
                                        z10 = false;
                                    }
                                } else {
                                    z10 = false;
                                }
                                arrayList2.add(AbstractC1020j.b.m3916a(uriWithAppendedId, i11, i12, z10, i10));
                                aVarM3884a = aVarM3884a;
                            }
                            aVar = aVarM3884a;
                            arrayList = arrayList2;
                        }
                        if (cursorMo3885b != null) {
                            cursorMo3885b.close();
                        }
                        aVar.close();
                        return (AbstractC1020j.b[]) arrayList.toArray(new AbstractC1020j.b[0]);
                    } finally {
                        AbstractC9476a.m40300d();
                    }
                } catch (Throwable th) {
                    th = th;
                    r16 = context;
                    if (cursorMo3885b != null) {
                        cursorMo3885b.close();
                    }
                    r16.close();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                r16 = aVarM3884a;
            }
        } catch (Throwable th3) {
            AbstractC9476a.m40300d();
            throw th3;
        }
    }
}
