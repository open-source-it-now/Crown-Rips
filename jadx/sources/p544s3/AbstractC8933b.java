package p544s3;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: s3.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8933b {

    /* JADX INFO: renamed from: e */
    public static final a f33480e = new a(null);

    /* JADX INFO: renamed from: a */
    public List f33481a;

    /* JADX INFO: renamed from: b */
    public int f33482b;

    /* JADX INFO: renamed from: c */
    public int f33483c;

    /* JADX INFO: renamed from: d */
    public int f33484d = -1;

    /* JADX INFO: renamed from: s3.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m38211b(AbstractC8933b child) {
        Intrinsics.checkNotNullParameter(child, "child");
        List arrayList = this.f33481a;
        if (arrayList == null) {
            arrayList = new ArrayList(1);
            this.f33481a = arrayList;
        }
        arrayList.add(child);
        child.mo38212c(this);
    }

    /* JADX INFO: renamed from: c */
    public void mo38212c(AbstractC8933b parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
    }

    /* JADX INFO: renamed from: d */
    public void mo38213d(AbstractC8933b parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
    }

    /* JADX INFO: renamed from: e */
    public abstract String mo38209e();

    /* JADX INFO: renamed from: f */
    public final String m38214f() {
        String str;
        List list = this.f33481a;
        String strS0 = list != null ? CollectionsKt.m34297s0(list, " ", null, null, 0, null, null, 62, null) : null;
        String strMo38209e = mo38209e();
        if (strS0 == null || StringsKt.m34894f0(strS0)) {
            str = "";
        } else {
            str = " children: " + strS0;
        }
        return strMo38209e + str;
    }

    /* JADX INFO: renamed from: g */
    public final void m38215g(AbstractC8933b child) {
        Intrinsics.checkNotNullParameter(child, "child");
        List list = this.f33481a;
        if (list == null) {
            return;
        }
        child.mo38213d(this);
        list.remove(child);
    }

    /* JADX INFO: renamed from: h */
    public void mo38210h() {
    }
}
