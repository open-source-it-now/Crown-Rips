package p578v1;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7953V;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p430j3.C7754a;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: v1.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9204b {

    /* JADX INFO: renamed from: m */
    public static final a f34564m = new a(null);

    /* JADX INFO: renamed from: n */
    private static final Map f34565n = AbstractC7944L.m34335k(AbstractC8213r.m35247a("embedding.weight", "embed.weight"), AbstractC8213r.m35247a("dense1.weight", "fc1.weight"), AbstractC8213r.m35247a("dense2.weight", "fc2.weight"), AbstractC8213r.m35247a("dense3.weight", "fc3.weight"), AbstractC8213r.m35247a("dense1.bias", "fc1.bias"), AbstractC8213r.m35247a("dense2.bias", "fc2.bias"), AbstractC8213r.m35247a("dense3.bias", "fc3.bias"));

    /* JADX INFO: renamed from: a */
    private final C9203a f34566a;

    /* JADX INFO: renamed from: b */
    private final C9203a f34567b;

    /* JADX INFO: renamed from: c */
    private final C9203a f34568c;

    /* JADX INFO: renamed from: d */
    private final C9203a f34569d;

    /* JADX INFO: renamed from: e */
    private final C9203a f34570e;

    /* JADX INFO: renamed from: f */
    private final C9203a f34571f;

    /* JADX INFO: renamed from: g */
    private final C9203a f34572g;

    /* JADX INFO: renamed from: h */
    private final C9203a f34573h;

    /* JADX INFO: renamed from: i */
    private final C9203a f34574i;

    /* JADX INFO: renamed from: j */
    private final C9203a f34575j;

    /* JADX INFO: renamed from: k */
    private final C9203a f34576k;

    /* JADX INFO: renamed from: l */
    private final Map f34577l;

    /* JADX INFO: renamed from: v1.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        private final Map m39523b(File file) {
            Map mapM39579c = C9212j.m39579c(file);
            if (mapM39579c == null) {
                return null;
            }
            HashMap map = new HashMap();
            Map mapM39521a = C9204b.m39521a();
            for (Map.Entry entry : mapM39579c.entrySet()) {
                String str = (String) entry.getKey();
                if (mapM39521a.containsKey(entry.getKey()) && (str = (String) mapM39521a.get(entry.getKey())) == null) {
                    return null;
                }
                map.put(str, entry.getValue());
            }
            return map;
        }

        /* JADX INFO: renamed from: a */
        public final C9204b m39524a(File file) {
            Intrinsics.checkNotNullParameter(file, "file");
            Map mapM39523b = m39523b(file);
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (mapM39523b == null) {
                return null;
            }
            try {
                return new C9204b(mapM39523b, defaultConstructorMarker);
            } catch (Exception unused) {
                return null;
            }
        }

        private a() {
        }
    }

    public /* synthetic */ C9204b(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ Map m39521a() {
        if (C7754a.m33777c(C9204b.class)) {
            return null;
        }
        try {
            return f34565n;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9204b.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final C9203a m39522b(C9203a dense, String[] texts, String task) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(dense, "dense");
            Intrinsics.checkNotNullParameter(texts, "texts");
            Intrinsics.checkNotNullParameter(task, "task");
            C9203a c9203aM39568c = C9211i.m39568c(C9211i.m39570e(texts, 128, this.f34566a), this.f34567b);
            C9211i.m39566a(c9203aM39568c, this.f34570e);
            C9211i.m39574i(c9203aM39568c);
            C9203a c9203aM39568c2 = C9211i.m39568c(c9203aM39568c, this.f34568c);
            C9211i.m39566a(c9203aM39568c2, this.f34571f);
            C9211i.m39574i(c9203aM39568c2);
            C9203a c9203aM39572g = C9211i.m39572g(c9203aM39568c2, 2);
            C9203a c9203aM39568c3 = C9211i.m39568c(c9203aM39572g, this.f34569d);
            C9211i.m39566a(c9203aM39568c3, this.f34572g);
            C9211i.m39574i(c9203aM39568c3);
            C9203a c9203aM39572g2 = C9211i.m39572g(c9203aM39568c, c9203aM39568c.m39516b(1));
            C9203a c9203aM39572g3 = C9211i.m39572g(c9203aM39572g, c9203aM39572g.m39516b(1));
            C9203a c9203aM39572g4 = C9211i.m39572g(c9203aM39568c3, c9203aM39568c3.m39516b(1));
            C9211i.m39571f(c9203aM39572g2, 1);
            C9211i.m39571f(c9203aM39572g3, 1);
            C9211i.m39571f(c9203aM39572g4, 1);
            C9203a c9203aM39569d = C9211i.m39569d(C9211i.m39567b(new C9203a[]{c9203aM39572g2, c9203aM39572g3, c9203aM39572g4, dense}), this.f34573h, this.f34575j);
            C9211i.m39574i(c9203aM39569d);
            C9203a c9203aM39569d2 = C9211i.m39569d(c9203aM39569d, this.f34574i, this.f34576k);
            C9211i.m39574i(c9203aM39569d2);
            C9203a c9203a = (C9203a) this.f34577l.get(task + ".weight");
            C9203a c9203a2 = (C9203a) this.f34577l.get(task + ".bias");
            if (c9203a != null && c9203a2 != null) {
                C9203a c9203aM39569d3 = C9211i.m39569d(c9203aM39569d2, c9203a, c9203a2);
                C9211i.m39575j(c9203aM39569d3);
                return c9203aM39569d3;
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    private C9204b(Map map) {
        Object obj = map.get("embed.weight");
        if (obj == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f34566a = (C9203a) obj;
        Object obj2 = map.get("convs.0.weight");
        if (obj2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f34567b = C9211i.m39577l((C9203a) obj2);
        Object obj3 = map.get("convs.1.weight");
        if (obj3 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f34568c = C9211i.m39577l((C9203a) obj3);
        Object obj4 = map.get("convs.2.weight");
        if (obj4 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f34569d = C9211i.m39577l((C9203a) obj4);
        Object obj5 = map.get("convs.0.bias");
        if (obj5 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f34570e = (C9203a) obj5;
        Object obj6 = map.get("convs.1.bias");
        if (obj6 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f34571f = (C9203a) obj6;
        Object obj7 = map.get("convs.2.bias");
        if (obj7 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f34572g = (C9203a) obj7;
        Object obj8 = map.get("fc1.weight");
        if (obj8 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f34573h = C9211i.m39576k((C9203a) obj8);
        Object obj9 = map.get("fc2.weight");
        if (obj9 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f34574i = C9211i.m39576k((C9203a) obj9);
        Object obj10 = map.get("fc1.bias");
        if (obj10 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f34575j = (C9203a) obj10;
        Object obj11 = map.get("fc2.bias");
        if (obj11 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f34576k = (C9203a) obj11;
        this.f34577l = new HashMap();
        for (String str : AbstractC7953V.m34369j(C9208f.a.MTML_INTEGRITY_DETECT.m39545b(), C9208f.a.MTML_APP_EVENT_PREDICTION.m39545b())) {
            String str2 = str + ".weight";
            String str3 = str + ".bias";
            C9203a c9203a = (C9203a) map.get(str2);
            C9203a c9203a2 = (C9203a) map.get(str3);
            if (c9203a != null) {
                this.f34577l.put(str2, C9211i.m39576k(c9203a));
            }
            if (c9203a2 != null) {
                this.f34577l.put(str3, c9203a2);
            }
        }
    }
}
