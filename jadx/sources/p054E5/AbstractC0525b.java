package p054E5;

import java.lang.reflect.AccessibleObject;
import p030C5.AbstractC0315d;

/* JADX INFO: renamed from: E5.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0525b {

    /* JADX INFO: renamed from: a */
    private static final AbstractC0525b f1730a;

    static {
        f1730a = AbstractC0315d.m1198c() < 9 ? new C0524a() : new C0526c();
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC0525b m2115a() {
        return f1730a;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo2114b(AccessibleObject accessibleObject);
}
