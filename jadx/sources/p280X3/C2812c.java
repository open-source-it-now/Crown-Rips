package p280X3;

import android.net.Uri;
import com.facebook.react.modules.systeminfo.C4764a;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.C8552k;
import org.json.JSONObject;
import p004A3.C0006a;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: X3.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2812c implements C2817h.c {

    /* JADX INFO: renamed from: c */
    private static final a f10086c = new a(null);

    /* JADX INFO: renamed from: d */
    private static final String f10087d;

    /* JADX INFO: renamed from: a */
    private final Map f10088a;

    /* JADX INFO: renamed from: b */
    private final C2817h f10089b;

    /* JADX INFO: renamed from: X3.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: X3.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class b implements InterfaceC2820k {

        /* JADX INFO: renamed from: a */
        private final Object f10090a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C2812c f10091b;

        public b(C2812c c2812c, Object id) {
            Intrinsics.checkNotNullParameter(id, "id");
            this.f10091b = c2812c;
            this.f10090a = id;
        }

        @Override // p280X3.InterfaceC2820k
        /* JADX INFO: renamed from: a */
        public void mo11007a(Object result) {
            Intrinsics.checkNotNullParameter(result, "result");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("version", 2);
                jSONObject.put("id", this.f10090a);
                jSONObject.put("result", result);
                C2817h c2817h = this.f10091b.f10089b;
                String string = jSONObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                c2817h.m11025i(string);
            } catch (Exception e10) {
                AbstractC1026a.m3960k(C2812c.f10087d, "Responding failed", e10);
            }
        }

        @Override // p280X3.InterfaceC2820k
        /* JADX INFO: renamed from: b */
        public void mo11008b(Object error) {
            Intrinsics.checkNotNullParameter(error, "error");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("version", 2);
                jSONObject.put("id", this.f10090a);
                jSONObject.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, error);
                C2817h c2817h = this.f10091b.f10089b;
                String string = jSONObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                c2817h.m11025i(string);
            } catch (Exception e10) {
                AbstractC1026a.m3960k(C2812c.f10087d, "Responding with error failed", e10);
            }
        }
    }

    static {
        String simpleName = C2812c.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        f10087d = simpleName;
    }

    public C2812c(String clientId, C2815f settings, Map requestHandlers, C2817h.b bVar) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(requestHandlers, "requestHandlers");
        this.f10088a = requestHandlers;
        String string = new Uri.Builder().scheme(C0006a.f53a.m19d(settings.m11012d())).encodedAuthority(settings.m11012d()).appendPath("message").appendQueryParameter("device", C4764a.m20708e()).appendQueryParameter("app", settings.m11013e()).appendQueryParameter("clientid", clientId).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.f10089b = new C2817h(string, this, bVar);
    }

    /* JADX INFO: renamed from: c */
    private final void m11000c(Object obj, String str) {
        if (obj != null) {
            new b(this, obj).mo11008b(str);
        }
        AbstractC1026a.m3959j(f10087d, "Handling the message failed with reason: " + str);
    }

    @Override // p280X3.C2817h.c
    /* JADX INFO: renamed from: a */
    public void mo11003a(C8552k bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        AbstractC1026a.m3944F(f10087d, "Websocket received message with payload of unexpected type binary");
    }

    @Override // p280X3.C2817h.c
    /* JADX INFO: renamed from: b */
    public void mo11004b(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            JSONObject jSONObject = new JSONObject(text);
            int iOptInt = jSONObject.optInt("version");
            String strOptString = jSONObject.optString(FirebaseAnalytics.Param.METHOD);
            Object objOpt = jSONObject.opt("id");
            Object objOpt2 = jSONObject.opt("params");
            if (iOptInt != 2) {
                AbstractC1026a.m3959j(f10087d, "Message with incompatible or missing version of protocol received: " + iOptInt);
                return;
            }
            if (strOptString == null) {
                m11000c(objOpt, "No method provided");
                return;
            }
            InterfaceC2818i interfaceC2818i = (InterfaceC2818i) this.f10088a.get(strOptString);
            if (interfaceC2818i == null) {
                m11000c(objOpt, "No request handler for method: " + strOptString);
                return;
            }
            if (objOpt == null) {
                interfaceC2818i.mo11028a(objOpt2);
            } else {
                interfaceC2818i.mo10995b(objOpt2, new b(this, objOpt));
            }
        } catch (Exception e10) {
            AbstractC1026a.m3960k(f10087d, "Handling the message failed", e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m11005f() {
        this.f10089b.m11023c();
    }

    /* JADX INFO: renamed from: g */
    public final void m11006g() {
        this.f10089b.m11024e();
    }
}
