.class public interface abstract LP9/B0;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/coroutines/CoroutineContext$Element;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP9/B0$a;,
        LP9/B0$b;
    }
.end annotation


# static fields
.field public static final j:LP9/B0$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, LP9/B0$b;->a:LP9/B0$b;

    .line 2
    .line 3
    sput-object v0, LP9/B0;->j:LP9/B0$b;

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public abstract attachChild(LP9/w;)LP9/u;
.end method

.method public abstract synthetic cancel()V
.end method

.method public abstract cancel(Ljava/util/concurrent/CancellationException;)V
.end method

.method public abstract synthetic cancel(Ljava/lang/Throwable;)Z
.end method

.method public abstract getCancellationException()Ljava/util/concurrent/CancellationException;
.end method

.method public abstract getChildren()Lkotlin/sequences/Sequence;
.end method

.method public abstract getOnJoin()LX9/a;
.end method

.method public abstract getParent()LP9/B0;
.end method

.method public abstract invokeOnCompletion(Lkotlin/jvm/functions/Function1;)LP9/h0;
.end method

.method public abstract invokeOnCompletion(ZZLkotlin/jvm/functions/Function1;)LP9/h0;
.end method

.method public abstract isActive()Z
.end method

.method public abstract isCancelled()Z
.end method

.method public abstract isCompleted()Z
.end method

.method public abstract join(Lo8/c;)Ljava/lang/Object;
.end method

.method public abstract plus(LP9/B0;)LP9/B0;
.end method

.method public abstract start()Z
.end method
