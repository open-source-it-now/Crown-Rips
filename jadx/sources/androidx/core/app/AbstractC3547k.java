package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.core.app.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3547k {

    /* JADX INFO: renamed from: androidx.core.app.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a {

        /* JADX INFO: renamed from: a */
        final Bundle f13903a;

        /* JADX INFO: renamed from: b */
        private IconCompat f13904b;

        /* JADX INFO: renamed from: c */
        private final AbstractC3555s[] f13905c;

        /* JADX INFO: renamed from: d */
        private final AbstractC3555s[] f13906d;

        /* JADX INFO: renamed from: e */
        private boolean f13907e;

        /* JADX INFO: renamed from: f */
        boolean f13908f;

        /* JADX INFO: renamed from: g */
        private final int f13909g;

        /* JADX INFO: renamed from: h */
        private final boolean f13910h;

        /* JADX INFO: renamed from: i */
        public int f13911i;

        /* JADX INFO: renamed from: j */
        public CharSequence f13912j;

        /* JADX INFO: renamed from: k */
        public PendingIntent f13913k;

        /* JADX INFO: renamed from: l */
        private boolean f13914l;

        public a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i10 != 0 ? IconCompat.m14623c(null, "", i10) : null, charSequence, pendingIntent);
        }

        /* JADX INFO: renamed from: a */
        public PendingIntent m14505a() {
            return this.f13913k;
        }

        /* JADX INFO: renamed from: b */
        public boolean m14506b() {
            return this.f13907e;
        }

        /* JADX INFO: renamed from: c */
        public Bundle m14507c() {
            return this.f13903a;
        }

        /* JADX INFO: renamed from: d */
        public IconCompat m14508d() {
            int i10;
            if (this.f13904b == null && (i10 = this.f13911i) != 0) {
                this.f13904b = IconCompat.m14623c(null, "", i10);
            }
            return this.f13904b;
        }

        /* JADX INFO: renamed from: e */
        public AbstractC3555s[] m14509e() {
            return this.f13905c;
        }

        /* JADX INFO: renamed from: f */
        public int m14510f() {
            return this.f13909g;
        }

        /* JADX INFO: renamed from: g */
        public boolean m14511g() {
            return this.f13908f;
        }

        /* JADX INFO: renamed from: h */
        public CharSequence m14512h() {
            return this.f13912j;
        }

        /* JADX INFO: renamed from: i */
        public boolean m14513i() {
            return this.f13914l;
        }

        /* JADX INFO: renamed from: j */
        public boolean m14514j() {
            return this.f13910h;
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, AbstractC3555s[] abstractC3555sArr, AbstractC3555s[] abstractC3555sArr2, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
            this.f13908f = true;
            this.f13904b = iconCompat;
            if (iconCompat != null && iconCompat.m14628g() == 2) {
                this.f13911i = iconCompat.m14626e();
            }
            this.f13912j = e.m14526d(charSequence);
            this.f13913k = pendingIntent;
            this.f13903a = bundle == null ? new Bundle() : bundle;
            this.f13905c = abstractC3555sArr;
            this.f13906d = abstractC3555sArr2;
            this.f13907e = z10;
            this.f13909g = i10;
            this.f13908f = z11;
            this.f13910h = z12;
            this.f13914l = z13;
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class b extends f {

        /* JADX INFO: renamed from: e */
        private IconCompat f13915e;

        /* JADX INFO: renamed from: f */
        private IconCompat f13916f;

        /* JADX INFO: renamed from: g */
        private boolean f13917g;

        /* JADX INFO: renamed from: h */
        private CharSequence f13918h;

        /* JADX INFO: renamed from: i */
        private boolean f13919i;

        /* JADX INFO: renamed from: androidx.core.app.k$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private static class a {
            /* JADX INFO: renamed from: a */
            static void m14519a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        /* JADX INFO: renamed from: androidx.core.app.k$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private static class C9552b {
            /* JADX INFO: renamed from: a */
            static void m14520a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }

            /* JADX INFO: renamed from: b */
            static void m14521b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            /* JADX INFO: renamed from: c */
            static void m14522c(Notification.BigPictureStyle bigPictureStyle, boolean z10) {
                bigPictureStyle.showBigPictureWhenCollapsed(z10);
            }
        }

        @Override // androidx.core.app.AbstractC3547k.f
        /* JADX INFO: renamed from: b */
        public void mo14515b(InterfaceC3545i interfaceC3545i) {
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(interfaceC3545i.mo14489a()).setBigContentTitle(this.f13970b);
            IconCompat iconCompat = this.f13915e;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    C9552b.m14520a(bigContentTitle, this.f13915e.m14634m(interfaceC3545i instanceof C3548l ? ((C3548l) interfaceC3545i).m14563e() : null));
                } else if (iconCompat.m14628g() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f13915e.m14625d());
                }
            }
            if (this.f13917g) {
                if (this.f13916f == null) {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                } else {
                    a.m14519a(bigContentTitle, this.f13916f.m14634m(interfaceC3545i instanceof C3548l ? ((C3548l) interfaceC3545i).m14563e() : null));
                }
            }
            if (this.f13972d) {
                bigContentTitle.setSummaryText(this.f13971c);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                C9552b.m14522c(bigContentTitle, this.f13919i);
                C9552b.m14521b(bigContentTitle, this.f13918h);
            }
        }

        @Override // androidx.core.app.AbstractC3547k.f
        /* JADX INFO: renamed from: c */
        protected String mo14516c() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        /* JADX INFO: renamed from: h */
        public b m14517h(Bitmap bitmap) {
            this.f13916f = bitmap == null ? null : IconCompat.m14622b(bitmap);
            this.f13917g = true;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public b m14518i(Bitmap bitmap) {
            this.f13915e = bitmap == null ? null : IconCompat.m14622b(bitmap);
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.k$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c extends f {

        /* JADX INFO: renamed from: e */
        private CharSequence f13920e;

        @Override // androidx.core.app.AbstractC3547k.f
        /* JADX INFO: renamed from: a */
        public void mo14523a(Bundle bundle) {
            super.mo14523a(bundle);
        }

        @Override // androidx.core.app.AbstractC3547k.f
        /* JADX INFO: renamed from: b */
        public void mo14515b(InterfaceC3545i interfaceC3545i) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(interfaceC3545i.mo14489a()).setBigContentTitle(this.f13970b).bigText(this.f13920e);
            if (this.f13972d) {
                bigTextStyleBigText.setSummaryText(this.f13971c);
            }
        }

        @Override // androidx.core.app.AbstractC3547k.f
        /* JADX INFO: renamed from: c */
        protected String mo14516c() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        /* JADX INFO: renamed from: h */
        public c m14524h(CharSequence charSequence) {
            this.f13920e = e.m14526d(charSequence);
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.k$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d {
        /* JADX INFO: renamed from: a */
        public static Notification.BubbleMetadata m14525a(d dVar) {
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.k$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class f {

        /* JADX INFO: renamed from: a */
        protected e f13969a;

        /* JADX INFO: renamed from: b */
        CharSequence f13970b;

        /* JADX INFO: renamed from: c */
        CharSequence f13971c;

        /* JADX INFO: renamed from: d */
        boolean f13972d = false;

        /* JADX INFO: renamed from: a */
        public void mo14523a(Bundle bundle) {
            if (this.f13972d) {
                bundle.putCharSequence("android.summaryText", this.f13971c);
            }
            CharSequence charSequence = this.f13970b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String strMo14516c = mo14516c();
            if (strMo14516c != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strMo14516c);
            }
        }

        /* JADX INFO: renamed from: b */
        public abstract void mo14515b(InterfaceC3545i interfaceC3545i);

        /* JADX INFO: renamed from: c */
        protected abstract String mo14516c();

        /* JADX INFO: renamed from: d */
        public RemoteViews m14556d(InterfaceC3545i interfaceC3545i) {
            return null;
        }

        /* JADX INFO: renamed from: e */
        public RemoteViews m14557e(InterfaceC3545i interfaceC3545i) {
            return null;
        }

        /* JADX INFO: renamed from: f */
        public RemoteViews m14558f(InterfaceC3545i interfaceC3545i) {
            return null;
        }

        /* JADX INFO: renamed from: g */
        public void m14559g(e eVar) {
            if (this.f13969a != eVar) {
                this.f13969a = eVar;
                if (eVar != null) {
                    eVar.m14547v(this);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Bundle m14503a(Notification notification) {
        return notification.extras;
    }

    /* JADX INFO: renamed from: androidx.core.app.k$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class e {

        /* JADX INFO: renamed from: A */
        boolean f13921A;

        /* JADX INFO: renamed from: B */
        boolean f13922B;

        /* JADX INFO: renamed from: C */
        boolean f13923C;

        /* JADX INFO: renamed from: D */
        String f13924D;

        /* JADX INFO: renamed from: E */
        Bundle f13925E;

        /* JADX INFO: renamed from: F */
        int f13926F;

        /* JADX INFO: renamed from: G */
        int f13927G;

        /* JADX INFO: renamed from: H */
        Notification f13928H;

        /* JADX INFO: renamed from: I */
        RemoteViews f13929I;

        /* JADX INFO: renamed from: J */
        RemoteViews f13930J;

        /* JADX INFO: renamed from: K */
        RemoteViews f13931K;

        /* JADX INFO: renamed from: L */
        String f13932L;

        /* JADX INFO: renamed from: M */
        int f13933M;

        /* JADX INFO: renamed from: N */
        String f13934N;

        /* JADX INFO: renamed from: O */
        long f13935O;

        /* JADX INFO: renamed from: P */
        int f13936P;

        /* JADX INFO: renamed from: Q */
        int f13937Q;

        /* JADX INFO: renamed from: R */
        boolean f13938R;

        /* JADX INFO: renamed from: S */
        Notification f13939S;

        /* JADX INFO: renamed from: T */
        boolean f13940T;

        /* JADX INFO: renamed from: U */
        Object f13941U;

        /* JADX INFO: renamed from: V */
        public ArrayList f13942V;

        /* JADX INFO: renamed from: a */
        public Context f13943a;

        /* JADX INFO: renamed from: b */
        public ArrayList f13944b;

        /* JADX INFO: renamed from: c */
        public ArrayList f13945c;

        /* JADX INFO: renamed from: d */
        ArrayList f13946d;

        /* JADX INFO: renamed from: e */
        CharSequence f13947e;

        /* JADX INFO: renamed from: f */
        CharSequence f13948f;

        /* JADX INFO: renamed from: g */
        String f13949g;

        /* JADX INFO: renamed from: h */
        PendingIntent f13950h;

        /* JADX INFO: renamed from: i */
        PendingIntent f13951i;

        /* JADX INFO: renamed from: j */
        RemoteViews f13952j;

        /* JADX INFO: renamed from: k */
        IconCompat f13953k;

        /* JADX INFO: renamed from: l */
        CharSequence f13954l;

        /* JADX INFO: renamed from: m */
        int f13955m;

        /* JADX INFO: renamed from: n */
        int f13956n;

        /* JADX INFO: renamed from: o */
        boolean f13957o;

        /* JADX INFO: renamed from: p */
        boolean f13958p;

        /* JADX INFO: renamed from: q */
        f f13959q;

        /* JADX INFO: renamed from: r */
        CharSequence f13960r;

        /* JADX INFO: renamed from: s */
        CharSequence f13961s;

        /* JADX INFO: renamed from: t */
        CharSequence[] f13962t;

        /* JADX INFO: renamed from: u */
        int f13963u;

        /* JADX INFO: renamed from: v */
        int f13964v;

        /* JADX INFO: renamed from: w */
        boolean f13965w;

        /* JADX INFO: renamed from: x */
        String f13966x;

        /* JADX INFO: renamed from: y */
        boolean f13967y;

        /* JADX INFO: renamed from: z */
        String f13968z;

        /* JADX INFO: renamed from: androidx.core.app.k$e$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static class a {
            /* JADX INFO: renamed from: a */
            static AudioAttributes m14552a(AudioAttributes.Builder builder) {
                return builder.build();
            }

            /* JADX INFO: renamed from: b */
            static AudioAttributes.Builder m14553b() {
                return new AudioAttributes.Builder();
            }

            /* JADX INFO: renamed from: c */
            static AudioAttributes.Builder m14554c(AudioAttributes.Builder builder, int i10) {
                return builder.setContentType(i10);
            }

            /* JADX INFO: renamed from: d */
            static AudioAttributes.Builder m14555d(AudioAttributes.Builder builder, int i10) {
                return builder.setUsage(i10);
            }
        }

        public e(Context context, String str) {
            this.f13944b = new ArrayList();
            this.f13945c = new ArrayList();
            this.f13946d = new ArrayList();
            this.f13957o = true;
            this.f13921A = false;
            this.f13926F = 0;
            this.f13927G = 0;
            this.f13933M = 0;
            this.f13936P = 0;
            this.f13937Q = 0;
            Notification notification = new Notification();
            this.f13939S = notification;
            this.f13943a = context;
            this.f13932L = str;
            notification.when = System.currentTimeMillis();
            this.f13939S.audioStreamType = -1;
            this.f13956n = 0;
            this.f13942V = new ArrayList();
            this.f13938R = true;
        }

        /* JADX INFO: renamed from: d */
        protected static CharSequence m14526d(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
        }

        /* JADX INFO: renamed from: m */
        private void m14527m(int i10, boolean z10) {
            if (z10) {
                Notification notification = this.f13939S;
                notification.flags = i10 | notification.flags;
            } else {
                Notification notification2 = this.f13939S;
                notification2.flags = (~i10) & notification2.flags;
            }
        }

        /* JADX INFO: renamed from: a */
        public e m14528a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f13944b.add(new a(i10, charSequence, pendingIntent));
            return this;
        }

        /* JADX INFO: renamed from: b */
        public Notification m14529b() {
            return new C3548l(this).m14561c();
        }

        /* JADX INFO: renamed from: c */
        public Bundle m14530c() {
            if (this.f13925E == null) {
                this.f13925E = new Bundle();
            }
            return this.f13925E;
        }

        /* JADX INFO: renamed from: e */
        public e m14531e(boolean z10) {
            m14527m(16, z10);
            return this;
        }

        /* JADX INFO: renamed from: f */
        public e m14532f(String str) {
            this.f13932L = str;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public e m14533g(int i10) {
            this.f13926F = i10;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public e m14534h(PendingIntent pendingIntent) {
            this.f13950h = pendingIntent;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public e m14535i(CharSequence charSequence) {
            this.f13948f = m14526d(charSequence);
            return this;
        }

        /* JADX INFO: renamed from: j */
        public e m14536j(CharSequence charSequence) {
            this.f13947e = m14526d(charSequence);
            return this;
        }

        /* JADX INFO: renamed from: k */
        public e m14537k(int i10) {
            Notification notification = this.f13939S;
            notification.defaults = i10;
            if ((i10 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        /* JADX INFO: renamed from: l */
        public e m14538l(PendingIntent pendingIntent) {
            this.f13939S.deleteIntent = pendingIntent;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public e m14539n(Bitmap bitmap) {
            this.f13953k = bitmap == null ? null : IconCompat.m14622b(AbstractC3547k.m14504b(this.f13943a, bitmap));
            return this;
        }

        /* JADX INFO: renamed from: o */
        public e m14540o(int i10, int i11, int i12) {
            Notification notification = this.f13939S;
            notification.ledARGB = i10;
            notification.ledOnMS = i11;
            notification.ledOffMS = i12;
            notification.flags = ((i11 == 0 || i12 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        /* JADX INFO: renamed from: p */
        public e m14541p(boolean z10) {
            this.f13921A = z10;
            return this;
        }

        /* JADX INFO: renamed from: q */
        public e m14542q(int i10) {
            this.f13955m = i10;
            return this;
        }

        /* JADX INFO: renamed from: r */
        public e m14543r(int i10) {
            this.f13956n = i10;
            return this;
        }

        /* JADX INFO: renamed from: s */
        public e m14544s(boolean z10) {
            this.f13957o = z10;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public e m14545t(int i10) {
            this.f13939S.icon = i10;
            return this;
        }

        /* JADX INFO: renamed from: u */
        public e m14546u(Uri uri) {
            Notification notification = this.f13939S;
            notification.sound = uri;
            notification.audioStreamType = -1;
            AudioAttributes.Builder builderM14555d = a.m14555d(a.m14554c(a.m14553b(), 4), 5);
            this.f13939S.audioAttributes = a.m14552a(builderM14555d);
            return this;
        }

        /* JADX INFO: renamed from: v */
        public e m14547v(f fVar) {
            if (this.f13959q != fVar) {
                this.f13959q = fVar;
                if (fVar != null) {
                    fVar.m14559g(this);
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: w */
        public e m14548w(CharSequence charSequence) {
            this.f13939S.tickerText = m14526d(charSequence);
            return this;
        }

        /* JADX INFO: renamed from: x */
        public e m14549x(long[] jArr) {
            this.f13939S.vibrate = jArr;
            return this;
        }

        /* JADX INFO: renamed from: y */
        public e m14550y(int i10) {
            this.f13927G = i10;
            return this;
        }

        /* JADX INFO: renamed from: z */
        public e m14551z(long j10) {
            this.f13939S.when = j10;
            return this;
        }

        public e(Context context) {
            this(context, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static Bitmap m14504b(Context context, Bitmap bitmap) {
        return bitmap;
    }
}
