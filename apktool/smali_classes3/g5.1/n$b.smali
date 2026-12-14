.class Lg5/n$b;
.super Lg5/n$g;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg5/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "b"
.end annotation


# instance fields
.field private final c:Lg5/n$d;


# direct methods
.method public constructor <init>(Lg5/n$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lg5/n$g;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg5/n$b;->c:Lg5/n$d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroid/graphics/Matrix;Lf5/a;ILandroid/graphics/Canvas;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lg5/n$b;->c:Lg5/n$d;

    .line 2
    .line 3
    invoke-static {v0}, Lg5/n$d;->h(Lg5/n$d;)F

    .line 4
    .line 5
    .line 6
    move-result v6

    .line 7
    iget-object v0, p0, Lg5/n$b;->c:Lg5/n$d;

    .line 8
    .line 9
    invoke-static {v0}, Lg5/n$d;->i(Lg5/n$d;)F

    .line 10
    .line 11
    .line 12
    move-result v7

    .line 13
    new-instance v4, Landroid/graphics/RectF;

    .line 14
    .line 15
    iget-object v0, p0, Lg5/n$b;->c:Lg5/n$d;

    .line 16
    .line 17
    invoke-static {v0}, Lg5/n$d;->b(Lg5/n$d;)F

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget-object v1, p0, Lg5/n$b;->c:Lg5/n$d;

    .line 22
    .line 23
    invoke-static {v1}, Lg5/n$d;->c(Lg5/n$d;)F

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    iget-object v2, p0, Lg5/n$b;->c:Lg5/n$d;

    .line 28
    .line 29
    invoke-static {v2}, Lg5/n$d;->d(Lg5/n$d;)F

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    iget-object p0, p0, Lg5/n$b;->c:Lg5/n$d;

    .line 34
    .line 35
    invoke-static {p0}, Lg5/n$d;->e(Lg5/n$d;)F

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    invoke-direct {v4, v0, v1, v2, p0}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 40
    .line 41
    .line 42
    move-object v3, p1

    .line 43
    move-object v1, p2

    .line 44
    move v5, p3

    .line 45
    move-object v2, p4

    .line 46
    invoke-virtual/range {v1 .. v7}, Lf5/a;->a(Landroid/graphics/Canvas;Landroid/graphics/Matrix;Landroid/graphics/RectF;IFF)V

    .line 47
    .line 48
    .line 49
    return-void
.end method
