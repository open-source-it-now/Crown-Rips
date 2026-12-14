package p284X7;

import android.util.Log;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import p104I7.C0963a;
import p104I7.C0975m;
import p104I7.C0976n;
import p104I7.C0977o;
import p104I7.InterfaceC0969g;
import p104I7.InterfaceC0970h;
import p104I7.InterfaceC0971i;
import p462l8.AbstractC8202g;

/* JADX INFO: renamed from: X7.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2858n {

    /* JADX INFO: renamed from: g */
    public static final a f10245g = new a(null);

    /* JADX INFO: renamed from: h */
    private static final String f10246h = C2858n.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    private final String f10247a;

    /* JADX INFO: renamed from: b */
    private final String f10248b;

    /* JADX INFO: renamed from: c */
    private final String f10249c;

    /* JADX INFO: renamed from: d */
    private final Integer f10250d;

    /* JADX INFO: renamed from: e */
    private final Lazy f10251e;

    /* JADX INFO: renamed from: f */
    private final Lazy f10252f;

    /* JADX INFO: renamed from: X7.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final JSONObject m11171a(String str) {
            JSONObject jSONObject = new JSONObject();
            try {
                Map map = new C0976n(str).m3667B().get();
                for (String str2 : map.keySet()) {
                    Object obj = map.get(str2);
                    Intrinsics.m34619d(obj);
                    InterfaceC0970h interfaceC0970h = (InterfaceC0970h) obj;
                    if ((interfaceC0970h instanceof C0977o) || (interfaceC0970h instanceof C0963a) || (interfaceC0970h instanceof InterfaceC0971i)) {
                        jSONObject.put(str2, ((InterfaceC0969g) interfaceC0970h).get());
                    }
                }
                return jSONObject;
            } catch (C0975m e10) {
                Log.e(C2858n.f10246h, "Failed to parse manifest header content", e10);
                return null;
            } catch (JSONException e11) {
                Log.e(C2858n.f10246h, "Failed to parse manifest header content", e11);
                return null;
            }
        }

        private a() {
        }
    }

    public C2858n(String str, String str2, String str3) {
        this.f10247a = str;
        this.f10248b = str2;
        this.f10249c = str3;
        this.f10250d = str != null ? Integer.valueOf(str) : null;
        this.f10251e = AbstractC8202g.m35228a(new Function0() { // from class: X7.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C2858n.m11167h(this.f10243a);
            }
        });
        this.f10252f = AbstractC8202g.m35228a(new Function0() { // from class: X7.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C2858n.m11166g(this.f10244a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final JSONObject m11166g(C2858n c2858n) {
        String str = c2858n.f10249c;
        if (str != null) {
            return f10245g.m11171a(str);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final JSONObject m11167h(C2858n c2858n) {
        String str = c2858n.f10248b;
        if (str != null) {
            return f10245g.m11171a(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final JSONObject m11168d() {
        return (JSONObject) this.f10252f.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final Integer m11169e() {
        return this.f10250d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2858n)) {
            return false;
        }
        C2858n c2858n = (C2858n) obj;
        return Intrinsics.m34617b(this.f10247a, c2858n.f10247a) && Intrinsics.m34617b(this.f10248b, c2858n.f10248b) && Intrinsics.m34617b(this.f10249c, c2858n.f10249c);
    }

    /* JADX INFO: renamed from: f */
    public final JSONObject m11170f() {
        return (JSONObject) this.f10251e.getValue();
    }

    public int hashCode() {
        String str = this.f10247a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f10248b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f10249c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "ResponseHeaderData(protocolVersionRaw=" + this.f10247a + ", serverDefinedHeadersRaw=" + this.f10248b + ", manifestFiltersRaw=" + this.f10249c + ")";
    }
}
