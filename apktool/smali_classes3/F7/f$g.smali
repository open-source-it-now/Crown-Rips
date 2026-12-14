.class public final LF7/f$g;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LF7/f;->e()Lh7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:LF7/f;


# direct methods
.method public constructor <init>(LF7/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF7/f$g;->a:LF7/f;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    const-string v0, "<destruct>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    aget-object p1, p1, v0

    .line 8
    .line 9
    check-cast p1, Lexpo/modules/splashscreen/SplashScreenOptions;

    .line 10
    .line 11
    iget-object p0, p0, LF7/f$g;->a:LF7/f;

    .line 12
    .line 13
    invoke-virtual {p0}, Lh7/c;->a()LV6/d;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, LV6/d;->v()LP9/O;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    new-instance v3, LF7/f$a;

    .line 22
    .line 23
    const/4 p0, 0x0

    .line 24
    invoke-direct {v3, p1, p0}, LF7/f$a;-><init>(Lexpo/modules/splashscreen/SplashScreenOptions;Lo8/c;)V

    .line 25
    .line 26
    .line 27
    const/4 v4, 0x3

    .line 28
    const/4 v5, 0x0

    .line 29
    const/4 v1, 0x0

    .line 30
    const/4 v2, 0x0

    .line 31
    invoke-static/range {v0 .. v5}, LP9/i;->d(LP9/O;Lkotlin/coroutines/CoroutineContext;LP9/Q;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)LP9/B0;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LF7/f$g;->a([Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
