.class Lf2/v;
.super Lf2/p;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final l:Lf2/q;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lf2/v;

    .line 2
    .line 3
    invoke-direct {v0}, Lf2/v;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lf2/v;->l:Lf2/q;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lf2/p;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public b(Landroid/graphics/Matrix;Landroid/graphics/Rect;IIFFFF)V
    .locals 0

    .line 1
    invoke-static {p7, p8}, Ljava/lang/Math;->min(FF)F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    iget p5, p2, Landroid/graphics/Rect;->left:I

    .line 6
    .line 7
    int-to-float p5, p5

    .line 8
    invoke-virtual {p2}, Landroid/graphics/Rect;->width()I

    .line 9
    .line 10
    .line 11
    move-result p6

    .line 12
    int-to-float p6, p6

    .line 13
    int-to-float p3, p3

    .line 14
    mul-float/2addr p3, p0

    .line 15
    sub-float/2addr p6, p3

    .line 16
    const/high16 p3, 0x3f000000    # 0.5f

    .line 17
    .line 18
    mul-float/2addr p6, p3

    .line 19
    add-float/2addr p5, p6

    .line 20
    iget p6, p2, Landroid/graphics/Rect;->top:I

    .line 21
    .line 22
    int-to-float p6, p6

    .line 23
    invoke-virtual {p2}, Landroid/graphics/Rect;->height()I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    int-to-float p2, p2

    .line 28
    int-to-float p4, p4

    .line 29
    mul-float/2addr p4, p0

    .line 30
    sub-float/2addr p2, p4

    .line 31
    mul-float/2addr p2, p3

    .line 32
    add-float/2addr p6, p2

    .line 33
    invoke-virtual {p1, p0, p0}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 34
    .line 35
    .line 36
    add-float/2addr p5, p3

    .line 37
    float-to-int p0, p5

    .line 38
    int-to-float p0, p0

    .line 39
    add-float/2addr p6, p3

    .line 40
    float-to-int p2, p6

    .line 41
    int-to-float p2, p2

    .line 42
    invoke-virtual {p1, p0, p2}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "fit_center"

    .line 2
    .line 3
    return-object p0
.end method
