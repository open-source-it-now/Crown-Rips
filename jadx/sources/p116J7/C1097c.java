package p116J7;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import p043D6.InterfaceC0452i;
import p128K7.C1246c;

/* JADX INFO: renamed from: J7.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1097c implements InterfaceC0452i {
    /* JADX INFO: renamed from: g */
    private final String m4173g(Context context) {
        String string = context.getString(AbstractC1095a.f3513a);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String lowerCase = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @Override // p043D6.InterfaceC0452i
    /* JADX INFO: renamed from: b */
    public void mo144b(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1246c.m4667c(m4173g(activity));
    }
}
