package com.google.android.datatransport.cct;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.appsflyer.AdRevenueScheme;
import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.EncodingException;
import com.google.firebase.messaging.ServiceStarter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import p005A4.AbstractC0012a;
import p005A4.AbstractC0021j;
import p005A4.AbstractC0022k;
import p005A4.AbstractC0023l;
import p005A4.AbstractC0024m;
import p005A4.AbstractC0025n;
import p005A4.AbstractC0026o;
import p005A4.EnumC0027p;
import p017B4.AbstractC0159i;
import p017B4.C0158h;
import p029C4.AbstractC0304f;
import p029C4.AbstractC0305g;
import p029C4.InterfaceC0311m;
import p065F4.AbstractC0616a;
import p077G4.AbstractC0797b;
import p077G4.InterfaceC0796a;
import p077G4.InterfaceC0798c;
import p137L4.InterfaceC1310a;
import p632z4.C9486c;

/* JADX INFO: renamed from: com.google.android.datatransport.cct.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C5110d implements InterfaceC0311m {

    /* JADX INFO: renamed from: a */
    private final DataEncoder f20334a;

    /* JADX INFO: renamed from: b */
    private final ConnectivityManager f20335b;

    /* JADX INFO: renamed from: c */
    private final Context f20336c;

    /* JADX INFO: renamed from: d */
    final URL f20337d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC1310a f20338e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC1310a f20339f;

    /* JADX INFO: renamed from: g */
    private final int f20340g;

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a {

        /* JADX INFO: renamed from: a */
        final URL f20341a;

        /* JADX INFO: renamed from: b */
        final AbstractC0021j f20342b;

        /* JADX INFO: renamed from: c */
        final String f20343c;

        a(URL url, AbstractC0021j abstractC0021j, String str) {
            this.f20341a = url;
            this.f20342b = abstractC0021j;
            this.f20343c = str;
        }

        /* JADX INFO: renamed from: a */
        a m22324a(URL url) {
            return new a(url, this.f20342b, this.f20343c);
        }
    }

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b {

        /* JADX INFO: renamed from: a */
        final int f20344a;

        /* JADX INFO: renamed from: b */
        final URL f20345b;

        /* JADX INFO: renamed from: c */
        final long f20346c;

        b(int i10, URL url, long j10) {
            this.f20344a = i10;
            this.f20345b = url;
            this.f20346c = j10;
        }
    }

    C5110d(Context context, InterfaceC1310a interfaceC1310a, InterfaceC1310a interfaceC1310a2, int i10) {
        this.f20334a = AbstractC0021j.m97b();
        this.f20336c = context;
        this.f20335b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f20337d = m22323m(C5107a.f20325c);
        this.f20338e = interfaceC1310a2;
        this.f20339f = interfaceC1310a;
        this.f20340g = i10;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ a m22314d(a aVar, b bVar) {
        URL url = bVar.f20345b;
        if (url == null) {
            return null;
        }
        AbstractC0616a.m2528a("CctTransportBackend", "Following redirect to: %s", url);
        return aVar.m22324a(bVar.f20345b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public b m22315e(a aVar) throws IOException {
        AbstractC0616a.m2532e("CctTransportBackend", "Making request to: %s", aVar.f20341a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) aVar.f20341a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(this.f20340g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "3.1.9"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = aVar.f20343c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.f20334a.encode(aVar.f20342b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    AbstractC0616a.m2532e("CctTransportBackend", "Status Code: %d", Integer.valueOf(responseCode));
                    AbstractC0616a.m2528a("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    AbstractC0616a.m2528a("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new b(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream inputStreamM22322l = m22322l(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                        try {
                            b bVar = new b(responseCode, null, AbstractC0025n.m106b(new BufferedReader(new InputStreamReader(inputStreamM22322l))).mo90c());
                            if (inputStreamM22322l != null) {
                                inputStreamM22322l.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return bVar;
                        } catch (Throwable th) {
                            if (inputStreamM22322l != null) {
                                try {
                                    inputStreamM22322l.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
            } catch (Throwable th7) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                    }
                }
                throw th7;
            }
        } catch (EncodingException | IOException e10) {
            AbstractC0616a.m2530c("CctTransportBackend", "Couldn't encode request, returning with 400", e10);
            return new b(400, null, 0L);
        } catch (ConnectException | UnknownHostException e11) {
            AbstractC0616a.m2530c("CctTransportBackend", "Couldn't open connection, returning with 500", e11);
            return new b(ServiceStarter.ERROR_UNKNOWN, null, 0L);
        }
    }

    /* JADX INFO: renamed from: f */
    private static int m22316f(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return AbstractC0026o.b.UNKNOWN_MOBILE_SUBTYPE.m109b();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return AbstractC0026o.b.COMBINED.m109b();
        }
        if (AbstractC0026o.b.m108a(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    /* JADX INFO: renamed from: g */
    private static int m22317g(NetworkInfo networkInfo) {
        return networkInfo == null ? AbstractC0026o.c.NONE.m111b() : networkInfo.getType();
    }

    /* JADX INFO: renamed from: h */
    private static int m22318h(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e10) {
            AbstractC0616a.m2530c("CctTransportBackend", "Unable to find version code for package", e10);
            return -1;
        }
    }

    /* JADX INFO: renamed from: i */
    private AbstractC0021j m22319i(AbstractC0304f abstractC0304f) {
        AbstractC0023l.a aVarM101j;
        HashMap map = new HashMap();
        for (AbstractC0159i abstractC0159i : abstractC0304f.mo1137b()) {
            String strMo629j = abstractC0159i.mo629j();
            if (map.containsKey(strMo629j)) {
                ((List) map.get(strMo629j)).add(abstractC0159i);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(abstractC0159i);
                map.put(strMo629j, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            AbstractC0159i abstractC0159i2 = (AbstractC0159i) ((List) entry.getValue()).get(0);
            AbstractC0024m.a aVarMo83b = AbstractC0024m.m102a().mo87f(EnumC0027p.DEFAULT).mo88g(this.f20339f.mo4911a()).mo89h(this.f20338e.mo4911a()).mo83b(AbstractC0022k.m98a().mo59c(AbstractC0022k.b.ANDROID_FIREBASE).mo58b(AbstractC0012a.m22a().mo47m(Integer.valueOf(abstractC0159i2.m668g("sdk-version"))).mo44j(abstractC0159i2.m667b("model")).mo40f(abstractC0159i2.m667b("hardware")).mo38d(abstractC0159i2.m667b("device")).mo46l(abstractC0159i2.m667b("product")).mo45k(abstractC0159i2.m667b("os-uild")).mo42h(abstractC0159i2.m667b("manufacturer")).mo39e(abstractC0159i2.m667b("fingerprint")).mo37c(abstractC0159i2.m667b(AdRevenueScheme.COUNTRY)).mo41g(abstractC0159i2.m667b("locale")).mo43i(abstractC0159i2.m667b("mcc_mnc")).mo36b(abstractC0159i2.m667b("application_build")).mo35a()).mo57a());
            try {
                aVarMo83b.m103i(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                aVarMo83b.m104j((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (AbstractC0159i abstractC0159i3 : (List) entry.getValue()) {
                C0158h c0158hMo627e = abstractC0159i3.mo627e();
                C9486c c9486cM665b = c0158hMo627e.m665b();
                if (c9486cM665b.equals(C9486c.m40342b("proto"))) {
                    aVarM101j = AbstractC0023l.m101j(c0158hMo627e.m664a());
                } else if (c9486cM665b.equals(C9486c.m40342b("json"))) {
                    aVarM101j = AbstractC0023l.m100i(new String(c0158hMo627e.m664a(), Charset.forName("UTF-8")));
                } else {
                    AbstractC0616a.m2533f("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", c9486cM665b);
                }
                aVarM101j.mo69c(abstractC0159i3.mo628f()).mo70d(abstractC0159i3.mo630k()).mo74h(abstractC0159i3.m669h("tz-offset")).mo71e(AbstractC0026o.m107a().mo95c(AbstractC0026o.c.m110a(abstractC0159i3.m668g("net-type"))).mo94b(AbstractC0026o.b.m108a(abstractC0159i3.m668g("mobile-subtype"))).mo93a());
                if (abstractC0159i3.mo626d() != null) {
                    aVarM101j.mo68b(abstractC0159i3.mo626d());
                }
                arrayList3.add(aVarM101j.mo67a());
            }
            aVarMo83b.mo84c(arrayList3);
            arrayList2.add(aVarMo83b.mo82a());
        }
        return AbstractC0021j.m96a(arrayList2);
    }

    /* JADX INFO: renamed from: j */
    private static TelephonyManager m22320j(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    /* JADX INFO: renamed from: k */
    static long m22321k() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
    }

    /* JADX INFO: renamed from: l */
    private static InputStream m22322l(InputStream inputStream, String str) {
        return "gzip".equals(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    /* JADX INFO: renamed from: m */
    private static URL m22323m(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e10) {
            throw new IllegalArgumentException("Invalid url: " + str, e10);
        }
    }

    @Override // p029C4.InterfaceC0311m
    /* JADX INFO: renamed from: a */
    public AbstractC0305g mo1166a(AbstractC0304f abstractC0304f) {
        AbstractC0021j abstractC0021jM22319i = m22319i(abstractC0304f);
        URL urlM22323m = this.f20337d;
        String strM22311d = null;
        if (abstractC0304f.mo1138c() != null) {
            try {
                C5107a c5107aM22309c = C5107a.m22309c(abstractC0304f.mo1138c());
                strM22311d = c5107aM22309c.m22311d() != null ? c5107aM22309c.m22311d() : null;
                if (c5107aM22309c.m22312e() != null) {
                    urlM22323m = m22323m(c5107aM22309c.m22312e());
                }
            } catch (IllegalArgumentException unused) {
                return AbstractC0305g.m1150a();
            }
        }
        try {
            b bVar = (b) AbstractC0797b.m3144a(5, new a(urlM22323m, abstractC0021jM22319i, strM22311d), new InterfaceC0796a() { // from class: com.google.android.datatransport.cct.b
                @Override // p077G4.InterfaceC0796a
                public final Object apply(Object obj) {
                    return this.f20333a.m22315e((C5110d.a) obj);
                }
            }, new InterfaceC0798c() { // from class: com.google.android.datatransport.cct.c
                @Override // p077G4.InterfaceC0798c
                /* JADX INFO: renamed from: a */
                public final Object mo3145a(Object obj, Object obj2) {
                    return C5110d.m22314d((C5110d.a) obj, (C5110d.b) obj2);
                }
            });
            int i10 = bVar.f20344a;
            if (i10 == 200) {
                return AbstractC0305g.m1152e(bVar.f20346c);
            }
            if (i10 < 500 && i10 != 404) {
                return i10 == 400 ? AbstractC0305g.m1151d() : AbstractC0305g.m1150a();
            }
            return AbstractC0305g.m1153f();
        } catch (IOException e10) {
            AbstractC0616a.m2530c("CctTransportBackend", "Could not make request to the backend", e10);
            return AbstractC0305g.m1153f();
        }
    }

    @Override // p029C4.InterfaceC0311m
    /* JADX INFO: renamed from: b */
    public AbstractC0159i mo1167b(AbstractC0159i abstractC0159i) {
        NetworkInfo activeNetworkInfo = this.f20335b.getActiveNetworkInfo();
        return abstractC0159i.m671l().m672a("sdk-version", Build.VERSION.SDK_INT).m674c("model", Build.MODEL).m674c("hardware", Build.HARDWARE).m674c("device", Build.DEVICE).m674c("product", Build.PRODUCT).m674c("os-uild", Build.ID).m674c("manufacturer", Build.MANUFACTURER).m674c("fingerprint", Build.FINGERPRINT).m673b("tz-offset", m22321k()).m672a("net-type", m22317g(activeNetworkInfo)).m672a("mobile-subtype", m22316f(activeNetworkInfo)).m674c(AdRevenueScheme.COUNTRY, Locale.getDefault().getCountry()).m674c("locale", Locale.getDefault().getLanguage()).m674c("mcc_mnc", m22320j(this.f20336c).getSimOperator()).m674c("application_build", Integer.toString(m22318h(this.f20336c))).mo631d();
    }

    C5110d(Context context, InterfaceC1310a interfaceC1310a, InterfaceC1310a interfaceC1310a2) {
        this(context, interfaceC1310a, interfaceC1310a2, 130000);
    }
}
