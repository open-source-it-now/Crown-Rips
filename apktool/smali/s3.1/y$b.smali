.class final Ls3/y$b;
.super Ls3/y$c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls3/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation


# instance fields
.field private c:D

.field final synthetic d:Ls3/y;


# direct methods
.method public constructor <init>(Ls3/y;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ls3/y$b;->d:Ls3/y;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Ls3/y$c;-><init>(Ls3/y;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c()D
    .locals 2

    .line 1
    iget-wide v0, p0, Ls3/y$b;->c:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public final d(D)V
    .locals 0

    .line 1
    iput-wide p1, p0, Ls3/y$b;->c:D

    .line 2
    .line 3
    return-void
.end method
