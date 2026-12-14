.class Landroidx/appcompat/widget/z$a;
.super Landroidx/appcompat/widget/K;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/appcompat/widget/z;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/content/res/Resources$Theme;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic p:Landroidx/appcompat/widget/z$f;

.field final synthetic q:Landroidx/appcompat/widget/z;


# direct methods
.method constructor <init>(Landroidx/appcompat/widget/z;Landroid/view/View;Landroidx/appcompat/widget/z$f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/appcompat/widget/z$a;->q:Landroidx/appcompat/widget/z;

    .line 2
    .line 3
    iput-object p3, p0, Landroidx/appcompat/widget/z$a;->p:Landroidx/appcompat/widget/z$f;

    .line 4
    .line 5
    invoke-direct {p0, p2}, Landroidx/appcompat/widget/K;-><init>(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public b()Lk/e;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/appcompat/widget/z$a;->p:Landroidx/appcompat/widget/z$f;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/widget/z$a;->q:Landroidx/appcompat/widget/z;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/appcompat/widget/z;->getInternalPopup()Landroidx/appcompat/widget/z$h;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/appcompat/widget/z$h;->a()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Landroidx/appcompat/widget/z$a;->q:Landroidx/appcompat/widget/z;

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/appcompat/widget/z;->b()V

    .line 16
    .line 17
    .line 18
    :cond_0
    const/4 p0, 0x1

    .line 19
    return p0
.end method
