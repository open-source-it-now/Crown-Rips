.class public Lg5/n$e;
.super Lg5/n$f;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg5/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation


# instance fields
.field private b:F

.field private c:F


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lg5/n$f;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static synthetic b(Lg5/n$e;)F
    .locals 0

    .line 1
    iget p0, p0, Lg5/n$e;->b:F

    .line 2
    .line 3
    return p0
.end method

.method static synthetic c(Lg5/n$e;F)F
    .locals 0

    .line 1
    iput p1, p0, Lg5/n$e;->b:F

    .line 2
    .line 3
    return p1
.end method

.method static synthetic d(Lg5/n$e;)F
    .locals 0

    .line 1
    iget p0, p0, Lg5/n$e;->c:F

    .line 2
    .line 3
    return p0
.end method

.method static synthetic e(Lg5/n$e;F)F
    .locals 0

    .line 1
    iput p1, p0, Lg5/n$e;->c:F

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public a(Landroid/graphics/Matrix;Landroid/graphics/Path;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lg5/n$f;->a:Landroid/graphics/Matrix;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/graphics/Matrix;->invert(Landroid/graphics/Matrix;)Z

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2, v0}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 7
    .line 8
    .line 9
    iget v0, p0, Lg5/n$e;->b:F

    .line 10
    .line 11
    iget p0, p0, Lg5/n$e;->c:F

    .line 12
    .line 13
    invoke-virtual {p2, v0, p0}, Landroid/graphics/Path;->lineTo(FF)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2, p1}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
