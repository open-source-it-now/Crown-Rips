package p224S7;

import expo.modules.updates.C6360d;
import kotlin.enums.EnumEntries;
import p248U7.InterfaceC2518b;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: S7.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC2315d {

    /* JADX INFO: renamed from: S7.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        IDLE,
        NEW_UPDATE_LOADING,
        NEW_UPDATE_LOADED;


        /* JADX INFO: renamed from: e */
        private static final /* synthetic */ EnumEntries f7942e = AbstractC8800a.m37687a(m9081a());
    }

    /* JADX INFO: renamed from: a */
    void mo9073a(Exception exc);

    /* JADX INFO: renamed from: b */
    void mo9074b(InterfaceC2518b.a aVar);

    /* JADX INFO: renamed from: c */
    void mo9075c();

    /* JADX INFO: renamed from: d */
    void mo9076d();

    /* JADX INFO: renamed from: e */
    int mo9077e();

    /* JADX INFO: renamed from: f */
    void mo9078f();

    /* JADX INFO: renamed from: g */
    a mo9079g();

    /* JADX INFO: renamed from: h */
    C6360d.a mo9080h();
}
