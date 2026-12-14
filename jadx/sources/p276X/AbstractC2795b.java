package p276X;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import p228T.AbstractC2354a;

/* JADX INFO: renamed from: X.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2795b {
    /* JADX INFO: renamed from: a */
    public static final File m10833a(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        return AbstractC2354a.m9211a(context, name + ".preferences_pb");
    }
}
