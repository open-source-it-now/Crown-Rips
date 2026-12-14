.class Landroidx/swiperefreshlayout/widget/c$f;
.super Landroid/view/animation/Animation;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/swiperefreshlayout/widget/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/swiperefreshlayout/widget/c;


# direct methods
.method constructor <init>(Landroidx/swiperefreshlayout/widget/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/swiperefreshlayout/widget/c$f;->a:Landroidx/swiperefreshlayout/widget/c;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/view/animation/Animation;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public applyTransformation(FLandroid/view/animation/Transformation;)V
    .locals 2

    .line 1
    iget-object p2, p0, Landroidx/swiperefreshlayout/widget/c$f;->a:Landroidx/swiperefreshlayout/widget/c;

    .line 2
    .line 3
    iget-boolean v0, p2, Landroidx/swiperefreshlayout/widget/c;->Q:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget v0, p2, Landroidx/swiperefreshlayout/widget/c;->G:I

    .line 8
    .line 9
    iget p2, p2, Landroidx/swiperefreshlayout/widget/c;->F:I

    .line 10
    .line 11
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    sub-int/2addr v0, p2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget v0, p2, Landroidx/swiperefreshlayout/widget/c;->G:I

    .line 18
    .line 19
    :goto_0
    iget-object p2, p0, Landroidx/swiperefreshlayout/widget/c$f;->a:Landroidx/swiperefreshlayout/widget/c;

    .line 20
    .line 21
    iget v1, p2, Landroidx/swiperefreshlayout/widget/c;->D:I

    .line 22
    .line 23
    sub-int/2addr v0, v1

    .line 24
    int-to-float v0, v0

    .line 25
    mul-float/2addr v0, p1

    .line 26
    float-to-int v0, v0

    .line 27
    add-int/2addr v1, v0

    .line 28
    iget-object p2, p2, Landroidx/swiperefreshlayout/widget/c;->B:Landroidx/swiperefreshlayout/widget/a;

    .line 29
    .line 30
    invoke-virtual {p2}, Landroid/view/View;->getTop()I

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    sub-int/2addr v1, p2

    .line 35
    iget-object p2, p0, Landroidx/swiperefreshlayout/widget/c$f;->a:Landroidx/swiperefreshlayout/widget/c;

    .line 36
    .line 37
    invoke-virtual {p2, v1}, Landroidx/swiperefreshlayout/widget/c;->setTargetOffsetTopAndBottom(I)V

    .line 38
    .line 39
    .line 40
    iget-object p0, p0, Landroidx/swiperefreshlayout/widget/c$f;->a:Landroidx/swiperefreshlayout/widget/c;

    .line 41
    .line 42
    iget-object p0, p0, Landroidx/swiperefreshlayout/widget/c;->I:Landroidx/swiperefreshlayout/widget/b;

    .line 43
    .line 44
    const/high16 p2, 0x3f800000    # 1.0f

    .line 45
    .line 46
    sub-float/2addr p2, p1

    .line 47
    invoke-virtual {p0, p2}, Landroidx/swiperefreshlayout/widget/b;->e(F)V

    .line 48
    .line 49
    .line 50
    return-void
.end method
