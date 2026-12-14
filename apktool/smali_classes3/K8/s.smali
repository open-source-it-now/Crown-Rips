.class LK8/s;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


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
    iput-object p1, p0, LK8/s;->a:LK8/u;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LK8/s;->a:LK8/u;

    .line 2
    .line 3
    check-cast p1, LL8/b;

    .line 4
    .line 5
    invoke-static {p0, p1}, LK8/u;->m(LK8/u;LL8/b;)Ljava/lang/Boolean;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
