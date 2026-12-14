package p176O7;

import android.util.Log;
import expo.modules.updates.C6360d;
import expo.modules.updates.C6374g;
import expo.modules.updates.p375db.UpdatesDatabase;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p200Q7.C2076a;
import p200Q7.C2079d;
import p284X7.C2855k;
import p321a8.C3237h;
import p346c8.C4088a;

/* JADX INFO: renamed from: O7.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1824d {

    /* JADX INFO: renamed from: a */
    public static final C1824d f6524a = new C1824d();

    /* JADX INFO: renamed from: b */
    private static final String f6525b = C1824d.class.getSimpleName();

    private C1824d() {
    }

    /* JADX INFO: renamed from: a */
    public static final void m7090a(C6360d configuration, UpdatesDatabase database, File file, C2079d c2079d, C3237h selectionPolicy) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(selectionPolicy, "selectionPolicy");
        if (c2079d == null) {
            Log.d(f6525b, "Tried to reap while no update was launched; aborting");
            return;
        }
        database.mo27201Q().mo7454b(selectionPolicy.m12557b(database.mo27201Q().mo7461i(), c2079d, C2855k.f10241a.m11160f(database, configuration)));
        List<C2076a> listMo7418c = database.mo27199O().mo7418c();
        ArrayList<C2076a> arrayList = new ArrayList();
        for (C2076a c2076a : listMo7418c) {
            if (c2076a.m8017k()) {
                String strM8019m = c2076a.m8019m();
                if (strM8019m != null && !C4088a.f16794a.m18490e(strM8019m)) {
                    if (C6374g.f24218a.m27267g(strM8019m)) {
                        File file2 = new File(file, strM8019m);
                        try {
                            if (file2.exists() && !file2.delete()) {
                                Log.e(f6525b, "Failed to delete asset with URL " + c2076a.m8025s() + " at path " + file2);
                                arrayList.add(c2076a);
                            }
                            Unit unit = Unit.f30640a;
                        } catch (Exception e10) {
                            Log.e(f6525b, "Failed to delete asset with URL " + c2076a.m8025s() + " at path " + file2, e10);
                            arrayList.add(c2076a);
                        }
                    } else {
                        Log.e(f6525b, "Refusing to delete asset with URL " + c2076a.m8025s() + " at unsafe path " + strM8019m);
                    }
                }
            } else {
                Log.e(f6525b, "Tried to delete asset with URL " + c2076a.m8025s() + " but it was not marked for deletion");
            }
        }
        for (C2076a c2076a2 : arrayList) {
            File file3 = new File(file, c2076a2.m8019m());
            try {
                if (!file3.exists() || file3.delete()) {
                    arrayList.remove(c2076a2);
                } else {
                    Log.e(f6525b, "Retried and failed again deleting asset with URL " + c2076a2.m8025s() + " at path " + file3);
                }
            } catch (Exception e11) {
                Log.e(f6525b, "Retried and failed again deleting asset with URL " + c2076a2.m8025s() + " at path " + file3, e11);
                arrayList.add(c2076a2);
            }
        }
    }
}
