.class public final synthetic Ll5/s;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Landroid/os/IBinder$DeathRecipient;


# instance fields
.field public final synthetic a:Ll5/A;


# direct methods
.method public synthetic constructor <init>(Ll5/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll5/s;->a:Ll5/A;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final binderDied()V
    .locals 0

    .line 1
    iget-object p0, p0, Ll5/s;->a:Ll5/A;

    .line 2
    .line 3
    invoke-static {p0}, Ll5/A;->j(Ll5/A;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
