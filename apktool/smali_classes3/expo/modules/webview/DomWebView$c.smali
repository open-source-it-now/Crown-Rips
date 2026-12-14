.class final Lexpo/modules/webview/DomWebView$c;
.super Lkotlin/coroutines/jvm/internal/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lexpo/modules/webview/DomWebView;->evalSync(Ljava/lang/String;)Ljava/lang/String;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field a:I

.field final synthetic b:Lexpo/modules/webview/DomWebView;

.field final synthetic c:I

.field final synthetic d:Ljava/lang/String;


# direct methods
.method constructor <init>(Lexpo/modules/webview/DomWebView;ILjava/lang/String;Lo8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lexpo/modules/webview/DomWebView$c;->b:Lexpo/modules/webview/DomWebView;

    .line 2
    .line 3
    iput p2, p0, Lexpo/modules/webview/DomWebView$c;->c:I

    .line 4
    .line 5
    iput-object p3, p0, Lexpo/modules/webview/DomWebView$c;->d:Ljava/lang/String;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/m;-><init>(ILo8/c;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lo8/c;)Lo8/c;
    .locals 2

    .line 1
    new-instance p1, Lexpo/modules/webview/DomWebView$c;

    .line 2
    .line 3
    iget-object v0, p0, Lexpo/modules/webview/DomWebView$c;->b:Lexpo/modules/webview/DomWebView;

    .line 4
    .line 5
    iget v1, p0, Lexpo/modules/webview/DomWebView$c;->c:I

    .line 6
    .line 7
    iget-object p0, p0, Lexpo/modules/webview/DomWebView$c;->d:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p1, v0, v1, p0, p2}, Lexpo/modules/webview/DomWebView$c;-><init>(Lexpo/modules/webview/DomWebView;ILjava/lang/String;Lo8/c;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final invoke(LP9/O;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lexpo/modules/webview/DomWebView$c;->create(Ljava/lang/Object;Lo8/c;)Lo8/c;

    move-result-object p0

    check-cast p0, Lexpo/modules/webview/DomWebView$c;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lexpo/modules/webview/DomWebView$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LP9/O;

    check-cast p2, Lo8/c;

    invoke-virtual {p0, p1, p2}, Lexpo/modules/webview/DomWebView$c;->invoke(LP9/O;Lo8/c;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lexpo/modules/webview/DomWebView$c;->a:I

    .line 6
    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-object p1

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Ll8/n;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lexpo/modules/webview/DomWebView$c;->b:Lexpo/modules/webview/DomWebView;

    .line 28
    .line 29
    iget v1, p0, Lexpo/modules/webview/DomWebView$c;->c:I

    .line 30
    .line 31
    iget-object v3, p0, Lexpo/modules/webview/DomWebView$c;->d:Ljava/lang/String;

    .line 32
    .line 33
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iput v2, p0, Lexpo/modules/webview/DomWebView$c;->a:I

    .line 37
    .line 38
    invoke-static {p1, v1, v3, p0}, Lexpo/modules/webview/DomWebView;->access$nativeJsiEvalSync(Lexpo/modules/webview/DomWebView;ILjava/lang/String;Lo8/c;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    if-ne p0, v0, :cond_2

    .line 43
    .line 44
    return-object v0

    .line 45
    :cond_2
    return-object p0
.end method
