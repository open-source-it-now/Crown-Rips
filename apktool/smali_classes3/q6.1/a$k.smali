.class final Lq6/a$k;
.super Lkotlin/coroutines/jvm/internal/m;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lq6/a;->s(Ljava/lang/String;Lo8/c;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroid/app/Application;

.field final synthetic c:Ljava/lang/String;


# direct methods
.method constructor <init>(Landroid/app/Application;Ljava/lang/String;Lo8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq6/a$k;->b:Landroid/app/Application;

    .line 2
    .line 3
    iput-object p2, p0, Lq6/a$k;->c:Ljava/lang/String;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/m;-><init>(ILo8/c;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lo8/c;)Lo8/c;
    .locals 1

    .line 1
    new-instance p1, Lq6/a$k;

    .line 2
    .line 3
    iget-object v0, p0, Lq6/a$k;->b:Landroid/app/Application;

    .line 4
    .line 5
    iget-object p0, p0, Lq6/a$k;->c:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lq6/a$k;-><init>(Landroid/app/Application;Ljava/lang/String;Lo8/c;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final invoke(LP9/O;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lq6/a$k;->create(Ljava/lang/Object;Lo8/c;)Lo8/c;

    move-result-object p0

    check-cast p0, Lq6/a$k;

    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    invoke-virtual {p0, p1}, Lq6/a$k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LP9/O;

    check-cast p2, Lo8/c;

    invoke-virtual {p0, p1, p2}, Lq6/a$k;->invoke(LP9/O;Lo8/c;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-static {}, Lp8/b;->e()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v1, p0, Lq6/a$k;->a:I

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
    goto :goto_0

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
    new-instance p1, Lq6/a$k$a;

    .line 28
    .line 29
    iget-object v1, p0, Lq6/a$k;->b:Landroid/app/Application;

    .line 30
    .line 31
    iget-object v3, p0, Lq6/a$k;->c:Ljava/lang/String;

    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    invoke-direct {p1, v1, v3, v4}, Lq6/a$k$a;-><init>(Landroid/app/Application;Ljava/lang/String;Lo8/c;)V

    .line 35
    .line 36
    .line 37
    iput v2, p0, Lq6/a$k;->a:I

    .line 38
    .line 39
    const-wide/16 v1, 0x3a98

    .line 40
    .line 41
    invoke-static {v1, v2, p1, p0}, LP9/c1;->d(JLkotlin/jvm/functions/Function2;Lo8/c;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-ne p1, v0, :cond_2

    .line 46
    .line 47
    return-object v0

    .line 48
    :cond_2
    :goto_0
    check-cast p1, Lcom/google/android/recaptcha/RecaptchaClient;

    .line 49
    .line 50
    if-eqz p1, :cond_3

    .line 51
    .line 52
    return-object p1

    .line 53
    :cond_3
    new-instance p0, Lq6/a$b;

    .line 54
    .line 55
    invoke-direct {p0}, Lq6/a$b;-><init>()V

    .line 56
    .line 57
    .line 58
    throw p0
.end method
