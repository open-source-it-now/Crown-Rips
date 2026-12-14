package p025C0;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import p013B0.C0119o;

/* JADX INFO: renamed from: C0.D */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0242D implements BiConsumer {

    /* JADX INFO: renamed from: a */
    Integer f910a;

    /* JADX INFO: renamed from: b */
    String f911b;

    /* JADX INFO: renamed from: b */
    public static C0119o m957b(Consumer consumer) {
        C0242D c0242d = new C0242D();
        consumer.accept(c0242d);
        Integer num = c0242d.f910a;
        if (num == null) {
            return new C0119o(c0242d.f911b);
        }
        num.getClass();
        return new C0119o(c0242d.f911b);
    }

    @Override // java.util.function.BiConsumer
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void accept(Integer num, Object obj) {
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            this.f910a = (Integer) obj;
            return;
        }
        if (iIntValue == 1) {
            this.f911b = (String) obj;
        } else {
            if (num.intValue() >= 0) {
                return;
            }
            throw new UnsupportedOperationException("The current AndroidX version doesn't support this callback value: " + num);
        }
    }
}
