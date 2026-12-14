package p459l5;

import android.content.Context;
import android.content.IntentFilter;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: l5.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8180o {

    /* JADX INFO: renamed from: a */
    protected final C8181p f31088a;

    /* JADX INFO: renamed from: b */
    private final IntentFilter f31089b;

    /* JADX INFO: renamed from: c */
    private final Context f31090c;

    /* JADX INFO: renamed from: d */
    protected final Set f31091d = new HashSet();

    /* JADX INFO: renamed from: e */
    private volatile boolean f31092e = false;

    protected AbstractC8180o(C8181p c8181p, IntentFilter intentFilter, Context context) {
        this.f31088a = c8181p;
        this.f31089b = intentFilter;
        this.f31090c = AbstractC8165C.m35195a(context);
    }
}
