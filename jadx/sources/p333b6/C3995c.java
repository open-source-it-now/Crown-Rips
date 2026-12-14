package p333b6;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;
import java.util.Map;
import p319a6.AbstractC3224a;

/* JADX INFO: renamed from: b6.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C3995c extends AbstractC3224a {

    /* JADX INFO: renamed from: c */
    private String f16526c;

    /* JADX INFO: renamed from: d */
    private String f16527d;

    /* JADX INFO: renamed from: e */
    private String f16528e;

    /* JADX INFO: renamed from: f */
    private String f16529f;

    /* JADX INFO: renamed from: g */
    private String f16530g;

    /* JADX INFO: renamed from: h */
    private String f16531h;

    /* JADX INFO: renamed from: i */
    private String f16532i;

    /* JADX INFO: renamed from: j */
    private String f16533j;

    /* JADX INFO: renamed from: k */
    private String f16534k;

    /* JADX INFO: renamed from: b6.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements g, f, i, j, h, c, l, k, d, e {

        /* JADX INFO: renamed from: a */
        private String f16535a;

        /* JADX INFO: renamed from: b */
        private String f16536b;

        /* JADX INFO: renamed from: c */
        private String f16537c;

        /* JADX INFO: renamed from: d */
        private String f16538d;

        /* JADX INFO: renamed from: e */
        private String f16539e;

        /* JADX INFO: renamed from: f */
        private String f16540f;

        /* JADX INFO: renamed from: g */
        private String f16541g;

        /* JADX INFO: renamed from: h */
        private String f16542h;

        /* JADX INFO: renamed from: i */
        private String f16543i;

        @Override // p333b6.C3995c.k
        /* JADX INFO: renamed from: a */
        public l mo18217a(String str) {
            this.f16543i = str;
            return this;
        }

        @Override // p333b6.C3995c.h
        /* JADX INFO: renamed from: b */
        public j mo18218b(String str) {
            this.f16540f = str;
            return this;
        }

        @Override // p333b6.C3995c.d
        public C3995c build() {
            return new C3995c(this);
        }

        @Override // p333b6.C3995c.g
        /* JADX INFO: renamed from: c */
        public e mo18219c(String str) {
            this.f16536b = str;
            return this;
        }

        @Override // p333b6.C3995c.i
        /* JADX INFO: renamed from: d */
        public f mo18220d(String str) {
            this.f16538d = str;
            return this;
        }

        @Override // p333b6.C3995c.l
        /* JADX INFO: renamed from: e */
        public c mo18221e(String str) {
            this.f16542h = str;
            return this;
        }

        @Override // p333b6.C3995c.f
        /* JADX INFO: renamed from: f */
        public g mo18222f(String str) {
            this.f16537c = str;
            return this;
        }

        @Override // p333b6.C3995c.j
        /* JADX INFO: renamed from: g */
        public i mo18223g(String str) {
            this.f16539e = str;
            return this;
        }

        @Override // p333b6.C3995c.e
        /* JADX INFO: renamed from: h */
        public d mo18224h(String str) {
            this.f16535a = str;
            return this;
        }

        @Override // p333b6.C3995c.c
        /* JADX INFO: renamed from: i */
        public h mo18225i(String str) {
            this.f16541g = str;
            return this;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: b6.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c {
        /* JADX INFO: renamed from: i */
        h mo18225i(String str);
    }

    /* JADX INFO: renamed from: b6.c$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface d {
        C3995c build();
    }

    /* JADX INFO: renamed from: b6.c$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface e {
        /* JADX INFO: renamed from: h */
        d mo18224h(String str);
    }

    /* JADX INFO: renamed from: b6.c$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface f {
        /* JADX INFO: renamed from: f */
        g mo18222f(String str);
    }

    /* JADX INFO: renamed from: b6.c$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface g {
        /* JADX INFO: renamed from: c */
        e mo18219c(String str);
    }

    /* JADX INFO: renamed from: b6.c$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface h {
        /* JADX INFO: renamed from: b */
        j mo18218b(String str);
    }

    /* JADX INFO: renamed from: b6.c$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface i {
        /* JADX INFO: renamed from: d */
        f mo18220d(String str);
    }

    /* JADX INFO: renamed from: b6.c$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface j {
        /* JADX INFO: renamed from: g */
        i mo18223g(String str);
    }

    /* JADX INFO: renamed from: b6.c$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface k {
        /* JADX INFO: renamed from: a */
        l mo18217a(String str);
    }

    /* JADX INFO: renamed from: b6.c$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface l {
        /* JADX INFO: renamed from: e */
        c mo18221e(String str);
    }

    /* JADX INFO: renamed from: e */
    public static k m18207e() {
        return new b();
    }

    @Override // p319a6.AbstractC3224a
    /* JADX INFO: renamed from: a */
    public String mo12516a() {
        return "optimove_sdk_metadata";
    }

    @Override // p319a6.AbstractC3224a
    /* JADX INFO: renamed from: b */
    public Map mo12517b() {
        HashMap map = new HashMap(3);
        map.put("sdk_platform", this.f16526c);
        map.put("sdk_version", this.f16527d);
        map.put("config_file_url", this.f16528e);
        map.put("app_ns", this.f16529f);
        map.put(FirebaseAnalytics.Param.LOCATION, this.f16530g);
        map.put("ip", this.f16533j);
        map.put("language", this.f16534k);
        map.put("location_latitude", this.f16532i);
        map.put("location_longitude", this.f16531h);
        return map;
    }

    private C3995c(b bVar) {
        this.f16526c = bVar.f16543i;
        this.f16527d = bVar.f16542h;
        this.f16529f = bVar.f16541g;
        this.f16530g = bVar.f16540f;
        this.f16531h = bVar.f16539e;
        this.f16532i = bVar.f16538d;
        this.f16533j = bVar.f16537c;
        this.f16534k = bVar.f16536b;
        this.f16528e = bVar.f16535a;
    }
}
