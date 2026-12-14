.class LK8/t;
.super Ljava/lang/Object;

# interfaces
.implements LM9/b$c;


# instance fields
.field private final a:LK8/u;


# direct methods
.method public constructor <init>(LK8/u;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK8/t;->a:LK8/u;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)Ljava/lang/Iterable;
    .locals 0

    .line 1
    iget-object p0, p0, LK8/t;->a:LK8/u;

    .line 2
    .line 3
    check-cast p1, LL8/e;

    .line 4
    .line 5
    invoke-static {p0, p1}, LK8/u;->n(LK8/u;LL8/e;)Ljava/lang/Iterable;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
