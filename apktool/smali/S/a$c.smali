.class LS/a$c;
.super LO/j;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "c"
.end annotation


# instance fields
.field final synthetic b:LS/a;


# direct methods
.method constructor <init>(LS/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS/a$c;->b:LS/a;

    .line 2
    .line 3
    invoke-direct {p0}, LO/j;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public b(I)LO/i;
    .locals 0

    .line 1
    iget-object p0, p0, LS/a$c;->b:LS/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LS/a;->H(I)LO/i;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, LO/i;->f0(LO/i;)LO/i;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public d(I)LO/i;
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    iget-object p1, p0, LS/a$c;->b:LS/a;

    .line 5
    .line 6
    iget p1, p1, LS/a;->k:I

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object p1, p0, LS/a$c;->b:LS/a;

    .line 10
    .line 11
    iget p1, p1, LS/a;->l:I

    .line 12
    .line 13
    :goto_0
    const/high16 v0, -0x80000000

    .line 14
    .line 15
    if-ne p1, v0, :cond_1

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    return-object p0

    .line 19
    :cond_1
    invoke-virtual {p0, p1}, LS/a$c;->b(I)LO/i;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public f(IILandroid/os/Bundle;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LS/a$c;->b:LS/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LS/a;->P(IILandroid/os/Bundle;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
