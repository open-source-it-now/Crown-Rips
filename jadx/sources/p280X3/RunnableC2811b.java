package p280X3;

import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C8015K;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: X3.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2811b implements Runnable {

    /* JADX INFO: renamed from: e */
    private static final d f10075e = new d(null);

    /* JADX INFO: renamed from: f */
    private static final String f10076f;

    /* JADX INFO: renamed from: a */
    private int f10077a = 1;

    /* JADX INFO: renamed from: b */
    private final Handler f10078b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    private final Map f10079c = new LinkedHashMap();

    /* JADX INFO: renamed from: d */
    private final Map f10080d;

    /* JADX INFO: renamed from: X3.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC2819j {
        a() {
        }

        @Override // p280X3.InterfaceC2818i
        /* JADX INFO: renamed from: b */
        public void mo10995b(Object obj, InterfaceC2820k responder) {
            Intrinsics.checkNotNullParameter(responder, "responder");
            Map map = RunnableC2811b.this.f10079c;
            RunnableC2811b runnableC2811b = RunnableC2811b.this;
            synchronized (map) {
                try {
                    try {
                        JSONObject jSONObject = (JSONObject) obj;
                        if (jSONObject == null) {
                            throw new Exception("params must be an object { mode: string, filename: string }");
                        }
                        String strOptString = jSONObject.optString("mode");
                        if (strOptString == null) {
                            throw new Exception("missing params.mode");
                        }
                        String strOptString2 = jSONObject.optString("filename");
                        if (strOptString2 == null) {
                            throw new Exception("missing params.filename");
                        }
                        if (!Intrinsics.m34617b(strOptString, "r")) {
                            throw new IllegalArgumentException(("unsupported mode: " + strOptString).toString());
                        }
                        responder.mo11007a(Integer.valueOf(runnableC2811b.m10992d(strOptString2)));
                        Unit unit = Unit.f30640a;
                    } catch (Exception e10) {
                        responder.mo11008b(e10.toString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: X3.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC2819j {
        b() {
        }

        @Override // p280X3.InterfaceC2818i
        /* JADX INFO: renamed from: b */
        public void mo10995b(Object obj, InterfaceC2820k responder) {
            Intrinsics.checkNotNullParameter(responder, "responder");
            Map map = RunnableC2811b.this.f10079c;
            RunnableC2811b runnableC2811b = RunnableC2811b.this;
            synchronized (map) {
                try {
                    try {
                        if (!(obj instanceof Number)) {
                            throw new Exception("params must be a file handle");
                        }
                        e eVar = (e) runnableC2811b.f10079c.get(obj);
                        if (eVar == null) {
                            throw new Exception("invalid file handle, it might have timed out");
                        }
                        C8015K.m34639d(runnableC2811b.f10079c).remove(obj);
                        eVar.m10997a();
                        responder.mo11007a("");
                        Unit unit = Unit.f30640a;
                    } catch (Exception e10) {
                        responder.mo11008b(e10.toString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: X3.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC2819j {
        c() {
        }

        @Override // p280X3.InterfaceC2818i
        /* JADX INFO: renamed from: b */
        public void mo10995b(Object obj, InterfaceC2820k responder) {
            Intrinsics.checkNotNullParameter(responder, "responder");
            Map map = RunnableC2811b.this.f10079c;
            RunnableC2811b runnableC2811b = RunnableC2811b.this;
            synchronized (map) {
                try {
                    try {
                        JSONObject jSONObject = (JSONObject) obj;
                        if (jSONObject == null) {
                            throw new Exception("params must be an object { file: handle, size: number }");
                        }
                        int iOptInt = jSONObject.optInt("file");
                        if (iOptInt == 0) {
                            throw new Exception("invalid or missing file handle");
                        }
                        int iOptInt2 = jSONObject.optInt("size");
                        if (iOptInt2 == 0) {
                            throw new Exception("invalid or missing read size");
                        }
                        e eVar = (e) runnableC2811b.f10079c.get(Integer.valueOf(iOptInt));
                        if (eVar == null) {
                            throw new Exception("invalid file handle, it might have timed out");
                        }
                        responder.mo11007a(eVar.m10999d(iOptInt2));
                        Unit unit = Unit.f30640a;
                    } catch (Exception e10) {
                        responder.mo11008b(e10.toString());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: X3.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class d {
        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private d() {
        }
    }

    /* JADX INFO: renamed from: X3.b$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class e {

        /* JADX INFO: renamed from: a */
        private final FileInputStream f10084a;

        /* JADX INFO: renamed from: b */
        private long f10085b = System.currentTimeMillis() + 30000;

        public e(String str) {
            this.f10084a = new FileInputStream(str);
        }

        /* JADX INFO: renamed from: c */
        private final void m10996c() {
            this.f10085b = System.currentTimeMillis() + 30000;
        }

        /* JADX INFO: renamed from: a */
        public final void m10997a() throws IOException {
            this.f10084a.close();
        }

        /* JADX INFO: renamed from: b */
        public final boolean m10998b() {
            return System.currentTimeMillis() >= this.f10085b;
        }

        /* JADX INFO: renamed from: d */
        public final String m10999d(int i10) {
            m10996c();
            byte[] bArr = new byte[i10];
            String strEncodeToString = Base64.encodeToString(bArr, 0, this.f10084a.read(bArr), 0);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
            return strEncodeToString;
        }
    }

    static {
        String simpleName = C2812c.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        f10076f = simpleName;
    }

    public RunnableC2811b() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f10080d = linkedHashMap;
        linkedHashMap.put("fopen", new a());
        linkedHashMap.put("fclose", new b());
        linkedHashMap.put("fread", new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final int m10992d(String str) {
        int i10 = this.f10077a;
        this.f10077a = i10 + 1;
        this.f10079c.put(Integer.valueOf(i10), new e(str));
        if (this.f10079c.size() == 1) {
            this.f10078b.postDelayed(this, 30000L);
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final boolean m10993f(Map.Entry entry) {
        Intrinsics.checkNotNullParameter(entry, "<destruct>");
        e eVar = (e) entry.getValue();
        if (!eVar.m10998b()) {
            return false;
        }
        try {
            eVar.m10997a();
            return true;
        } catch (IOException e10) {
            AbstractC1026a.m3960k(f10076f, "Failed to close expired file", e10);
            return true;
        }
    }

    /* JADX INFO: renamed from: e */
    public final Map m10994e() {
        return this.f10080d;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f10079c) {
            try {
                CollectionsKt.m34548H(this.f10079c.entrySet(), new Function1() { // from class: X3.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(RunnableC2811b.m10993f((Map.Entry) obj));
                    }
                });
                if (!this.f10079c.isEmpty()) {
                    this.f10078b.postDelayed(this, 30000L);
                }
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
