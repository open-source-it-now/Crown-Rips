.class public final synthetic LZ3/h;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LZ3/a;


# instance fields
.field public final synthetic a:LZ3/o;

.field public final synthetic b:LZ3/a;

.field public final synthetic c:Ljava/util/concurrent/Executor;


# direct methods
.method public synthetic constructor <init>(LZ3/o;LZ3/a;Ljava/util/concurrent/Executor;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ3/h;->a:LZ3/o;

    .line 5
    .line 6
    iput-object p2, p0, LZ3/h;->b:LZ3/a;

    .line 7
    .line 8
    iput-object p3, p0, LZ3/h;->c:Ljava/util/concurrent/Executor;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final b(LZ3/n;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LZ3/h;->a:LZ3/o;

    .line 2
    .line 3
    iget-object v1, p0, LZ3/h;->b:LZ3/a;

    .line 4
    .line 5
    iget-object p0, p0, LZ3/h;->c:Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    invoke-static {v0, v1, p0, p1}, LZ3/n;->c(LZ3/o;LZ3/a;Ljava/util/concurrent/Executor;LZ3/n;)Lkotlin/Unit;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
