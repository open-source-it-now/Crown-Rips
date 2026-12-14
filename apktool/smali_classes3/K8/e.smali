.class LK8/e;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field private final a:LK8/g;

.field private final b:LB9/n;


# direct methods
.method public constructor <init>(LK8/g;LB9/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LK8/e;->a:LK8/g;

    .line 5
    .line 6
    iput-object p2, p0, LK8/e;->b:LB9/n;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LK8/e;->a:LK8/g;

    .line 2
    .line 3
    iget-object p0, p0, LK8/e;->b:LB9/n;

    .line 4
    .line 5
    invoke-static {v0, p0}, LK8/g;->f(LK8/g;LB9/n;)LO8/k;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
