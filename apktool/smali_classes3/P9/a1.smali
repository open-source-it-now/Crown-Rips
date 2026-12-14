.class public final LP9/a1;
.super Ljava/util/concurrent/CancellationException;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field public final transient a:LP9/B0;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, v0}, LP9/a1;-><init>(Ljava/lang/String;LP9/B0;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;LP9/B0;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 2
    iput-object p2, p0, LP9/a1;->a:LP9/B0;

    return-void
.end method
