.class LZ8/h;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field private final a:LL8/e;

.field private final b:LZ8/i;

.field private final c:LC9/d0;

.field private final d:LZ8/a;


# direct methods
.method public constructor <init>(LL8/e;LZ8/i;LC9/d0;LZ8/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ8/h;->a:LL8/e;

    .line 5
    .line 6
    iput-object p2, p0, LZ8/h;->b:LZ8/i;

    .line 7
    .line 8
    iput-object p3, p0, LZ8/h;->c:LC9/d0;

    .line 9
    .line 10
    iput-object p4, p0, LZ8/h;->d:LZ8/a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LZ8/h;->a:LL8/e;

    .line 2
    .line 3
    iget-object v1, p0, LZ8/h;->b:LZ8/i;

    .line 4
    .line 5
    iget-object v2, p0, LZ8/h;->c:LC9/d0;

    .line 6
    .line 7
    iget-object p0, p0, LZ8/h;->d:LZ8/a;

    .line 8
    .line 9
    check-cast p1, LD9/g;

    .line 10
    .line 11
    invoke-static {v0, v1, v2, p0, p1}, LZ8/i;->i(LL8/e;LZ8/i;LC9/d0;LZ8/a;LD9/g;)LC9/d0;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
