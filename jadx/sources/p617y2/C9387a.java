package p617y2;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.C4322M;
import com.facebook.C4331W;
import com.facebook.C4335a;
import com.facebook.C5106z;
import com.facebook.InterfaceC5078v;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p003A2.EnumC0005b;
import p366e3.AbstractC6141k;
import p366e3.C6117M;
import p366e3.C6125V;
import p366e3.C6130a;
import p366e3.C6135e;
import p366e3.C6137g;
import p366e3.C6140j;
import p532r4.AbstractC8864c;
import p532r4.AbstractC8868g;
import p532r4.C8874m;
import p532r4.C8876o;
import p545s4.C8960c;
import p630z2.AbstractC9480a;
import p630z2.C9482c;

/* JADX INFO: renamed from: y2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9387a extends AbstractC6141k {

    /* JADX INFO: renamed from: i */
    private static final int f35232i = C6135e.c.GameRequest.m26250b();

    /* JADX INFO: renamed from: h */
    private InterfaceC5078v f35233h;

    /* JADX INFO: renamed from: y2.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC8868g {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC5078v f35234b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC5078v interfaceC5078v, InterfaceC5078v interfaceC5078v2) {
            super(interfaceC5078v);
            this.f35234b = interfaceC5078v2;
        }

        @Override // p532r4.AbstractC8868g
        /* JADX INFO: renamed from: c */
        public void mo37903c(C6130a c6130a, Bundle bundle) {
            if (bundle != null) {
                this.f35234b.onSuccess(new f(bundle, (a) null));
            } else {
                mo37901a(c6130a);
            }
        }
    }

    /* JADX INFO: renamed from: y2.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements C6135e.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC8868g f35236a;

        b(AbstractC8868g abstractC8868g) {
            this.f35236a = abstractC8868g;
        }

        @Override // p366e3.C6135e.a
        /* JADX INFO: renamed from: a */
        public boolean mo26244a(int i10, Intent intent) {
            return C8874m.m37965p(C9387a.this.m26282h(), i10, intent, this.f35236a);
        }
    }

    /* JADX INFO: renamed from: y2.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c implements C9482c.c {
        c() {
        }

        @Override // p630z2.C9482c.c
        /* JADX INFO: renamed from: a */
        public void mo40016a(C4331W c4331w) {
            if (C9387a.this.f35233h != null) {
                if (c4331w.m19158b() != null) {
                    C9387a.this.f35233h.mo22012a(new C5106z(c4331w.m19158b().m18946d()));
                } else {
                    C9387a.this.f35233h.onSuccess(new f(c4331w, (a) null));
                }
            }
        }
    }

    /* JADX INFO: renamed from: y2.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class d extends AbstractC6141k.b {
        private d() {
            super();
        }

        @Override // p366e3.AbstractC6141k.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo22042a(C8960c c8960c, boolean z10) {
            return C6137g.m26254a() != null && C6125V.m26141e(C9387a.this.m26281f(), C6137g.m26255b());
        }

        @Override // p366e3.AbstractC6141k.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C6130a mo22043b(C8960c c8960c) {
            AbstractC8864c.m37888a(c8960c);
            C6130a c6130aMo22037e = C9387a.this.mo22037e();
            Bundle bundleM37977a = C8876o.m37977a(c8960c);
            C4335a c4335aM19181d = C4335a.m19181d();
            if (c4335aM19181d != null) {
                bundleM37977a.putString("app_id", c4335aM19181d.m19185c());
            } else {
                bundleM37977a.putString("app_id", C4322M.m19015n());
            }
            bundleM37977a.putString("redirect_uri", C6137g.m26255b());
            C6140j.m26267i(c6130aMo22037e, "apprequests", bundleM37977a);
            return c6130aMo22037e;
        }

        /* synthetic */ d(C9387a c9387a, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: y2.a$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class e extends AbstractC6141k.b {
        private e() {
            super();
        }

        @Override // p366e3.AbstractC6141k.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo22042a(C8960c c8960c, boolean z10) {
            PackageManager packageManager = C9387a.this.m26281f().getPackageManager();
            Intent intent = new Intent("com.facebook.games.gaming_services.DEEPLINK");
            intent.setType("text/plain");
            boolean z11 = intent.resolveActivity(packageManager) != null;
            C4335a c4335aM19181d = C4335a.m19181d();
            return z11 && (c4335aM19181d != null && c4335aM19181d.m19190i() != null && "gaming".equals(c4335aM19181d.m19190i()));
        }

        @Override // p366e3.AbstractC6141k.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C6130a mo22043b(C8960c c8960c) {
            C6130a c6130aMo22037e = C9387a.this.mo22037e();
            Intent intent = new Intent("com.facebook.games.gaming_services.DEEPLINK");
            intent.setType("text/plain");
            C4335a c4335aM19181d = C4335a.m19181d();
            Bundle bundle = new Bundle();
            bundle.putString("deeplink", "GAME_REQUESTS");
            if (c4335aM19181d != null) {
                bundle.putString("app_id", c4335aM19181d.m19185c());
            } else {
                bundle.putString("app_id", C4322M.m19015n());
            }
            bundle.putString("actionType", c8960c.m38318a() != null ? c8960c.m38318a().name() : null);
            bundle.putString("message", c8960c.m38322e());
            bundle.putString("title", c8960c.m38326i());
            bundle.putString(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, c8960c.m38320c());
            bundle.putString("cta", c8960c.m38319b());
            c8960c.m38324g();
            JSONArray jSONArray = new JSONArray();
            if (c8960c.m38324g() != null) {
                Iterator it = c8960c.m38324g().iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
            }
            bundle.putString("to", jSONArray.toString());
            C6117M.m25975F(intent, c6130aMo22037e.m26202c().toString(), "", C6117M.m26005z(), bundle);
            c6130aMo22037e.m26206g(intent);
            return c6130aMo22037e;
        }

        /* synthetic */ e(C9387a c9387a, a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: y2.a$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f {

        /* JADX INFO: renamed from: a */
        String f35241a;

        /* JADX INFO: renamed from: b */
        List f35242b;

        /* synthetic */ f(Bundle bundle, a aVar) {
            this(bundle);
        }

        /* JADX INFO: renamed from: a */
        public String m40021a() {
            return this.f35241a;
        }

        /* JADX INFO: renamed from: b */
        public List m40022b() {
            return this.f35242b;
        }

        /* synthetic */ f(C4331W c4331w, a aVar) {
            this(c4331w);
        }

        private f(Bundle bundle) {
            this.f35241a = bundle.getString("request");
            this.f35242b = new ArrayList();
            while (bundle.containsKey(String.format("to[%d]", Integer.valueOf(this.f35242b.size())))) {
                List list = this.f35242b;
                list.add(bundle.getString(String.format("to[%d]", Integer.valueOf(list.size()))));
            }
        }

        private f(C4331W c4331w) {
            try {
                JSONObject jSONObjectM19159c = c4331w.m19159c();
                JSONObject jSONObjectOptJSONObject = jSONObjectM19159c.optJSONObject(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
                jSONObjectM19159c = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject : jSONObjectM19159c;
                this.f35241a = jSONObjectM19159c.getString("request_id");
                this.f35242b = new ArrayList();
                JSONArray jSONArray = jSONObjectM19159c.getJSONArray("to");
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    this.f35242b.add(jSONArray.getString(i10));
                }
            } catch (JSONException unused) {
                this.f35241a = null;
                this.f35242b = new ArrayList();
            }
        }
    }

    /* JADX INFO: renamed from: y2.a$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class g extends AbstractC6141k.b {
        private g() {
            super();
        }

        @Override // p366e3.AbstractC6141k.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo22042a(C8960c c8960c, boolean z10) {
            return true;
        }

        @Override // p366e3.AbstractC6141k.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C6130a mo22043b(C8960c c8960c) {
            AbstractC8864c.m37888a(c8960c);
            C6130a c6130aMo22037e = C9387a.this.mo22037e();
            C6140j.m26271m(c6130aMo22037e, "apprequests", C8876o.m37977a(c8960c));
            return c6130aMo22037e;
        }

        /* synthetic */ g(C9387a c9387a, a aVar) {
            this();
        }
    }

    public C9387a(Activity activity) {
        super(activity, f35232i);
    }

    /* JADX INFO: renamed from: r */
    public static boolean m40013r() {
        return true;
    }

    /* JADX INFO: renamed from: s */
    private void m40014s(C8960c c8960c, Object obj) {
        Activity activityM26281f = m26281f();
        C4335a c4335aM19181d = C4335a.m19181d();
        if (c4335aM19181d == null || c4335aM19181d.m19196o()) {
            throw new C5106z("Attempted to open GameRequestDialog with an invalid access token");
        }
        c cVar = new c();
        String strM19185c = c4335aM19181d.m19185c();
        String strName = c8960c.m38318a() != null ? c8960c.m38318a().name() : null;
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject.put("appID", strM19185c);
            jSONObject.put("actionType", strName);
            jSONObject.put("message", c8960c.m38322e());
            jSONObject.put("cta", c8960c.m38319b());
            jSONObject.put("title", c8960c.m38326i());
            jSONObject.put(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, c8960c.m38320c());
            jSONObject.put("options", c8960c.m38321d());
            if (c8960c.m38324g() != null) {
                Iterator it = c8960c.m38324g().iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
            }
            jSONObject.put("to", jSONArray);
            C9482c.m40333h(activityM26281f, jSONObject, cVar, EnumC0005b.OPEN_GAME_REQUESTS_DIALOG);
        } catch (JSONException unused) {
            InterfaceC5078v interfaceC5078v = this.f35233h;
            if (interfaceC5078v != null) {
                interfaceC5078v.mo22012a(new C5106z("Couldn't prepare Game Request Dialog"));
            }
        }
    }

    @Override // p366e3.AbstractC6141k
    /* JADX INFO: renamed from: e */
    protected C6130a mo22037e() {
        return new C6130a(m26282h());
    }

    @Override // p366e3.AbstractC6141k
    /* JADX INFO: renamed from: g */
    protected List mo22038g() {
        ArrayList arrayList = new ArrayList();
        a aVar = null;
        arrayList.add(new e(this, aVar));
        arrayList.add(new d(this, aVar));
        arrayList.add(new g(this, aVar));
        return arrayList;
    }

    @Override // p366e3.AbstractC6141k
    /* JADX INFO: renamed from: k */
    protected void mo22039k(C6135e c6135e, InterfaceC5078v interfaceC5078v) {
        this.f35233h = interfaceC5078v;
        c6135e.m26243c(m26282h(), new b(interfaceC5078v == null ? null : new a(interfaceC5078v, interfaceC5078v)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p366e3.AbstractC6141k
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void mo26286n(C8960c c8960c, Object obj) {
        if (AbstractC9480a.m40316a()) {
            m40014s(c8960c, obj);
        } else {
            super.mo26286n(c8960c, obj);
        }
    }
}
