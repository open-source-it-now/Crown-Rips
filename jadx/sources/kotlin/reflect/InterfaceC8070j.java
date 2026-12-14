package kotlin.reflect;

import kotlin.enums.EnumEntries;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: kotlin.reflect.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8070j extends InterfaceC8062b {

    /* JADX INFO: renamed from: kotlin.reflect.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        INSTANCE,
        CONTEXT,
        EXTENSION_RECEIVER,
        VALUE;


        /* JADX INFO: renamed from: f */
        private static final /* synthetic */ EnumEntries f30789f = AbstractC8800a.m37687a(m34731a());
    }

    /* JADX INFO: renamed from: a */
    boolean mo2983a();

    int getIndex();

    String getName();

    InterfaceC8075o getType();

    /* JADX INFO: renamed from: i */
    a mo2984i();

    /* JADX INFO: renamed from: t */
    boolean mo2986t();
}
