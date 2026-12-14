package p492o3;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.facebook.C4322M;
import com.facebook.C5106z;
import com.facebook.EnumC4458l;
import com.google.android.gms.common.Scopes;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import p366e3.AbstractServiceConnectionC6118N;
import p366e3.C6124U;

/* JADX INFO: renamed from: o3.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8438r extends AbstractC8405F {

    /* JADX INFO: renamed from: d */
    private C8436p f32041d;

    /* JADX INFO: renamed from: e */
    private final String f32042e;

    /* JADX INFO: renamed from: f */
    public static final b f32040f = new b(null);
    public static final Parcelable.Creator<C8438r> CREATOR = new a();

    /* JADX INFO: renamed from: o3.r$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C8438r createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new C8438r(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C8438r[] newArray(int i10) {
            return new C8438r[i10];
        }
    }

    /* JADX INFO: renamed from: o3.r$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: o3.r$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements C6124U.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Bundle f32043a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C8438r f32044b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C8442v.e f32045c;

        c(Bundle bundle, C8438r c8438r, C8442v.e eVar) {
            this.f32043a = bundle;
            this.f32044b = c8438r;
            this.f32045c = eVar;
        }

        @Override // p366e3.C6124U.a
        /* JADX INFO: renamed from: a */
        public void mo19226a(JSONObject jSONObject) {
            try {
                this.f32043a.putString("com.facebook.platform.extra.USER_ID", jSONObject != null ? jSONObject.getString("id") : null);
                this.f32044b.m36491s(this.f32045c, this.f32043a);
            } catch (JSONException e10) {
                this.f32044b.m36346d().m36519g(C8442v.f.c.m36579d(C8442v.f.f32102o, this.f32044b.m36346d().m36526p(), "Caught exception", e10.getMessage(), null, 8, null));
            }
        }

        @Override // p366e3.C6124U.a
        /* JADX INFO: renamed from: b */
        public void mo19227b(C5106z c5106z) {
            this.f32044b.m36346d().m36519g(C8442v.f.c.m36579d(C8442v.f.f32102o, this.f32044b.m36346d().m36526p(), "Caught exception", c5106z != null ? c5106z.getMessage() : null, null, 8, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8438r(C8442v loginClient) {
        super(loginClient);
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        this.f32042e = "get_token";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final void m36488t(C8438r this$0, C8442v.e request, Bundle bundle) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(request, "$request");
        this$0.m36490r(request, bundle);
    }

    @Override // p492o3.AbstractC8405F
    /* JADX INFO: renamed from: b */
    public void mo36344b() {
        C8436p c8436p = this.f32041d;
        if (c8436p != null) {
            c8436p.m26023b();
            c8436p.m26026f(null);
            this.f32041d = null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // p492o3.AbstractC8405F
    /* JADX INFO: renamed from: f */
    public String mo36348f() {
        return this.f32042e;
    }

    @Override // p492o3.AbstractC8405F
    /* JADX INFO: renamed from: o */
    public int mo36357o(final C8442v.e request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Context contextM36521j = m36346d().m36521j();
        if (contextM36521j == null) {
            contextM36521j = C4322M.m19014m();
        }
        C8436p c8436p = new C8436p(contextM36521j, request);
        this.f32041d = c8436p;
        if (!c8436p.m26027g()) {
            return 0;
        }
        m36346d().m36527s();
        AbstractServiceConnectionC6118N.b bVar = new AbstractServiceConnectionC6118N.b() { // from class: o3.q
            @Override // p366e3.AbstractServiceConnectionC6118N.b
            /* JADX INFO: renamed from: a */
            public final void mo26028a(Bundle bundle) {
                C8438r.m36488t(this.f32038a, request, bundle);
            }
        };
        C8436p c8436p2 = this.f32041d;
        if (c8436p2 == null) {
            return 1;
        }
        c8436p2.m26026f(bVar);
        return 1;
    }

    /* JADX INFO: renamed from: q */
    public final void m36489q(C8442v.e request, Bundle result) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(result, "result");
        String string = result.getString("com.facebook.platform.extra.USER_ID");
        if (string != null && string.length() != 0) {
            m36491s(request, result);
            return;
        }
        m36346d().m36527s();
        String string2 = result.getString("com.facebook.platform.extra.ACCESS_TOKEN");
        if (string2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Intrinsics.checkNotNullExpressionValue(string2, "checkNotNull(result.getS…ocol.EXTRA_ACCESS_TOKEN))");
        C6124U.m26059H(string2, new c(result, this, request));
    }

    /* JADX INFO: renamed from: r */
    public final void m36490r(C8442v.e request, Bundle bundle) {
        Intrinsics.checkNotNullParameter(request, "request");
        C8436p c8436p = this.f32041d;
        if (c8436p != null) {
            c8436p.m26026f(null);
        }
        this.f32041d = null;
        m36346d().m36528t();
        if (bundle != null) {
            List stringArrayList = bundle.getStringArrayList("com.facebook.platform.extra.PERMISSIONS");
            if (stringArrayList == null) {
                stringArrayList = CollectionsKt.m34527m();
            }
            Set<String> setM36563q = request.m36563q();
            if (setM36563q == null) {
                setM36563q = AbstractC7953V.m34364e();
            }
            String string = bundle.getString("com.facebook.platform.extra.ID_TOKEN");
            if (setM36563q.contains(Scopes.OPEN_ID) && (string == null || string.length() == 0)) {
                m36346d().m36513B();
                return;
            }
            if (stringArrayList.containsAll(setM36563q)) {
                m36489q(request, bundle);
                return;
            }
            HashSet hashSet = new HashSet();
            for (String str : setM36563q) {
                if (!stringArrayList.contains(str)) {
                    hashSet.add(str);
                }
            }
            if (!hashSet.isEmpty()) {
                m36343a("new_permissions", TextUtils.join(",", hashSet));
            }
            request.m36542B(hashSet);
        }
        m36346d().m36513B();
    }

    /* JADX INFO: renamed from: s */
    public final void m36491s(C8442v.e request, Bundle result) {
        C8442v.f fVarM36579d;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            AbstractC8405F.a aVar = AbstractC8405F.f31852c;
            fVarM36579d = C8442v.f.f32102o.m36581b(request, aVar.m36358a(result, EnumC4458l.FACEBOOK_APPLICATION_SERVICE, request.m36548b()), aVar.m36360c(result, request.m36562p()));
        } catch (C5106z e10) {
            fVarM36579d = C8442v.f.c.m36579d(C8442v.f.f32102o, m36346d().m36526p(), null, e10.getMessage(), null, 8, null);
        }
        m36346d().m36520h(fVarM36579d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8438r(Parcel source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        this.f32042e = "get_token";
    }
}
