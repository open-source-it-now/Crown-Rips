package p578v1;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.C4322M;
import com.facebook.C4326Q;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.google.firebase.messaging.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.AbstractC7941I;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.C6124U;
import p366e3.C6149s;
import p430j3.C7754a;
import p462l8.C8206k;
import p553t1.C9026c;
import p566u1.AsyncTaskC9110m;
import p616y1.C9381e;

/* JADX INFO: renamed from: v1.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9208f {

    /* JADX INFO: renamed from: a */
    public static final C9208f f34578a = new C9208f();

    /* JADX INFO: renamed from: b */
    private static final Map f34579b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c */
    private static final List f34580c = CollectionsKt.m34530p("other", "fb_mobile_complete_registration", "fb_mobile_add_to_cart", "fb_mobile_purchase", "fb_mobile_initiated_checkout");

    /* JADX INFO: renamed from: d */
    private static final List f34581d = CollectionsKt.m34530p(DevicePublicKeyStringDef.NONE, "address", "health");

    /* JADX INFO: renamed from: v1.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        MTML_INTEGRITY_DETECT,
        MTML_APP_EVENT_PREDICTION;

        /* JADX INFO: renamed from: v1.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public /* synthetic */ class C9647a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f34585a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.MTML_INTEGRITY_DETECT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.MTML_APP_EVENT_PREDICTION.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f34585a = iArr;
            }
        }

        /* JADX INFO: renamed from: b */
        public final String m39545b() {
            int i10 = C9647a.f34585a[ordinal()];
            if (i10 == 1) {
                return "integrity_detect";
            }
            if (i10 == 2) {
                return "app_event_pred";
            }
            throw new C8206k();
        }

        /* JADX INFO: renamed from: c */
        public final String m39546c() {
            int i10 = C9647a.f34585a[ordinal()];
            if (i10 == 1) {
                return "MTML_INTEGRITY_DETECT";
            }
            if (i10 == 2) {
                return "MTML_APP_EVENT_PRED";
            }
            throw new C8206k();
        }
    }

    /* JADX INFO: renamed from: v1.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: i */
        public static final a f34586i = new a(null);

        /* JADX INFO: renamed from: a */
        private String f34587a;

        /* JADX INFO: renamed from: b */
        private String f34588b;

        /* JADX INFO: renamed from: c */
        private String f34589c;

        /* JADX INFO: renamed from: d */
        private int f34590d;

        /* JADX INFO: renamed from: e */
        private float[] f34591e;

        /* JADX INFO: renamed from: f */
        private File f34592f;

        /* JADX INFO: renamed from: g */
        private C9204b f34593g;

        /* JADX INFO: renamed from: h */
        private Runnable f34594h;

        /* JADX INFO: renamed from: v1.f$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: d */
            private final void m39560d(String str, int i10) {
                File[] fileArrListFiles;
                File fileM39578a = C9212j.m39578a();
                if (fileM39578a == null || (fileArrListFiles = fileM39578a.listFiles()) == null || fileArrListFiles.length == 0) {
                    return;
                }
                String str2 = str + '_' + i10;
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "name");
                    if (StringsKt.m35015K(name, str, false, 2, null) && !StringsKt.m35015K(name, str2, false, 2, null)) {
                        file.delete();
                    }
                }
            }

            /* JADX INFO: renamed from: e */
            private final void m39561e(String str, String str2, AsyncTaskC9110m.a aVar) {
                File file = new File(C9212j.m39578a(), str2);
                if (str == null || file.exists()) {
                    aVar.mo39194a(file);
                } else {
                    new AsyncTaskC9110m(str, file, aVar).execute(new String[0]);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: g */
            public static final void m39562g(List slaves, File file) {
                Intrinsics.checkNotNullParameter(slaves, "$slaves");
                Intrinsics.checkNotNullParameter(file, "file");
                final C9204b c9204bM39524a = C9204b.f34564m.m39524a(file);
                if (c9204bM39524a != null) {
                    Iterator it = slaves.iterator();
                    while (it.hasNext()) {
                        final b bVar = (b) it.next();
                        b.f34586i.m39561e(bVar.m39551e(), bVar.m39553g() + '_' + bVar.m39554h() + "_rule", new AsyncTaskC9110m.a() { // from class: v1.h
                            @Override // p566u1.AsyncTaskC9110m.a
                            /* JADX INFO: renamed from: a */
                            public final void mo39194a(File file2) {
                                C9208f.b.a.m39563h(bVar, c9204bM39524a, file2);
                            }
                        });
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: h */
            public static final void m39563h(b slave, C9204b c9204b, File file) {
                Intrinsics.checkNotNullParameter(slave, "$slave");
                Intrinsics.checkNotNullParameter(file, "file");
                slave.m39555i(c9204b);
                slave.m39557k(file);
                Runnable runnable = slave.f34594h;
                if (runnable != null) {
                    runnable.run();
                }
            }

            /* JADX INFO: renamed from: c */
            public final b m39564c(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return null;
                }
                try {
                    String useCase = jSONObject.getString("use_case");
                    String assetUri = jSONObject.getString("asset_uri");
                    String strOptString = jSONObject.optString("rules_uri", null);
                    int i10 = jSONObject.getInt("version_id");
                    float[] fArrM39528d = C9208f.m39528d(C9208f.f34578a, jSONObject.getJSONArray("thresholds"));
                    Intrinsics.checkNotNullExpressionValue(useCase, "useCase");
                    Intrinsics.checkNotNullExpressionValue(assetUri, "assetUri");
                    return new b(useCase, assetUri, strOptString, i10, fArrM39528d);
                } catch (Exception unused) {
                    return null;
                }
            }

            /* JADX INFO: renamed from: f */
            public final void m39565f(b master, final List slaves) {
                Intrinsics.checkNotNullParameter(master, "master");
                Intrinsics.checkNotNullParameter(slaves, "slaves");
                m39560d(master.m39553g(), master.m39554h());
                m39561e(master.m39548b(), master.m39553g() + '_' + master.m39554h(), new AsyncTaskC9110m.a() { // from class: v1.g
                    @Override // p566u1.AsyncTaskC9110m.a
                    /* JADX INFO: renamed from: a */
                    public final void mo39194a(File file) {
                        C9208f.b.a.m39562g(slaves, file);
                    }
                });
            }

            private a() {
            }
        }

        public b(String useCase, String assetUri, String str, int i10, float[] fArr) {
            Intrinsics.checkNotNullParameter(useCase, "useCase");
            Intrinsics.checkNotNullParameter(assetUri, "assetUri");
            this.f34587a = useCase;
            this.f34588b = assetUri;
            this.f34589c = str;
            this.f34590d = i10;
            this.f34591e = fArr;
        }

        /* JADX INFO: renamed from: b */
        public final String m39548b() {
            return this.f34588b;
        }

        /* JADX INFO: renamed from: c */
        public final C9204b m39549c() {
            return this.f34593g;
        }

        /* JADX INFO: renamed from: d */
        public final File m39550d() {
            return this.f34592f;
        }

        /* JADX INFO: renamed from: e */
        public final String m39551e() {
            return this.f34589c;
        }

        /* JADX INFO: renamed from: f */
        public final float[] m39552f() {
            return this.f34591e;
        }

        /* JADX INFO: renamed from: g */
        public final String m39553g() {
            return this.f34587a;
        }

        /* JADX INFO: renamed from: h */
        public final int m39554h() {
            return this.f34590d;
        }

        /* JADX INFO: renamed from: i */
        public final void m39555i(C9204b c9204b) {
            this.f34593g = c9204b;
        }

        /* JADX INFO: renamed from: j */
        public final b m39556j(Runnable runnable) {
            this.f34594h = runnable;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public final void m39557k(File file) {
            this.f34592f = file;
        }
    }

    /* JADX INFO: renamed from: v1.f$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f34595a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.MTML_APP_EVENT_PREDICTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.MTML_INTEGRITY_DETECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f34595a = iArr;
        }
    }

    private C9208f() {
    }

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ float[] m39528d(C9208f c9208f, JSONArray jSONArray) {
        if (C7754a.m33777c(C9208f.class)) {
            return null;
        }
        try {
            return c9208f.m39539o(jSONArray);
        } catch (Throwable th) {
            C7754a.m33776b(th, C9208f.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    private final void m39529e(JSONObject jSONObject) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    b bVarM39564c = b.f34586i.m39564c(jSONObject.getJSONObject(itKeys.next()));
                    if (bVarM39564c != null) {
                        f34579b.put(bVarM39564c.m39553g(), bVarM39564c);
                    }
                } catch (JSONException unused) {
                    return;
                }
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m39530f() {
        if (C7754a.m33777c(C9208f.class)) {
            return;
        }
        try {
            C6124U.m26056F0(new Runnable() { // from class: v1.c
                @Override // java.lang.Runnable
                public final void run() {
                    C9208f.m39531g();
                }
            });
        } catch (Throwable th) {
            C7754a.m33776b(th, C9208f.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m39531g() {
        if (C7754a.m33777c(C9208f.class)) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = C4322M.m19014m().getSharedPreferences("com.facebook.internal.MODEL_STORE", 0);
            String string = sharedPreferences.getString("models", null);
            JSONObject jSONObject = (string == null || string.length() == 0) ? new JSONObject() : new JSONObject(string);
            long j10 = sharedPreferences.getLong("model_request_timestamp", 0L);
            if (!C6149s.m26313g(C6149s.b.ModelRequest) || jSONObject.length() == 0 || !f34578a.m39538n(j10)) {
                jSONObject = f34578a.m39535k();
                if (jSONObject == null) {
                    return;
                } else {
                    sharedPreferences.edit().putString("models", jSONObject.toString()).putLong("model_request_timestamp", System.currentTimeMillis()).apply();
                }
            }
            C9208f c9208f = f34578a;
            c9208f.m39529e(jSONObject);
            c9208f.m39532h();
        } catch (Exception unused) {
        } catch (Throwable th) {
            C7754a.m33776b(th, C9208f.class);
        }
    }

    /* JADX INFO: renamed from: h */
    private final void m39532h() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            String strM39548b = null;
            int iMax = 0;
            for (Map.Entry entry : f34579b.entrySet()) {
                String str = (String) entry.getKey();
                b bVar = (b) entry.getValue();
                if (Intrinsics.m34617b(str, a.MTML_APP_EVENT_PREDICTION.m39546c())) {
                    String strM39548b2 = bVar.m39548b();
                    int iMax2 = Math.max(iMax, bVar.m39554h());
                    if (C6149s.m26313g(C6149s.b.SuggestedEvents) && m39537m()) {
                        arrayList.add(bVar.m39556j(new Runnable() { // from class: v1.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                C9208f.m39533i();
                            }
                        }));
                    }
                    strM39548b = strM39548b2;
                    iMax = iMax2;
                }
                if (Intrinsics.m34617b(str, a.MTML_INTEGRITY_DETECT.m39546c())) {
                    strM39548b = bVar.m39548b();
                    iMax = Math.max(iMax, bVar.m39554h());
                    if (C6149s.m26313g(C6149s.b.IntelligentIntegrity)) {
                        arrayList.add(bVar.m39556j(new Runnable() { // from class: v1.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                C9208f.m39534j();
                            }
                        }));
                    }
                }
            }
            if (strM39548b == null || iMax <= 0 || arrayList.isEmpty()) {
                return;
            }
            b.f34586i.m39565f(new b("MTML", strM39548b, null, iMax, null), arrayList);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m39533i() {
        if (C7754a.m33777c(C9208f.class)) {
            return;
        }
        try {
            C9381e.m39980b();
        } catch (Throwable th) {
            C7754a.m33776b(th, C9208f.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m39534j() {
        if (C7754a.m33777c(C9208f.class)) {
            return;
        }
        try {
            C9026c.m38677a();
        } catch (Throwable th) {
            C7754a.m33776b(th, C9208f.class);
        }
    }

    /* JADX INFO: renamed from: k */
    private final JSONObject m39535k() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("fields", TextUtils.join(",", new String[]{"use_case", "version_id", "asset_uri", "rules_uri", "thresholds"}));
            C4326Q c4326qM19111x = C4326Q.f17270n.m19111x(null, "app/model_asset", null);
            c4326qM19111x.m19056J(bundle);
            JSONObject jSONObjectM19159c = c4326qM19111x.m19059k().m19159c();
            if (jSONObjectM19159c == null) {
                return null;
            }
            return m39540p(jSONObjectM19159c);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public static final File m39536l(a task) {
        if (C7754a.m33777c(C9208f.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(task, "task");
            b bVar = (b) f34579b.get(task.m39546c());
            if (bVar == null) {
                return null;
            }
            return bVar.m39550d();
        } catch (Throwable th) {
            C7754a.m33776b(th, C9208f.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    private final boolean m39537m() {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            Locale localeM26071O = C6124U.m26071O();
            if (localeM26071O == null) {
                return true;
            }
            String language = localeM26071O.getLanguage();
            Intrinsics.checkNotNullExpressionValue(language, "locale.language");
            return StringsKt.m34864Q(language, "en", false, 2, null);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }

    /* JADX INFO: renamed from: n */
    private final boolean m39538n(long j10) {
        if (C7754a.m33777c(this) || j10 == 0) {
            return false;
        }
        try {
            return System.currentTimeMillis() - j10 < 259200000;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }

    /* JADX INFO: renamed from: o */
    private final float[] m39539o(JSONArray jSONArray) {
        if (C7754a.m33777c(this) || jSONArray == null) {
            return null;
        }
        try {
            float[] fArr = new float[jSONArray.length()];
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    String string = jSONArray.getString(i10);
                    Intrinsics.checkNotNullExpressionValue(string, "jsonArray.getString(i)");
                    fArr[i10] = Float.parseFloat(string);
                } catch (JSONException unused) {
                }
            }
            return fArr;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    private final JSONObject m39540p(JSONObject jSONObject) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONArray jSONArray = jSONObject.getJSONArray(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("version_id", jSONObject3.getString("version_id"));
                    jSONObject4.put("use_case", jSONObject3.getString("use_case"));
                    jSONObject4.put("thresholds", jSONObject3.getJSONArray("thresholds"));
                    jSONObject4.put("asset_uri", jSONObject3.getString("asset_uri"));
                    if (jSONObject3.has("rules_uri")) {
                        jSONObject4.put("rules_uri", jSONObject3.getString("rules_uri"));
                    }
                    jSONObject2.put(jSONObject3.getString("use_case"), jSONObject4);
                }
                return jSONObject2;
            } catch (JSONException unused) {
                return new JSONObject();
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    public static final String[] m39541q(a task, float[][] denses, String[] texts) {
        C9204b c9204bM39549c;
        if (C7754a.m33777c(C9208f.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(task, "task");
            Intrinsics.checkNotNullParameter(denses, "denses");
            Intrinsics.checkNotNullParameter(texts, "texts");
            b bVar = (b) f34579b.get(task.m39546c());
            if (bVar != null && (c9204bM39549c = bVar.m39549c()) != null) {
                float[] fArrM39552f = bVar.m39552f();
                int length = texts.length;
                int length2 = denses[0].length;
                C9203a c9203a = new C9203a(new int[]{length, length2});
                for (int i10 = 0; i10 < length; i10++) {
                    System.arraycopy(denses[i10], 0, c9203a.m39515a(), i10 * length2, length2);
                }
                C9203a c9203aM39522b = c9204bM39549c.m39522b(c9203a, texts, task.m39545b());
                if (c9203aM39522b != null && fArrM39552f != null && c9203aM39522b.m39515a().length != 0 && fArrM39552f.length != 0) {
                    int i11 = c.f34595a[task.ordinal()];
                    if (i11 == 1) {
                        return f34578a.m39543s(c9203aM39522b, fArrM39552f);
                    }
                    if (i11 == 2) {
                        return f34578a.m39542r(c9203aM39522b, fArrM39552f);
                    }
                    throw new C8206k();
                }
            }
            return null;
        } catch (Throwable th) {
            C7754a.m33776b(th, C9208f.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: r */
    private final String[] m39542r(C9203a c9203a, float[] fArr) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            int iM39516b = c9203a.m39516b(0);
            int iM39516b2 = c9203a.m39516b(1);
            float[] fArrM39515a = c9203a.m39515a();
            if (iM39516b2 != fArr.length) {
                return null;
            }
            IntRange intRangeP = AbstractC8056f.m34721p(0, iM39516b);
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(intRangeP, 10));
            Iterator it = intRangeP.iterator();
            while (it.hasNext()) {
                int iNextInt = ((AbstractC7941I) it).nextInt();
                Object obj = DevicePublicKeyStringDef.NONE;
                int length = fArr.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    int i12 = i11 + 1;
                    if (fArrM39515a[(iNextInt * iM39516b2) + i11] >= fArr[i10]) {
                        obj = f34581d.get(i11);
                    }
                    i10++;
                    i11 = i12;
                }
                arrayList.add((String) obj);
            }
            return (String[]) arrayList.toArray(new String[0]);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: s */
    private final String[] m39543s(C9203a c9203a, float[] fArr) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            int iM39516b = c9203a.m39516b(0);
            int iM39516b2 = c9203a.m39516b(1);
            float[] fArrM39515a = c9203a.m39515a();
            if (iM39516b2 != fArr.length) {
                return null;
            }
            IntRange intRangeP = AbstractC8056f.m34721p(0, iM39516b);
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(intRangeP, 10));
            Iterator it = intRangeP.iterator();
            while (it.hasNext()) {
                int iNextInt = ((AbstractC7941I) it).nextInt();
                Object obj = "other";
                int length = fArr.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    int i12 = i11 + 1;
                    if (fArrM39515a[(iNextInt * iM39516b2) + i11] >= fArr[i10]) {
                        obj = f34580c.get(i11);
                    }
                    i10++;
                    i11 = i12;
                }
                arrayList.add((String) obj);
            }
            return (String[]) arrayList.toArray(new String[0]);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }
}
