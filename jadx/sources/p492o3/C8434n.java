package p492o3;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.AbstractActivityC3701j;
import com.facebook.C4335a;
import com.facebook.EnumC4458l;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Collection;
import java.util.Date;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o3.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C8434n extends AbstractC8405F {

    /* JADX INFO: renamed from: f */
    private static ScheduledThreadPoolExecutor f32034f;

    /* JADX INFO: renamed from: d */
    private final String f32035d;

    /* JADX INFO: renamed from: e */
    public static final b f32033e = new b(null);
    public static final Parcelable.Creator<C8434n> CREATOR = new a();

    /* JADX INFO: renamed from: o3.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C8434n createFromParcel(Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new C8434n(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C8434n[] newArray(int i10) {
            return new C8434n[i10];
        }
    }

    /* JADX INFO: renamed from: o3.n$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final synchronized ScheduledThreadPoolExecutor m36482a() {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;
            try {
                if (C8434n.f32034f == null) {
                    C8434n.f32034f = new ScheduledThreadPoolExecutor(1);
                }
                scheduledThreadPoolExecutor = C8434n.f32034f;
                if (scheduledThreadPoolExecutor == null) {
                    Intrinsics.m34635t("backgroundExecutor");
                    scheduledThreadPoolExecutor = null;
                }
            } catch (Throwable th) {
                throw th;
            }
            return scheduledThreadPoolExecutor;
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8434n(C8442v loginClient) {
        super(loginClient);
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        this.f32035d = "device_auth";
    }

    /* JADX INFO: renamed from: v */
    private final void m36475v(C8442v.e eVar) {
        AbstractActivityC3701j abstractActivityC3701jM36521j = m36346d().m36521j();
        if (abstractActivityC3701jM36521j == null || abstractActivityC3701jM36521j.isFinishing()) {
            return;
        }
        C8433m c8433mM36476r = m36476r();
        c8433mM36476r.show(abstractActivityC3701jM36521j.getSupportFragmentManager(), "login_with_facebook");
        c8433mM36476r.m36450K(eVar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // p492o3.AbstractC8405F
    /* JADX INFO: renamed from: f */
    public String mo36348f() {
        return this.f32035d;
    }

    @Override // p492o3.AbstractC8405F
    /* JADX INFO: renamed from: o */
    public int mo36357o(C8442v.e request) {
        Intrinsics.checkNotNullParameter(request, "request");
        m36475v(request);
        return 1;
    }

    /* JADX INFO: renamed from: r */
    protected C8433m m36476r() {
        return new C8433m();
    }

    /* JADX INFO: renamed from: s */
    public void m36477s() {
        m36346d().m36520h(C8442v.f.f32102o.m36580a(m36346d().m36526p(), "User canceled log in."));
    }

    /* JADX INFO: renamed from: t */
    public void m36478t(Exception ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        m36346d().m36520h(C8442v.f.c.m36579d(C8442v.f.f32102o, m36346d().m36526p(), null, ex.getMessage(), null, 8, null));
    }

    /* JADX INFO: renamed from: u */
    public void m36479u(String accessToken, String applicationId, String userId, Collection collection, Collection collection2, Collection collection3, EnumC4458l enumC4458l, Date date, Date date2, Date date3) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        m36346d().m36520h(C8442v.f.f32102o.m36583e(m36346d().m36526p(), new C4335a(accessToken, applicationId, userId, collection, collection2, collection3, enumC4458l, date, date2, date3, null, UserVerificationMethods.USER_VERIFY_ALL, null)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected C8434n(Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f32035d = "device_auth";
    }
}
