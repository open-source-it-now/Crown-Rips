package p532r4;

import p366e3.InterfaceC6138h;

/* JADX INFO: renamed from: r4.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC8866e implements InterfaceC6138h {
    MESSAGE_DIALOG(20140204),
    PHOTOS(20140324),
    VIDEO(20141218),
    MESSENGER_GENERIC_TEMPLATE(20171115),
    MESSENGER_OPEN_GRAPH_MUSIC_TEMPLATE(20171115),
    MESSENGER_MEDIA_TEMPLATE(20171115);


    /* JADX INFO: renamed from: a */
    private int f33197a;

    EnumC8866e(int i10) {
        this.f33197a = i10;
    }

    @Override // p366e3.InterfaceC6138h
    /* JADX INFO: renamed from: a */
    public int mo26257a() {
        return this.f33197a;
    }

    @Override // p366e3.InterfaceC6138h
    /* JADX INFO: renamed from: b */
    public String mo26258b() {
        return "com.facebook.platform.action.request.MESSAGE_DIALOG";
    }
}
