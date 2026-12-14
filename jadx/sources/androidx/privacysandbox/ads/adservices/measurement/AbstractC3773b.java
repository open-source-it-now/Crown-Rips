package androidx.privacysandbox.ads.adservices.measurement;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.view.InputEvent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p465m0.C8246b;
import p465m0.C8247c;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.measurement.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3773b {

    /* JADX INFO: renamed from: a */
    public static final a f15020a = new a(null);

    /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.measurement.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: androidx.privacysandbox.ads.adservices.measurement.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class C9560a extends AbstractC8033o implements Function1 {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Context f15021a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C9560a(Context context) {
                super(1);
                this.f15021a = context;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C3775d invoke(Context it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return new C3775d(this.f15021a);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC3773b m16365a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("AdServicesInfo.version=");
            C8246b c8246b = C8246b.f31210a;
            sb2.append(c8246b.m35301a());
            Log.d("MeasurementManager", sb2.toString());
            if (c8246b.m35301a() >= 5) {
                return new C3778g(context);
            }
            if (c8246b.m35302b() >= 9) {
                return (AbstractC3773b) C8247c.f31213a.m35305a(context, "MeasurementManager", new C9560a(context));
            }
            return null;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo16358a(AbstractC3772a abstractC3772a, InterfaceC8486c interfaceC8486c);

    /* JADX INFO: renamed from: b */
    public abstract Object mo16359b(InterfaceC8486c interfaceC8486c);

    /* JADX INFO: renamed from: c */
    public abstract Object mo16360c(Uri uri, InputEvent inputEvent, InterfaceC8486c interfaceC8486c);

    /* JADX INFO: renamed from: d */
    public abstract Object mo16361d(AbstractC3784m abstractC3784m, InterfaceC8486c interfaceC8486c);

    /* JADX INFO: renamed from: e */
    public abstract Object mo16362e(Uri uri, InterfaceC8486c interfaceC8486c);

    /* JADX INFO: renamed from: f */
    public abstract Object mo16363f(AbstractC3785n abstractC3785n, InterfaceC8486c interfaceC8486c);

    /* JADX INFO: renamed from: g */
    public abstract Object mo16364g(AbstractC3786o abstractC3786o, InterfaceC8486c interfaceC8486c);
}
