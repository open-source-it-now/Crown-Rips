.class LJ/a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:LJ/j$c;

.field private final b:Ljava/util/concurrent/Executor;


# direct methods
.method constructor <init>(LJ/j$c;Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ/a;->a:LJ/j$c;

    .line 5
    .line 6
    iput-object p2, p0, LJ/a;->b:Ljava/util/concurrent/Executor;

    .line 7
    .line 8
    return-void
.end method

.method private a(I)V
    .locals 3

    .line 1
    iget-object v0, p0, LJ/a;->a:LJ/j$c;

    .line 2
    .line 3
    iget-object v1, p0, LJ/a;->b:Ljava/util/concurrent/Executor;

    .line 4
    .line 5
    new-instance v2, LJ/a$b;

    .line 6
    .line 7
    invoke-direct {v2, p0, v0, p1}, LJ/a$b;-><init>(LJ/a;LJ/j$c;I)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private c(Landroid/graphics/Typeface;)V
    .locals 3

    .line 1
    iget-object v0, p0, LJ/a;->a:LJ/j$c;

    .line 2
    .line 3
    iget-object v1, p0, LJ/a;->b:Ljava/util/concurrent/Executor;

    .line 4
    .line 5
    new-instance v2, LJ/a$a;

    .line 6
    .line 7
    invoke-direct {v2, p0, v0, p1}, LJ/a$a;-><init>(LJ/a;LJ/j$c;Landroid/graphics/Typeface;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method b(LJ/i$e;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, LJ/i$e;->a()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p1, p1, LJ/i$e;->a:Landroid/graphics/Typeface;

    .line 8
    .line 9
    invoke-direct {p0, p1}, LJ/a;->c(Landroid/graphics/Typeface;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget p1, p1, LJ/i$e;->b:I

    .line 14
    .line 15
    invoke-direct {p0, p1}, LJ/a;->a(I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
