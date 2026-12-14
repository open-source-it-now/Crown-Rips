package expo.modules.kotlin.jni;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: expo.modules.kotlin.jni.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6288a {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final int m26909b(List list) {
        Iterator it = list.iterator();
        int iM26889b = 0;
        while (it.hasNext()) {
            iM26889b |= ((JavaScriptObject.EnumC6283a) it.next()).m26889b();
        }
        return iM26889b;
    }
}
