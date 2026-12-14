package p024C;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p012B.AbstractC0097h;
import p108J.AbstractC1020j;

/* JADX INFO: renamed from: C.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0237p {

    /* JADX INFO: renamed from: a */
    private ConcurrentHashMap f899a = new ConcurrentHashMap();

    AbstractC0237p() {
    }

    /* JADX INFO: renamed from: a */
    public abstract Typeface mo938a(Context context, AbstractC0097h.c cVar, Resources resources, int i10);

    /* JADX INFO: renamed from: b */
    public abstract Typeface mo939b(Context context, CancellationSignal cancellationSignal, AbstractC1020j.b[] bVarArr, int i10);

    /* JADX INFO: renamed from: c */
    public abstract Typeface mo940c(Context context, CancellationSignal cancellationSignal, List list, int i10);

    /* JADX INFO: renamed from: d */
    public abstract Typeface mo941d(Context context, Resources resources, int i10, String str, int i11);
}
