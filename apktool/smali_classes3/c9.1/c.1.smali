.class Lc9/c;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field private final a:Lc9/d;

.field private final b:LG9/r;


# direct methods
.method public constructor <init>(Lc9/d;LG9/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc9/c;->a:Lc9/d;

    .line 5
    .line 6
    iput-object p2, p0, Lc9/c;->b:LG9/r;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lc9/c;->a:Lc9/d;

    .line 2
    .line 3
    iget-object p0, p0, Lc9/c;->b:LG9/r;

    .line 4
    .line 5
    check-cast p1, Lc9/d$a;

    .line 6
    .line 7
    invoke-static {v0, p0, p1}, Lc9/d;->c(Lc9/d;LG9/r;Lc9/d$a;)Ljava/lang/Iterable;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
