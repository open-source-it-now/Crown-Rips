.class LN/f0$a;
.super Landroid/animation/AnimatorListenerAdapter;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN/f0;->h(Landroid/view/View;LN/g0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:LN/g0;

.field final synthetic b:Landroid/view/View;

.field final synthetic c:LN/f0;


# direct methods
.method constructor <init>(LN/f0;LN/g0;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN/f0$a;->c:LN/f0;

    .line 2
    .line 3
    iput-object p2, p0, LN/f0$a;->a:LN/g0;

    .line 4
    .line 5
    iput-object p3, p0, LN/f0$a;->b:Landroid/view/View;

    .line 6
    .line 7
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    iget-object p1, p0, LN/f0$a;->a:LN/g0;

    .line 2
    .line 3
    iget-object p0, p0, LN/f0$a;->b:Landroid/view/View;

    .line 4
    .line 5
    invoke-interface {p1, p0}, LN/g0;->a(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    iget-object p1, p0, LN/f0$a;->a:LN/g0;

    .line 2
    .line 3
    iget-object p0, p0, LN/f0$a;->b:Landroid/view/View;

    .line 4
    .line 5
    invoke-interface {p1, p0}, LN/g0;->b(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    iget-object p1, p0, LN/f0$a;->a:LN/g0;

    .line 2
    .line 3
    iget-object p0, p0, LN/f0$a;->b:Landroid/view/View;

    .line 4
    .line 5
    invoke-interface {p1, p0}, LN/g0;->c(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
