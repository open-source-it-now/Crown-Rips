.class public LYa/g$b;
.super LYa/o$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LYa/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xc
    name = "b"
.end annotation


# instance fields
.field private e:I

.field private f:I


# direct methods
.method protected constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-direct {p0, v0}, LYa/o$a;-><init>(I)V

    .line 3
    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput v0, p0, LYa/g$b;->e:I

    .line 7
    .line 8
    iput v0, p0, LYa/g$b;->f:I

    .line 9
    .line 10
    return-void
.end method

.method static synthetic i(LYa/g$b;)I
    .locals 0

    .line 1
    iget p0, p0, LYa/g$b;->e:I

    .line 2
    .line 3
    return p0
.end method

.method static synthetic j(LYa/g$b;)I
    .locals 0

    .line 1
    iget p0, p0, LYa/g$b;->f:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method protected bridge synthetic e()LYa/o$a;
    .locals 0

    .line 1
    invoke-virtual {p0}, LYa/g$b;->l()LYa/g$b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method protected k()LYa/o;
    .locals 2

    .line 1
    new-instance v0, LYa/g;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LYa/g;-><init>(LYa/g$b;LYa/g$a;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method protected l()LYa/g$b;
    .locals 0

    .line 1
    return-object p0
.end method

.method protected m(I)LYa/g$b;
    .locals 0

    .line 1
    iput p1, p0, LYa/g$b;->e:I

    .line 2
    .line 3
    return-object p0
.end method

.method protected n(I)LYa/g$b;
    .locals 0

    .line 1
    iput p1, p0, LYa/g$b;->f:I

    .line 2
    .line 3
    return-object p0
.end method
