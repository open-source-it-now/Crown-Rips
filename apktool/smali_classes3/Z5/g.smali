.class public LZ5/g;
.super LZ5/c;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private b:Ljava/util/concurrent/ExecutorService;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/ExecutorService;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LZ5/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ5/g;->b:Ljava/util/concurrent/ExecutorService;

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic d(LZ5/g;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LZ5/c;->b(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Ljava/util/List;)V
    .locals 2

    .line 1
    iget-object v0, p0, LZ5/g;->b:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    new-instance v1, LZ5/f;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, LZ5/f;-><init>(LZ5/g;Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    .line 9
    .line 10
    .line 11
    return-void
.end method
