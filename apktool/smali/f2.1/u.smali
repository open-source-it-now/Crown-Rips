.class Lf2/u;
.super Lf2/p;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final l:Lf2/q;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lf2/u;

    .line 2
    .line 3
    invoke-direct {v0}, Lf2/u;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lf2/u;->l:Lf2/q;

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
    iget p3, p2, Landroid/graphics/Rect;->left:I

    .line 6
    .line 7
    int-to-float p3, p3

    .line 8
    iget p5, p2, Landroid/graphics/Rect;->top:I

    .line 9
    .line 10
    int-to-float p5, p5

    .line 11
    invoke-virtual {p2}, Landroid/graphics/Rect;->height()I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    int-to-float p2, p2

    .line 16
    int-to-float p4, p4

    .line 17
    mul-float/2addr p4, p0

    .line 18
    sub-float/2addr p2, p4

    .line 19
    add-float/2addr p5, p2

    .line 20
    invoke-virtual {p1, p0, p0}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 21
    .line 22
    .line 23
    const/high16 p0, 0x3f000000    # 0.5f

    .line 24
    .line 25
    add-float/2addr p3, p0

    .line 26
    float-to-int p2, p3

    .line 27
    int-to-float p2, p2

    .line 28
    add-float/2addr p5, p0

    .line 29
    float-to-int p0, p5

    .line 30
    int-to-float p0, p0

    .line 31
    invoke-virtual {p1, p2, p0}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "fit_bottom_start"

    .line 2
    .line 3
    return-object p0
.end method
