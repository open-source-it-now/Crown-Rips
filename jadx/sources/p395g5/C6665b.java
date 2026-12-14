package p395g5;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: g5.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6665b implements InterfaceC6667d {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6667d f26001a;

    /* JADX INFO: renamed from: b */
    private final float f26002b;

    public C6665b(float f10, InterfaceC6667d interfaceC6667d) {
        while (interfaceC6667d instanceof C6665b) {
            interfaceC6667d = ((C6665b) interfaceC6667d).f26001a;
            f10 += ((C6665b) interfaceC6667d).f26002b;
        }
        this.f26001a = interfaceC6667d;
        this.f26002b = f10;
    }

    @Override // p395g5.InterfaceC6667d
    /* JADX INFO: renamed from: a */
    public float mo29192a(RectF rectF) {
        return Math.max(0.0f, this.f26001a.mo29192a(rectF) + this.f26002b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6665b)) {
            return false;
        }
        C6665b c6665b = (C6665b) obj;
        return this.f26001a.equals(c6665b.f26001a) && this.f26002b == c6665b.f26002b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f26001a, Float.valueOf(this.f26002b)});
    }
}
