package p140L7;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p357d7.C6029j;
import p370e7.C6186r;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p523q7.AbstractC8761T;
import p523q7.C8760S;
import p523q7.C8762U;
import p523q7.C8770b;
import p523q7.InterfaceC8749G;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: L7.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m34231d2 = {"LL7/a;", "Lh7/c;", "<init>", "()V", "", "n", "()Ljava/lang/String;", "Lh7/e;", "e", "()Lh7/e;", "Landroid/content/Context;", "o", "()Landroid/content/Context;", "context", "expo-tracking-transparency_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C1359a extends AbstractC6740c {

    /* JADX INFO: renamed from: L7.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Function1 {
        public a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return C1359a.this.m5157n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final String m5157n() {
        return AdvertisingIdClient.getAdvertisingIdInfo(m5158o()).getId();
    }

    /* JADX INFO: renamed from: o */
    private final Context m5158o() throws C6029j {
        Context contextM10378z = mo29572a().m10378z();
        if (contextM10378z != null) {
            return contextM10378z;
        }
        throw new C6029j();
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("ExpoTrackingTransparency");
            C8770b[] c8770bArr = new C8770b[0];
            C8762U c8762u = C8762U.f32813a;
            C8760S c8760s = (C8760S) c8762u.m37531a().get(Object.class);
            if (c8760s == null) {
                InterfaceC8749G interfaceC8749GM37529a = AbstractC8761T.m37529a(Object.class);
                if (interfaceC8749GM37529a == null) {
                    interfaceC8749GM37529a = AbstractC8761T.m37530b(Object.class, null);
                }
                C8760S c8760s2 = new C8760S(interfaceC8749GM37529a);
                c8762u.m37531a().put(Object.class, c8760s2);
                c8760s = c8760s2;
            }
            c6741d.m29955p().put("getAdvertisingId", new C6186r("getAdvertisingId", c8770bArr, c8760s, new a()));
            return c6741d.m29564t();
        } finally {
            AbstractC9476a.m40300d();
        }
    }
}
