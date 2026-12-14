.class public final synthetic LR3/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LR3/a;


# direct methods
.method public synthetic constructor <init>(LR3/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR3/b;->a:LR3/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 0

    .line 1
    iget-object p0, p0, LR3/b;->a:LR3/a;

    .line 2
    .line 3
    invoke-static {p0}, Lcom/facebook/react/modules/core/DeviceEventManagerModule;->a(LR3/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
