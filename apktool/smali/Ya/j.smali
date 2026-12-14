.class final LYa/j;
.super LYa/o;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LYa/j$b;
    }
.end annotation


# instance fields
.field private final e:I

.field private final f:I

.field private final g:I


# direct methods
.method private constructor <init>(LYa/j$b;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, LYa/o;-><init>(LYa/o$a;)V

    invoke-static {p1}, LYa/j$b;->i(LYa/j$b;)I

    move-result v0

    iput v0, p0, LYa/j;->e:I

    invoke-static {p1}, LYa/j$b;->j(LYa/j$b;)I

    move-result v0

    iput v0, p0, LYa/j;->f:I

    invoke-static {p1}, LYa/j$b;->k(LYa/j$b;)I

    move-result p1

    iput p1, p0, LYa/j;->g:I

    return-void
.end method

.method synthetic constructor <init>(LYa/j$b;LYa/j$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LYa/j;-><init>(LYa/j$b;)V

    return-void
.end method


# virtual methods
.method protected d()[B
    .locals 3

    .line 1
    invoke-super {p0}, LYa/o;->d()[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, LYa/j;->e:I

    .line 6
    .line 7
    const/16 v2, 0x10

    .line 8
    .line 9
    invoke-static {v1, v0, v2}, Lub/g;->c(I[BI)V

    .line 10
    .line 11
    .line 12
    iget v1, p0, LYa/j;->f:I

    .line 13
    .line 14
    const/16 v2, 0x14

    .line 15
    .line 16
    invoke-static {v1, v0, v2}, Lub/g;->c(I[BI)V

    .line 17
    .line 18
    .line 19
    iget p0, p0, LYa/j;->g:I

    .line 20
    .line 21
    const/16 v1, 0x18

    .line 22
    .line 23
    invoke-static {p0, v0, v1}, Lub/g;->c(I[BI)V

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method protected e()I
    .locals 0

    .line 1
    iget p0, p0, LYa/j;->f:I

    .line 2
    .line 3
    return p0
.end method

.method protected f()I
    .locals 0

    .line 1
    iget p0, p0, LYa/j;->g:I

    .line 2
    .line 3
    return p0
.end method

.method protected g()I
    .locals 0

    .line 1
    iget p0, p0, LYa/j;->e:I

    .line 2
    .line 3
    return p0
.end method
