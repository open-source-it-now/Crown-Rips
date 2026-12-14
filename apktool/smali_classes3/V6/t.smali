.class public abstract LV6/t;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# direct methods
.method public static final a(LV6/s;)Lcom/facebook/react/bridge/Promise;
    .locals 2

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Lexpo/modules/kotlin/jni/PromiseImpl;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    new-instance v0, LV6/t$b;

    .line 11
    .line 12
    move-object v1, p0

    .line 13
    check-cast v1, Lexpo/modules/kotlin/jni/PromiseImpl;

    .line 14
    .line 15
    invoke-virtual {v1}, Lexpo/modules/kotlin/jni/PromiseImpl;->a()Lexpo/modules/kotlin/jni/JavaCallback;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {v0, v1}, LV6/t$b;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, LV6/t$c;

    .line 24
    .line 25
    invoke-direct {v0, p0}, LV6/t$c;-><init>(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    new-instance v1, LV6/t$a;

    .line 29
    .line 30
    invoke-direct {v1, v0, p0}, LV6/t$a;-><init>(Lkotlin/jvm/functions/Function1;LV6/s;)V

    .line 31
    .line 32
    .line 33
    return-object v1
.end method
