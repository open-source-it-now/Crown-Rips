.class final Ls3/y$a;
.super Ls3/y$c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls3/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation


# instance fields
.field private c:I

.field final synthetic d:Ls3/y;


# direct methods
.method public constructor <init>(Ls3/y;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ls3/y$a;->d:Ls3/y;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Ls3/y$c;-><init>(Ls3/y;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c()I
    .locals 0

    .line 1
    iget p0, p0, Ls3/y$a;->c:I

    .line 2
    .line 3
    return p0
.end method

.method public final d(I)V
    .locals 0

    .line 1
    iput p1, p0, Ls3/y$a;->c:I

    .line 2
    .line 3
    return-void
.end method
