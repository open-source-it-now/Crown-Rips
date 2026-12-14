.class LY8/t;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field private final a:LY8/z;

.field private final b:LX8/k;


# direct methods
.method public constructor <init>(LY8/z;LX8/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY8/t;->a:LY8/z;

    .line 5
    .line 6
    iput-object p2, p0, LY8/t;->b:LX8/k;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LY8/t;->a:LY8/z;

    .line 2
    .line 3
    iget-object p0, p0, LY8/t;->b:LX8/k;

    .line 4
    .line 5
    check-cast p1, Lk9/f;

    .line 6
    .line 7
    invoke-static {v0, p0, p1}, LY8/z;->m0(LY8/z;LX8/k;Lk9/f;)LL8/e;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
