package p534r6;

import com.google.android.gms.tasks.OnSuccessListener;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: r6.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class C8880c implements OnSuccessListener {

    /* JADX INFO: renamed from: a */
    private final /* synthetic */ Function1 f33248a;

    C8880c(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.f33248a = function;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final /* synthetic */ void onSuccess(Object obj) {
        this.f33248a.invoke(obj);
    }
}
