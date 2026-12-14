package expo.modules.navigationbar;

import android.content.Context;
import expo.modules.core.BasePackage;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p008A7.C0036d;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34231d2 = {"Lexpo/modules/navigationbar/NavigationBarPackage;", "Lexpo/modules/core/BasePackage;", "<init>", "()V", "Landroid/content/Context;", "activityContext", "", "LD6/i;", "b", "(Landroid/content/Context;)Ljava/util/List;", "expo-navigation-bar_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class NavigationBarPackage extends BasePackage {
    @Override // expo.modules.core.BasePackage, p043D6.InterfaceC0450g
    /* JADX INFO: renamed from: b */
    public List mo1715b(Context activityContext) {
        Intrinsics.checkNotNullParameter(activityContext, "activityContext");
        return CollectionsKt.m34519e(new C0036d());
    }
}
