package p492o3;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.AbstractActivityC3701j;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC3696e;
import com.facebook.AsyncTaskC4329U;
import com.facebook.C4306C;
import com.facebook.C4322M;
import com.facebook.C4326Q;
import com.facebook.C4331W;
import com.facebook.C4335a;
import com.facebook.C5106z;
import com.facebook.EnumC4332X;
import com.facebook.EnumC4458l;
import com.facebook.FacebookActivity;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.EnumSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.C8014J;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p050E1.AbstractC0506c;
import p050E1.AbstractC0507d;
import p050E1.AbstractC0508e;
import p050E1.AbstractC0509f;
import p266W1.C2749a;
import p366e3.C6105A;
import p366e3.C6124U;
import p366e3.C6125V;
import p366e3.C6153w;
import p366e3.EnumC6121Q;
import p415i1.C6797P;

/* JADX INFO: renamed from: o3.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u001f2\u00020\u0001:\u0003GKNB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020#H\u0014¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020'2\u0006\u0010$\u001a\u00020#H\u0015¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00122\u0006\u0010+\u001a\u00020*H\u0014¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0012H\u0014¢\u0006\u0004\b.\u0010\u0003J\u000f\u0010/\u001a\u00020#H\u0014¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u00122\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0012H\u0002¢\u0006\u0004\b5\u0010\u0003J\u000f\u00106\u001a\u00020\u0012H\u0002¢\u0006\u0004\b6\u0010\u0003JC\u0010?\u001a\u00020\u00122\u0006\u00107\u001a\u00020\u001e2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\u001e2\u0006\u0010;\u001a\u00020\u001e2\b\u0010=\u001a\u0004\u0018\u00010<2\b\u0010>\u001a\u0004\u0018\u00010<H\u0002¢\u0006\u0004\b?\u0010@J)\u0010C\u001a\u00020\u00122\u0006\u0010:\u001a\u00020\u001e2\u0006\u0010B\u001a\u00020A2\b\u0010>\u001a\u0004\u0018\u00010AH\u0002¢\u0006\u0004\bC\u0010DJ;\u0010E\u001a\u00020\u00122\u0006\u00107\u001a\u00020\u001e2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\u001e2\b\u0010=\u001a\u0004\u0018\u00010<2\b\u0010>\u001a\u0004\u0018\u00010<H\u0002¢\u0006\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010M\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010O\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010LR\u0018\u0010S\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010[\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u001c\u0010_\u001a\b\u0012\u0002\b\u0003\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010d\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010f\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010cR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010l\u001a\u00020i8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bj\u0010k¨\u0006m"}, m34231d2 = {"Lo3/m;", "Landroidx/fragment/app/e;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/DialogInterface;", "dialog", "", "onDismiss", "(Landroid/content/DialogInterface;)V", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "onDestroyView", "Lo3/v$e;", "request", "K", "(Lo3/v$e;)V", "", "", "r", "()Ljava/util/Map;", "t", "()Ljava/lang/String;", "", "isSmartLogin", "w", "(Z)Landroid/view/View;", "", "u", "(Z)I", "Lcom/facebook/z;", "ex", "A", "(Lcom/facebook/z;)V", "z", "y", "()Z", "Lo3/m$c;", "currentRequestState", "J", "(Lo3/m$c;)V", "D", "H", "userId", "Lo3/m$b;", "permissions", "accessToken", AppMeasurementSdk.ConditionalUserProperty.NAME, "Ljava/util/Date;", "expirationTime", "dataAccessExpirationTime", "E", "(Ljava/lang/String;Lo3/m$b;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;)V", "", "expiresIn", "B", "(Ljava/lang/String;JLjava/lang/Long;)V", "s", "(Ljava/lang/String;Lo3/m$b;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;)V", "a", "Landroid/view/View;", "progressBar", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "confirmationCode", "c", "instructions", "Lo3/n;", "d", "Lo3/n;", "deviceAuthMethodHandler", "Ljava/util/concurrent/atomic/AtomicBoolean;", "e", "Ljava/util/concurrent/atomic/AtomicBoolean;", "completed", "Lcom/facebook/U;", "f", "Lcom/facebook/U;", "currentGraphRequestPoll", "Ljava/util/concurrent/ScheduledFuture;", "i", "Ljava/util/concurrent/ScheduledFuture;", "scheduledPoll", "n", "Lo3/m$c;", "o", "Z", "isBeingDestroyed", "p", "isRetry", "q", "Lo3/v$e;", "Lcom/facebook/Q;", "v", "()Lcom/facebook/Q;", "pollRequest", "facebook-common_release"}, m34232k = 1, m34233mv = {1, 8, 0}, m34235xi = 48)
public class C8433m extends DialogInterfaceOnCancelListenerC3696e {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: s */
    private static final String f32009s = "device/login";

    /* JADX INFO: renamed from: t */
    private static final String f32010t = "device/login_status";

    /* JADX INFO: renamed from: u */
    private static final int f32011u = 1349174;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private View progressBar;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private TextView confirmationCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private TextView instructions;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private C8434n deviceAuthMethodHandler;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final AtomicBoolean completed = new AtomicBoolean();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private volatile AsyncTaskC4329U currentGraphRequestPoll;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private volatile ScheduledFuture scheduledPoll;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private volatile c currentRequestState;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private boolean isBeingDestroyed;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private boolean isRetry;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private C8442v.e request;

    /* JADX INFO: renamed from: o3.m$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final b m36458b(JSONObject jSONObject) throws JSONException {
            String strOptString;
            JSONArray jSONArray = jSONObject.getJSONObject("permissions").getJSONArray(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
                String permission = jSONObjectOptJSONObject.optString("permission");
                Intrinsics.checkNotNullExpressionValue(permission, "permission");
                if (permission.length() != 0 && !Intrinsics.m34617b(permission, "installed") && (strOptString = jSONObjectOptJSONObject.optString("status")) != null) {
                    int iHashCode = strOptString.hashCode();
                    if (iHashCode != -1309235419) {
                        if (iHashCode != 280295099) {
                            if (iHashCode == 568196142 && strOptString.equals("declined")) {
                                arrayList2.add(permission);
                            }
                        } else if (strOptString.equals("granted")) {
                            arrayList.add(permission);
                        }
                    } else if (strOptString.equals("expired")) {
                        arrayList3.add(permission);
                    }
                }
            }
            return new b(arrayList, arrayList2, arrayList3);
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o3.m$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b {

        /* JADX INFO: renamed from: a */
        private List f32023a;

        /* JADX INFO: renamed from: b */
        private List f32024b;

        /* JADX INFO: renamed from: c */
        private List f32025c;

        public b(List grantedPermissions, List declinedPermissions, List expiredPermissions) {
            Intrinsics.checkNotNullParameter(grantedPermissions, "grantedPermissions");
            Intrinsics.checkNotNullParameter(declinedPermissions, "declinedPermissions");
            Intrinsics.checkNotNullParameter(expiredPermissions, "expiredPermissions");
            this.f32023a = grantedPermissions;
            this.f32024b = declinedPermissions;
            this.f32025c = expiredPermissions;
        }

        /* JADX INFO: renamed from: a */
        public final List m36459a() {
            return this.f32024b;
        }

        /* JADX INFO: renamed from: b */
        public final List m36460b() {
            return this.f32025c;
        }

        /* JADX INFO: renamed from: c */
        public final List m36461c() {
            return this.f32023a;
        }
    }

    /* JADX INFO: renamed from: o3.m$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c implements Parcelable {

        /* JADX INFO: renamed from: a */
        private String f32027a;

        /* JADX INFO: renamed from: b */
        private String f32028b;

        /* JADX INFO: renamed from: c */
        private String f32029c;

        /* JADX INFO: renamed from: d */
        private long f32030d;

        /* JADX INFO: renamed from: e */
        private long f32031e;

        /* JADX INFO: renamed from: f */
        public static final b f32026f = new b(null);
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: o3.m$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public c createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new c(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c[] newArray(int i10) {
                return new c[i10];
            }
        }

        /* JADX INFO: renamed from: o3.m$c$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b {
            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private b() {
            }
        }

        public c() {
        }

        /* JADX INFO: renamed from: a */
        public final String m36462a() {
            return this.f32027a;
        }

        /* JADX INFO: renamed from: b */
        public final long m36463b() {
            return this.f32030d;
        }

        /* JADX INFO: renamed from: c */
        public final String m36464c() {
            return this.f32029c;
        }

        /* JADX INFO: renamed from: d */
        public final String m36465d() {
            return this.f32028b;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* JADX INFO: renamed from: e */
        public final void m36466e(long j10) {
            this.f32030d = j10;
        }

        /* JADX INFO: renamed from: f */
        public final void m36467f(long j10) {
            this.f32031e = j10;
        }

        /* JADX INFO: renamed from: g */
        public final void m36468g(String str) {
            this.f32029c = str;
        }

        /* JADX INFO: renamed from: h */
        public final void m36469h(String str) {
            this.f32028b = str;
            C8014J c8014j = C8014J.f30729a;
            String str2 = String.format(Locale.ENGLISH, "https://facebook.com/device?user_code=%1$s&qr=1", Arrays.copyOf(new Object[]{str}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(locale, format, *args)");
            this.f32027a = str2;
        }

        /* JADX INFO: renamed from: i */
        public final boolean m36470i() {
            return this.f32031e != 0 && (new Date().getTime() - this.f32031e) - (this.f32030d * 1000) < 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int i10) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.f32027a);
            dest.writeString(this.f32028b);
            dest.writeString(this.f32029c);
            dest.writeLong(this.f32030d);
            dest.writeLong(this.f32031e);
        }

        protected c(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            this.f32027a = parcel.readString();
            this.f32028b = parcel.readString();
            this.f32029c = parcel.readString();
            this.f32030d = parcel.readLong();
            this.f32031e = parcel.readLong();
        }
    }

    /* JADX INFO: renamed from: o3.m$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends Dialog {
        d(AbstractActivityC3701j abstractActivityC3701j, int i10) {
            super(abstractActivityC3701j, i10);
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
            if (C8433m.this.m36455y()) {
                super.onBackPressed();
            }
        }
    }

    /* JADX INFO: renamed from: B */
    private final void m36428B(final String accessToken, long expiresIn, Long dataAccessExpirationTime) {
        Bundle bundle = new Bundle();
        bundle.putString("fields", "id,permissions,name");
        Date date = null;
        Date date2 = expiresIn != 0 ? new Date(new Date().getTime() + (expiresIn * 1000)) : null;
        if ((dataAccessExpirationTime == null || dataAccessExpirationTime.longValue() != 0) && dataAccessExpirationTime != null) {
            date = new Date(dataAccessExpirationTime.longValue() * 1000);
        }
        final Date date3 = date;
        final Date date4 = date2;
        C4326Q c4326qM19111x = C4326Q.f17270n.m19111x(new C4335a(accessToken, C4322M.m19015n(), "0", null, null, null, null, date2, null, date3, null, UserVerificationMethods.USER_VERIFY_ALL, null), "me", new C4326Q.b() { // from class: o3.j
            @Override // com.facebook.C4326Q.b
            /* JADX INFO: renamed from: a */
            public final void mo19030a(C4331W c4331w) {
                C8433m.m36429C(this.f31997a, accessToken, date4, date3, c4331w);
            }
        });
        c4326qM19111x.m19055I(EnumC4332X.GET);
        c4326qM19111x.m19056J(bundle);
        c4326qM19111x.m19060l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final void m36429C(C8433m this$0, String accessToken, Date date, Date date2, C4331W response) {
        JSONException jSONException;
        EnumSet enumSetM26360x;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(accessToken, "$accessToken");
        Intrinsics.checkNotNullParameter(response, "response");
        if (this$0.completed.get()) {
            return;
        }
        C4306C c4306cM19158b = response.m19158b();
        if (c4306cM19158b != null) {
            C5106z c5106zM18950h = c4306cM19158b.m18950h();
            if (c5106zM18950h == null) {
                c5106zM18950h = new C5106z();
            }
            this$0.m36449A(c5106zM18950h);
            return;
        }
        try {
            JSONObject jSONObjectM19159c = response.m19159c();
            if (jSONObjectM19159c == null) {
                try {
                    jSONObjectM19159c = new JSONObject();
                } catch (JSONException e10) {
                    jSONException = e10;
                    this$0.m36449A(new C5106z(jSONException));
                    return;
                }
            }
            String string = jSONObjectM19159c.getString("id");
            Intrinsics.checkNotNullExpressionValue(string, "jsonObject.getString(\"id\")");
            b bVarM36458b = INSTANCE.m36458b(jSONObjectM19159c);
            String string2 = jSONObjectM19159c.getString(AppMeasurementSdk.ConditionalUserProperty.NAME);
            Intrinsics.checkNotNullExpressionValue(string2, "jsonObject.getString(\"name\")");
            c cVar = this$0.currentRequestState;
            if (cVar != null) {
                C2749a.m10672a(cVar.m36465d());
            }
            C6153w c6153wM25899f = C6105A.m25899f(C4322M.m19015n());
            if (!Intrinsics.m34617b((c6153wM25899f == null || (enumSetM26360x = c6153wM25899f.m26360x()) == null) ? null : Boolean.valueOf(enumSetM26360x.contains(EnumC6121Q.RequireConfirm)), Boolean.TRUE) || this$0.isRetry) {
                this$0.m36446s(string, bVarM36458b, accessToken, date, date2);
            } else {
                this$0.isRetry = true;
                this$0.m36431E(string, bVarM36458b, accessToken, string2, date, date2);
            }
        } catch (JSONException e11) {
            jSONException = e11;
        }
    }

    /* JADX INFO: renamed from: D */
    private final void m36430D() {
        c cVar = this.currentRequestState;
        if (cVar != null) {
            cVar.m36467f(new Date().getTime());
        }
        this.currentGraphRequestPoll = m36447v().m19060l();
    }

    /* JADX INFO: renamed from: E */
    private final void m36431E(final String userId, final b permissions, final String accessToken, String name, final Date expirationTime, final Date dataAccessExpirationTime) {
        String string = getResources().getString(AbstractC0508e.f1661g);
        Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.st…login_confirmation_title)");
        String string2 = getResources().getString(AbstractC0508e.f1660f);
        Intrinsics.checkNotNullExpressionValue(string2, "resources.getString(R.st…confirmation_continue_as)");
        String string3 = getResources().getString(AbstractC0508e.f1659e);
        Intrinsics.checkNotNullExpressionValue(string3, "resources.getString(R.st…ogin_confirmation_cancel)");
        C8014J c8014j = C8014J.f30729a;
        String str = String.format(string2, Arrays.copyOf(new Object[]{name}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setMessage(string).setCancelable(true).setNegativeButton(str, new DialogInterface.OnClickListener() { // from class: o3.k
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                C8433m.m36432F(this.f32001a, userId, permissions, accessToken, expirationTime, dataAccessExpirationTime, dialogInterface, i10);
            }
        }).setPositiveButton(string3, new DialogInterface.OnClickListener() { // from class: o3.l
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                C8433m.m36433G(this.f32007a, dialogInterface, i10);
            }
        });
        builder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final void m36432F(C8433m this$0, String userId, b permissions, String accessToken, Date date, Date date2, DialogInterface dialogInterface, int i10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(userId, "$userId");
        Intrinsics.checkNotNullParameter(permissions, "$permissions");
        Intrinsics.checkNotNullParameter(accessToken, "$accessToken");
        this$0.m36446s(userId, permissions, accessToken, date, date2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final void m36433G(C8433m this$0, DialogInterface dialogInterface, int i10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        View viewM36454w = this$0.m36454w(false);
        Dialog dialog = this$0.getDialog();
        if (dialog != null) {
            dialog.setContentView(viewM36454w);
        }
        C8442v.e eVar = this$0.request;
        if (eVar != null) {
            this$0.m36450K(eVar);
        }
    }

    /* JADX INFO: renamed from: H */
    private final void m36434H() {
        c cVar = this.currentRequestState;
        Long lValueOf = cVar != null ? Long.valueOf(cVar.m36463b()) : null;
        if (lValueOf != null) {
            this.scheduledPoll = C8434n.f32033e.m36482a().schedule(new Runnable() { // from class: o3.g
                @Override // java.lang.Runnable
                public final void run() {
                    C8433m.m36435I(this.f31994a);
                }
            }, lValueOf.longValue(), TimeUnit.SECONDS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final void m36435I(C8433m this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m36430D();
    }

    /* JADX INFO: renamed from: J */
    private final void m36436J(c currentRequestState) {
        this.currentRequestState = currentRequestState;
        TextView textView = this.confirmationCode;
        View view = null;
        if (textView == null) {
            Intrinsics.m34635t("confirmationCode");
            textView = null;
        }
        textView.setText(currentRequestState.m36465d());
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), C2749a.m10674c(currentRequestState.m36462a()));
        TextView textView2 = this.instructions;
        if (textView2 == null) {
            Intrinsics.m34635t("instructions");
            textView2 = null;
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, bitmapDrawable, (Drawable) null, (Drawable) null);
        TextView textView3 = this.confirmationCode;
        if (textView3 == null) {
            Intrinsics.m34635t("confirmationCode");
            textView3 = null;
        }
        textView3.setVisibility(0);
        View view2 = this.progressBar;
        if (view2 == null) {
            Intrinsics.m34635t("progressBar");
        } else {
            view = view2;
        }
        view.setVisibility(8);
        if (!this.isRetry && C2749a.m10677f(currentRequestState.m36465d())) {
            new C6797P(getContext()).m29722f("fb_smart_login_service");
        }
        if (currentRequestState.m36470i()) {
            m36434H();
        } else {
            m36430D();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final void m36437L(C8433m this$0, C4331W response) {
        C5106z c5106z;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(response, "response");
        if (this$0.isBeingDestroyed) {
            return;
        }
        if (response.m19158b() != null) {
            C4306C c4306cM19158b = response.m19158b();
            if (c4306cM19158b == null || (c5106z = c4306cM19158b.m18950h()) == null) {
                c5106z = new C5106z();
            }
            this$0.m36449A(c5106z);
            return;
        }
        JSONObject jSONObjectM19159c = response.m19159c();
        if (jSONObjectM19159c == null) {
            jSONObjectM19159c = new JSONObject();
        }
        c cVar = new c();
        try {
            cVar.m36469h(jSONObjectM19159c.getString("user_code"));
            cVar.m36468g(jSONObjectM19159c.getString("code"));
            cVar.m36466e(jSONObjectM19159c.getLong("interval"));
            this$0.m36436J(cVar);
        } catch (JSONException e10) {
            this$0.m36449A(new C5106z(e10));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final void m36445q(C8433m this$0, C4331W response) {
        C5106z c5106z;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(response, "response");
        if (this$0.completed.get()) {
            return;
        }
        C4306C c4306cM19158b = response.m19158b();
        if (c4306cM19158b == null) {
            try {
                JSONObject jSONObjectM19159c = response.m19159c();
                if (jSONObjectM19159c == null) {
                    jSONObjectM19159c = new JSONObject();
                }
                String string = jSONObjectM19159c.getString("access_token");
                Intrinsics.checkNotNullExpressionValue(string, "resultObject.getString(\"access_token\")");
                this$0.m36428B(string, jSONObjectM19159c.getLong("expires_in"), Long.valueOf(jSONObjectM19159c.optLong("data_access_expiration_time")));
                return;
            } catch (JSONException e10) {
                this$0.m36449A(new C5106z(e10));
                return;
            }
        }
        int iM18954l = c4306cM19158b.m18954l();
        if (iM18954l == f32011u || iM18954l == 1349172) {
            this$0.m36434H();
            return;
        }
        if (iM18954l == 1349152) {
            c cVar = this$0.currentRequestState;
            if (cVar != null) {
                C2749a.m10672a(cVar.m36465d());
            }
            C8442v.e eVar = this$0.request;
            if (eVar != null) {
                this$0.m36450K(eVar);
                return;
            } else {
                this$0.m36456z();
                return;
            }
        }
        if (iM18954l == 1349173) {
            this$0.m36456z();
            return;
        }
        C4306C c4306cM19158b2 = response.m19158b();
        if (c4306cM19158b2 == null || (c5106z = c4306cM19158b2.m18950h()) == null) {
            c5106z = new C5106z();
        }
        this$0.m36449A(c5106z);
    }

    /* JADX INFO: renamed from: s */
    private final void m36446s(String userId, b permissions, String accessToken, Date expirationTime, Date dataAccessExpirationTime) {
        C8434n c8434n = this.deviceAuthMethodHandler;
        if (c8434n != null) {
            c8434n.m36479u(accessToken, C4322M.m19015n(), userId, permissions.m36461c(), permissions.m36459a(), permissions.m36460b(), EnumC4458l.DEVICE_AUTH, expirationTime, null, dataAccessExpirationTime);
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* JADX INFO: renamed from: v */
    private final C4326Q m36447v() {
        Bundle bundle = new Bundle();
        c cVar = this.currentRequestState;
        bundle.putString("code", cVar != null ? cVar.m36464c() : null);
        bundle.putString("access_token", m36452t());
        return C4326Q.f17270n.m19098B(null, f32010t, bundle, new C4326Q.b() { // from class: o3.h
            @Override // com.facebook.C4326Q.b
            /* JADX INFO: renamed from: a */
            public final void mo19030a(C4331W c4331w) {
                C8433m.m36445q(this.f31995a, c4331w);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final void m36448x(C8433m this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m36456z();
    }

    /* JADX INFO: renamed from: A */
    protected void m36449A(C5106z ex) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        if (this.completed.compareAndSet(false, true)) {
            c cVar = this.currentRequestState;
            if (cVar != null) {
                C2749a.m10672a(cVar.m36465d());
            }
            C8434n c8434n = this.deviceAuthMethodHandler;
            if (c8434n != null) {
                c8434n.m36478t(ex);
            }
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public void m36450K(C8442v.e request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.request = request;
        Bundle bundle = new Bundle();
        bundle.putString("scope", TextUtils.join(",", request.m36563q()));
        C6124U.m26121t0(bundle, "redirect_uri", request.m36556j());
        C6124U.m26121t0(bundle, "target_user_id", request.m36555i());
        bundle.putString("access_token", m36452t());
        Map mapM36451r = m36451r();
        bundle.putString("device_info", C2749a.m10675d(mapM36451r != null ? AbstractC7944L.m34346v(mapM36451r) : null));
        C4326Q.f17270n.m19098B(null, f32009s, bundle, new C4326Q.b() { // from class: o3.i
            @Override // com.facebook.C4326Q.b
            /* JADX INFO: renamed from: a */
            public final void mo19030a(C4331W c4331w) {
                C8433m.m36437L(this.f31996a, c4331w);
            }
        }).m19060l();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC3696e
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        d dVar = new d(requireActivity(), AbstractC0509f.f1663b);
        dVar.setContentView(m36454w(C2749a.m10676e() && !this.isRetry));
        return dVar;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        c cVar;
        C8442v c8442vM36601o;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        AbstractActivityC3701j abstractActivityC3701jRequireActivity = requireActivity();
        Intrinsics.m34620e(abstractActivityC3701jRequireActivity, "null cannot be cast to non-null type com.facebook.FacebookActivity");
        C8446z c8446z = (C8446z) ((FacebookActivity) abstractActivityC3701jRequireActivity).getCurrentFragment();
        this.deviceAuthMethodHandler = (C8434n) ((c8446z == null || (c8442vM36601o = c8446z.m36601o()) == null) ? null : c8442vM36601o.m36522k());
        if (savedInstanceState != null && (cVar = (c) savedInstanceState.getParcelable("request_state")) != null) {
            m36436J(cVar);
        }
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC3696e, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.isBeingDestroyed = true;
        this.completed.set(true);
        super.onDestroyView();
        AsyncTaskC4329U asyncTaskC4329U = this.currentGraphRequestPoll;
        if (asyncTaskC4329U != null) {
            asyncTaskC4329U.cancel(true);
        }
        ScheduledFuture scheduledFuture = this.scheduledPoll;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC3696e, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.isBeingDestroyed) {
            return;
        }
        m36456z();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC3696e, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        if (this.currentRequestState != null) {
            outState.putParcelable("request_state", this.currentRequestState);
        }
    }

    /* JADX INFO: renamed from: r */
    public Map m36451r() {
        return null;
    }

    /* JADX INFO: renamed from: t */
    public String m36452t() {
        return C6125V.m26138b() + '|' + C6125V.m26139c();
    }

    /* JADX INFO: renamed from: u */
    protected int m36453u(boolean isSmartLogin) {
        return isSmartLogin ? AbstractC0507d.f1654d : AbstractC0507d.f1652b;
    }

    /* JADX INFO: renamed from: w */
    protected View m36454w(boolean isSmartLogin) {
        LayoutInflater layoutInflater = requireActivity().getLayoutInflater();
        Intrinsics.checkNotNullExpressionValue(layoutInflater, "requireActivity().layoutInflater");
        TextView textView = null;
        View viewInflate = layoutInflater.inflate(m36453u(isSmartLogin), (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflater.inflate(getLayo…esId(isSmartLogin), null)");
        View viewFindViewById = viewInflate.findViewById(AbstractC0506c.f1650f);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById(R.id.progress_bar)");
        this.progressBar = viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(AbstractC0506c.f1649e);
        Intrinsics.m34620e(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.confirmationCode = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(AbstractC0506c.f1645a);
        Intrinsics.m34620e(viewFindViewById3, "null cannot be cast to non-null type android.widget.Button");
        ((Button) viewFindViewById3).setOnClickListener(new View.OnClickListener() { // from class: o3.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C8433m.m36448x(this.f31993a, view);
            }
        });
        View viewFindViewById4 = viewInflate.findViewById(AbstractC0506c.f1646b);
        Intrinsics.m34620e(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView2 = (TextView) viewFindViewById4;
        this.instructions = textView2;
        if (textView2 == null) {
            Intrinsics.m34635t("instructions");
        } else {
            textView = textView2;
        }
        textView.setText(Html.fromHtml(getString(AbstractC0508e.f1655a)));
        return viewInflate;
    }

    /* JADX INFO: renamed from: y */
    protected boolean m36455y() {
        return true;
    }

    /* JADX INFO: renamed from: z */
    protected void m36456z() {
        if (this.completed.compareAndSet(false, true)) {
            c cVar = this.currentRequestState;
            if (cVar != null) {
                C2749a.m10672a(cVar.m36465d());
            }
            C8434n c8434n = this.deviceAuthMethodHandler;
            if (c8434n != null) {
                c8434n.m36477s();
            }
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }
}
