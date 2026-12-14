package p532r4;

import p366e3.InterfaceC6138h;

/* JADX INFO: renamed from: r4.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC8870i implements InterfaceC6138h {
    SHARE_DIALOG(20130618),
    PHOTOS(20140204),
    VIDEO(20141028),
    MULTIMEDIA(20160327),
    HASHTAG(20160327),
    LINK_SHARE_QUOTES(20160327);


    /* JADX INFO: renamed from: a */
    private final int f33212a;

    EnumC8870i(int i10) {
        this.f33212a = i10;
    }

    @Override // p366e3.InterfaceC6138h
    /* JADX INFO: renamed from: a */
    public int mo26257a() {
        return this.f33212a;
    }

    @Override // p366e3.InterfaceC6138h
    /* JADX INFO: renamed from: b */
    public String mo26258b() {
        return "com.facebook.platform.action.request.FEED_DIALOG";
    }
}
