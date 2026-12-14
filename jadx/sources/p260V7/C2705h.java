package p260V7;

import android.net.Uri;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import expo.modules.updates.BSPatch;
import expo.modules.updates.C6360d;
import expo.modules.updates.C6374g;
import expo.modules.updates.p375db.UpdatesDatabase;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import kotlin.sequences.AbstractC8092j;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.MultipartReader;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.InterfaceC8551j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p104I7.C0966d;
import p104I7.C0972j;
import p104I7.C0977o;
import p164N7.C1739f;
import p164N7.C1740g;
import p164N7.C1742i;
import p164N7.EnumC1743j;
import p190P9.C2017p;
import p200Q7.C2076a;
import p200Q7.C2079d;
import p248U7.C2519c;
import p272W7.C2766g;
import p272W7.EnumC2761b;
import p284X7.C2855k;
import p284X7.C2858n;
import p284X7.C2859o;
import p284X7.C2860p;
import p284X7.C2862r;
import p284X7.InterfaceC2861q;
import p321a8.C3236g;
import p346c8.C4088a;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p573u8.AbstractC9147b;
import p573u8.AbstractC9148c;
import p610x8.InterfaceC9350n;
import p635z7.AbstractC9502d;

/* JADX INFO: renamed from: V7.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2705h {

    /* JADX INFO: renamed from: h */
    public static final b f9524h = new b(null);

    /* JADX INFO: renamed from: a */
    private final File f9525a;

    /* JADX INFO: renamed from: b */
    private final String f9526b;

    /* JADX INFO: renamed from: c */
    private final C6360d f9527c;

    /* JADX INFO: renamed from: d */
    private final C2766g f9528d;

    /* JADX INFO: renamed from: e */
    private final UpdatesDatabase f9529e;

    /* JADX INFO: renamed from: f */
    private OkHttpClient f9530f;

    /* JADX INFO: renamed from: g */
    private InterfaceC9350n f9531g;

    /* JADX INFO: renamed from: V7.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final C2076a f9532a;

        /* JADX INFO: renamed from: b */
        private final boolean f9533b;

        public a(C2076a assetEntity, boolean z10) {
            Intrinsics.checkNotNullParameter(assetEntity, "assetEntity");
            this.f9532a = assetEntity;
            this.f9533b = z10;
        }

        /* JADX INFO: renamed from: a */
        public final C2076a m10497a() {
            return this.f9532a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m10498b() {
            return this.f9533b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m34617b(this.f9532a, aVar.f9532a) && this.f9533b == aVar.f9533b;
        }

        public int hashCode() {
            return (this.f9532a.hashCode() * 31) + Boolean.hashCode(this.f9533b);
        }

        public String toString() {
            return "AssetDownloadResult(assetEntity=" + this.f9532a + ", isNew=" + this.f9533b + ")";
        }
    }

    /* JADX INFO: renamed from: V7.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final JSONObject m10499a(C2079d c2079d, C2079d c2079d2, C2079d c2079d3) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            if (c2079d != null) {
                String string = c2079d.m8044d().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String lowerCase = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                jSONObject.put("Expo-Current-Update-ID", lowerCase);
            }
            if (c2079d2 != null) {
                String string2 = c2079d2.m8044d().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                String lowerCase2 = string2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                jSONObject.put("Expo-Embedded-Update-ID", lowerCase2);
            }
            if (c2079d3 != null) {
                String string3 = c2079d3.m8044d().toString();
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                String lowerCase3 = string3.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                jSONObject.put("Expo-Requested-Update-ID", lowerCase3);
            }
            return jSONObject;
        }

        /* JADX INFO: renamed from: b */
        public final JSONObject m10500b(UpdatesDatabase database, C6360d configuration, C2079d c2079d, C2079d c2079d2) throws JSONException {
            Intrinsics.checkNotNullParameter(database, "database");
            Intrinsics.checkNotNullParameter(configuration, "configuration");
            JSONObject jSONObjectM11156g = C2855k.m11156g(database, configuration);
            if (jSONObjectM11156g == null) {
                jSONObjectM11156g = new JSONObject();
            }
            Map mapM11159d = C2855k.f10241a.m11159d(database, configuration);
            if (mapM11159d != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC7944L.m34329e(mapM11159d.size()));
                for (Map.Entry entry : mapM11159d.entrySet()) {
                    linkedHashMap.put(entry.getKey(), C0977o.m3669f((String) entry.getValue()));
                }
                jSONObjectM11156g.put("Expo-Extra-Params", C0966d.m3608f(linkedHashMap).m3610e());
            }
            if (c2079d != null) {
                String string = c2079d.m8044d().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String lowerCase = string.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                jSONObjectM11156g.put("Expo-Current-Update-ID", lowerCase);
            }
            if (c2079d2 != null) {
                String string2 = c2079d2.m8044d().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                String lowerCase2 = string2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                jSONObjectM11156g.put("Expo-Embedded-Update-ID", lowerCase2);
            }
            List listMo7466n = database.mo27201Q().mo7466n();
            if (!listMo7466n.isEmpty()) {
                ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listMo7466n, 10));
                Iterator it = listMo7466n.iterator();
                while (it.hasNext()) {
                    arrayList.add(C0977o.m3669f(((UUID) it.next()).toString()));
                }
                jSONObjectM11156g.put("Expo-Recent-Failed-Update-IDs", C0972j.m3617f(arrayList).m3619e());
            }
            return jSONObjectM11156g;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: V7.h$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {

        /* JADX INFO: renamed from: a */
        private final File f9534a;

        /* JADX INFO: renamed from: b */
        private final byte[] f9535b;

        public c(File file, byte[] hash) {
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(hash, "hash");
            this.f9534a = file;
            this.f9535b = hash;
        }

        /* JADX INFO: renamed from: a */
        public final byte[] m10501a() {
            return this.f9535b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.m34617b(this.f9534a, cVar.f9534a) && Intrinsics.m34617b(this.f9535b, cVar.f9535b);
        }

        public int hashCode() {
            return (this.f9534a.hashCode() * 31) + Arrays.hashCode(this.f9535b);
        }

        public String toString() {
            return "FileDownloadResult(file=" + this.f9534a + ", hash=" + Arrays.toString(this.f9535b) + ")";
        }
    }

    /* JADX INFO: renamed from: V7.h$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d {

        /* JADX INFO: renamed from: a */
        private final File f9536a;

        /* JADX INFO: renamed from: b */
        private final boolean f9537b;

        public d(File baseFile, boolean z10) {
            Intrinsics.checkNotNullParameter(baseFile, "baseFile");
            this.f9536a = baseFile;
            this.f9537b = z10;
        }

        /* JADX INFO: renamed from: a */
        public final File m10502a() {
            return this.f9536a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m10503b() {
            return this.f9537b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.m34617b(this.f9536a, dVar.f9536a) && this.f9537b == dVar.f9537b;
        }

        public int hashCode() {
            return (this.f9536a.hashCode() * 31) + Boolean.hashCode(this.f9537b);
        }

        public String toString() {
            return "LaunchAssetContext(baseFile=" + this.f9536a + ", isTemporary=" + this.f9537b + ")";
        }
    }

    /* JADX INFO: renamed from: V7.h$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class e {

        /* JADX INFO: renamed from: a */
        private final boolean f9538a;

        /* JADX INFO: renamed from: b */
        private final int f9539b;

        /* JADX INFO: renamed from: c */
        private final String f9540c;

        public e(boolean z10, int i10, String str) {
            this.f9538a = z10;
            this.f9539b = i10;
            this.f9540c = str;
        }

        /* JADX INFO: renamed from: a */
        public final String m10504a() {
            return this.f9540c;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m10505b() {
            return this.f9538a;
        }

        /* JADX INFO: renamed from: c */
        public final int m10506c() {
            return this.f9539b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.f9538a == eVar.f9538a && this.f9539b == eVar.f9539b && Intrinsics.m34617b(this.f9540c, eVar.f9540c);
        }

        public int hashCode() {
            int iHashCode = ((Boolean.hashCode(this.f9538a) * 31) + Integer.hashCode(this.f9539b)) * 31;
            String str = this.f9540c;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "PatchResponseMetadata(hasImBsdiff=" + this.f9538a + ", statusCode=" + this.f9539b + ", expoBaseUpdateId=" + this.f9540c + ")";
        }
    }

    /* JADX INFO: renamed from: V7.h$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class f extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f9541a;

        /* JADX INFO: renamed from: b */
        Object f9542b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f9543c;

        /* JADX INFO: renamed from: e */
        int f9545e;

        f(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f9543c = obj;
            this.f9545e |= Integer.MIN_VALUE;
            return C2705h.this.m10494l(null, null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: V7.h$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class g extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f9546a;

        /* JADX INFO: renamed from: b */
        Object f9547b;

        /* JADX INFO: renamed from: c */
        Object f9548c;

        /* JADX INFO: renamed from: d */
        Object f9549d;

        /* JADX INFO: renamed from: e */
        Object f9550e;

        /* JADX INFO: renamed from: f */
        Object f9551f;

        /* JADX INFO: renamed from: i */
        Object f9552i;

        /* JADX INFO: renamed from: n */
        Object f9553n;

        /* JADX INFO: renamed from: o */
        Object f9554o;

        /* JADX INFO: renamed from: p */
        Object f9555p;

        /* JADX INFO: renamed from: q */
        boolean f9556q;

        /* JADX INFO: renamed from: r */
        /* synthetic */ Object f9557r;

        /* JADX INFO: renamed from: t */
        int f9559t;

        g(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f9557r = obj;
            this.f9559t |= Integer.MIN_VALUE;
            return C2705h.this.m10495o(null, null, null, null, null, null, null, false, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: V7.h$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class h implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Call f9560a;

        h(Call call) {
            this.f9560a = call;
        }

        /* JADX INFO: renamed from: a */
        public final void m10507a(Throwable th) {
            this.f9560a.cancel();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m10507a((Throwable) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: V7.h$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class i extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        /* synthetic */ Object f9561a;

        /* JADX INFO: renamed from: c */
        int f9563c;

        i(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f9561a = obj;
            this.f9563c |= Integer.MIN_VALUE;
            return C2705h.this.m10496r(null, this);
        }
    }

    /* JADX INFO: renamed from: V7.h$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class j extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f9564a;

        /* JADX INFO: renamed from: b */
        Object f9565b;

        /* JADX INFO: renamed from: c */
        Object f9566c;

        /* JADX INFO: renamed from: d */
        /* synthetic */ Object f9567d;

        /* JADX INFO: renamed from: f */
        int f9569f;

        j(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f9567d = obj;
            this.f9569f |= Integer.MIN_VALUE;
            return C2705h.this.m10482t(null, null, null, null, null, this);
        }
    }

    public C2705h(File filesDirectory, String easClientID, C6360d configuration, C2766g logger, UpdatesDatabase database) {
        Intrinsics.checkNotNullParameter(filesDirectory, "filesDirectory");
        Intrinsics.checkNotNullParameter(easClientID, "easClientID");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(database, "database");
        this.f9525a = filesDirectory;
        this.f9526b = easClientID;
        this.f9527c = configuration;
        this.f9528d = logger;
        this.f9529e = database;
        OkHttpClient.Builder builderCache = new OkHttpClient.Builder().cache(m10483u());
        long jMax = Math.max(configuration.m27156l(), 10000L);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.f9530f = builderCache.connectTimeout(jMax, timeUnit).readTimeout(Math.max(configuration.m27156l(), 10000L), timeUnit).addInterceptor(C2698a.f9512a).build();
        this.f9531g = new InterfaceC9350n() { // from class: V7.f
            @Override // p610x8.InterfaceC9350n
            /* JADX INFO: renamed from: k */
            public final Object mo741k(Object obj, Object obj2, Object obj3) {
                return Integer.valueOf(C2705h.m10474g((String) obj, (String) obj2, (String) obj3));
            }
        };
    }

    /* JADX INFO: renamed from: A */
    private final e m10466A(Response response) {
        List listI0;
        String strHeader$default = Response.header$default(response, "im", null, 2, null);
        boolean z10 = false;
        if (strHeader$default != null && (listI0 = StringsKt.m34851I0(strHeader$default, new char[]{','}, false, 0, 6, null)) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listI0, 10));
            Iterator it = listI0.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt.m34891d1((String) it.next()).toString());
            }
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (StringsKt.m35022w((String) it2.next(), "bsdiff", true)) {
                        z10 = true;
                        break;
                    }
                }
            }
        }
        int iCode = response.code();
        if (z10 || iCode == 226) {
            return new e(z10, iCode, Response.header$default(response, "expo-base-update-id", null, 2, null));
        }
        return null;
    }

    /* JADX INFO: renamed from: D */
    private final d m10467D(C2076a c2076a, File file, File file2, C2079d c2079d, Function2 function2) throws IOException {
        String strM27273m;
        if (!c2076a.m8026t()) {
            throw new IOException("Received patch for non-launch asset " + c2076a.m8016j());
        }
        UUID uuidM8044d = c2079d.m8044d();
        C2076a c2076aM7462j = this.f9529e.mo27201Q().m7462j(uuidM8044d);
        if (c2076aM7462j == null) {
            throw new IOException("Launch asset not found for current update " + uuidM8044d);
        }
        String strM8019m = c2076aM7462j.m8019m();
        if (strM8019m == null) {
            throw new IOException("Launch asset for update " + uuidM8044d + " is missing a relative path");
        }
        boolean zM18490e = C4088a.f16794a.m18490e(strM8019m);
        File fileM10481s = zM18490e ? m10481s(c2076aM7462j, file, function2) : new File(file2, strM8019m);
        if (!fileM10481s.exists()) {
            throw new IOException("Base asset " + fileM10481s + " is missing; cannot apply patch");
        }
        String strM8009c = c2076aM7462j.m8009c();
        if (strM8009c != null) {
            try {
                C6374g c6374g = C6374g.f24218a;
                strM27273m = c6374g.m27273m(c6374g.m27271k(fileM10481s));
            } catch (Exception unused) {
                strM27273m = null;
            }
            if (strM27273m != null && !Intrinsics.m34617b(strM8009c, strM27273m)) {
                this.f9528d.m10738p("Asset hash mismatch for update " + uuidM8044d + "; expected=" + strM8009c + " actual=" + strM27273m, EnumC2761b.AssetsFailedToLoad, uuidM8044d.toString(), c2076a.m8016j());
                if (zM18490e) {
                    fileM10481s.delete();
                }
                throw new IOException("Asset hash mismatch for update " + uuidM8044d + "; expected=" + strM8009c + " actual=" + strM27273m);
            }
        }
        return new d(fileM10481s, zM18490e);
    }

    /* JADX INFO: renamed from: E */
    private final boolean m10468E(e eVar, C2079d c2079d) {
        String lowerCase;
        UUID uuidM8044d;
        String string;
        String lowerCase2 = null;
        if (c2079d == null || (uuidM8044d = c2079d.m8044d()) == null || (string = uuidM8044d.toString()) == null) {
            lowerCase = null;
        } else {
            lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        String strM10504a = eVar.m10504a();
        if (strM10504a != null) {
            lowerCase2 = strM10504a.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        }
        if ((eVar.m10505b() || eVar.m10506c() == 226) && lowerCase2 != null) {
            return lowerCase == null || Intrinsics.m34617b(lowerCase2, lowerCase);
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    private final Request.Builder m10473e(Request.Builder builder, JSONObject jSONObject) throws JSONException {
        Object jSONObject2;
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            for (String str : AbstractC8092j.m34774g(itKeys)) {
                Intrinsics.m34619d(str);
                InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(Object.class);
                if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(String.class))) {
                    jSONObject2 = jSONObject.getString(str);
                    if (jSONObject2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
                    }
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Double.TYPE))) {
                    jSONObject2 = Double.valueOf(jSONObject.getDouble(str));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Integer.TYPE))) {
                    jSONObject2 = Integer.valueOf(jSONObject.getInt(str));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Long.TYPE))) {
                    jSONObject2 = Long.valueOf(jSONObject.getLong(str));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(Boolean.TYPE))) {
                    jSONObject2 = Boolean.valueOf(jSONObject.getBoolean(str));
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONArray.class))) {
                    jSONObject2 = jSONObject.getJSONArray(str);
                    if (jSONObject2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
                    }
                } else if (Intrinsics.m34617b(interfaceC8064dM34599b, C8010F.m34599b(JSONObject.class))) {
                    jSONObject2 = jSONObject.getJSONObject(str);
                    if (jSONObject2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
                    }
                } else {
                    jSONObject2 = jSONObject.get(str);
                    if (jSONObject2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
                    }
                }
                builder.header(str, jSONObject2.toString());
            }
        }
        return builder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final int m10474g(String baseFilePath, String newFilePath, String patchFilePath) {
        Intrinsics.checkNotNullParameter(baseFilePath, "baseFilePath");
        Intrinsics.checkNotNullParameter(newFilePath, "newFilePath");
        Intrinsics.checkNotNullParameter(patchFilePath, "patchFilePath");
        return BSPatch.applyPatch(baseFilePath, newFilePath, patchFilePath);
    }

    /* JADX INFO: renamed from: h */
    private final byte[] m10475h(C2076a c2076a, ResponseBody responseBody, File file, File file2, C2079d c2079d, C2079d c2079d2, String str, Function2 function2) throws Exception {
        UUID uuidM8044d;
        d dVarM10490C = m10490C(c2076a, responseBody, file, file2, c2079d, function2);
        try {
            return m10491f(dVarM10490C.m10502a(), responseBody, file, str, c2076a, (c2079d2 == null || (uuidM8044d = c2079d2.m8044d()) == null) ? null : uuidM8044d.toString());
        } finally {
            if (dVarM10490C.m10503b()) {
                dVarM10490C.m10502a().delete();
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private final AbstractC2722y.b m10476i(String str, JSONObject jSONObject, C2858n c2858n, C2859o c2859o, JSONObject jSONObject2, String str2, C6360d c6360d, C2766g c2766g) throws Exception {
        jSONObject.put("isVerified", false);
        try {
            C1739f c1739fM27150f = c6360d.m27150f();
            if (c1739fM27150f != null) {
                String strM11172a = c2859o.m11172a();
                byte[] bytes = str.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                C1742i c1742iM6817h = c1739fM27150f.m6817h(strM11172a, bytes, str2);
                if (c1742iM6817h.m6826b() == EnumC1743j.INVALID) {
                    throw new IOException("Incorrect signature");
                }
                if (c1742iM6817h.m6826b() != EnumC1743j.SKIPPED) {
                    AbstractC9502d abstractC9502dMo11135a = C2862r.f10257a.m11177b(jSONObject, c2858n, jSONObject2, c6360d).mo11135a();
                    C1740g c1740gM6825a = c1742iM6817h.m6825a();
                    if (c1740gM6825a != null && (!Intrinsics.m34617b(c1740gM6825a.m6819a(), abstractC9502dMo11135a.mo40349a()) || !Intrinsics.m34617b(c1740gM6825a.m6820b(), abstractC9502dMo11135a.mo40351g()))) {
                        throw new CertificateException("Code signing certificate project ID or scope key does not match project ID or scope key in response");
                    }
                    C2766g.m10726k(c2766g, "Manifest code signing signature verified successfully", null, 2, null);
                    jSONObject.put("isVerified", true);
                }
            }
            InterfaceC2861q interfaceC2861qM11177b = C2862r.f10257a.m11177b(jSONObject, c2858n, jSONObject2, c6360d);
            C3236g c3236g = C3236g.f11507a;
            C2079d c2079dMo11138d = interfaceC2861qM11177b.mo11138d();
            Intrinsics.m34619d(c2079dMo11138d);
            if (c3236g.m12555a(c2079dMo11138d, c2858n.m11168d())) {
                return new AbstractC2722y.b(interfaceC2861qM11177b);
            }
            throw new Exception("Manifest filters do not match manifest content for downloaded manifest");
        } catch (Exception e10) {
            c2766g.m10733f("Code signing verification failed for manifest", e10, EnumC2761b.UpdateCodeSigningError);
            throw new IOException("Code signing verification failed for manifest", e10);
        }
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ Object m10477m(C2705h c2705h, C2076a c2076a, File file, JSONObject jSONObject, C2079d c2079d, C2079d c2079d2, Function1 function1, Function2 function2, InterfaceC8486c interfaceC8486c, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            function1 = null;
        }
        if ((i10 & 64) != 0) {
            function2 = null;
        }
        return c2705h.m10494l(c2076a, file, jSONObject, c2079d, c2079d2, function1, function2, interfaceC8486c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final Unit m10478n(Function1 function1, double d10) {
        function1.invoke(Double.valueOf(d10));
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: p */
    private final Object m10479p(Request request, InterfaceC2700c interfaceC2700c, InterfaceC8486c interfaceC8486c) {
        ResponseBody responseBodyBody;
        C2017p c2017p = new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1);
        c2017p.m7819E();
        Call callNewCall = this.f9530f.newCall(request);
        c2017p.mo7792f(new h(callNewCall));
        try {
            Response responseExecute = callNewCall.execute();
            Response responseBuild = null;
            if (interfaceC2700c != null && (responseBodyBody = responseExecute.body()) != null) {
                responseBuild = responseExecute.newBuilder().body(new C2702e(responseBodyBody, interfaceC2700c)).build();
            }
            C8208m.a aVar = C8208m.f31136b;
            if (responseBuild != null) {
                responseExecute = responseBuild;
            }
            c2017p.resumeWith(C8208m.m35233b(responseExecute));
        } catch (Exception e10) {
            C8208m.a aVar2 = C8208m.f31136b;
            c2017p.resumeWith(C8208m.m35233b(AbstractC8209n.m35241a(e10)));
        }
        Object objM7829y = c2017p.m7829y();
        if (objM7829y == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM7829y;
    }

    /* JADX INFO: renamed from: q */
    static /* synthetic */ Object m10480q(C2705h c2705h, Request request, InterfaceC2700c interfaceC2700c, InterfaceC8486c interfaceC8486c, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC2700c = null;
        }
        return c2705h.m10479p(request, interfaceC2700c, interfaceC8486c);
    }

    /* JADX INFO: renamed from: s */
    private final File m10481s(C2076a c2076a, File file, Function2 function2) throws IOException {
        if (function2 == null) {
            throw new IOException("The launch asset lives in the app binary and cannot be extracted without an extractor");
        }
        File file2 = new File(file.getAbsolutePath() + ".base");
        try {
            File parentFile = file2.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            function2.invoke(c2076a, file2);
            return file2;
        } catch (Exception e10) {
            file2.delete();
            IOException iOException = e10 instanceof IOException ? (IOException) e10 : null;
            if (iOException != null) {
                throw iOException;
            }
            throw new IOException("Failed to extract the embedded launch asset", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: t */
    public final Object m10482t(C2076a c2076a, JSONObject jSONObject, InterfaceC2700c interfaceC2700c, File file, String str, InterfaceC8486c interfaceC8486c) throws IOException {
        j jVar;
        Request request;
        if (interfaceC8486c instanceof j) {
            jVar = (j) interfaceC8486c;
            int i10 = jVar.f9569f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f9569f = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(interfaceC8486c);
            }
        } else {
            jVar = new j(interfaceC8486c);
        }
        Object objM10479p = jVar.f9567d;
        Object objE = AbstractC8638b.m37196e();
        int i11 = jVar.f9569f;
        if (i11 == 0) {
            AbstractC8209n.m35242b(objM10479p);
            Request requestM10492j = m10492j(c2076a, jSONObject, this.f9527c, false);
            jVar.f9564a = file;
            jVar.f9565b = str;
            jVar.f9566c = requestM10492j;
            jVar.f9569f = 1;
            objM10479p = m10479p(requestM10492j, interfaceC2700c, jVar);
            if (objM10479p == objE) {
                return objE;
            }
            request = requestM10492j;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            request = (Request) jVar.f9566c;
            str = (String) jVar.f9565b;
            file = (File) jVar.f9564a;
            AbstractC8209n.m35242b(objM10479p);
        }
        Response response = (Response) objM10479p;
        try {
            ResponseBody responseBodyBody = response.body();
            if (responseBodyBody == null) {
                throw new IOException("Fallback asset download response from " + request.url() + " had no body");
            }
            try {
                if (!response.isSuccessful()) {
                    throw new IOException(responseBodyBody.string());
                }
                InputStream inputStreamByteStream = responseBodyBody.byteStream();
                try {
                    byte[] bArrM27274n = C6374g.f24218a.m27274n(inputStreamByteStream, file, str);
                    AbstractC9148c.m39313a(inputStreamByteStream, null);
                    AbstractC9148c.m39313a(responseBodyBody, null);
                    AbstractC9148c.m39313a(response, null);
                    return bArrM27274n;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC9148c.m39313a(inputStreamByteStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    AbstractC9148c.m39313a(responseBodyBody, th3);
                    throw th4;
                }
            }
            try {
                throw th;
            } catch (Throwable th5) {
                AbstractC9148c.m39313a(response, th);
                throw th5;
            }
        } catch (Throwable th6) {
            throw th6;
        }
    }

    /* JADX INFO: renamed from: u */
    private final Cache m10483u() {
        return new Cache(m10484v(), 52428800);
    }

    /* JADX INFO: renamed from: v */
    private final File m10484v() {
        return new File(this.f9525a, "okhttp");
    }

    /* JADX INFO: renamed from: w */
    private final boolean m10485w(File file, C2076a c2076a, C2079d c2079d) {
        UUID uuidM8044d;
        UUID uuidM8044d2;
        String strM8009c = c2076a.m8009c();
        if (strM8009c == null) {
            return true;
        }
        String string = null;
        try {
            C6374g c6374g = C6374g.f24218a;
            if (Intrinsics.m34617b(c6374g.m27273m(c6374g.m27271k(file)), strM8009c)) {
                return true;
            }
            C2766g c2766g = this.f9528d;
            String str = "Existing file for asset " + c2076a.m8016j() + " did not match expected hash (size " + file.length() + " bytes); re-downloading";
            EnumC2761b enumC2761b = EnumC2761b.AssetsFailedToLoad;
            if (c2079d != null && (uuidM8044d2 = c2079d.m8044d()) != null) {
                string = uuidM8044d2.toString();
            }
            c2766g.m10738p(str, enumC2761b, string, c2076a.m8016j());
            return false;
        } catch (Exception e10) {
            C2766g c2766g2 = this.f9528d;
            String str2 = "Failed to hash existing file for asset " + c2076a.m8016j() + "; re-downloading: " + e10.getMessage();
            EnumC2761b enumC2761b2 = EnumC2761b.AssetsFailedToLoad;
            if (c2079d != null && (uuidM8044d = c2079d.m8044d()) != null) {
                string = uuidM8044d.toString();
            }
            c2766g2.m10738p(str2, enumC2761b2, string, c2076a.m8016j());
            return false;
        }
    }

    /* JADX INFO: renamed from: x */
    private final AbstractC2722y.a m10486x(C2860p c2860p, String str) throws IOException {
        String strM11173a = c2860p.m11173a();
        try {
            C1739f c1739fM27150f = this.f9527c.m27150f();
            if (c1739fM27150f != null) {
                String strM11172a = c2860p.m11175c().m11172a();
                byte[] bytes = strM11173a.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                C1742i c1742iM6817h = c1739fM27150f.m6817h(strM11172a, bytes, str);
                if (c1742iM6817h.m6826b() == EnumC1743j.INVALID) {
                    throw new IOException("Incorrect signature");
                }
                if (c1742iM6817h.m6826b() != EnumC1743j.SKIPPED) {
                    AbstractC2720w abstractC2720wM10596a = AbstractC2720w.f9719b.m10596a(strM11173a);
                    C1740g c1740gM6825a = c1742iM6817h.m6825a();
                    if (c1740gM6825a != null) {
                        String strM6819a = c1740gM6825a.m6819a();
                        C2719v c2719vM10595a = abstractC2720wM10596a.m10595a();
                        if (!Intrinsics.m34617b(strM6819a, c2719vM10595a != null ? c2719vM10595a.m10593a() : null) || !Intrinsics.m34617b(c1740gM6825a.m6820b(), abstractC2720wM10596a.m10595a().m10594b())) {
                            throw new CertificateException("Code signing certificate project ID or scope key does not match project ID or scope key in response part");
                        }
                    }
                }
            }
            return new AbstractC2722y.a(AbstractC2720w.f9719b.m10596a(strM11173a));
        } catch (Exception e10) {
            this.f9528d.m10733f("Code signing verification failed for directive", e10, EnumC2761b.UpdateCodeSigningError);
            throw new IOException("Code signing verification failed for directive", e10);
        }
    }

    /* JADX INFO: renamed from: y */
    private final AbstractC2722y.b m10487y(C2860p c2860p, JSONObject jSONObject, String str) {
        return m10476i(c2860p.m11173a(), new JSONObject(c2860p.m11173a()), c2860p.m11174b(), c2860p.m11175c(), jSONObject, str, this.f9527c, this.f9528d);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: z */
    private final C2721x m10488z(Response response, ResponseBody responseBody, C2858n c2858n) throws IOException {
        Pair pair;
        String strMo36875l1;
        String strMo36875l2;
        Pair pair2;
        String strM27269i;
        JSONObject jSONObject;
        if (response.peekBody(1L).bytes().length != 0) {
            try {
                MultipartReader multipartReader = new MultipartReader(responseBody);
                pair = null;
                strMo36875l1 = null;
                strMo36875l2 = null;
                pair2 = null;
                while (true) {
                    try {
                        MultipartReader.Part partNextPart = multipartReader.nextPart();
                        if (partNextPart == null) {
                            Unit unit = Unit.f30640a;
                            AbstractC9148c.m39313a(multipartReader, null);
                        } else {
                            try {
                                Headers headers = partNextPart.getHeaders();
                                InterfaceC8551j body = partNextPart.getBody();
                                String str = headers.get("content-disposition");
                                if (str != null && (strM27269i = C6374g.f24218a.m27269i(str)) != null) {
                                    switch (strM27269i.hashCode()) {
                                        case -1809421292:
                                            if (strM27269i.equals("extensions")) {
                                                strMo36875l1 = body.mo36875l1();
                                            }
                                            break;
                                        case -1044926951:
                                            if (strM27269i.equals("certificate_chain")) {
                                                strMo36875l2 = body.mo36875l1();
                                            }
                                            break;
                                        case -962590641:
                                            if (strM27269i.equals("directive")) {
                                                pair2 = new Pair(body.mo36875l1(), headers);
                                            }
                                            break;
                                        case 130625071:
                                            if (strM27269i.equals("manifest")) {
                                                pair = new Pair(body.mo36875l1(), headers);
                                            }
                                            break;
                                    }
                                }
                                Unit unit2 = Unit.f30640a;
                                AbstractC9148c.m39313a(partNextPart, null);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    AbstractC9148c.m39313a(partNextPart, th);
                                    throw th2;
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            AbstractC9148c.m39313a(multipartReader, th3);
                            throw th4;
                        }
                    }
                    this.f9528d.m10733f("Error while reading multipart remote update response", e, EnumC2761b.UpdateFailedToLoad);
                    throw new IOException("Error while reading multipart remote update response", e);
                }
            } catch (Exception e10) {
                this.f9528d.m10733f("Error while reading multipart remote update response", e10, EnumC2761b.UpdateFailedToLoad);
                throw new IOException("Error while reading multipart remote update response", e10);
            }
        }
        pair = null;
        strMo36875l1 = null;
        strMo36875l2 = null;
        pair2 = null;
        if (strMo36875l1 != null) {
            try {
                jSONObject = new JSONObject(strMo36875l1);
            } catch (Exception e11) {
                this.f9528d.m10733f("Failed to parse multipart remote update extensions part", e11, EnumC2761b.UpdateFailedToLoad);
                throw new IOException("Failed to parse multipart remote update extensions part", e11);
            }
        } else {
            jSONObject = null;
        }
        if (this.f9527c.m27153i() && pair == null) {
            IOException iOException = new IOException("Multipart response missing manifest part. Manifest is required in version 0 of the expo-updates protocol. This may be due to the response being for a different protocol version.");
            this.f9528d.m10733f("Invalid update response", iOException, EnumC2761b.UpdateFailedToLoad);
            throw new IOException("Invalid update response", iOException);
        }
        C2860p c2860p = pair != null ? new C2860p(c2858n, new C2859o(((Headers) pair.m34240d()).get("expo-signature")), (String) pair.m34239c()) : null;
        C2860p c2860p2 = (this.f9527c.m27153i() || pair2 == null) ? null : new C2860p(c2858n, new C2859o(((Headers) pair2.m34240d()).get("expo-signature")), (String) pair2.m34239c());
        return new C2721x(c2858n, c2860p != null ? m10487y(c2860p, jSONObject, strMo36875l2) : null, c2860p2 != null ? m10486x(c2860p2, strMo36875l2) : null);
    }

    /* JADX INFO: renamed from: B */
    public final C2721x m10489B(Response response) throws IOException {
        Intrinsics.checkNotNullParameter(response, "response");
        Headers headers = response.headers();
        C2858n c2858n = new C2858n(headers.get("expo-protocol-version"), headers.get("expo-server-defined-headers"), headers.get("expo-manifest-filters"));
        ResponseBody responseBodyBody = response.body();
        if (response.code() == 204 || responseBodyBody == null) {
            if (c2858n.m11169e() != null && c2858n.m11169e().intValue() > 0) {
                return new C2721x(c2858n, null, null);
            }
            IOException iOException = new IOException("Empty body");
            this.f9528d.m10733f("Invalid update response", iOException, EnumC2761b.UpdateFailedToLoad);
            throw new IOException("Invalid update response", iOException);
        }
        MediaType mediaType = responseBodyBody.get$contentType();
        if (Intrinsics.m34617b(mediaType != null ? mediaType.type() : null, "multipart")) {
            return m10488z(response, responseBodyBody, c2858n);
        }
        C2859o c2859o = new C2859o(headers.get("expo-signature"));
        ResponseBody responseBodyBody2 = response.body();
        Intrinsics.m34619d(responseBodyBody2);
        return new C2721x(c2858n, m10487y(new C2860p(c2858n, c2859o, responseBodyBody2.string()), null, null), null);
    }

    /* JADX INFO: renamed from: C */
    public final d m10490C(C2076a asset, ResponseBody responseBody, File destination, File updatesDirectory, C2079d launchedUpdate, Function2 function2) throws Exception {
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(responseBody, "responseBody");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(updatesDirectory, "updatesDirectory");
        Intrinsics.checkNotNullParameter(launchedUpdate, "launchedUpdate");
        try {
            return m10467D(asset, destination, updatesDirectory, launchedUpdate, function2);
        } catch (Exception e10) {
            responseBody.close();
            if (e10 instanceof IOException) {
                throw e10;
            }
            throw new IOException("Failed to prepare asset for diff", e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public final byte[] m10491f(File baseFile, ResponseBody diffBody, File destination, String str, C2076a asset, String str2) {
        Intrinsics.checkNotNullParameter(baseFile, "baseFile");
        Intrinsics.checkNotNullParameter(diffBody, "diffBody");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(asset, "asset");
        File file = new File(destination.getAbsolutePath() + ".patch");
        File file2 = new File(destination.getAbsolutePath() + ".patched");
        try {
            try {
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                File parentFile2 = file2.getParentFile();
                if (parentFile2 != null) {
                    parentFile2.mkdirs();
                }
                InputStream inputStreamByteStream = diffBody.byteStream();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        AbstractC9147b.m39311b(inputStreamByteStream, fileOutputStream, 0, 2, null);
                        AbstractC9148c.m39313a(fileOutputStream, null);
                        AbstractC9148c.m39313a(inputStreamByteStream, null);
                        InterfaceC9350n interfaceC9350n = this.f9531g;
                        String absolutePath = baseFile.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        String absolutePath2 = file2.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                        String absolutePath3 = file.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
                        int iIntValue = ((Number) interfaceC9350n.mo741k(absolutePath, absolutePath2, absolutePath3)).intValue();
                        if (iIntValue != 0) {
                            throw new IOException("BSPatch exited with code " + iIntValue + " while applying patch");
                        }
                        FileInputStream fileInputStream = new FileInputStream(file2);
                        try {
                            byte[] bArrM27274n = C6374g.f24218a.m27274n(fileInputStream, destination, str);
                            this.f9528d.m10736j("Applied diff for asset " + asset.m8016j(), EnumC2761b.None, str2, asset.m8016j());
                            AbstractC9148c.m39313a(fileInputStream, null);
                            if (file.exists()) {
                                file.delete();
                            }
                            if (file2.exists()) {
                                file2.delete();
                            }
                            return bArrM27274n;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                AbstractC9148c.m39313a(fileInputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            AbstractC9148c.m39313a(fileOutputStream, th3);
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        AbstractC9148c.m39313a(inputStreamByteStream, th5);
                        throw th6;
                    }
                }
            } catch (Exception e10) {
                IOException iOException = e10 instanceof IOException ? (IOException) e10 : null;
                if (iOException == null) {
                    iOException = new IOException("Failed to apply patch", e10);
                }
                this.f9528d.m10733f("Failed to apply patch for asset " + asset.m8016j(), iOException, EnumC2761b.AssetsFailedToLoad);
                throw iOException;
            }
        } catch (Throwable th7) {
            if (file.exists()) {
                file.delete();
            }
            if (file2.exists()) {
                file2.delete();
            }
            throw th7;
        }
    }

    /* JADX INFO: renamed from: j */
    public final Request m10492j(C2076a assetEntity, JSONObject extraHeaders, C6360d configuration, boolean z10) {
        Intrinsics.checkNotNullParameter(assetEntity, "assetEntity");
        Intrinsics.checkNotNullParameter(extraHeaders, "extraHeaders");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Request.Builder builder = new Request.Builder();
        Uri uriM8025s = assetEntity.m8025s();
        Intrinsics.m34619d(uriM8025s);
        String string = uriM8025s.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Request.Builder builderHeader = m10473e(m10473e(builder.url(string), assetEntity.m8010d()), extraHeaders).header("Expo-Platform", "android").header("Expo-Protocol-Version", "1").header("Expo-API-Version", "1").header("Expo-Updates-Environment", "BARE").header("EAS-Client-ID", this.f9526b);
        boolean z11 = z10 && assetEntity.m8026t() && configuration.m27152h();
        extraHeaders.optString("Expo-Current-Update-ID", "");
        extraHeaders.optString("Expo-Requested-Update-ID", "");
        builderHeader.header("Accept", "*/*");
        if (z11) {
            builderHeader.header("A-IM", "bsdiff");
        } else {
            builderHeader.removeHeader("A-IM");
        }
        String strM27162r = configuration.m27162r();
        if (strM27162r != null && strM27162r.length() != 0) {
            builderHeader.header("Expo-Runtime-Version", strM27162r);
        }
        for (Map.Entry entry : configuration.m27160p().entrySet()) {
            builderHeader.header((String) entry.getKey(), (String) entry.getValue());
        }
        return builderHeader.build();
    }

    /* JADX INFO: renamed from: k */
    public final Request m10493k(JSONObject jSONObject, C6360d configuration, C2766g logger) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Request.Builder builder = new Request.Builder();
        String string = configuration.m27164t().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Request.Builder builderHeader = m10473e(builder.url(string), jSONObject).header("Accept", "multipart/mixed,application/expo+json,application/json").header("Expo-Platform", "android").header("Expo-Protocol-Version", "1").header("Expo-API-Version", "1").header("Expo-Updates-Environment", "BARE").header("Expo-JSON-Error", "true").header("EAS-Client-ID", this.f9526b);
        String strM27162r = configuration.m27162r();
        if (strM27162r != null && strM27162r.length() != 0) {
            builderHeader.header("Expo-Runtime-Version", strM27162r);
        }
        String strM9790a = C2519c.f8949h.m9790a(this.f9525a, logger);
        if (strM9790a != null) {
            String strSubstring = strM9790a.substring(0, Math.min(UserVerificationMethods.USER_VERIFY_ALL, strM9790a.length()));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            builderHeader.header("Expo-Fatal-Error", strSubstring);
        }
        for (Map.Entry entry : configuration.m27160p().entrySet()) {
            builderHeader.header((String) entry.getKey(), (String) entry.getValue());
        }
        C1739f c1739fM27150f = configuration.m27150f();
        if (c1739fM27150f != null) {
            builderHeader.header("expo-expect-signature", c1739fM27150f.m6816d());
        }
        return builderHeader.build();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX INFO: renamed from: l */
    public final Object m10494l(C2076a c2076a, File file, JSONObject jSONObject, C2079d c2079d, C2079d c2079d2, final Function1 function1, Function2 function2, InterfaceC8486c interfaceC8486c) throws IOException {
        f fVar;
        Object obj;
        String str;
        C2076a c2076a2 = c2076a;
        if (interfaceC8486c instanceof f) {
            fVar = (f) interfaceC8486c;
            int i10 = fVar.f9545e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f9545e = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(interfaceC8486c);
            }
        } else {
            fVar = new f(interfaceC8486c);
        }
        f fVar2 = fVar;
        Object obj2 = fVar2.f9543c;
        Object objE = AbstractC8638b.m37196e();
        int i11 = fVar2.f9545e;
        try {
            if (i11 == 0) {
                AbstractC8209n.m35242b(obj2);
                if (c2076a2.m8025s() == null) {
                    String str2 = "Failed to download asset " + c2076a.m8016j();
                    Exception exc = new Exception("Asset missing URL");
                    this.f9528d.m10733f(str2, exc, EnumC2761b.AssetsFailedToLoad);
                    throw new IOException(str2, exc);
                }
                C6374g c6374g = C6374g.f24218a;
                String strM27264c = c6374g.m27264c(c2076a2);
                if (!c6374g.m27267g(strM27264c)) {
                    String str3 = "Failed to download asset " + c2076a.m8016j();
                    IOException iOException = new IOException("Asset filename \"" + strM27264c + "\" would resolve outside the updates directory");
                    this.f9528d.m10733f(str3, iOException, EnumC2761b.AssetsFailedToLoad);
                    throw new IOException(str3, iOException);
                }
                File file2 = new File(file, strM27264c);
                if (file2.exists()) {
                    if (m10485w(file2, c2076a2, c2079d2)) {
                        c2076a2.m8001F(strM27264c);
                        return new a(c2076a2, false);
                    }
                    file2.delete();
                }
                boolean z10 = (!c2076a2.m8026t() || c2079d == null || c2079d2 == null || Intrinsics.m34617b(c2079d.m8044d(), c2079d2.m8044d())) ? false : true;
                try {
                    Request requestM10492j = m10492j(c2076a2, jSONObject, this.f9527c, z10);
                    String strM8009c = c2076a2.m8009c();
                    InterfaceC2700c c2706i = function1 != null ? new C2706i(new Function1() { // from class: V7.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return C2705h.m10478n(function1, ((Double) obj3).doubleValue());
                        }
                    }) : null;
                    fVar2.f9541a = c2076a2;
                    fVar2.f9542b = strM27264c;
                    fVar2.f9545e = 1;
                    Object objM10495o = m10495o(c2076a2, jSONObject, requestM10492j, strM8009c, file2, file, c2706i, z10, c2079d, c2079d2, function2, fVar2);
                    if (objM10495o == objE) {
                        return objE;
                    }
                    c2076a2 = c2076a;
                    obj = objM10495o;
                    str = strM27264c;
                } catch (Exception e10) {
                    e = e10;
                    c2076a2 = c2076a;
                    String str4 = "Failed to download asset " + c2076a2.m8016j();
                    this.f9528d.m10733f(str4, e, EnumC2761b.AssetsFailedToLoad);
                    throw new IOException(str4, e);
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str5 = (String) fVar2.f9542b;
                c2076a2 = (C2076a) fVar2.f9541a;
                AbstractC8209n.m35242b(obj2);
                obj = obj2;
                str = str5;
            }
            c2076a2.m8027u(new Date());
            c2076a2.m8001F(str);
            c2076a2.m8031y(((c) obj).m10501a());
            return new a(c2076a2, true);
        } catch (Exception e11) {
            e = e11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:138:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:145:0x030a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r1v0, types: [V7.h] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3, types: [V7.h] */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v6, types: [V7.h] */
    /* JADX WARN: Type inference failed for: r20v7 */
    /* JADX WARN: Type inference failed for: r20v8 */
    /* JADX WARN: Type inference failed for: r26v2, types: [o8.c] */
    /* JADX WARN: Type inference failed for: r26v3, types: [o8.c] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, okhttp3.Request] */
    /* JADX WARN: Type inference failed for: r2v1, types: [okhttp3.Request] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v14, types: [V7.h$g, o8.c] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2, types: [V7.h$g, o8.c] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22, types: [V7.h] */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v4, types: [V7.h] */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object, okhttp3.Request] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v17, types: [okhttp3.Request] */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX INFO: renamed from: o */
    public final Object m10495o(C2076a c2076a, JSONObject jSONObject, Request request, String str, File file, File file2, InterfaceC2700c interfaceC2700c, boolean z10, C2079d c2079d, C2079d c2079d2, Function2 function2, InterfaceC8486c interfaceC8486c) throws IOException {
        ?? gVar;
        ?? r10;
        ?? r11;
        Throwable th;
        ?? r15;
        ?? r12;
        Object obj;
        ?? r13;
        ?? r14;
        Throwable th2;
        C2076a c2076a2;
        JSONObject jSONObject2;
        File file3;
        C2079d c2079d3;
        C2079d c2079d4;
        Object objM10479p;
        InterfaceC2700c interfaceC2700c2;
        boolean z11;
        File file4;
        String str2;
        Function2 function3;
        Closeable closeable;
        ?? r16;
        File file5;
        byte[] bArrM27274n;
        Closeable closeable2;
        ?? r17;
        Closeable closeable3;
        File file6;
        Throwable th3;
        ?? r18;
        Closeable closeable4;
        Closeable closeable5;
        ?? r19;
        File file7;
        Object objM35233b;
        Closeable closeable6;
        ?? r20;
        ?? r110;
        Closeable closeable7;
        Closeable closeable8;
        ?? r21;
        Response response;
        ?? r22;
        C2076a c2076a3;
        JSONObject jSONObject3;
        boolean z12;
        File file8;
        C2076a c2076a4;
        C2705h c2705h;
        UUID uuidM8044d;
        String strString;
        ?? r23 = this;
        ?? r24 = request;
        if (interfaceC8486c instanceof g) {
            g gVar2 = (g) interfaceC8486c;
            int i10 = gVar2.f9559t;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar2.f9559t = i10 - Integer.MIN_VALUE;
                gVar = gVar2;
            } else {
                gVar = new g(interfaceC8486c);
            }
        } else {
            gVar = new g(interfaceC8486c);
        }
        Object objM10482t = gVar.f9557r;
        Object objE = AbstractC8638b.m37196e();
        int i11 = gVar.f9559t;
        ?? r25 = 4;
        r25 = 4;
        r25 = 4;
        try {
            try {
                try {
                    try {
                        if (i11 == 0) {
                            AbstractC8209n.m35242b(objM10482t);
                            c2076a2 = c2076a;
                            try {
                                gVar.f9546a = c2076a2;
                                jSONObject2 = jSONObject;
                                gVar.f9547b = jSONObject2;
                                gVar.f9548c = r24;
                                gVar.f9549d = str;
                                file3 = file;
                                gVar.f9550e = file3;
                                gVar.f9551f = file2;
                                gVar.f9552i = interfaceC2700c;
                                c2079d3 = c2079d;
                                gVar.f9553n = c2079d3;
                                c2079d4 = c2079d2;
                                gVar.f9554o = c2079d4;
                                gVar.f9555p = function2;
                                gVar.f9556q = z10;
                                gVar.f9559t = 1;
                                objM10479p = r23.m10479p(r24, interfaceC2700c, gVar);
                                if (objM10479p != objE) {
                                    interfaceC2700c2 = interfaceC2700c;
                                    z11 = z10;
                                    file4 = file2;
                                    str2 = str;
                                    r25 = r24;
                                    function3 = function2;
                                }
                                return objE;
                            } catch (IOException e10) {
                                e = e10;
                                r10 = r23;
                                r11 = r24;
                                String str3 = "Failed to download asset from URL " + r11.url();
                                r10.f9528d.m10733f(str3, e, EnumC2761b.AssetsFailedToLoad);
                                throw new IOException(str3, e);
                            }
                        }
                        if (i11 != 1) {
                            try {
                                if (i11 == 2) {
                                    Closeable closeable9 = (Closeable) gVar.f9549d;
                                    Closeable closeable10 = (Closeable) gVar.f9548c;
                                    file5 = (File) gVar.f9547b;
                                    AbstractC8209n.m35242b(objM10482t);
                                    r16 = closeable9;
                                    closeable = closeable10;
                                    file3 = file5;
                                    bArrM27274n = (byte[]) objM10482t;
                                    r20 = r16;
                                    closeable6 = closeable;
                                    r110 = r20;
                                    closeable7 = closeable6;
                                    th3 = null;
                                    r18 = r110;
                                    closeable4 = closeable7;
                                    AbstractC9148c.m39313a(r18, th3);
                                    AbstractC9148c.m39313a(closeable4, th3);
                                    return new c(file3, bArrM27274n);
                                }
                                if (i11 != 3) {
                                    if (i11 != 4) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    Closeable closeable11 = (Closeable) gVar.f9549d;
                                    Closeable closeable12 = (Closeable) gVar.f9548c;
                                    file7 = (File) gVar.f9547b;
                                    AbstractC8209n.m35242b(objM10482t);
                                    r19 = closeable11;
                                    closeable5 = closeable12;
                                    file3 = file7;
                                    objM35233b = (byte[]) objM10482t;
                                    r21 = r19;
                                    closeable8 = closeable5;
                                    bArrM27274n = (byte[]) objM35233b;
                                    r20 = r21;
                                    closeable6 = closeable8;
                                    r110 = r20;
                                    closeable7 = closeable6;
                                    th3 = null;
                                    r18 = r110;
                                    closeable4 = closeable7;
                                    AbstractC9148c.m39313a(r18, th3);
                                    AbstractC9148c.m39313a(closeable4, th3);
                                    return new c(file3, bArrM27274n);
                                }
                                Closeable closeable13 = (Closeable) gVar.f9549d;
                                Closeable closeable14 = (Closeable) gVar.f9548c;
                                file6 = (File) gVar.f9547b;
                                Request request2 = (Request) gVar.f9546a;
                                AbstractC8209n.m35242b(objM10482t);
                                closeable3 = closeable13;
                                r17 = request2;
                                closeable2 = closeable14;
                                try {
                                    byte[] bArr = (byte[]) objM10482t;
                                    th3 = null;
                                    file3 = file6;
                                    bArrM27274n = bArr;
                                    r18 = closeable3;
                                    closeable4 = closeable2;
                                    AbstractC9148c.m39313a(r18, th3);
                                    AbstractC9148c.m39313a(closeable4, th3);
                                    return new c(file3, bArrM27274n);
                                } catch (Throwable th4) {
                                    th2 = th4;
                                    r12 = r17;
                                    r13 = this;
                                    r14 = closeable3;
                                    obj = closeable2;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                r25 = gVar;
                                gVar = r23;
                                th2 = th;
                                r14 = r24;
                                r13 = gVar;
                                obj = objE;
                                r12 = r25;
                            }
                        } else {
                            z11 = gVar.f9556q;
                            function3 = (Function2) gVar.f9555p;
                            C2079d c2079d5 = (C2079d) gVar.f9554o;
                            C2079d c2079d6 = (C2079d) gVar.f9553n;
                            interfaceC2700c2 = (InterfaceC2700c) gVar.f9552i;
                            file4 = (File) gVar.f9551f;
                            File file9 = (File) gVar.f9550e;
                            str2 = (String) gVar.f9549d;
                            r25 = (Request) gVar.f9548c;
                            JSONObject jSONObject4 = (JSONObject) gVar.f9547b;
                            C2076a c2076a5 = (C2076a) gVar.f9546a;
                            try {
                                AbstractC8209n.m35242b(objM10482t);
                                objM10479p = objM10482t;
                                c2076a2 = c2076a5;
                                c2079d3 = c2079d6;
                                c2079d4 = c2079d5;
                                jSONObject2 = jSONObject4;
                                file3 = file9;
                                r25 = r25;
                            } catch (IOException e11) {
                                e = e11;
                                gVar = r23;
                                r11 = r25;
                                r10 = gVar;
                                String str4 = "Failed to download asset from URL " + r11.url();
                                r10.f9528d.m10733f(str4, e, EnumC2761b.AssetsFailedToLoad);
                                throw new IOException(str4, e);
                            }
                        }
                        if (!response.isSuccessful()) {
                            ResponseBody responseBodyBody = response.body();
                            if (responseBodyBody == null || (strString = responseBodyBody.string()) == null) {
                                strString = "Unknown error";
                            }
                            IOException iOException = new IOException(strString);
                            r23.f9528d.m10733f("Asset download request not successful", iOException, EnumC2761b.AssetsFailedToLoad);
                            throw new IOException("Asset download request not successful", iOException);
                        }
                        ResponseBody responseBodyBody2 = response.body();
                        if (responseBodyBody2 == null) {
                            throw new IOException("Asset download response from " + r25.url() + " had no body");
                        }
                        ?? r26 = z11;
                        try {
                            e eVarM10466A = r23.m10466A(response);
                            try {
                                if (eVarM10466A != null) {
                                    String string = (c2079d4 == null || (uuidM8044d = c2079d4.m8044d()) == null) ? null : uuidM8044d.toString();
                                    try {
                                        if (c2079d3 == null || c2079d4 == null) {
                                            c2076a3 = c2076a2;
                                            jSONObject3 = jSONObject2;
                                        } else {
                                            c2076a3 = c2076a2;
                                            jSONObject3 = jSONObject2;
                                            if (!Intrinsics.m34617b(c2079d3.m8044d(), c2079d4.m8044d())) {
                                                z12 = true;
                                            }
                                            if (r26 != 0 || !c2076a3.m8026t() || !z12) {
                                                C2076a c2076a6 = c2076a3;
                                                JSONObject jSONObject5 = jSONObject3;
                                                ?? r27 = gVar;
                                                r22 = r23;
                                                r23 = responseBodyBody2;
                                                try {
                                                    r22.f9528d.m10738p("Received patch response even though patch application is disabled; retrying with full asset download", EnumC2761b.AssetsFailedToLoad, string, c2076a6.m8016j());
                                                    r27.f9546a = r25;
                                                    r27.f9547b = file3;
                                                    r27.f9548c = response;
                                                    r27.f9549d = r23;
                                                    r27.f9550e = null;
                                                    r27.f9551f = null;
                                                    r27.f9552i = null;
                                                    r27.f9553n = null;
                                                    r27.f9554o = null;
                                                    r27.f9555p = null;
                                                    r27.f9559t = 2;
                                                    ?? r28 = r22;
                                                    file8 = file3;
                                                    objM10482t = r28.m10482t(c2076a6, jSONObject5, interfaceC2700c2, file8, str2, r27);
                                                    r23 = r23;
                                                    r26 = r28;
                                                    if (objM10482t != objE) {
                                                        r16 = r23;
                                                        file5 = file8;
                                                        closeable = response;
                                                        file3 = file5;
                                                        bArrM27274n = (byte[]) objM10482t;
                                                        r20 = r16;
                                                        closeable6 = closeable;
                                                        r110 = r20;
                                                        closeable7 = closeable6;
                                                    }
                                                    return objE;
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    r24 = r23;
                                                    gVar = r22;
                                                    objE = response;
                                                    th2 = th;
                                                    r14 = r24;
                                                    r13 = gVar;
                                                    obj = objE;
                                                    r12 = r25;
                                                    throw th2;
                                                }
                                            }
                                            if (r23.m10468E(eVarM10466A, c2079d3)) {
                                                C2076a c2076a7 = c2076a3;
                                                JSONObject jSONObject6 = jSONObject3;
                                                try {
                                                    C8208m.a aVar = C8208m.f31136b;
                                                    File file10 = file3;
                                                    String str5 = str2;
                                                    try {
                                                        byte[] bArrM10475h = m10475h(c2076a3, responseBodyBody2, file10, file4, c2079d3, c2079d4, str5, function3);
                                                        c2705h = this;
                                                        c2076a4 = c2076a3;
                                                        r23 = responseBodyBody2;
                                                        file3 = file10;
                                                        str2 = str5;
                                                        try {
                                                            objM35233b = C8208m.m35233b(bArrM10475h);
                                                            r23 = r23;
                                                            c2705h = c2705h;
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            try {
                                                                C8208m.a aVar2 = C8208m.f31136b;
                                                                objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                                                                r23 = r23;
                                                                c2705h = c2705h;
                                                            } catch (Throwable th8) {
                                                                th = th8;
                                                                r22 = c2705h;
                                                                r24 = r23;
                                                                gVar = r22;
                                                                objE = response;
                                                                th2 = th;
                                                                r14 = r24;
                                                                r13 = gVar;
                                                                obj = objE;
                                                                r12 = r25;
                                                                throw th2;
                                                            }
                                                        }
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                        c2705h = this;
                                                        c2076a4 = c2076a3;
                                                        r23 = responseBodyBody2;
                                                        file3 = file10;
                                                        str2 = str5;
                                                    }
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                    c2076a4 = c2076a7;
                                                    r23 = responseBodyBody2;
                                                    c2705h = this;
                                                }
                                                if (C8208m.m35235d(objM35233b) == null) {
                                                    r21 = r23;
                                                    closeable8 = response;
                                                } else {
                                                    c2705h.f9528d.m10738p("Patch application failed for asset " + c2076a4.m8016j() + "; retrying with full asset download", EnumC2761b.AssetsFailedToLoad, string, c2076a4.m8016j());
                                                    gVar.f9546a = r25;
                                                    gVar.f9547b = file3;
                                                    gVar.f9548c = response;
                                                    gVar.f9549d = r23;
                                                    gVar.f9550e = null;
                                                    gVar.f9551f = null;
                                                    gVar.f9552i = null;
                                                    gVar.f9553n = null;
                                                    gVar.f9554o = null;
                                                    gVar.f9555p = null;
                                                    gVar.f9559t = 4;
                                                    ?? r29 = c2705h;
                                                    File file11 = file3;
                                                    objM10482t = r29.m10482t(c2076a4, jSONObject6, interfaceC2700c2, file11, str2, gVar);
                                                    r23 = r23;
                                                    r26 = r29;
                                                    if (objM10482t != objE) {
                                                        r19 = r23;
                                                        file7 = file11;
                                                        closeable5 = response;
                                                        file3 = file7;
                                                        objM35233b = (byte[]) objM10482t;
                                                        r21 = r19;
                                                        closeable8 = closeable5;
                                                    }
                                                }
                                                bArrM27274n = (byte[]) objM35233b;
                                                r20 = r21;
                                                closeable6 = closeable8;
                                                r110 = r20;
                                                closeable7 = closeable6;
                                            } else {
                                                try {
                                                    r23.f9528d.m10738p("Patch response missing required headers or had mismatched identifiers; retrying with full asset download", EnumC2761b.AssetsFailedToLoad, string, c2076a3.m8016j());
                                                    gVar.f9546a = r25;
                                                    gVar.f9547b = file3;
                                                    gVar.f9548c = response;
                                                    gVar.f9549d = responseBodyBody2;
                                                    gVar.f9550e = null;
                                                    gVar.f9551f = null;
                                                    gVar.f9552i = null;
                                                    gVar.f9553n = null;
                                                    gVar.f9554o = null;
                                                    gVar.f9555p = null;
                                                    gVar.f9559t = 3;
                                                    File file12 = file3;
                                                    objM10482t = r23.m10482t(c2076a3, jSONObject3, interfaceC2700c2, file12, str2, gVar);
                                                    if (objM10482t != objE) {
                                                        r17 = r25;
                                                        file6 = file12;
                                                        closeable3 = responseBodyBody2;
                                                        closeable2 = response;
                                                        byte[] bArr2 = (byte[]) objM10482t;
                                                        th3 = null;
                                                        file3 = file6;
                                                        bArrM27274n = bArr2;
                                                        r18 = closeable3;
                                                        closeable4 = closeable2;
                                                        AbstractC9148c.m39313a(r18, th3);
                                                        AbstractC9148c.m39313a(closeable4, th3);
                                                        return new c(file3, bArrM27274n);
                                                    }
                                                } catch (Throwable th11) {
                                                    r13 = this;
                                                    th2 = th11;
                                                    r14 = responseBodyBody2;
                                                    obj = response;
                                                    r12 = r25;
                                                }
                                            }
                                            return objE;
                                            th2 = th;
                                            r14 = r24;
                                            r13 = gVar;
                                            obj = objE;
                                            r12 = r25;
                                            try {
                                                throw th2;
                                            } catch (Throwable th12) {
                                                try {
                                                    AbstractC9148c.m39313a(r14, th2);
                                                    throw th12;
                                                } catch (Throwable th13) {
                                                    th = th13;
                                                    r15 = obj;
                                                    gVar = r13;
                                                    r25 = r12;
                                                }
                                            }
                                        }
                                        if (r26 != 0) {
                                            C2076a c2076a8 = c2076a3;
                                            JSONObject jSONObject7 = jSONObject3;
                                            ?? r210 = gVar;
                                            r22 = r23;
                                            r23 = responseBodyBody2;
                                            r22.f9528d.m10738p("Received patch response even though patch application is disabled; retrying with full asset download", EnumC2761b.AssetsFailedToLoad, string, c2076a8.m8016j());
                                            r210.f9546a = r25;
                                            r210.f9547b = file3;
                                            r210.f9548c = response;
                                            r210.f9549d = r23;
                                            r210.f9550e = null;
                                            r210.f9551f = null;
                                            r210.f9552i = null;
                                            r210.f9553n = null;
                                            r210.f9554o = null;
                                            r210.f9555p = null;
                                            r210.f9559t = 2;
                                            ?? r211 = r22;
                                            file8 = file3;
                                            objM10482t = r211.m10482t(c2076a8, jSONObject7, interfaceC2700c2, file8, str2, r210);
                                            r23 = r23;
                                            r26 = r211;
                                            if (objM10482t != objE) {
                                                r16 = r23;
                                                file5 = file8;
                                                closeable = response;
                                                file3 = file5;
                                                bArrM27274n = (byte[]) objM10482t;
                                                r20 = r16;
                                                closeable6 = closeable;
                                                r110 = r20;
                                                closeable7 = closeable6;
                                            }
                                            return objE;
                                        }
                                        C2076a c2076a9 = c2076a3;
                                        JSONObject jSONObject8 = jSONObject3;
                                        ?? r212 = gVar;
                                        r22 = r23;
                                        r23 = responseBodyBody2;
                                        r22.f9528d.m10738p("Received patch response even though patch application is disabled; retrying with full asset download", EnumC2761b.AssetsFailedToLoad, string, c2076a9.m8016j());
                                        r212.f9546a = r25;
                                        r212.f9547b = file3;
                                        r212.f9548c = response;
                                        r212.f9549d = r23;
                                        r212.f9550e = null;
                                        r212.f9551f = null;
                                        r212.f9552i = null;
                                        r212.f9553n = null;
                                        r212.f9554o = null;
                                        r212.f9555p = null;
                                        r212.f9559t = 2;
                                        ?? r213 = r22;
                                        file8 = file3;
                                        objM10482t = r213.m10482t(c2076a9, jSONObject8, interfaceC2700c2, file8, str2, r212);
                                        r23 = r23;
                                        r26 = r213;
                                        if (objM10482t != objE) {
                                            r16 = r23;
                                            file5 = file8;
                                            closeable = response;
                                            file3 = file5;
                                            bArrM27274n = (byte[]) objM10482t;
                                            r20 = r16;
                                            closeable6 = closeable;
                                            r110 = r20;
                                            closeable7 = closeable6;
                                        }
                                        return objE;
                                    } catch (Throwable th14) {
                                        th = th14;
                                        r22 = r26;
                                    }
                                    z12 = false;
                                    try {
                                        throw th;
                                    } catch (Throwable th15) {
                                        AbstractC9148c.m39313a(r15, th);
                                        throw th15;
                                    }
                                }
                                InputStream inputStreamByteStream = responseBodyBody2.byteStream();
                                try {
                                    bArrM27274n = C6374g.f24218a.m27274n(inputStreamByteStream, file3, str2);
                                    AbstractC9148c.m39313a(inputStreamByteStream, null);
                                    r110 = responseBodyBody2;
                                    closeable7 = response;
                                } catch (Throwable th16) {
                                    try {
                                        throw th16;
                                    } catch (Throwable th17) {
                                        AbstractC9148c.m39313a(inputStreamByteStream, th16);
                                        throw th17;
                                    }
                                }
                                th3 = null;
                                r18 = r110;
                                closeable4 = closeable7;
                                AbstractC9148c.m39313a(r18, th3);
                                AbstractC9148c.m39313a(closeable4, th3);
                                return new c(file3, bArrM27274n);
                            } catch (Throwable th18) {
                                th = th18;
                                gVar = r23;
                                r24 = responseBodyBody2;
                                objE = response;
                                th2 = th;
                                r14 = r24;
                                r13 = gVar;
                                obj = objE;
                                r12 = r25;
                                throw th2;
                            }
                        } catch (Throwable th19) {
                            th = th19;
                            r22 = r23;
                            r23 = responseBodyBody2;
                        }
                    } catch (Throwable th20) {
                        th = th20;
                        gVar = r23;
                        th = th;
                        gVar = gVar;
                        r25 = r25;
                        r15 = response;
                        throw th;
                    }
                    response = (Response) objM10479p;
                } catch (Throwable th21) {
                    th = th21;
                }
            } catch (Throwable th22) {
                th = th22;
            }
        } catch (IOException e12) {
            e = e12;
            r11 = r25;
            r10 = gVar;
            String str6 = "Failed to download asset from URL " + r11.url();
            r10.f9528d.m10733f(str6, e, EnumC2761b.AssetsFailedToLoad);
            throw new IOException(str6, e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0059 A[Catch: Exception -> 0x006a, TryCatch #1 {Exception -> 0x006a, blocks: (B:24:0x0051, B:26:0x0059, B:28:0x0063, B:34:0x006f, B:35:0x007e, B:36:0x007f, B:21:0x004a), top: B:44:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:33:0x006d  */
    /* JADX WARN: Code duplicated, block: B:36:0x007f A[Catch: Exception -> 0x006a, TRY_LEAVE, TryCatch #1 {Exception -> 0x006a, blocks: (B:24:0x0051, B:26:0x0059, B:28:0x0063, B:34:0x006f, B:35:0x007e, B:36:0x007f, B:21:0x004a), top: B:44:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: r */
    public final Object m10496r(JSONObject jSONObject, InterfaceC8486c interfaceC8486c) throws IOException {
        i iVar;
        C2705h c2705h;
        Exception exc;
        Response response;
        ResponseBody responseBodyBody;
        String strString;
        if (interfaceC8486c instanceof i) {
            iVar = (i) interfaceC8486c;
            int i10 = iVar.f9563c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f9563c = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(interfaceC8486c);
            }
        } else {
            iVar = new i(interfaceC8486c);
        }
        i iVar2 = iVar;
        Object objM10480q = iVar2.f9561a;
        Object objE = AbstractC8638b.m37196e();
        int i11 = iVar2.f9563c;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                AbstractC8209n.m35242b(objM10480q);
                c2705h = this;
                response = (Response) objM10480q;
                if (!response.isSuccessful()) {
                    return c2705h.m10489B(response);
                }
                responseBodyBody = response.body();
                if (responseBodyBody != null || (strString = responseBodyBody.string()) == null) {
                    strString = "Unknown error";
                }
                IOException iOException = new IOException(strString);
                c2705h.f9528d.m10733f("Remote update request not successful", iOException, EnumC2761b.UpdateFailedToLoad);
                throw new IOException("Remote update request not successful", iOException);
            } catch (Exception e10) {
                exc = e10;
                c2705h = this;
                c2705h.f9528d.m10733f("Failed to download remote update", exc, EnumC2761b.UpdateFailedToLoad);
                throw new IOException("Failed to download remote update", exc);
            }
        }
        AbstractC8209n.m35242b(objM10480q);
        try {
            Request requestM10493k = m10493k(jSONObject, this.f9527c, this.f9528d);
            iVar2.f9563c = 1;
            c2705h = this;
            try {
                objM10480q = m10480q(c2705h, requestM10493k, null, iVar2, 2, null);
                if (objM10480q == objE) {
                    return objE;
                }
                response = (Response) objM10480q;
                if (!response.isSuccessful()) {
                    return c2705h.m10489B(response);
                }
                responseBodyBody = response.body();
                if (responseBodyBody != null) {
                    strString = "Unknown error";
                } else {
                    strString = "Unknown error";
                }
                IOException iOException2 = new IOException(strString);
                c2705h.f9528d.m10733f("Remote update request not successful", iOException2, EnumC2761b.UpdateFailedToLoad);
                throw new IOException("Remote update request not successful", iOException2);
            } catch (Exception e11) {
                e = e11;
                exc = e;
                c2705h.f9528d.m10733f("Failed to download remote update", exc, EnumC2761b.UpdateFailedToLoad);
                throw new IOException("Failed to download remote update", exc);
            }
        } catch (Exception e12) {
            e = e12;
            c2705h = this;
        }
    }
}
