package p025C0;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import p013B0.InterfaceC0118n;

/* JADX INFO: renamed from: C0.E */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0243E implements InterfaceC0118n, BiConsumer {

    /* JADX INFO: renamed from: a */
    private Long f912a;

    /* JADX INFO: renamed from: b */
    private Long f913b;

    /* JADX INFO: renamed from: c */
    private List f914c = new ArrayList();

    /* JADX INFO: renamed from: d */
    private List f915d = new ArrayList();

    /* JADX INFO: renamed from: C0.E$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a {

        /* JADX INFO: renamed from: a */
        private final Throwable f916a;

        a(Throwable th) {
            this.f916a = th;
        }
    }

    public C0243E(Consumer consumer) {
        consumer.accept(this);
    }

    @Override // p013B0.InterfaceC0118n
    /* JADX INFO: renamed from: a */
    public List mo497a() {
        return this.f914c;
    }

    @Override // java.util.function.BiConsumer
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void accept(Integer num, Object obj) {
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            if (obj != null) {
                this.f912a = (Long) obj;
                return;
            }
            return;
        }
        if (iIntValue == 1) {
            if (obj != null) {
                this.f913b = (Long) obj;
                return;
            }
            return;
        }
        if (iIntValue == 2) {
            this.f914c.add(new a((Throwable) obj));
            return;
        }
        if (iIntValue != 3) {
            if (num.intValue() >= 0) {
                return;
            }
            throw new UnsupportedOperationException("The current AndroidX version doesn't support this callback value: " + num);
        }
        if (!(obj instanceof List)) {
            this.f915d.add(new a((Throwable) obj));
            return;
        }
        List list = (List) obj;
        if (list.isEmpty()) {
            return;
        }
        this.f915d.add(new a((Throwable) list.get(0)));
    }

    @Override // p013B0.InterfaceC0118n
    public Long getMaxTimePerTaskInUiThreadMillis() {
        return this.f913b;
    }

    @Override // p013B0.InterfaceC0118n
    public Long getTotalTimeInUiThreadMillis() {
        return this.f912a;
    }
}
