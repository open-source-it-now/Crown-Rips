package p532r4;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import com.facebook.C4305B;
import com.facebook.C4322M;
import com.facebook.C4326Q;
import com.facebook.C4335a;
import com.facebook.C5106z;
import com.facebook.EnumC4332X;
import com.facebook.InterfaceC4473r;
import com.facebook.InterfaceC5078v;
import com.google.firebase.messaging.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p366e3.C6115K;
import p366e3.C6117M;
import p366e3.C6124U;
import p366e3.C6130a;
import p366e3.C6135e;
import p415i1.C6797P;
import p520q4.C8718b;
import p545s4.AbstractC8965h;
import p545s4.C8959b;
import p545s4.C8961d;
import p545s4.C8966i;
import p545s4.C8967j;
import p545s4.C8968k;
import p545s4.C8969l;
import p545s4.C8970m;
import p545s4.C8971n;

/* JADX INFO: renamed from: r4.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8874m {

    /* JADX INFO: renamed from: a */
    public static final C8874m f33224a = new C8874m();

    /* JADX INFO: renamed from: r4.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC8868g {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC5078v f33225b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC5078v interfaceC5078v) {
            super(interfaceC5078v);
            this.f33225b = interfaceC5078v;
        }

        @Override // p532r4.AbstractC8868g
        /* JADX INFO: renamed from: a */
        public void mo37901a(C6130a appCall) {
            Intrinsics.checkNotNullParameter(appCall, "appCall");
            C8874m.m37966q(this.f33225b);
        }

        @Override // p532r4.AbstractC8868g
        /* JADX INFO: renamed from: b */
        public void mo37902b(C6130a appCall, C5106z error) {
            Intrinsics.checkNotNullParameter(appCall, "appCall");
            Intrinsics.checkNotNullParameter(error, "error");
            C8874m.m37967r(this.f33225b, error);
        }

        @Override // p532r4.AbstractC8868g
        /* JADX INFO: renamed from: c */
        public void mo37903c(C6130a appCall, Bundle bundle) {
            Intrinsics.checkNotNullParameter(appCall, "appCall");
            if (bundle != null) {
                String strM37957h = C8874m.m37957h(bundle);
                if (strM37957h == null || StringsKt.m35022w("post", strM37957h, true)) {
                    C8874m.m37968s(this.f33225b, C8874m.m37959j(bundle));
                } else if (StringsKt.m35022w("cancel", strM37957h, true)) {
                    C8874m.m37966q(this.f33225b);
                } else {
                    C8874m.m37967r(this.f33225b, new C5106z("UnknownError"));
                }
            }
        }
    }

    private C8874m() {
    }

    /* JADX INFO: renamed from: c */
    private final C6130a m37952c(int i10, int i11, Intent intent) {
        UUID uuidM25999t = C6117M.m25999t(intent);
        if (uuidM25999t == null) {
            return null;
        }
        return C6130a.f23225d.m26209b(uuidM25999t, i10);
    }

    /* JADX INFO: renamed from: d */
    private final C6115K.a m37953d(UUID uuid, Uri uri, Bitmap bitmap) {
        if (bitmap != null) {
            return C6115K.m25955d(uuid, bitmap);
        }
        if (uri != null) {
            return C6115K.m25956e(uuid, uri);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private final C6115K.a m37954e(UUID uuid, AbstractC8965h abstractC8965h) {
        Uri uriM38433c;
        Bitmap bitmapM38398c;
        if (abstractC8965h instanceof C8967j) {
            C8967j c8967j = (C8967j) abstractC8965h;
            bitmapM38398c = c8967j.m38398c();
            uriM38433c = c8967j.m38400e();
        } else if (abstractC8965h instanceof C8970m) {
            uriM38433c = ((C8970m) abstractC8965h).m38433c();
            bitmapM38398c = null;
        } else {
            uriM38433c = null;
            bitmapM38398c = null;
        }
        return m37953d(uuid, uriM38433c, bitmapM38398c);
    }

    /* JADX INFO: renamed from: f */
    public static final Bundle m37955f(C8969l c8969l, UUID appCallId) {
        Intrinsics.checkNotNullParameter(appCallId, "appCallId");
        Bundle bundle = null;
        if (c8969l != null && c8969l.m38428i() != null) {
            AbstractC8965h abstractC8965hM38428i = c8969l.m38428i();
            C6115K.a aVarM37954e = f33224a.m37954e(appCallId, abstractC8965hM38428i);
            if (aVarM37954e == null) {
                return null;
            }
            bundle = new Bundle();
            bundle.putString("type", abstractC8965hM38428i.mo38389b().name());
            bundle.putString("uri", aVarM37954e.m25964b());
            String strM37963n = m37963n(aVarM37954e.m25967e());
            if (strM37963n != null) {
                C6124U.m26121t0(bundle, "extension", strM37963n);
            }
            C6115K.m25952a(CollectionsKt.m34519e(aVarM37954e));
        }
        return bundle;
    }

    /* JADX INFO: renamed from: g */
    public static final List m37956g(C8966i c8966i, UUID appCallId) {
        List<AbstractC8965h> listM38395h;
        Bundle bundle;
        Intrinsics.checkNotNullParameter(appCallId, "appCallId");
        if (c8966i == null || (listM38395h = c8966i.m38395h()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (AbstractC8965h abstractC8965h : listM38395h) {
            C6115K.a aVarM37954e = f33224a.m37954e(appCallId, abstractC8965h);
            if (aVarM37954e == null) {
                bundle = null;
            } else {
                arrayList.add(aVarM37954e);
                bundle = new Bundle();
                bundle.putString("type", abstractC8965h.mo38389b().name());
                bundle.putString("uri", aVarM37954e.m25964b());
            }
            if (bundle != null) {
                arrayList2.add(bundle);
            }
        }
        C6115K.m25952a(arrayList);
        return arrayList2;
    }

    /* JADX INFO: renamed from: h */
    public static final String m37957h(Bundle result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return result.containsKey("completionGesture") ? result.getString("completionGesture") : result.getString("com.facebook.platform.extra.COMPLETION_GESTURE");
    }

    /* JADX INFO: renamed from: i */
    public static final List m37958i(C8968k c8968k, UUID appCallId) {
        List listM38417h;
        Intrinsics.checkNotNullParameter(appCallId, "appCallId");
        if (c8968k == null || (listM38417h = c8968k.m38417h()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listM38417h.iterator();
        while (it.hasNext()) {
            C6115K.a aVarM37954e = f33224a.m37954e(appCallId, (C8967j) it.next());
            if (aVarM37954e != null) {
                arrayList.add(aVarM37954e);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C6115K.a) it2.next()).m25964b());
        }
        C6115K.m25952a(arrayList);
        return arrayList2;
    }

    /* JADX INFO: renamed from: j */
    public static final String m37959j(Bundle result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.containsKey("postId")) {
            return result.getString("postId");
        }
        return result.containsKey("com.facebook.platform.extra.POST_ID") ? result.getString("com.facebook.platform.extra.POST_ID") : result.getString("post_id");
    }

    /* JADX INFO: renamed from: k */
    public static final AbstractC8868g m37960k(InterfaceC5078v interfaceC5078v) {
        return new a(interfaceC5078v);
    }

    /* JADX INFO: renamed from: l */
    public static final Bundle m37961l(C8969l c8969l, UUID appCallId) {
        Intrinsics.checkNotNullParameter(appCallId, "appCallId");
        if (c8969l == null || c8969l.m38430k() == null) {
            return null;
        }
        new ArrayList().add(c8969l.m38430k());
        C6115K.a aVarM37954e = f33224a.m37954e(appCallId, c8969l.m38430k());
        if (aVarM37954e == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("uri", aVarM37954e.m25964b());
        String strM37963n = m37963n(aVarM37954e.m25967e());
        if (strM37963n != null) {
            C6124U.m26121t0(bundle, "extension", strM37963n);
        }
        C6115K.m25952a(CollectionsKt.m34519e(aVarM37954e));
        return bundle;
    }

    /* JADX INFO: renamed from: m */
    public static final Bundle m37962m(C8961d c8961d, UUID appCallId) {
        C8959b c8959bM38351j;
        Intrinsics.checkNotNullParameter(appCallId, "appCallId");
        if (c8961d == null || (c8959bM38351j = c8961d.m38351j()) == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        for (String str : c8959bM38351j.m38311d()) {
            C6115K.a aVarM37953d = f33224a.m37953d(appCallId, c8959bM38351j.m38310c(str), c8959bM38351j.m38309b(str));
            if (aVarM37953d != null) {
                arrayList.add(aVarM37953d);
                bundle.putString(str, aVarM37953d.m25964b());
            }
        }
        C6115K.m25952a(arrayList);
        return bundle;
    }

    /* JADX INFO: renamed from: n */
    public static final String m37963n(Uri uri) {
        if (uri == null) {
            return null;
        }
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
        int iI0 = StringsKt.m34898i0(string, '.', 0, false, 6, null);
        if (iI0 == -1) {
            return null;
        }
        String strSubstring = string.substring(iI0);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: o */
    public static final String m37964o(C8971n c8971n, UUID appCallId) {
        C8970m c8970mM38444k;
        Uri uriM38433c;
        Intrinsics.checkNotNullParameter(appCallId, "appCallId");
        if (c8971n == null || (c8970mM38444k = c8971n.m38444k()) == null || (uriM38433c = c8970mM38444k.m38433c()) == null) {
            return null;
        }
        C6115K.a aVarM25956e = C6115K.m25956e(appCallId, uriM38433c);
        C6115K.m25952a(CollectionsKt.m34519e(aVarM25956e));
        return aVarM25956e.m25964b();
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m37965p(int i10, int i11, Intent intent, AbstractC8868g abstractC8868g) {
        C6130a c6130aM37952c = f33224a.m37952c(i10, i11, intent);
        if (c6130aM37952c == null) {
            return false;
        }
        C6115K.m25954c(c6130aM37952c.m26202c());
        if (abstractC8868g == null) {
            return true;
        }
        C5106z c5106zM26001v = intent != null ? C6117M.m26001v(C6117M.m26000u(intent)) : null;
        if (c5106zM26001v == null) {
            abstractC8868g.mo37903c(c6130aM37952c, intent != null ? C6117M.m25972C(intent) : null);
        } else if (c5106zM26001v instanceof C4305B) {
            abstractC8868g.mo37901a(c6130aM37952c);
        } else {
            abstractC8868g.mo37902b(c6130aM37952c, c5106zM26001v);
        }
        return true;
    }

    /* JADX INFO: renamed from: q */
    public static final void m37966q(InterfaceC5078v interfaceC5078v) {
        f33224a.m37969t("cancelled", null);
        if (interfaceC5078v != null) {
            interfaceC5078v.onCancel();
        }
    }

    /* JADX INFO: renamed from: r */
    public static final void m37967r(InterfaceC5078v interfaceC5078v, C5106z ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        f33224a.m37969t(Constants.IPC_BUNDLE_KEY_SEND_ERROR, ex.getMessage());
        if (interfaceC5078v != null) {
            interfaceC5078v.mo22012a(ex);
        }
    }

    /* JADX INFO: renamed from: s */
    public static final void m37968s(InterfaceC5078v interfaceC5078v, String str) {
        f33224a.m37969t("succeeded", null);
        if (interfaceC5078v != null) {
            interfaceC5078v.onSuccess(new C8718b(str));
        }
    }

    /* JADX INFO: renamed from: t */
    private final void m37969t(String str, String str2) {
        C6797P c6797p = new C6797P(C4322M.m19014m());
        Bundle bundle = new Bundle();
        bundle.putString("fb_share_dialog_outcome", str);
        if (str2 != null) {
            bundle.putString("error_message", str2);
        }
        c6797p.m29723g("fb_share_dialog_result", bundle);
    }

    /* JADX INFO: renamed from: u */
    public static final C4326Q m37970u(C4335a c4335a, Uri imageUri, C4326Q.b bVar) {
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        String path = imageUri.getPath();
        if (C6124U.m26087c0(imageUri) && path != null) {
            return m37971v(c4335a, new File(path), bVar);
        }
        if (!C6124U.m26081Z(imageUri)) {
            throw new C5106z("The image Uri must be either a file:// or content:// Uri");
        }
        C4326Q.f fVar = new C4326Q.f(imageUri, "image/png");
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("file", fVar);
        return new C4326Q(c4335a, "me/staging_resources", bundle, EnumC4332X.POST, bVar, null, 32, null);
    }

    /* JADX INFO: renamed from: v */
    public static final C4326Q m37971v(C4335a c4335a, File file, C4326Q.b bVar) {
        C4326Q.f fVar = new C4326Q.f(ParcelFileDescriptor.open(file, 268435456), "image/png");
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("file", fVar);
        return new C4326Q(c4335a, "me/staging_resources", bundle, EnumC4332X.POST, bVar, null, 32, null);
    }

    /* JADX INFO: renamed from: w */
    public static final void m37972w(final int i10, InterfaceC4473r interfaceC4473r, final InterfaceC5078v interfaceC5078v) {
        if (!(interfaceC4473r instanceof C6135e)) {
            throw new C5106z("Unexpected CallbackManager, please use the provided Factory.");
        }
        ((C6135e) interfaceC4473r).m26243c(i10, new C6135e.a() { // from class: r4.k
            @Override // p366e3.C6135e.a
            /* JADX INFO: renamed from: a */
            public final boolean mo26244a(int i11, Intent intent) {
                return C8874m.m37973x(i10, interfaceC5078v, i11, intent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final boolean m37973x(int i10, InterfaceC5078v interfaceC5078v, int i11, Intent intent) {
        return m37965p(i10, i11, intent, m37960k(interfaceC5078v));
    }

    /* JADX INFO: renamed from: y */
    public static final void m37974y(final int i10) {
        C6135e.f23252b.m26248c(i10, new C6135e.a() { // from class: r4.l
            @Override // p366e3.C6135e.a
            /* JADX INFO: renamed from: a */
            public final boolean mo26244a(int i11, Intent intent) {
                return C8874m.m37975z(i10, i11, intent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final boolean m37975z(int i10, int i11, Intent intent) {
        return m37965p(i10, i11, intent, m37960k(null));
    }
}
