.class LY8/v;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field private final a:LL8/g0;

.field private final b:LY8/z;


# direct methods
.method public constructor <init>(LL8/g0;LY8/z;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY8/v;->a:LL8/g0;

    .line 5
    .line 6
    iput-object p2, p0, LY8/v;->b:LY8/z;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LY8/v;->a:LL8/g0;

    .line 2
    .line 3
    iget-object p0, p0, LY8/v;->b:LY8/z;

    .line 4
    .line 5
    check-cast p1, Lk9/f;

    .line 6
    .line 7
    invoke-static {v0, p0, p1}, LY8/z;->o0(LL8/g0;LY8/z;Lk9/f;)Ljava/util/Collection;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
