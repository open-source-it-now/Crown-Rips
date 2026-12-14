package p445k5;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import p459l5.AbstractC8165C;
import p459l5.AbstractC8168c;
import p459l5.AbstractC8179n;
import p459l5.C8163A;
import p459l5.C8181p;
import p482n5.C8333a;

/* JADX INFO: renamed from: k5.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7893u {

    /* JADX INFO: renamed from: e */
    private static final C8181p f30444e = new C8181p("AppUpdateService");

    /* JADX INFO: renamed from: f */
    private static final Intent f30445f = new Intent("com.google.android.play.core.install.BIND_UPDATE_SERVICE").setPackage("com.android.vending");

    /* JADX INFO: renamed from: a */
    C8163A f30446a;

    /* JADX INFO: renamed from: b */
    private final String f30447b;

    /* JADX INFO: renamed from: c */
    private final Context f30448c;

    /* JADX INFO: renamed from: d */
    private final C7895w f30449d;

    C7893u(Context context, C7895w c7895w) {
        this.f30447b = context.getPackageName();
        this.f30448c = context;
        this.f30449d = c7895w;
        if (AbstractC8168c.m35199a(context)) {
            this.f30446a = new C8163A(AbstractC8165C.m35195a(context), f30444e, "AppUpdateService", f30445f, C7889q.f30435a, null);
        }
    }

    /* JADX INFO: renamed from: b */
    static /* bridge */ /* synthetic */ Bundle m34092b(C7893u c7893u, String str) {
        Integer numValueOf;
        Bundle bundle = new Bundle();
        bundle.putAll(m34096g());
        bundle.putString("package.name", str);
        try {
            numValueOf = Integer.valueOf(c7893u.f30448c.getPackageManager().getPackageInfo(c7893u.f30448c.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException unused) {
            f30444e.m35210a("The current version of the app could not be retrieved", new Object[0]);
            numValueOf = null;
        }
        if (numValueOf != null) {
            bundle.putInt("app.version.code", numValueOf.intValue());
        }
        return bundle;
    }

    /* JADX INFO: renamed from: d */
    static /* bridge */ /* synthetic */ C7873a m34093d(C7893u c7893u, Bundle bundle, String str) {
        int i10 = bundle.getInt("version.code", -1);
        int i11 = bundle.getInt("update.availability");
        int i12 = bundle.getInt("install.status", 0);
        Integer numValueOf = bundle.getInt("client.version.staleness", -1) == -1 ? null : Integer.valueOf(bundle.getInt("client.version.staleness"));
        int i13 = bundle.getInt("in.app.update.priority", 0);
        long j10 = bundle.getLong("bytes.downloaded");
        long j11 = bundle.getLong("total.bytes.to.download");
        long j12 = bundle.getLong("additional.size.required");
        long jM34101a = c7893u.f30449d.m34101a();
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable("blocking.intent");
        PendingIntent pendingIntent2 = (PendingIntent) bundle.getParcelable("nonblocking.intent");
        PendingIntent pendingIntent3 = (PendingIntent) bundle.getParcelable("blocking.destructive.intent");
        PendingIntent pendingIntent4 = (PendingIntent) bundle.getParcelable("nonblocking.destructive.intent");
        HashMap map = new HashMap();
        map.put("blocking.destructive.intent", m34098i(bundle.getIntegerArrayList("update.precondition.failures:blocking.destructive.intent")));
        map.put("nonblocking.destructive.intent", m34098i(bundle.getIntegerArrayList("update.precondition.failures:nonblocking.destructive.intent")));
        map.put("blocking.intent", m34098i(bundle.getIntegerArrayList("update.precondition.failures:blocking.intent")));
        map.put("nonblocking.intent", m34098i(bundle.getIntegerArrayList("update.precondition.failures:nonblocking.intent")));
        return C7873a.m34066f(str, i10, i11, i12, numValueOf, i13, j10, j11, j12, jM34101a, pendingIntent, pendingIntent2, pendingIntent3, pendingIntent4, map);
    }

    /* JADX INFO: renamed from: g */
    private static Bundle m34096g() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        Map mapM35208a = AbstractC8179n.m35208a("app_update");
        bundle2.putInt("playcore_version_code", ((Integer) mapM35208a.get("java")).intValue());
        if (mapM35208a.containsKey("native")) {
            bundle2.putInt("playcore_native_version", ((Integer) mapM35208a.get("native")).intValue());
        }
        if (mapM35208a.containsKey("unity")) {
            bundle2.putInt("playcore_unity_version", ((Integer) mapM35208a.get("unity")).intValue());
        }
        bundle.putAll(bundle2);
        bundle.putInt("playcore.version.code", 11004);
        return bundle;
    }

    /* JADX INFO: renamed from: h */
    private static Task m34097h() {
        f30444e.m35210a("onError(%d)", -9);
        return Tasks.forException(new C8333a(-9));
    }

    /* JADX INFO: renamed from: i */
    private static HashSet m34098i(ArrayList arrayList) {
        HashSet hashSet = new HashSet();
        if (arrayList != null) {
            hashSet.addAll(arrayList);
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: c */
    public final Task m34099c(String str) {
        if (this.f30446a == null) {
            return m34097h();
        }
        f30444e.m35212c("requestUpdateInfo(%s)", str);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f30446a.m35192s(new C7890r(this, taskCompletionSource, str, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }
}
