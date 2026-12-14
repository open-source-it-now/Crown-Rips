.class LN/k0$c$a$b;
.super Landroid/animation/AnimatorListenerAdapter;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN/k0$c$a;->onApplyWindowInsets(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:LN/k0;

.field final synthetic b:Landroid/view/View;

.field final synthetic c:LN/k0$c$a;


# direct methods
.method constructor <init>(LN/k0$c$a;LN/k0;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN/k0$c$a$b;->c:LN/k0$c$a;

    .line 2
    .line 3
    iput-object p2, p0, LN/k0$c$a$b;->a:LN/k0;

    .line 4
    .line 5
    iput-object p3, p0, LN/k0$c$a$b;->b:Landroid/view/View;

    .line 6
    .line 7
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-object p1, p0, LN/k0$c$a$b;->a:LN/k0;

    .line 2
    .line 3
    const/high16 v0, 0x3f800000    # 1.0f

    .line 4
    .line 5
    invoke-virtual {p1, v0}, LN/k0;->e(F)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, LN/k0$c$a$b;->b:Landroid/view/View;

    .line 9
    .line 10
    iget-object p0, p0, LN/k0$c$a$b;->a:LN/k0;

    .line 11
    .line 12
    invoke-static {p1, p0}, LN/k0$c;->i(Landroid/view/View;LN/k0;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
