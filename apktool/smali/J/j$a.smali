.class public LJ/j$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field private final a:I

.field private final b:Ljava/util/List;


# direct methods
.method constructor <init>(ILjava/util/List;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput p1, p0, LJ/j$a;->a:I

    .line 6
    iput-object p2, p0, LJ/j$a;->b:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(I[LJ/j$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, LJ/j$a;->a:I

    .line 3
    invoke-static {p2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LJ/j$a;->b:Ljava/util/List;

    return-void
.end method

.method static a(ILjava/util/List;)LJ/j$a;
    .locals 1

    .line 1
    new-instance v0, LJ/j$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LJ/j$a;-><init>(ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method static b(I[LJ/j$b;)LJ/j$a;
    .locals 1

    .line 1
    new-instance v0, LJ/j$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LJ/j$a;-><init>(I[LJ/j$b;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public c()[LJ/j$b;
    .locals 1

    .line 1
    iget-object p0, p0, LJ/j$a;->b:Ljava/util/List;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    check-cast p0, [LJ/j$b;

    .line 9
    .line 10
    return-object p0
.end method

.method public d()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LJ/j$a;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public e()I
    .locals 0

    .line 1
    iget p0, p0, LJ/j$a;->a:I

    .line 2
    .line 3
    return p0
.end method

.method f()Z
    .locals 1

    .line 1
    iget-object p0, p0, LJ/j$a;->b:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    const/4 v0, 0x1

    .line 8
    if-le p0, v0, :cond_0

    .line 9
    .line 10
    return v0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method
