package p148M3;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: M3.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1524h implements InterfaceC1523g {

    /* JADX INFO: renamed from: a */
    public static final a f5070a = new a(null);

    /* JADX INFO: renamed from: b */
    public static final C1524h f5071b = new C1524h();

    /* JADX INFO: renamed from: M3.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private C1524h() {
    }

    @Override // p148M3.InterfaceC1523g
    /* JADX INFO: renamed from: a */
    public boolean mo5781a() {
        return false;
    }

    @Override // p148M3.InterfaceC1523g
    /* JADX INFO: renamed from: b */
    public int mo5782b() {
        throw new IllegalStateException("Should not retrieve delay as canRetry is: " + mo5781a());
    }

    @Override // p148M3.InterfaceC1523g
    /* JADX INFO: renamed from: c */
    public InterfaceC1523g mo5783c() {
        throw new IllegalStateException("Should not update as canRetry is: " + mo5781a());
    }

    @Override // p148M3.InterfaceC1523g
    public InterfaceC1523g copy() {
        return this;
    }
}
