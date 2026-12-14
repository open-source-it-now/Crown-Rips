.class public final LI2/b$c;
.super Lcom/facebook/imagepipeline/producers/f;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/b;->k(LI2/b$b;Lcom/facebook/imagepipeline/producers/U$a;Lokhttp3/Request;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lokhttp3/Call;

.field final synthetic b:LI2/b;


# direct methods
.method constructor <init>(Lokhttp3/Call;LI2/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/b$c;->a:Lokhttp3/Call;

    .line 2
    .line 3
    iput-object p2, p0, LI2/b$c;->b:LI2/b;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/facebook/imagepipeline/producers/f;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic e(Lokhttp3/Call;)V
    .locals 0

    .line 1
    invoke-static {p0}, LI2/b$c;->f(Lokhttp3/Call;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private static final f(Lokhttp3/Call;)V
    .locals 0

    .line 1
    invoke-interface {p0}, Lokhttp3/Call;->cancel()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, LI2/b$c;->a:Lokhttp3/Call;

    .line 16
    .line 17
    invoke-interface {p0}, Lokhttp3/Call;->cancel()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v0, p0, LI2/b$c;->b:LI2/b;

    .line 22
    .line 23
    invoke-static {v0}, LI2/b;->f(LI2/b;)Ljava/util/concurrent/Executor;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object p0, p0, LI2/b$c;->a:Lokhttp3/Call;

    .line 28
    .line 29
    new-instance v1, LI2/c;

    .line 30
    .line 31
    invoke-direct {v1, p0}, LI2/c;-><init>(Lokhttp3/Call;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method
