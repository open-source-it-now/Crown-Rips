.class LJ/i$c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ/i;->d(Landroid/content/Context;Ljava/util/List;ILjava/util/concurrent/Executor;LJ/a;)Landroid/graphics/Typeface;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:Landroid/content/Context;

.field final synthetic c:Ljava/util/List;

.field final synthetic d:I


# direct methods
.method constructor <init>(Ljava/lang/String;Landroid/content/Context;Ljava/util/List;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ/i$c;->a:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, LJ/i$c;->b:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, LJ/i$c;->c:Ljava/util/List;

    .line 6
    .line 7
    iput p4, p0, LJ/i$c;->d:I

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a()LJ/i$e;
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, LJ/i$c;->a:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, LJ/i$c;->b:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v2, p0, LJ/i$c;->c:Ljava/util/List;

    .line 6
    .line 7
    iget p0, p0, LJ/i$c;->d:I

    .line 8
    .line 9
    invoke-static {v0, v1, v2, p0}, LJ/i;->c(Ljava/lang/String;Landroid/content/Context;Ljava/util/List;I)LJ/i$e;

    .line 10
    .line 11
    .line 12
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    return-object p0

    .line 14
    :catchall_0
    new-instance p0, LJ/i$e;

    .line 15
    .line 16
    const/4 v0, -0x3

    .line 17
    invoke-direct {p0, v0}, LJ/i$e;-><init>(I)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, LJ/i$c;->a()LJ/i$e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
