package p258V5;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p246U5.C2506e;
import p282X5.C2828g;
import p369e6.C6168a;

/* JADX INFO: renamed from: V5.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2670o {

    /* JADX INFO: renamed from: a */
    private static String f9432a = "Optimove EM";

    /* JADX INFO: renamed from: b */
    private static C2670o f9433b;

    /* JADX INFO: renamed from: c */
    static ExecutorService f9434c;

    /* JADX INFO: renamed from: d */
    static final Handler f9435d = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: V5.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo10322a(g gVar, C2661f c2661f);
    }

    /* JADX INFO: renamed from: V5.o$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b {

        /* JADX INFO: renamed from: a */
        protected C2662g f9436a;

        public b(C2662g c2662g) {
            this.f9436a = c2662g;
        }

        /* JADX INFO: renamed from: b */
        private d m10323b(Response response, boolean z10) {
            g gVar = g.ERROR;
            C2661f c2661fM10324c = null;
            if (response.isSuccessful()) {
                c2661fM10324c = z10 ? m10324c(response) : null;
                gVar = g.SUCCESS;
            } else {
                C2670o.m10317n(response);
            }
            return C2670o.this.new d(gVar, c2661fM10324c);
        }

        /* JADX INFO: renamed from: c */
        private C2661f m10324c(Response response) {
            try {
                HashMap map = new HashMap();
                JSONObject jSONObject = new JSONObject(response.body().string()).getJSONObject("containers");
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONArray jSONArray = jSONObject.getJSONArray(next);
                    C2658c[] c2658cArr = new C2658c[jSONArray.length()];
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        c2658cArr[i10] = new C2658c(jSONArray.getJSONObject(i10));
                    }
                    map.put(next, new C2656a(next, c2658cArr));
                }
                return new C2661f(map);
            } catch (IOException | NullPointerException | JSONException e10) {
                Log.e(C2670o.f9432a, e10.getMessage());
                return null;
            }
        }

        /* JADX INFO: renamed from: a */
        protected String m10325a(String str) {
            return String.format("https://optimobile-inbox-srv-%s.optimove.net/api/v2/%s?tenantId=%s&brandId=%s", this.f9436a.m10303b(), str, Integer.valueOf(this.f9436a.m10304c()), this.f9436a.m10302a());
        }

        /* JADX INFO: renamed from: d */
        public d m10326d(String str, JSONArray jSONArray, boolean z10) {
            try {
                Response responseM26457g = C6168a.m26454d().m26457g(str, jSONArray, this.f9436a.m10304c());
                try {
                    d dVarM10323b = m10323b(responseM26457g, z10);
                    if (responseM26457g == null) {
                        return dVarM10323b;
                    }
                    responseM26457g.close();
                    return dVarM10323b;
                } catch (Throwable th) {
                    if (responseM26457g != null) {
                        try {
                            responseM26457g.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Exception e10) {
                Log.e(C2670o.f9432a, e10.getMessage());
                e10.printStackTrace();
                return C2670o.this.new d(g.ERROR, null);
            }
        }
    }

    /* JADX INFO: renamed from: V5.o$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo10327a(g gVar);
    }

    /* JADX INFO: renamed from: V5.o$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public class d {

        /* JADX INFO: renamed from: a */
        private g f9438a;

        /* JADX INFO: renamed from: b */
        private C2661f f9439b;

        public d(g gVar, C2661f c2661f) {
            this.f9438a = gVar;
            this.f9439b = c2661f;
        }

        /* JADX INFO: renamed from: a */
        public C2661f m10328a() {
            return this.f9439b;
        }

        /* JADX INFO: renamed from: b */
        public g m10329b() {
            return this.f9438a;
        }
    }

    /* JADX INFO: renamed from: V5.o$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class e extends b implements Runnable {

        /* JADX INFO: renamed from: c */
        private final c f9441c;

        /* JADX INFO: renamed from: d */
        private final C2659d f9442d;

        e(C2662g c2662g, C2659d c2659d, c cVar) {
            super(c2662g);
            this.f9441c = cVar;
            this.f9442d = c2659d;
        }

        /* JADX INFO: renamed from: f */
        private void m10331f(final g gVar) {
            C2670o.f9435d.post(new Runnable() { // from class: V5.p
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9453a.f9441c.mo10327a(gVar);
                }
            });
        }

        @Override // java.lang.Runnable
        public void run() {
            d dVar = C2670o.this.new d(g.ERROR, null);
            try {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(this.f9442d.m10299a());
                dVar = super.m10326d(super.m10325a("events/report"), jSONArray, false);
            } catch (Exception e10) {
                Log.e(C2670o.f9432a, e10.getMessage());
                e10.printStackTrace();
            }
            m10331f(dVar.m10329b());
        }
    }

    /* JADX INFO: renamed from: V5.o$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class f extends b implements Runnable {

        /* JADX INFO: renamed from: c */
        private final a f9444c;

        /* JADX INFO: renamed from: d */
        private final String f9445d;

        /* JADX INFO: renamed from: e */
        private final C2657b[] f9446e;

        f(C2662g c2662g, String str, a aVar, C2657b[] c2657bArr) {
            super(c2662g);
            this.f9445d = str;
            this.f9444c = aVar;
            this.f9446e = c2657bArr;
        }

        /* JADX INFO: renamed from: f */
        private void m10333f(final g gVar, final C2661f c2661f) {
            C2670o.f9435d.post(new Runnable() { // from class: V5.q
                @Override // java.lang.Runnable
                public final void run() {
                    this.f9455a.f9444c.mo10322a(gVar, c2661f);
                }
            });
        }

        @Override // java.lang.Runnable
        public void run() {
            d dVar = C2670o.this.new d(g.ERROR, null);
            try {
                String str = String.format("%s&customerId=%s", super.m10325a("embedded-messages/get"), URLEncoder.encode(this.f9445d, "UTF-8"));
                JSONArray jSONArray = new JSONArray();
                for (C2657b c2657b : this.f9446e) {
                    jSONArray.put(c2657b.m10277a());
                }
                dVar = super.m10326d(str, jSONArray, true);
            } catch (Exception e10) {
                Log.e(C2670o.f9432a, e10.getMessage());
                e10.printStackTrace();
            }
            m10333f(dVar.m10329b(), dVar.m10328a());
        }
    }

    /* JADX INFO: renamed from: V5.o$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum g {
        SUCCESS,
        ERROR_USER_NOT_SET,
        ERROR_CONFIG_NOT_SET,
        ERROR
    }

    /* JADX INFO: renamed from: j */
    public static C2670o m10314j() {
        C2670o c2670o = f9433b;
        if (c2670o != null) {
            return c2670o;
        }
        throw new IllegalStateException("OptimoveEmbeddedMessagesModule is not initialized");
    }

    /* JADX INFO: renamed from: l */
    private C2662g m10315l(final c cVar) {
        C2662g c2662gM9738w = C2506e.m9655g().m9738w();
        if (c2662gM9738w != null) {
            return c2662gM9738w;
        }
        Log.e(f9432a, "Embedded messaging config is not set");
        f9435d.post(new Runnable() { // from class: V5.n
            @Override // java.lang.Runnable
            public final void run() {
                cVar.mo10327a(C2670o.g.ERROR_CONFIG_NOT_SET);
            }
        });
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static void m10316m() {
        f9433b = new C2670o();
        f9434c = Executors.newSingleThreadExecutor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static void m10317n(Response response) {
        int iCode = response.code();
        String str = "Request failed with code " + iCode + ". ";
        String strString = "";
        try {
            ResponseBody responseBodyBody = response.body();
            if (responseBodyBody != null) {
                strString = responseBodyBody.string();
            }
        } catch (IOException unused) {
        }
        if (iCode != 400) {
            Log.e(f9432a, str + strString);
            return;
        }
        Log.e(f9432a, str + "Check embedded messaging configuration : " + strString);
    }

    /* JADX INFO: renamed from: i */
    public void m10318i(C2658c c2658c, final c cVar) {
        C2662g c2662gM10315l = m10315l(cVar);
        if (c2662gM10315l == null) {
            return;
        }
        C2828g c2828gM9669i = C2506e.m9656h().m9669i();
        String strM11063f = c2828gM9669i.m11062e() == null ? c2828gM9669i.m11063f() : c2828gM9669i.m11062e();
        if (strM11063f != null) {
            f9434c.submit(new e(c2662gM10315l, new C2659d(new Date(), UUID.randomUUID().toString(), EnumC2663h.DELETED, new C2660e(c2658c.m10289i(), c2658c.m10282b()), strM11063f, c2828gM9669i.m11063f()), cVar));
        } else {
            Log.w(f9432a, "Customer/Visitor ID is not set");
            f9435d.post(new Runnable() { // from class: V5.i
                @Override // java.lang.Runnable
                public final void run() {
                    cVar.mo10327a(C2670o.g.ERROR_USER_NOT_SET);
                }
            });
        }
    }

    /* JADX INFO: renamed from: k */
    public void m10319k(C2657b[] c2657bArr, final a aVar) {
        C2662g c2662gM9738w = C2506e.m9655g().m9738w();
        if (c2662gM9738w == null) {
            Log.e(f9432a, "Embedded messaging config is not set");
            f9435d.post(new Runnable() { // from class: V5.l
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.mo10322a(C2670o.g.ERROR_CONFIG_NOT_SET, null);
                }
            });
            return;
        }
        C2828g c2828gM9669i = C2506e.m9656h().m9669i();
        String strM11063f = c2828gM9669i.m11062e() == null ? c2828gM9669i.m11063f() : c2828gM9669i.m11062e();
        if (strM11063f != null) {
            f9434c.submit(new f(c2662gM9738w, strM11063f, aVar, c2657bArr));
        } else {
            Log.w(f9432a, "Customer/Visitor ID is not set");
            f9435d.post(new Runnable() { // from class: V5.m
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.mo10322a(C2670o.g.ERROR_USER_NOT_SET, null);
                }
            });
        }
    }

    /* JADX INFO: renamed from: o */
    public void m10320o(C2658c c2658c, final c cVar) {
        C2662g c2662gM10315l = m10315l(cVar);
        if (c2662gM10315l == null) {
            return;
        }
        C2828g c2828gM9669i = C2506e.m9656h().m9669i();
        String strM11063f = c2828gM9669i.m11062e() == null ? c2828gM9669i.m11063f() : c2828gM9669i.m11062e();
        if (strM11063f != null) {
            f9434c.submit(new e(c2662gM10315l, new C2659d(new Date(), UUID.randomUUID().toString(), EnumC2663h.CLICKED, new C2660e(c2658c.m10289i(), c2658c.m10282b()), strM11063f, c2828gM9669i.m11063f()), cVar));
        } else {
            Log.w(f9432a, "Customer/Visitor ID is not set");
            f9435d.post(new Runnable() { // from class: V5.j
                @Override // java.lang.Runnable
                public final void run() {
                    cVar.mo10327a(C2670o.g.ERROR_USER_NOT_SET);
                }
            });
        }
    }

    /* JADX INFO: renamed from: p */
    public void m10321p(C2658c c2658c, boolean z10, final c cVar) {
        C2662g c2662gM10315l = m10315l(cVar);
        if (c2662gM10315l == null) {
            return;
        }
        C2828g c2828gM9669i = C2506e.m9656h().m9669i();
        String strM11063f = c2828gM9669i.m11062e() == null ? c2828gM9669i.m11063f() : c2828gM9669i.m11062e();
        if (strM11063f == null) {
            Log.w(f9432a, "Customer/Visitor ID is not set");
            f9435d.post(new Runnable() { // from class: V5.k
                @Override // java.lang.Runnable
                public final void run() {
                    cVar.mo10327a(C2670o.g.ERROR_USER_NOT_SET);
                }
            });
        } else {
            f9434c.submit(new e(c2662gM10315l, new C2659d(new Date(), UUID.randomUUID().toString(), z10 ? EnumC2663h.READ : EnumC2663h.UNREAD, new C2660e(c2658c.m10289i(), c2658c.m10282b()), strM11063f, c2828gM9669i.m11063f()), cVar));
        }
    }
}
