package p117J8;

import android.support.v4.media.session.AbstractC3267b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p022B9.InterfaceC0205n;
import p105I8.InterfaceC0983c;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1393e;
import p165N8.InterfaceC1745b;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7922f;

/* JADX INFO: renamed from: J8.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1098a implements InterfaceC1745b {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0205n f3519a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1367H f3520b;

    public C1098a(InterfaceC0205n storageManager, InterfaceC1367H module) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(module, "module");
        this.f3519a = storageManager;
        this.f3520b = module;
    }

    @Override // p165N8.InterfaceC1745b
    /* JADX INFO: renamed from: a */
    public boolean mo4174a(C7919c packageFqName, C7922f name) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(name, "name");
        String strM34183b = name.m34183b();
        Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
        return (StringsKt.m35015K(strM34183b, "Function", false, 2, null) || StringsKt.m35015K(strM34183b, "KFunction", false, 2, null) || StringsKt.m35015K(strM34183b, "SuspendFunction", false, 2, null) || StringsKt.m35015K(strM34183b, "KSuspendFunction", false, 2, null)) && C1104g.f3551c.m4206a().m4205c(packageFqName, strM34183b) != null;
    }

    @Override // p165N8.InterfaceC1745b
    /* JADX INFO: renamed from: b */
    public InterfaceC1393e mo4175b(C7918b classId) {
        C7919c c7919cM34139f;
        C1104g.b bVarM4205c;
        Intrinsics.checkNotNullParameter(classId, "classId");
        if (classId.m34142i() || classId.m34143j()) {
            return null;
        }
        String strM34147a = classId.m34140g().m34147a();
        if (!StringsKt.m34864Q(strM34147a, "Function", false, 2, null) || (bVarM4205c = C1104g.f3551c.m4206a().m4205c((c7919cM34139f = classId.m34139f()), strM34147a)) == null) {
            return null;
        }
        AbstractC1103f abstractC1103fM4207a = bVarM4205c.m4207a();
        int iM4208b = bVarM4205c.m4208b();
        List listMo5192I = this.f3520b.mo2262Z(c7919cM34139f).mo5192I();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo5192I) {
            if (obj instanceof InterfaceC0983c) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            it.next();
        }
        AbstractC3267b.m12643a(CollectionsKt.firstOrNull(arrayList2));
        return new C1099b(this.f3519a, (InterfaceC0983c) CollectionsKt.m34288j0(arrayList), abstractC1103fM4207a, iM4208b);
    }

    @Override // p165N8.InterfaceC1745b
    /* JADX INFO: renamed from: c */
    public Collection mo4176c(C7919c packageFqName) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        return AbstractC7953V.m34364e();
    }
}
