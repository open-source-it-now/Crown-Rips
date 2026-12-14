package p366e3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import com.facebook.C4322M;
import com.facebook.C5106z;
import java.lang.reflect.Method;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e3.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6132b {

    /* JADX INFO: renamed from: f */
    public static final a f23234f = new a(null);

    /* JADX INFO: renamed from: g */
    private static final String f23235g = C6132b.class.getCanonicalName();

    /* JADX INFO: renamed from: h */
    public static volatile C6132b f23236h;

    /* JADX INFO: renamed from: a */
    private String f23237a;

    /* JADX INFO: renamed from: b */
    private long f23238b;

    /* JADX INFO: renamed from: c */
    private String f23239c;

    /* JADX INFO: renamed from: d */
    private String f23240d;

    /* JADX INFO: renamed from: e */
    private boolean f23241e;

    /* JADX INFO: renamed from: e3.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        private final C6132b m26223a(C6132b c6132b) {
            c6132b.f23238b = System.currentTimeMillis();
            C6132b.f23236h = c6132b;
            return c6132b;
        }

        /* JADX INFO: renamed from: b */
        private final C6132b m26224b(Context context) {
            C6132b c6132bM26225c = m26225c(context);
            if (c6132bM26225c != null) {
                return c6132bM26225c;
            }
            C6132b c6132bM26226d = m26226d(context);
            return c6132bM26226d == null ? new C6132b() : c6132bM26226d;
        }

        /* JADX INFO: renamed from: c */
        private final C6132b m26225c(Context context) {
            Method methodM26068M;
            Object objM26077V;
            try {
                if (!m26228g(context) || (methodM26068M = C6124U.m26068M("com.google.android.gms.ads.identifier.AdvertisingIdClient", "getAdvertisingIdInfo", Context.class)) == null || (objM26077V = C6124U.m26077V(null, methodM26068M, context)) == null) {
                    return null;
                }
                Method methodM26066L = C6124U.m26066L(objM26077V.getClass(), "getId", new Class[0]);
                Method methodM26066L2 = C6124U.m26066L(objM26077V.getClass(), "isLimitAdTrackingEnabled", new Class[0]);
                if (methodM26066L != null && methodM26066L2 != null) {
                    C6132b c6132b = new C6132b();
                    c6132b.f23237a = (String) C6124U.m26077V(objM26077V, methodM26066L, new Object[0]);
                    Boolean bool = (Boolean) C6124U.m26077V(objM26077V, methodM26066L2, new Object[0]);
                    c6132b.f23241e = bool != null ? bool.booleanValue() : false;
                    return c6132b;
                }
                return null;
            } catch (Exception e10) {
                C6124U.m26103k0("android_id", e10);
                return null;
            }
        }

        /* JADX INFO: renamed from: d */
        private final C6132b m26226d(Context context) {
            if (!m26228g(context)) {
                return null;
            }
            c cVar = new c();
            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent.setPackage("com.google.android.gms");
            try {
                try {
                    if (context.bindService(intent, cVar, 1)) {
                        b bVar = new b(cVar.m26233a());
                        C6132b c6132b = new C6132b();
                        c6132b.f23237a = bVar.m26231y();
                        c6132b.f23241e = bVar.m26232z();
                        return c6132b;
                    }
                } catch (Exception e10) {
                    C6124U.m26103k0("android_id", e10);
                } finally {
                    context.unbindService(cVar);
                }
            } catch (SecurityException unused) {
            }
            return null;
        }

        /* JADX INFO: renamed from: f */
        private final String m26227f(Context context) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                return packageManager.getInstallerPackageName(context.getPackageName());
            }
            return null;
        }

        /* JADX INFO: renamed from: g */
        private final boolean m26228g(Context context) {
            Method methodM26068M = C6124U.m26068M("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
            if (methodM26068M == null) {
                return false;
            }
            Object objM26077V = C6124U.m26077V(null, methodM26068M, context);
            return (objM26077V instanceof Integer) && Intrinsics.m34617b(objM26077V, 0);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x006c A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:21:0x006e A[Catch: all -> 0x0033, Exception -> 0x0037, TryCatch #4 {Exception -> 0x0037, all -> 0x0033, blocks: (B:3:0x0010, B:5:0x001e, B:7:0x0022, B:14:0x003c, B:16:0x0057, B:18:0x0064, B:25:0x0083, B:27:0x0089, B:29:0x008e, B:31:0x0093, B:21:0x006e, B:23:0x007b, B:53:0x00f0, B:54:0x00f7), top: B:63:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x007b A[Catch: all -> 0x0033, Exception -> 0x0037, TryCatch #4 {Exception -> 0x0037, all -> 0x0033, blocks: (B:3:0x0010, B:5:0x001e, B:7:0x0022, B:14:0x003c, B:16:0x0057, B:18:0x0064, B:25:0x0083, B:27:0x0089, B:29:0x008e, B:31:0x0093, B:21:0x006e, B:23:0x007b, B:53:0x00f0, B:54:0x00f7), top: B:63:0x0010 }] */
        /* JADX WARN: Code duplicated, block: B:60:0x0118  */
        /* JADX WARN: Code duplicated, block: B:64:? A[SYNTHETIC] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1, types: [android.database.Cursor] */
        /* JADX WARN: Type inference failed for: r4v2 */
        /* JADX INFO: renamed from: e */
        public final C6132b m26229e(Context context) throws Throwable {
            Throwable th;
            Exception exc;
            Cursor cursorQuery;
            Uri uri;
            String str;
            Uri uri2;
            Intrinsics.checkNotNullParameter(context, "context");
            C6132b c6132bM26224b = m26224b(context);
            ?? r10 = 0;
            try {
                try {
                    if (Intrinsics.m34617b(Looper.myLooper(), Looper.getMainLooper())) {
                        throw new C5106z("getAttributionIdentifiers cannot be called on the main thread.");
                    }
                    C6132b c6132b = C6132b.f23236h;
                    if (c6132b != null && System.currentTimeMillis() - c6132b.f23238b < 3600000) {
                        return c6132b;
                    }
                    String[] strArr = {"aid", "androidid", "limit_tracking"};
                    ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.facebook.katana.provider.AttributionIdProvider", 0);
                    ProviderInfo providerInfoResolveContentProvider2 = context.getPackageManager().resolveContentProvider("com.facebook.wakizashi.provider.AttributionIdProvider", 0);
                    if (providerInfoResolveContentProvider != null) {
                        String str2 = providerInfoResolveContentProvider.packageName;
                        Intrinsics.checkNotNullExpressionValue(str2, "contentProviderInfo.packageName");
                        if (C6146p.m26303a(context, str2)) {
                            uri2 = Uri.parse("content://com.facebook.katana.provider.AttributionIdProvider");
                        } else {
                            if (providerInfoResolveContentProvider2 != null) {
                                str = providerInfoResolveContentProvider2.packageName;
                                Intrinsics.checkNotNullExpressionValue(str, "wakizashiProviderInfo.packageName");
                                if (C6146p.m26303a(context, str)) {
                                    uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                                }
                            }
                            uri = null;
                        }
                        uri = uri2;
                    } else {
                        if (providerInfoResolveContentProvider2 != null) {
                            str = providerInfoResolveContentProvider2.packageName;
                            Intrinsics.checkNotNullExpressionValue(str, "wakizashiProviderInfo.packageName");
                            if (C6146p.m26303a(context, str)) {
                                uri2 = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                                uri = uri2;
                            }
                        }
                        uri = null;
                    }
                    String strM26227f = m26227f(context);
                    if (strM26227f != null) {
                        c6132bM26224b.f23240d = strM26227f;
                    }
                    if (uri == null) {
                        return m26223a(c6132bM26224b);
                    }
                    cursorQuery = context.getContentResolver().query(uri, strArr, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                int columnIndex = cursorQuery.getColumnIndex("aid");
                                int columnIndex2 = cursorQuery.getColumnIndex("androidid");
                                int columnIndex3 = cursorQuery.getColumnIndex("limit_tracking");
                                c6132bM26224b.f23239c = cursorQuery.getString(columnIndex);
                                if (columnIndex2 > 0 && columnIndex3 > 0 && c6132bM26224b.m26219h() == null) {
                                    c6132bM26224b.f23237a = cursorQuery.getString(columnIndex2);
                                    c6132bM26224b.f23241e = Boolean.parseBoolean(cursorQuery.getString(columnIndex3));
                                }
                                cursorQuery.close();
                                return m26223a(c6132bM26224b);
                            }
                        } catch (Exception e10) {
                            exc = e10;
                            C6124U.m26105l0(C6132b.f23235g, "Caught unexpected exception in getAttributionId(): " + exc);
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return null;
                        }
                    }
                    C6132b c6132bM26223a = m26223a(c6132bM26224b);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return c6132bM26223a;
                } catch (Throwable th2) {
                    th = th2;
                    r10 = context;
                    if (r10 != 0) {
                        throw th;
                    }
                    r10.close();
                    throw th;
                }
            } catch (Exception e11) {
                exc = e11;
                cursorQuery = null;
            } catch (Throwable th3) {
                th = th3;
                if (r10 != 0) {
                    throw th;
                }
                r10.close();
                throw th;
            }
        }

        /* JADX INFO: renamed from: h */
        public final boolean m26230h(Context context) throws Throwable {
            Intrinsics.checkNotNullParameter(context, "context");
            C6132b c6132bM26229e = m26229e(context);
            return c6132bM26229e != null && c6132bM26229e.m26222l();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: e3.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b implements IInterface {

        /* JADX INFO: renamed from: b */
        public static final a f23242b = new a(null);

        /* JADX INFO: renamed from: a */
        private final IBinder f23243a;

        /* JADX INFO: renamed from: e3.b$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public b(IBinder binder) {
            Intrinsics.checkNotNullParameter(binder, "binder");
            this.f23243a = binder;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f23243a;
        }

        /* JADX INFO: renamed from: y */
        public final String m26231y() {
            Parcel parcelObtain = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain()");
            Parcel parcelObtain2 = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(parcelObtain2, "obtain()");
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f23243a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        /* JADX INFO: renamed from: z */
        public final boolean m26232z() {
            Parcel parcelObtain = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain()");
            Parcel parcelObtain2 = Parcel.obtain();
            Intrinsics.checkNotNullExpressionValue(parcelObtain2, "obtain()");
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(1);
                this.f23243a.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static final C6132b m26218k(Context context) {
        return f23234f.m26229e(context);
    }

    /* JADX INFO: renamed from: h */
    public final String m26219h() {
        if (C4322M.m18979J() && C4322M.m19013l()) {
            return this.f23237a;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final String m26220i() {
        return this.f23240d;
    }

    /* JADX INFO: renamed from: j */
    public final String m26221j() {
        return this.f23239c;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m26222l() {
        return this.f23241e;
    }

    /* JADX INFO: renamed from: e3.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        private final AtomicBoolean f23244a = new AtomicBoolean(false);

        /* JADX INFO: renamed from: b */
        private final BlockingQueue f23245b = new LinkedBlockingDeque();

        /* JADX INFO: renamed from: a */
        public final IBinder m26233a() throws InterruptedException {
            if (!this.f23244a.compareAndSet(false, true)) {
                throw new IllegalStateException("Binder already consumed");
            }
            Object objTake = this.f23245b.take();
            Intrinsics.checkNotNullExpressionValue(objTake, "queue.take()");
            return (IBinder) objTake;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                try {
                    this.f23245b.put(iBinder);
                } catch (InterruptedException e10) {
                    C6124U.m26107m0(C6132b.f23235g, "Service connection interrupted", e10);
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }
}
