.class public Lg2/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final t:Lf2/q;

.field public static final u:Lf2/q;


# instance fields
.field private a:Landroid/content/res/Resources;

.field private b:I

.field private c:F

.field private d:Landroid/graphics/drawable/Drawable;

.field private e:Lf2/q;

.field private f:Landroid/graphics/drawable/Drawable;

.field private g:Lf2/q;

.field private h:Landroid/graphics/drawable/Drawable;

.field private i:Lf2/q;

.field private j:Landroid/graphics/drawable/Drawable;

.field private k:Lf2/q;

.field private l:Lf2/q;

.field private m:Landroid/graphics/Matrix;

.field private n:Landroid/graphics/PointF;

.field private o:Landroid/graphics/ColorFilter;

.field private p:Landroid/graphics/drawable/Drawable;

.field private q:Ljava/util/List;

.field private r:Landroid/graphics/drawable/Drawable;

.field private s:Lg2/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lf2/q;->h:Lf2/q;

    .line 2
    .line 3
    sput-object v0, Lg2/b;->t:Lf2/q;

    .line 4
    .line 5
    sget-object v0, Lf2/q;->i:Lf2/q;

    .line 6
    .line 7
    sput-object v0, Lg2/b;->u:Lf2/q;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/res/Resources;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg2/b;->a:Landroid/content/res/Resources;

    .line 5
    .line 6
    invoke-direct {p0}, Lg2/b;->s()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method private s()V
    .locals 2

    .line 1
    const/16 v0, 0x12c

    .line 2
    .line 3
    iput v0, p0, Lg2/b;->b:I

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput v0, p0, Lg2/b;->c:F

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lg2/b;->d:Landroid/graphics/drawable/Drawable;

    .line 10
    .line 11
    sget-object v1, Lg2/b;->t:Lf2/q;

    .line 12
    .line 13
    iput-object v1, p0, Lg2/b;->e:Lf2/q;

    .line 14
    .line 15
    iput-object v0, p0, Lg2/b;->f:Landroid/graphics/drawable/Drawable;

    .line 16
    .line 17
    iput-object v1, p0, Lg2/b;->g:Lf2/q;

    .line 18
    .line 19
    iput-object v0, p0, Lg2/b;->h:Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    iput-object v1, p0, Lg2/b;->i:Lf2/q;

    .line 22
    .line 23
    iput-object v0, p0, Lg2/b;->j:Landroid/graphics/drawable/Drawable;

    .line 24
    .line 25
    iput-object v1, p0, Lg2/b;->k:Lf2/q;

    .line 26
    .line 27
    sget-object v1, Lg2/b;->u:Lf2/q;

    .line 28
    .line 29
    iput-object v1, p0, Lg2/b;->l:Lf2/q;

    .line 30
    .line 31
    iput-object v0, p0, Lg2/b;->m:Landroid/graphics/Matrix;

    .line 32
    .line 33
    iput-object v0, p0, Lg2/b;->n:Landroid/graphics/PointF;

    .line 34
    .line 35
    iput-object v0, p0, Lg2/b;->o:Landroid/graphics/ColorFilter;

    .line 36
    .line 37
    iput-object v0, p0, Lg2/b;->p:Landroid/graphics/drawable/Drawable;

    .line 38
    .line 39
    iput-object v0, p0, Lg2/b;->q:Ljava/util/List;

    .line 40
    .line 41
    iput-object v0, p0, Lg2/b;->r:Landroid/graphics/drawable/Drawable;

    .line 42
    .line 43
    iput-object v0, p0, Lg2/b;->s:Lg2/d;

    .line 44
    .line 45
    return-void
.end method

.method private u()V
    .locals 1

    .line 1
    iget-object p0, p0, Lg2/b;->q:Ljava/util/List;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    invoke-static {v0}, LI1/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void
.end method


# virtual methods
.method public a()Lg2/a;
    .locals 1

    .line 1
    invoke-direct {p0}, Lg2/b;->u()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lg2/a;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lg2/a;-><init>(Lg2/b;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method

.method public b()Landroid/graphics/ColorFilter;
    .locals 0

    .line 1
    iget-object p0, p0, Lg2/b;->o:Landroid/graphics/ColorFilter;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()Landroid/graphics/PointF;
    .locals 0

    .line 1
    iget-object p0, p0, Lg2/b;->n:Landroid/graphics/PointF;

    .line 2
    .line 3
    return-object p0
.end method

.method public d()Lf2/q;
    .locals 0

    .line 1
    iget-object p0, p0, Lg2/b;->l:Lf2/q;

    .line 2
    .line 3
    return-object p0
.end method

.method public e()Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 1
    iget-object p0, p0, Lg2/b;->p:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object p0
.end method

.method public f()I
    .locals 0

    .line 1
    iget p0, p0, Lg2/b;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public g()Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 1
    iget-object p0, p0, Lg2/b;->h:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object p0
.end method

.method public h()Lf2/q;
    .locals 0

    .line 1
    iget-object p0, p0, Lg2/b;->i:Lf2/q;

    .line 2
    .line 3
    return-object p0
.end method

.method public i()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lg2/b;->q:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public j()Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 1
    iget-object p0, p0, Lg2/b;->d:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object p0
.end method

.method public k()Lf2/q;
    .locals 0

    .line 1
    iget-object p0, p0, Lg2/b;->e:Lf2/q;

    .line 2
    .line 3
    return-object p0
.end method

.method public l()Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 1
    iget-object p0, p0, Lg2/b;->r:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object p0
.end method

.method public m()Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 1
    iget-object p0, p0, Lg2/b;->j:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object p0
.end method

.method public n()Lf2/q;
    .locals 0

    .line 1
    iget-object p0, p0, Lg2/b;->k:Lf2/q;

    .line 2
    .line 3
    return-object p0
.end method

.method public o()Landroid/content/res/Resources;
    .locals 0

    .line 1
    iget-object p0, p0, Lg2/b;->a:Landroid/content/res/Resources;

    .line 2
    .line 3
    return-object p0
.end method

.method public p()Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 1
    iget-object p0, p0, Lg2/b;->f:Landroid/graphics/drawable/Drawable;

    .line 2
    .line 3
    return-object p0
.end method

.method public q()Lf2/q;
    .locals 0

    .line 1
    iget-object p0, p0, Lg2/b;->g:Lf2/q;

    .line 2
    .line 3
    return-object p0
.end method

.method public r()Lg2/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lg2/b;->s:Lg2/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public t(Lg2/d;)Lg2/b;
    .locals 0

    .line 1
    iput-object p1, p0, Lg2/b;->s:Lg2/d;

    .line 2
    .line 3
    return-object p0
.end method
