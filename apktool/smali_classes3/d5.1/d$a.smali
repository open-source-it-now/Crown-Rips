.class Ld5/d$a;
.super LB/k$e;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ld5/d;->h(Landroid/content/Context;Ld5/f;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Ld5/f;

.field final synthetic b:Ld5/d;


# direct methods
.method constructor <init>(Ld5/d;Ld5/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ld5/d$a;->b:Ld5/d;

    .line 2
    .line 3
    iput-object p2, p0, Ld5/d$a;->a:Ld5/f;

    .line 4
    .line 5
    invoke-direct {p0}, LB/k$e;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public f(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Ld5/d$a;->b:Ld5/d;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Ld5/d;->c(Ld5/d;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Ld5/d$a;->a:Ld5/f;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Ld5/f;->a(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public g(Landroid/graphics/Typeface;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ld5/d$a;->b:Ld5/d;

    .line 2
    .line 3
    iget v1, v0, Ld5/d;->f:I

    .line 4
    .line 5
    invoke-static {p1, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {v0, p1}, Ld5/d;->b(Ld5/d;Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Ld5/d$a;->b:Ld5/d;

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-static {p1, v0}, Ld5/d;->c(Ld5/d;Z)Z

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Ld5/d$a;->a:Ld5/f;

    .line 19
    .line 20
    iget-object p0, p0, Ld5/d$a;->b:Ld5/d;

    .line 21
    .line 22
    invoke-static {p0}, Ld5/d;->a(Ld5/d;)Landroid/graphics/Typeface;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    const/4 v0, 0x0

    .line 27
    invoke-virtual {p1, p0, v0}, Ld5/f;->b(Landroid/graphics/Typeface;Z)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
