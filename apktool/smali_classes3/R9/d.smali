.class public final synthetic LR9/d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lx8/n;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:LR9/e;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;LR9/e;LX9/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR9/d;->a:Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p2, p0, LR9/d;->b:LR9/e;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, LR9/d;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LR9/d;->b:LR9/e;

    .line 4
    .line 5
    move-object v3, p1

    .line 6
    check-cast v3, Ljava/lang/Throwable;

    .line 7
    .line 8
    move-object v5, p3

    .line 9
    check-cast v5, Lkotlin/coroutines/CoroutineContext;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    move-object v4, p2

    .line 13
    invoke-static/range {v0 .. v5}, LR9/e;->d(Ljava/lang/Object;LR9/e;LX9/e;Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)Lkotlin/Unit;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
