.class final LK6/e$d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK6/e;->e()Lh7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:LV6/s;

.field final synthetic b:Lexpo/modules/fetch/NativeRequest;


# direct methods
.method constructor <init>(LV6/s;Lexpo/modules/fetch/NativeRequest;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK6/e$d;->a:LV6/s;

    .line 2
    .line 3
    iput-object p2, p0, LK6/e$d;->b:Lexpo/modules/fetch/NativeRequest;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LK6/q;)V
    .locals 3

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LK6/q;->d:LK6/q;

    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, LK6/e$d;->a:LV6/s;

    .line 11
    .line 12
    invoke-interface {p0}, LV6/s;->b()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    sget-object v0, LK6/q;->n:LK6/q;

    .line 17
    .line 18
    if-ne p1, v0, :cond_4

    .line 19
    .line 20
    iget-object p1, p0, LK6/e$d;->a:LV6/s;

    .line 21
    .line 22
    iget-object p0, p0, LK6/e$d;->b:Lexpo/modules/fetch/NativeRequest;

    .line 23
    .line 24
    invoke-virtual {p0}, Lexpo/modules/fetch/NativeRequest;->g1()Lexpo/modules/fetch/NativeResponse;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, Lexpo/modules/fetch/NativeResponse;->L1()Ljava/lang/Exception;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    if-eqz p0, :cond_3

    .line 33
    .line 34
    instance-of v0, p0, Lexpo/modules/kotlin/exception/CodedException;

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    check-cast p0, Lexpo/modules/kotlin/exception/CodedException;

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    instance-of v0, p0, LC6/a;

    .line 42
    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    new-instance v0, Lexpo/modules/kotlin/exception/CodedException;

    .line 46
    .line 47
    check-cast p0, LC6/a;

    .line 48
    .line 49
    invoke-virtual {p0}, LC6/a;->a()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-direct {v0, v1, v2, p0}, Lexpo/modules/kotlin/exception/CodedException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    :goto_0
    move-object p0, v0

    .line 65
    goto :goto_1

    .line 66
    :cond_2
    new-instance v0, Lexpo/modules/kotlin/exception/UnexpectedException;

    .line 67
    .line 68
    invoke-direct {v0, p0}, Lexpo/modules/kotlin/exception/UnexpectedException;-><init>(Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_3
    new-instance p0, LK6/j;

    .line 73
    .line 74
    invoke-direct {p0}, LK6/j;-><init>()V

    .line 75
    .line 76
    .line 77
    :goto_1
    invoke-interface {p1, p0}, LV6/s;->g(Lexpo/modules/kotlin/exception/CodedException;)V

    .line 78
    .line 79
    .line 80
    :cond_4
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LK6/q;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LK6/e$d;->a(LK6/q;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method
