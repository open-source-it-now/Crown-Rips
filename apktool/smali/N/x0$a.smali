.class public final LN/x0$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN/x0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:LN/x0$f;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    if-lt v0, v1, :cond_0

    .line 3
    new-instance v0, LN/x0$e;

    invoke-direct {v0}, LN/x0$e;-><init>()V

    iput-object v0, p0, LN/x0$a;->a:LN/x0$f;

    return-void

    :cond_0
    const/16 v1, 0x1f

    if-lt v0, v1, :cond_1

    .line 4
    new-instance v0, LN/x0$d;

    invoke-direct {v0}, LN/x0$d;-><init>()V

    iput-object v0, p0, LN/x0$a;->a:LN/x0$f;

    return-void

    :cond_1
    const/16 v1, 0x1e

    if-lt v0, v1, :cond_2

    .line 5
    new-instance v0, LN/x0$c;

    invoke-direct {v0}, LN/x0$c;-><init>()V

    iput-object v0, p0, LN/x0$a;->a:LN/x0$f;

    return-void

    .line 6
    :cond_2
    new-instance v0, LN/x0$b;

    invoke-direct {v0}, LN/x0$b;-><init>()V

    iput-object v0, p0, LN/x0$a;->a:LN/x0$f;

    return-void
.end method

.method public constructor <init>(LN/x0;)V
    .locals 2

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    if-lt v0, v1, :cond_0

    .line 9
    new-instance v0, LN/x0$e;

    invoke-direct {v0, p1}, LN/x0$e;-><init>(LN/x0;)V

    iput-object v0, p0, LN/x0$a;->a:LN/x0$f;

    return-void

    :cond_0
    const/16 v1, 0x1f

    if-lt v0, v1, :cond_1

    .line 10
    new-instance v0, LN/x0$d;

    invoke-direct {v0, p1}, LN/x0$d;-><init>(LN/x0;)V

    iput-object v0, p0, LN/x0$a;->a:LN/x0$f;

    return-void

    :cond_1
    const/16 v1, 0x1e

    if-lt v0, v1, :cond_2

    .line 11
    new-instance v0, LN/x0$c;

    invoke-direct {v0, p1}, LN/x0$c;-><init>(LN/x0;)V

    iput-object v0, p0, LN/x0$a;->a:LN/x0$f;

    return-void

    .line 12
    :cond_2
    new-instance v0, LN/x0$b;

    invoke-direct {v0, p1}, LN/x0$b;-><init>(LN/x0;)V

    iput-object v0, p0, LN/x0$a;->a:LN/x0$f;

    return-void
.end method


# virtual methods
.method public a()LN/x0;
    .locals 0

    .line 1
    iget-object p0, p0, LN/x0$a;->a:LN/x0$f;

    .line 2
    .line 3
    invoke-virtual {p0}, LN/x0$f;->b()LN/x0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public b(ILC/e;)LN/x0$a;
    .locals 1

    .line 1
    iget-object v0, p0, LN/x0$a;->a:LN/x0$f;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LN/x0$f;->c(ILC/e;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public c(LC/e;)LN/x0$a;
    .locals 1

    .line 1
    iget-object v0, p0, LN/x0$a;->a:LN/x0$f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LN/x0$f;->e(LC/e;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public d(LC/e;)LN/x0$a;
    .locals 1

    .line 1
    iget-object v0, p0, LN/x0$a;->a:LN/x0$f;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LN/x0$f;->g(LC/e;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
