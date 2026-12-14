.class LN/x0$j;
.super LN/x0$i;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN/x0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "j"
.end annotation


# instance fields
.field private o:LC/e;

.field private p:LC/e;

.field private q:LC/e;


# direct methods
.method constructor <init>(LN/x0;LN/x0$j;)V
    .locals 0

    .line 5
    invoke-direct {p0, p1, p2}, LN/x0$i;-><init>(LN/x0;LN/x0$i;)V

    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, LN/x0$j;->o:LC/e;

    .line 7
    iput-object p1, p0, LN/x0$j;->p:LC/e;

    .line 8
    iput-object p1, p0, LN/x0$j;->q:LC/e;

    return-void
.end method

.method constructor <init>(LN/x0;Landroid/view/WindowInsets;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LN/x0$i;-><init>(LN/x0;Landroid/view/WindowInsets;)V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, LN/x0$j;->o:LC/e;

    .line 3
    iput-object p1, p0, LN/x0$j;->p:LC/e;

    .line 4
    iput-object p1, p0, LN/x0$j;->q:LC/e;

    return-void
.end method


# virtual methods
.method h()LC/e;
    .locals 1

    .line 1
    iget-object v0, p0, LN/x0$j;->p:LC/e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LN/x0$g;->c:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getMandatorySystemGestureInsets()Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, LC/e;->d(Landroid/graphics/Insets;)LC/e;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LN/x0$j;->p:LC/e;

    .line 16
    .line 17
    :cond_0
    iget-object p0, p0, LN/x0$j;->p:LC/e;

    .line 18
    .line 19
    return-object p0
.end method

.method j()LC/e;
    .locals 1

    .line 1
    iget-object v0, p0, LN/x0$j;->o:LC/e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LN/x0$g;->c:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getSystemGestureInsets()Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, LC/e;->d(Landroid/graphics/Insets;)LC/e;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LN/x0$j;->o:LC/e;

    .line 16
    .line 17
    :cond_0
    iget-object p0, p0, LN/x0$j;->o:LC/e;

    .line 18
    .line 19
    return-object p0
.end method

.method l()LC/e;
    .locals 1

    .line 1
    iget-object v0, p0, LN/x0$j;->q:LC/e;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LN/x0$g;->c:Landroid/view/WindowInsets;

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/WindowInsets;->getTappableElementInsets()Landroid/graphics/Insets;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, LC/e;->d(Landroid/graphics/Insets;)LC/e;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LN/x0$j;->q:LC/e;

    .line 16
    .line 17
    :cond_0
    iget-object p0, p0, LN/x0$j;->q:LC/e;

    .line 18
    .line 19
    return-object p0
.end method

.method m(IIII)LN/x0;
    .locals 0

    .line 1
    iget-object p0, p0, LN/x0$g;->c:Landroid/view/WindowInsets;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Landroid/view/WindowInsets;->inset(IIII)Landroid/view/WindowInsets;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {p0}, LN/x0;->w(Landroid/view/WindowInsets;)LN/x0;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
