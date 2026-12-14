package p497o8;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8208m;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: o8.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8487d {
    /* JADX INFO: renamed from: a */
    public static final void m36673a(Function2 function2, Object obj, InterfaceC8486c completion) {
        Intrinsics.checkNotNullParameter(function2, "<this>");
        Intrinsics.checkNotNullParameter(completion, "completion");
        AbstractC8638b.m37194c(AbstractC8638b.m37192a(function2, obj, completion)).resumeWith(C8208m.m35233b(Unit.f30640a));
    }
}
