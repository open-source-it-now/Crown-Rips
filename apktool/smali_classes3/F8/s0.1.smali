.class LF8/s0;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field private final a:LF8/v0$a;

.field private final b:LF8/v0;


# direct methods
.method public constructor <init>(LF8/v0$a;LF8/v0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LF8/s0;->a:LF8/v0$a;

    .line 5
    .line 6
    iput-object p2, p0, LF8/s0;->b:LF8/v0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LF8/s0;->a:LF8/v0$a;

    .line 2
    .line 3
    iget-object p0, p0, LF8/s0;->b:LF8/v0;

    .line 4
    .line 5
    invoke-static {v0, p0}, LF8/v0$a;->f(LF8/v0$a;LF8/v0;)Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
