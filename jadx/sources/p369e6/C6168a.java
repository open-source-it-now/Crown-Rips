package p369e6;

import com.google.gson.C5671d;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.JSONArray;

/* JADX INFO: renamed from: e6.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6168a {

    /* JADX INFO: renamed from: b */
    private static final Object f23521b = new Object();

    /* JADX INFO: renamed from: c */
    private static C6168a f23522c;

    /* JADX INFO: renamed from: a */
    private final OkHttpClient f23523a;

    /* JADX INFO: renamed from: e6.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public class a extends d {

        /* JADX INFO: renamed from: e */
        Class f23524e;

        /* JADX INFO: renamed from: e6.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class C9595a implements Callback {
            C9595a() {
            }

            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                b bVar = a.this.f23533d;
                if (bVar != null) {
                    bVar.mo25066a(iOException);
                }
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) {
                if (response.isSuccessful() && response.body() != null) {
                    e eVar = a.this.f23532c;
                    if (eVar != null) {
                        eVar.mo25065a(new C5671d().m24327i(response.body().string(), a.this.f23524e));
                        return;
                    }
                    return;
                }
                b bVar = a.this.f23533d;
                if (bVar != null) {
                    bVar.mo25066a(new Exception("Response wasn't successful - " + response.message()));
                }
            }
        }

        protected a(String str, Class cls) {
            super(str);
            this.f23524e = cls;
        }

        @Override // p369e6.C6168a.d
        /* JADX INFO: renamed from: c */
        public void mo26458c() {
            if (this.f23531b == null) {
                this.f23531b = this.f23530a;
            }
            C6168a.this.f23523a.newCall(new Request.Builder().url(this.f23531b).get().build()).enqueue(new C9595a());
        }
    }

    /* JADX INFO: renamed from: e6.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo25066a(Exception exc);
    }

    /* JADX INFO: renamed from: e6.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public class c extends d {

        /* JADX INFO: renamed from: e */
        protected String f23527e;

        /* JADX INFO: renamed from: e6.a$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Callback {
            a() {
            }

            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                b bVar = c.this.f23533d;
                if (bVar != null) {
                    bVar.mo25066a(iOException);
                }
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) {
                if (response.isSuccessful()) {
                    e eVar = c.this.f23532c;
                    if (eVar == null) {
                        return;
                    }
                    try {
                        eVar.mo25065a(response.body() != null ? response.body().string() : null);
                        return;
                    } catch (IOException unused) {
                        c.this.f23532c.mo25065a(null);
                        return;
                    }
                }
                b bVar = c.this.f23533d;
                if (bVar != null) {
                    bVar.mo25066a(new Exception("Response wasn't successful - " + response.message()));
                }
            }
        }

        protected c(String str, String str2) {
            super(str);
            this.f23527e = str2;
        }

        @Override // p369e6.C6168a.d
        /* JADX INFO: renamed from: c */
        public void mo26458c() {
            if (this.f23531b == null) {
                this.f23531b = this.f23530a;
            }
            C6168a.this.f23523a.newCall(new Request.Builder().url(this.f23531b).post(RequestBody.create(MediaType.parse("application/json; charset=utf-8"), this.f23527e)).build()).enqueue(new a());
        }
    }

    /* JADX INFO: renamed from: e6.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class d {

        /* JADX INFO: renamed from: a */
        protected String f23530a;

        /* JADX INFO: renamed from: b */
        protected String f23531b = null;

        /* JADX INFO: renamed from: c */
        protected e f23532c = null;

        /* JADX INFO: renamed from: d */
        protected b f23533d = null;

        protected d(String str) {
            this.f23530a = str;
        }

        /* JADX INFO: renamed from: a */
        public d m26459a(String str, Object... objArr) {
            if (this.f23530a.endsWith("/")) {
                this.f23531b = this.f23530a + String.format(str, objArr);
                return this;
            }
            this.f23531b = this.f23530a + "/" + String.format(str, objArr);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public d m26460b(b bVar) {
            this.f23533d = bVar;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public abstract void mo26458c();

        /* JADX INFO: renamed from: d */
        public d m26461d(e eVar) {
            this.f23532c = eVar;
            return this;
        }
    }

    /* JADX INFO: renamed from: e6.a$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo25065a(Object obj);
    }

    private C6168a(OkHttpClient okHttpClient) {
        this.f23523a = okHttpClient;
    }

    /* JADX INFO: renamed from: b */
    private Request m26452b(Request.Builder builder, String str, int i10) {
        return builder.url(str).addHeader("Accept", "application/json").addHeader("Content-Type", "application/json").addHeader("X-Tenant-Id", String.valueOf(i10)).build();
    }

    /* JADX INFO: renamed from: c */
    private Response m26453c(Request request) {
        return this.f23523a.newCall(request).execute();
    }

    /* JADX INFO: renamed from: d */
    public static C6168a m26454d() {
        C6168a c6168a = f23522c;
        if (c6168a != null) {
            return c6168a;
        }
        synchronized (f23521b) {
            try {
                if (f23522c == null) {
                    f23522c = new C6168a(new OkHttpClient());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f23522c;
    }

    /* JADX INFO: renamed from: e */
    public d m26455e(String str, Class cls) {
        return new a(str, cls);
    }

    /* JADX INFO: renamed from: f */
    public d m26456f(String str, String str2) {
        return new c(str, str2);
    }

    /* JADX INFO: renamed from: g */
    public Response m26457g(String str, JSONArray jSONArray, int i10) {
        return m26453c(m26452b(new Request.Builder().post(RequestBody.create(jSONArray.toString(), MediaType.parse("application/json; charset=utf-8"))), str, i10));
    }
}
