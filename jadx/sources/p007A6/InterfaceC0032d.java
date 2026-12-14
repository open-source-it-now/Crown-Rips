package p007A6;

/* JADX INFO: renamed from: A6.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC0032d {
    default void reject(String str, String str2) {
        reject(str, str2, null);
    }

    void reject(String str, String str2, Throwable th);

    void resolve(Object obj);
}
