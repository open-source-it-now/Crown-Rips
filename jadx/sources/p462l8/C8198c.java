package p462l8;

import java.io.Serializable;
import kotlin.Lazy;

/* JADX INFO: renamed from: l8.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8198c implements Lazy, Serializable {

    /* JADX INFO: renamed from: a */
    private final Object f31122a;

    public C8198c(Object obj) {
        this.f31122a = obj;
    }

    @Override // kotlin.Lazy
    /* JADX INFO: renamed from: d */
    public boolean mo34228d() {
        return true;
    }

    @Override // kotlin.Lazy
    public Object getValue() {
        return this.f31122a;
    }

    public String toString() {
        return String.valueOf(getValue());
    }
}
