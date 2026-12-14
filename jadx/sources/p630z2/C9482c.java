package p630z2;

import android.content.Context;
import android.content.Intent;
import com.facebook.C4306C;
import com.facebook.C4331W;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;
import java.util.function.Supplier;
import org.json.JSONException;
import org.json.JSONObject;
import p003A2.C0004a;
import p003A2.EnumC0005b;

/* JADX INFO: renamed from: z2.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9482c {

    /* JADX INFO: renamed from: a */
    private Context f35472a;

    /* JADX INFO: renamed from: b */
    private JSONObject f35473b;

    /* JADX INFO: renamed from: c */
    private c f35474c;

    /* JADX INFO: renamed from: d */
    private ConcurrentHashMap f35475d;

    /* JADX INFO: renamed from: e */
    private C0004a f35476e;

    /* JADX INFO: renamed from: z2.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Consumer {
        a() {
        }

        @Override // java.util.function.Consumer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(C4331W c4331w) {
            if (C9482c.this.f35474c != null) {
                C9482c.this.f35474c.mo40016a(c4331w);
            }
        }
    }

    /* JADX INFO: renamed from: z2.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Supplier {
        b() {
        }

        @Override // java.util.function.Supplier
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4331W get() {
            String string = UUID.randomUUID().toString();
            try {
                C9482c.this.f35473b.put("requestID", string);
                Intent intent = new Intent();
                String string2 = C9482c.this.f35473b.getString("type");
                C9482c.this.f35476e.m12e(string2, string, C9482c.this.f35473b);
                if (!string2.equals(EnumC0005b.GET_ACCESS_TOKEN.toString()) && !string2.equals(EnumC0005b.IS_ENV_READY.toString())) {
                    String string3 = C9482c.this.f35472a.getSharedPreferences("com.facebook.gamingservices.cloudgaming:preferences", 0).getString("daemonPackageName", null);
                    if (string3 == null) {
                        return C9481b.m40320d(new C4306C(-1, "DAEMON_REQUEST_EXECUTE_ASYNC_FAILED", "Unable to correctly create the request with a secure connection"), string);
                    }
                    intent.setPackage(string3);
                }
                intent.setAction("com.facebook.gamingservices.DAEMON_REQUEST");
                Iterator<String> itKeys = C9482c.this.f35473b.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    intent.putExtra(next, C9482c.this.f35473b.getString(next));
                }
                CompletableFuture completableFuture = new CompletableFuture();
                C9482c.this.f35475d.put(string, completableFuture);
                C9482c.this.f35472a.sendBroadcast(intent);
                C9482c.this.f35476e.m15h(string2, string, C9482c.this.f35473b);
                return (C4331W) completableFuture.get();
            } catch (InterruptedException | ExecutionException | JSONException unused) {
                return C9481b.m40320d(new C4306C(-1, "DAEMON_REQUEST_EXECUTE_ASYNC_FAILED", "Unable to correctly create the request or obtain response"), string);
            }
        }
    }

    /* JADX INFO: renamed from: z2.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo40016a(C4331W c4331w);
    }

    C9482c(Context context, JSONObject jSONObject, c cVar) {
        this.f35472a = context;
        this.f35473b = jSONObject;
        this.f35474c = cVar;
        this.f35475d = C9481b.m40323g(context).m40325h();
        this.f35476e = C0004a.m9b(context);
    }

    /* JADX INFO: renamed from: f */
    private CompletableFuture m40331f() {
        return CompletableFuture.supplyAsync(new b());
    }

    /* JADX INFO: renamed from: g */
    private void m40332g() {
        m40331f().thenAccept((Consumer) new a());
    }

    /* JADX INFO: renamed from: h */
    public static void m40333h(Context context, JSONObject jSONObject, c cVar, EnumC0005b enumC0005b) {
        try {
            new C9482c(context, jSONObject == null ? new JSONObject().put("type", enumC0005b.toString()) : jSONObject.put("type", enumC0005b.toString()), cVar).m40332g();
        } catch (InterruptedException | ExecutionException | JSONException unused) {
            if (cVar != null) {
                cVar.mo40016a(C9481b.m40320d(new C4306C(-1, "DAEMON_REQUEST_EXECUTE_ASYNC_FAILED", "Unable to correctly create the request or obtain response"), null));
            }
        }
    }
}
