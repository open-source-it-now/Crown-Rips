package expo.modules.interfaces.taskManager;

import android.content.Context;
import android.support.v4.media.session.AbstractC3267b;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import p007A6.C0029a;
import p043D6.InterfaceC0450g;
import p235T6.InterfaceC2373a;
import p485n8.AbstractC8343a;
import p571u6.C9131d;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34231d2 = {"Lexpo/modules/interfaces/taskManager/TaskServiceProviderHelper;", "", "<init>", "()V", "Landroid/content/Context;", "context", "LT6/a;", "getTaskServiceImpl", "(Landroid/content/Context;)LT6/a;", "expo-modules-core_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class TaskServiceProviderHelper {

    /* JADX INFO: renamed from: a */
    public static final TaskServiceProviderHelper f23876a = new TaskServiceProviderHelper();

    /* JADX INFO: renamed from: expo.modules.interfaces.taskManager.TaskServiceProviderHelper$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6276a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            C0029a c0029a = C0029a.f226a;
            return AbstractC8343a.m35919a(Integer.valueOf(c0029a.m112a(C8010F.m34599b(((InterfaceC0450g) obj2).getClass()).mo2719c())), Integer.valueOf(c0029a.m112a(C8010F.m34599b(((InterfaceC0450g) obj).getClass()).mo2719c())));
        }
    }

    private TaskServiceProviderHelper() {
    }

    public final InterfaceC2373a getTaskServiceImpl(Context context) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            C9131d.a aVar = C9131d.Companion;
            Method method = C9131d.class.getMethod("getPackageList", null);
            if (method == null) {
                return null;
            }
            Object objInvoke = method.invoke(null, null);
            List list = objInvoke instanceof List ? (List) objInvoke : null;
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof InterfaceC0450g) {
                    arrayList.add(obj);
                }
            }
            List listK0 = CollectionsKt.m34253K0(arrayList, new C6276a());
            ArrayList arrayList2 = new ArrayList();
            Iterator it = listK0.iterator();
            while (it.hasNext()) {
                it.next();
            }
            AbstractC3267b.m12643a(CollectionsKt.firstOrNull(arrayList2));
            return null;
        } catch (ClassNotFoundException unused) {
        }
    }
}
