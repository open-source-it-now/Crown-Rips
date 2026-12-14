.class public final synthetic Lio/invertase/firebase/messaging/q;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lio/invertase/firebase/messaging/NativeRNFBTurboMessaging;


# direct methods
.method public synthetic constructor <init>(Lio/invertase/firebase/messaging/NativeRNFBTurboMessaging;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/invertase/firebase/messaging/q;->a:Lio/invertase/firebase/messaging/NativeRNFBTurboMessaging;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/invertase/firebase/messaging/q;->a:Lio/invertase/firebase/messaging/NativeRNFBTurboMessaging;

    .line 2
    .line 3
    invoke-static {p0}, Lio/invertase/firebase/messaging/NativeRNFBTurboMessaging;->p(Lio/invertase/firebase/messaging/NativeRNFBTurboMessaging;)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
