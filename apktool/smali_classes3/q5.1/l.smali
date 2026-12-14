.class public final synthetic Lq5/l;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Landroid/os/IBinder$DeathRecipient;


# instance fields
.field public final synthetic a:Lq5/t;


# direct methods
.method public synthetic constructor <init>(Lq5/t;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq5/l;->a:Lq5/t;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final binderDied()V
    .locals 0

    .line 1
    iget-object p0, p0, Lq5/l;->a:Lq5/t;

    .line 2
    .line 3
    invoke-static {p0}, Lq5/t;->h(Lq5/t;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
