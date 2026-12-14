package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.session.AbstractC3267b;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: androidx.core.app.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3548l implements InterfaceC3545i {

    /* JADX INFO: renamed from: a */
    private final Context f13973a;

    /* JADX INFO: renamed from: b */
    private final Notification.Builder f13974b;

    /* JADX INFO: renamed from: c */
    private final AbstractC3547k.e f13975c;

    /* JADX INFO: renamed from: d */
    private RemoteViews f13976d;

    /* JADX INFO: renamed from: e */
    private RemoteViews f13977e;

    /* JADX INFO: renamed from: f */
    private final List f13978f = new ArrayList();

    /* JADX INFO: renamed from: g */
    private final Bundle f13979g = new Bundle();

    /* JADX INFO: renamed from: h */
    private int f13980h;

    /* JADX INFO: renamed from: i */
    private RemoteViews f13981i;

    /* JADX INFO: renamed from: androidx.core.app.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        static Notification.Builder m14564a(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        /* JADX INFO: renamed from: b */
        static Notification.Action.Builder m14565b(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        /* JADX INFO: renamed from: c */
        static Notification.Action.Builder m14566c(Notification.Action.Builder builder, RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        /* JADX INFO: renamed from: d */
        static Notification.Action m14567d(Notification.Action.Builder builder) {
            return builder.build();
        }

        /* JADX INFO: renamed from: e */
        static Notification.Builder m14568e(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        /* JADX INFO: renamed from: f */
        static Notification.Builder m14569f(Notification.Builder builder, boolean z10) {
            return builder.setGroupSummary(z10);
        }

        /* JADX INFO: renamed from: g */
        static Notification.Builder m14570g(Notification.Builder builder, boolean z10) {
            return builder.setLocalOnly(z10);
        }

        /* JADX INFO: renamed from: h */
        static Notification.Builder m14571h(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.l$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {
        /* JADX INFO: renamed from: a */
        static Notification.Builder m14572a(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        /* JADX INFO: renamed from: b */
        static Notification.Builder m14573b(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        /* JADX INFO: renamed from: c */
        static Notification.Builder m14574c(Notification.Builder builder, int i10) {
            return builder.setColor(i10);
        }

        /* JADX INFO: renamed from: d */
        static Notification.Builder m14575d(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        /* JADX INFO: renamed from: e */
        static Notification.Builder m14576e(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }

        /* JADX INFO: renamed from: f */
        static Notification.Builder m14577f(Notification.Builder builder, int i10) {
            return builder.setVisibility(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.l$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class c {
        /* JADX INFO: renamed from: a */
        static Notification.Action.Builder m14578a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        /* JADX INFO: renamed from: b */
        static Notification.Builder m14579b(Notification.Builder builder, Icon icon) {
            return builder.setLargeIcon(icon);
        }

        /* JADX INFO: renamed from: c */
        static Notification.Builder m14580c(Notification.Builder builder, Object obj) {
            return builder.setSmallIcon((Icon) obj);
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.l$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class d {
        /* JADX INFO: renamed from: a */
        static Notification.Action.Builder m14581a(Notification.Action.Builder builder, boolean z10) {
            return builder.setAllowGeneratedReplies(z10);
        }

        /* JADX INFO: renamed from: b */
        static Notification.Builder m14582b(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        /* JADX INFO: renamed from: c */
        static Notification.Builder m14583c(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        /* JADX INFO: renamed from: d */
        static Notification.Builder m14584d(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }

        /* JADX INFO: renamed from: e */
        static Notification.Builder m14585e(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.l$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class e {
        /* JADX INFO: renamed from: a */
        static Notification.Builder m14586a(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        /* JADX INFO: renamed from: b */
        static Notification.Builder m14587b(Notification.Builder builder, int i10) {
            return builder.setBadgeIconType(i10);
        }

        /* JADX INFO: renamed from: c */
        static Notification.Builder m14588c(Notification.Builder builder, boolean z10) {
            return builder.setColorized(z10);
        }

        /* JADX INFO: renamed from: d */
        static Notification.Builder m14589d(Notification.Builder builder, int i10) {
            return builder.setGroupAlertBehavior(i10);
        }

        /* JADX INFO: renamed from: e */
        static Notification.Builder m14590e(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        /* JADX INFO: renamed from: f */
        static Notification.Builder m14591f(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        /* JADX INFO: renamed from: g */
        static Notification.Builder m14592g(Notification.Builder builder, long j10) {
            return builder.setTimeoutAfter(j10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.l$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class f {
        /* JADX INFO: renamed from: a */
        static Notification.Action.Builder m14593a(Notification.Action.Builder builder, int i10) {
            return builder.setSemanticAction(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.l$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class g {
        /* JADX INFO: renamed from: a */
        static Notification.Builder m14594a(Notification.Builder builder, boolean z10) {
            return builder.setAllowSystemGeneratedContextualActions(z10);
        }

        /* JADX INFO: renamed from: b */
        static Notification.Builder m14595b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        /* JADX INFO: renamed from: c */
        static Notification.Action.Builder m14596c(Notification.Action.Builder builder, boolean z10) {
            return builder.setContextual(z10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.l$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class h {
        /* JADX INFO: renamed from: a */
        static Notification.Action.Builder m14597a(Notification.Action.Builder builder, boolean z10) {
            return builder.setAuthenticationRequired(z10);
        }

        /* JADX INFO: renamed from: b */
        static Notification.Builder m14598b(Notification.Builder builder, int i10) {
            return builder.setForegroundServiceBehavior(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.l$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class i {
        /* JADX INFO: renamed from: a */
        static Notification.Builder m14599a(Notification.Builder builder, String str) {
            return builder.setShortCriticalText(str);
        }
    }

    C3548l(AbstractC3547k.e eVar) {
        int i10;
        this.f13975c = eVar;
        Context context = eVar.f13943a;
        this.f13973a = context;
        Notification.Builder builderM14586a = e.m14586a(context, eVar.f13932L);
        this.f13974b = builderM14586a;
        Notification notification = eVar.f13939S;
        builderM14586a.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.f13952j).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(eVar.f13947e).setContentText(eVar.f13948f).setContentInfo(eVar.f13954l).setContentIntent(eVar.f13950h).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(eVar.f13951i, (notification.flags & 128) != 0).setNumber(eVar.f13955m).setProgress(eVar.f13963u, eVar.f13964v, eVar.f13965w);
        IconCompat iconCompat = eVar.f13953k;
        c.m14579b(builderM14586a, iconCompat == null ? null : iconCompat.m14634m(context));
        builderM14586a.setSubText(eVar.f13960r).setUsesChronometer(eVar.f13958p).setPriority(eVar.f13956n);
        Iterator it = eVar.f13944b.iterator();
        while (it.hasNext()) {
            m14560b((AbstractC3547k.a) it.next());
        }
        Bundle bundle = eVar.f13925E;
        if (bundle != null) {
            this.f13979g.putAll(bundle);
        }
        this.f13976d = eVar.f13929I;
        this.f13977e = eVar.f13930J;
        this.f13974b.setShowWhen(eVar.f13957o);
        a.m14570g(this.f13974b, eVar.f13921A);
        a.m14568e(this.f13974b, eVar.f13966x);
        a.m14571h(this.f13974b, eVar.f13968z);
        a.m14569f(this.f13974b, eVar.f13967y);
        this.f13980h = eVar.f13936P;
        b.m14573b(this.f13974b, eVar.f13924D);
        b.m14574c(this.f13974b, eVar.f13926F);
        b.m14577f(this.f13974b, eVar.f13927G);
        b.m14575d(this.f13974b, eVar.f13928H);
        b.m14576e(this.f13974b, notification.sound, notification.audioAttributes);
        ArrayList arrayList = eVar.f13942V;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                b.m14572a(this.f13974b, (String) it2.next());
            }
        }
        this.f13981i = eVar.f13931K;
        if (eVar.f13946d.size() > 0) {
            Bundle bundle2 = eVar.m14530c().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i11 = 0; i11 < eVar.f13946d.size(); i11++) {
                bundle4.putBundle(Integer.toString(i11), AbstractC3549m.m14600a((AbstractC3547k.a) eVar.f13946d.get(i11)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            eVar.m14530c().putBundle("android.car.EXTENSIONS", bundle2);
            this.f13979g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i12 = Build.VERSION.SDK_INT;
        Object obj = eVar.f13941U;
        if (obj != null) {
            c.m14580c(this.f13974b, obj);
        }
        this.f13974b.setExtras(eVar.f13925E);
        d.m14585e(this.f13974b, eVar.f13962t);
        RemoteViews remoteViews = eVar.f13929I;
        if (remoteViews != null) {
            d.m14583c(this.f13974b, remoteViews);
        }
        RemoteViews remoteViews2 = eVar.f13930J;
        if (remoteViews2 != null) {
            d.m14582b(this.f13974b, remoteViews2);
        }
        RemoteViews remoteViews3 = eVar.f13931K;
        if (remoteViews3 != null) {
            d.m14584d(this.f13974b, remoteViews3);
        }
        e.m14587b(this.f13974b, eVar.f13933M);
        e.m14590e(this.f13974b, eVar.f13961s);
        e.m14591f(this.f13974b, eVar.f13934N);
        e.m14592g(this.f13974b, eVar.f13935O);
        e.m14589d(this.f13974b, eVar.f13936P);
        if (eVar.f13923C) {
            e.m14588c(this.f13974b, eVar.f13922B);
        }
        if (!TextUtils.isEmpty(eVar.f13932L)) {
            this.f13974b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        Iterator it3 = eVar.f13945c.iterator();
        if (it3.hasNext()) {
            AbstractC3267b.m12643a(it3.next());
            throw null;
        }
        g.m14594a(this.f13974b, eVar.f13938R);
        g.m14595b(this.f13974b, AbstractC3547k.d.m14525a(null));
        if (i12 >= 31 && (i10 = eVar.f13937Q) != 0) {
            h.m14598b(this.f13974b, i10);
        }
        if (i12 >= 36) {
            i.m14599a(this.f13974b, eVar.f13949g);
        }
        if (eVar.f13940T) {
            if (this.f13975c.f13967y) {
                this.f13980h = 2;
            } else {
                this.f13980h = 1;
            }
            this.f13974b.setVibrate(null);
            this.f13974b.setSound(null);
            int i13 = notification.defaults & (-4);
            notification.defaults = i13;
            this.f13974b.setDefaults(i13);
            if (TextUtils.isEmpty(this.f13975c.f13966x)) {
                a.m14568e(this.f13974b, "silent");
            }
            e.m14589d(this.f13974b, this.f13980h);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m14560b(AbstractC3547k.a aVar) {
        IconCompat iconCompatM14508d = aVar.m14508d();
        Notification.Action.Builder builderM14578a = c.m14578a(iconCompatM14508d != null ? iconCompatM14508d.m14633l() : null, aVar.m14512h(), aVar.m14505a());
        if (aVar.m14509e() != null) {
            for (RemoteInput remoteInput : AbstractC3555s.m14613b(aVar.m14509e())) {
                a.m14566c(builderM14578a, remoteInput);
            }
        }
        Bundle bundle = aVar.m14507c() != null ? new Bundle(aVar.m14507c()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.m14506b());
        int i10 = Build.VERSION.SDK_INT;
        d.m14581a(builderM14578a, aVar.m14506b());
        bundle.putInt("android.support.action.semanticAction", aVar.m14510f());
        f.m14593a(builderM14578a, aVar.m14510f());
        g.m14596c(builderM14578a, aVar.m14514j());
        if (i10 >= 31) {
            h.m14597a(builderM14578a, aVar.m14513i());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.m14511g());
        a.m14565b(builderM14578a, bundle);
        a.m14564a(this.f13974b, a.m14567d(builderM14578a));
    }

    @Override // androidx.core.app.InterfaceC3545i
    /* JADX INFO: renamed from: a */
    public Notification.Builder mo14489a() {
        return this.f13974b;
    }

    /* JADX INFO: renamed from: c */
    public Notification m14561c() {
        Bundle bundleM14503a;
        RemoteViews remoteViewsM14558f;
        RemoteViews remoteViewsM14556d;
        AbstractC3547k.f fVar = this.f13975c.f13959q;
        if (fVar != null) {
            fVar.mo14515b(this);
        }
        RemoteViews remoteViewsM14557e = fVar != null ? fVar.m14557e(this) : null;
        Notification notificationM14562d = m14562d();
        if (remoteViewsM14557e != null) {
            notificationM14562d.contentView = remoteViewsM14557e;
        } else {
            RemoteViews remoteViews = this.f13975c.f13929I;
            if (remoteViews != null) {
                notificationM14562d.contentView = remoteViews;
            }
        }
        if (fVar != null && (remoteViewsM14556d = fVar.m14556d(this)) != null) {
            notificationM14562d.bigContentView = remoteViewsM14556d;
        }
        if (fVar != null && (remoteViewsM14558f = this.f13975c.f13959q.m14558f(this)) != null) {
            notificationM14562d.headsUpContentView = remoteViewsM14558f;
        }
        if (fVar != null && (bundleM14503a = AbstractC3547k.m14503a(notificationM14562d)) != null) {
            fVar.mo14523a(bundleM14503a);
        }
        return notificationM14562d;
    }

    /* JADX INFO: renamed from: d */
    protected Notification m14562d() {
        return this.f13974b.build();
    }

    /* JADX INFO: renamed from: e */
    Context m14563e() {
        return this.f13973a;
    }
}
