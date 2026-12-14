package p294Y5;

import android.content.Context;
import android.location.Location;
import com.optimove.android.main.sdk_configs.ConfigsFetcher;
import java.util.Collections;
import java.util.concurrent.Executors;
import p282X5.C2824c;
import p282X5.C2827f;
import p333b6.C3995c;
import p333b6.C3999g;
import p356d6.C6017a;

/* JADX INFO: renamed from: Y5.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2981b {

    /* JADX INFO: renamed from: a */
    private final String f10619a;

    /* JADX INFO: renamed from: b */
    private final C6017a f10620b;

    /* JADX INFO: renamed from: c */
    private final C2827f f10621c;

    /* JADX INFO: renamed from: d */
    private final C2824c f10622d;

    /* JADX INFO: renamed from: e */
    private final Context f10623e;

    /* JADX INFO: renamed from: Y5.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements d, e, h, g, f, c {

        /* JADX INFO: renamed from: a */
        private Context f10624a;

        /* JADX INFO: renamed from: b */
        private C2824c f10625b;

        /* JADX INFO: renamed from: c */
        private C2827f f10626c;

        /* JADX INFO: renamed from: d */
        private C6017a f10627d;

        /* JADX INFO: renamed from: e */
        private String f10628e;

        @Override // p294Y5.C2981b.f
        /* JADX INFO: renamed from: a */
        public g mo11516a(String str) {
            this.f10628e = str;
            return this;
        }

        @Override // p294Y5.C2981b.g
        /* JADX INFO: renamed from: b */
        public h mo11517b(C6017a c6017a) {
            this.f10627d = c6017a;
            return this;
        }

        @Override // p294Y5.C2981b.c
        public C2981b build() {
            return new C2981b(this);
        }

        @Override // p294Y5.C2981b.h
        /* JADX INFO: renamed from: c */
        public e mo11518c(C2827f c2827f) {
            this.f10626c = c2827f;
            return this;
        }

        @Override // p294Y5.C2981b.e
        /* JADX INFO: renamed from: d */
        public d mo11519d(C2824c c2824c) {
            this.f10625b = c2824c;
            return this;
        }

        @Override // p294Y5.C2981b.d
        /* JADX INFO: renamed from: e */
        public c mo11520e(Context context) {
            this.f10624a = context;
            return this;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: Y5.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c {
        C2981b build();
    }

    /* JADX INFO: renamed from: Y5.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface d {
        /* JADX INFO: renamed from: e */
        c mo11520e(Context context);
    }

    /* JADX INFO: renamed from: Y5.b$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface e {
        /* JADX INFO: renamed from: d */
        d mo11519d(C2824c c2824c);
    }

    /* JADX INFO: renamed from: Y5.b$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface f {
        /* JADX INFO: renamed from: a */
        g mo11516a(String str);
    }

    /* JADX INFO: renamed from: Y5.b$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface g {
        /* JADX INFO: renamed from: b */
        h mo11517b(C6017a c6017a);
    }

    /* JADX INFO: renamed from: Y5.b$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface h {
        /* JADX INFO: renamed from: c */
        e mo11518c(C2827f c2827f);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m11506a(C2981b c2981b) {
        c2981b.m11508d();
        c2981b.m11509e();
    }

    /* JADX INFO: renamed from: b */
    public static f m11507b() {
        return new b();
    }

    /* JADX INFO: renamed from: d */
    private void m11508d() {
        String strM25581a;
        String strValueOf;
        String strValueOf2;
        String lowerCase = this.f10620b.m25582b().replace('_', '-').toLowerCase();
        Location locationM25583c = this.f10620b.m25583c(this.f10623e);
        if (locationM25583c != null) {
            strM25581a = this.f10620b.m25581a(this.f10623e, locationM25583c);
            strValueOf2 = String.valueOf(locationM25583c.getLongitude());
            strValueOf = String.valueOf(locationM25583c.getLatitude());
        } else {
            strM25581a = null;
            strValueOf = null;
            strValueOf2 = null;
        }
        this.f10622d.m11046c().mo12242a(Collections.singletonList(C3995c.m18207e().mo18217a("Android").mo18221e("7.14.0").mo18225i(this.f10619a).mo18218b(strM25581a).mo18223g(strValueOf2).mo18220d(strValueOf).mo18222f(this.f10620b.m25584d(this.f10623e)).mo18219c(lowerCase).mo18224h(String.format("%s%s/%s.json", ConfigsFetcher.TENANT_CONFIG_FILE_BASE_URL, this.f10621c.m11055c(), this.f10621c.m11053a())).build()));
    }

    /* JADX INFO: renamed from: e */
    private void m11509e() {
        String strM25585e = this.f10620b.m25585e();
        if (strM25585e == null) {
            strM25585e = "";
        }
        this.f10622d.m11046c().mo12242a(Collections.singletonList(new C3999g(strM25585e)));
    }

    /* JADX INFO: renamed from: c */
    public void m11510c() {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: Y5.a
            @Override // java.lang.Runnable
            public final void run() {
                C2981b.m11506a(this.f10618a);
            }
        });
    }

    private C2981b(b bVar) {
        this.f10619a = bVar.f10628e;
        this.f10620b = bVar.f10627d;
        this.f10621c = bVar.f10626c;
        this.f10622d = bVar.f10625b;
        this.f10623e = bVar.f10624a;
    }
}
