package p510p6;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import com.google.android.gms.measurement.AppMeasurement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import kotlin.text.StringsKt;
import p169O0.AbstractC1766d;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: p6.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8619j {

    /* JADX INFO: renamed from: a */
    public static final C8619j f32456a = new C8619j();

    private C8619j() {
    }

    /* JADX INFO: renamed from: a */
    private final String m37159a(int i10) {
        if (i10 == 100) {
            return "foreground";
        }
        if (i10 == 125) {
            return "foreground_service";
        }
        if (i10 == 200) {
            return "visible";
        }
        if (i10 == 230) {
            return "perceptible";
        }
        if (i10 == 300) {
            return "service";
        }
        if (i10 == 325) {
            return "top_sleeping";
        }
        if (i10 == 350) {
            return "cant_save_state";
        }
        if (i10 == 400) {
            return "cached";
        }
        if (i10 == 1000) {
            return "gone";
        }
        return "importance_" + i10;
    }

    /* JADX INFO: renamed from: c */
    private final String m37160c(int i10) {
        switch (i10) {
            case 0:
                return "unknown";
            case 1:
                return "exit_self";
            case 2:
                return "signaled";
            case 3:
                return "low_memory";
            case 4:
                return AppMeasurement.CRASH_ORIGIN;
            case 5:
                return "crash_native";
            case 6:
                return "anr";
            case 7:
                return "initialization_failure";
            case 8:
                return "permission_change";
            case 9:
                return "excessive_resource_usage";
            case 10:
                return "user_requested";
            case 11:
                return "user_stopped";
            case 12:
                return "dependency_died";
            case 13:
                return "other";
            case 14:
                return "freezer";
            case 15:
                return "package_state_change";
            case 16:
                return "package_updated";
            default:
                return "reason_" + i10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00b0  */
    /* JADX INFO: renamed from: b */
    public final Map m37161b(Context context, long j10, int i10) {
        boolean z10;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null) {
            return AbstractC8621l.m37166b();
        }
        String packageName = context.getPackageName();
        List historicalProcessExitReasons = activityManager.getHistoricalProcessExitReasons(context.getPackageName(), 0, AbstractC8056f.m34716k(i10, 1, 16));
        Intrinsics.checkNotNullExpressionValue(historicalProcessExitReasons, "getHistoricalProcessExitReasons(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : historicalProcessExitReasons) {
            if (AbstractC1766d.m6991a(obj).getTimestamp() >= j10) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoM6991a = AbstractC1766d.m6991a(it.next());
            Pair pairM35247a = AbstractC8213r.m35247a("process", applicationExitInfoM6991a.getProcessName());
            if (Intrinsics.m34617b(applicationExitInfoM6991a.getProcessName(), packageName)) {
                z10 = true;
            } else {
                String processName = applicationExitInfoM6991a.getProcessName();
                Intrinsics.checkNotNullExpressionValue(processName, "getProcessName(...)");
                if (StringsKt.m35015K(processName, packageName + ":", false, 2, null)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            Pair pairM35247a2 = AbstractC8213r.m35247a("own", Boolean.valueOf(z10));
            Pair pairM35247a3 = AbstractC8213r.m35247a("pid", Integer.valueOf(applicationExitInfoM6991a.getPid()));
            C8619j c8619j = f32456a;
            arrayList2.add(AbstractC7944L.m34336l(pairM35247a, pairM35247a2, pairM35247a3, AbstractC8213r.m35247a("reason", c8619j.m37160c(applicationExitInfoM6991a.getReason())), AbstractC8213r.m35247a("status", Integer.valueOf(applicationExitInfoM6991a.getStatus())), AbstractC8213r.m35247a("description", applicationExitInfoM6991a.getDescription()), AbstractC8213r.m35247a("importance", c8619j.m37159a(applicationExitInfoM6991a.getImportance())), AbstractC8213r.m35247a("pssKb", Double.valueOf(applicationExitInfoM6991a.getPss())), AbstractC8213r.m35247a("rssKb", Double.valueOf(applicationExitInfoM6991a.getRss())), AbstractC8213r.m35247a("timestamp", Double.valueOf(applicationExitInfoM6991a.getTimestamp()))));
        }
        return AbstractC7944L.m34336l(AbstractC8213r.m35247a("supported", Boolean.TRUE), AbstractC8213r.m35247a("lmkReported", Boolean.valueOf(ActivityManager.isLowMemoryKillReportSupported())), AbstractC8213r.m35247a("exits", arrayList2));
    }
}
