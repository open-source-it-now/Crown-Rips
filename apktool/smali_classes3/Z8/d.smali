.class LZ8/d;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field private final a:LZ8/e;

.field private final b:LL8/m0;

.field private final c:LZ8/a;

.field private final d:LC9/v0;

.field private final e:Lb9/j;


# direct methods
.method public constructor <init>(LZ8/e;LL8/m0;LZ8/a;LC9/v0;Lb9/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ8/d;->a:LZ8/e;

    .line 5
    .line 6
    iput-object p2, p0, LZ8/d;->b:LL8/m0;

    .line 7
    .line 8
    iput-object p3, p0, LZ8/d;->c:LZ8/a;

    .line 9
    .line 10
    iput-object p4, p0, LZ8/d;->d:LC9/v0;

    .line 11
    .line 12
    iput-object p5, p0, LZ8/d;->e:Lb9/j;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LZ8/d;->a:LZ8/e;

    .line 2
    .line 3
    iget-object v1, p0, LZ8/d;->b:LL8/m0;

    .line 4
    .line 5
    iget-object v2, p0, LZ8/d;->c:LZ8/a;

    .line 6
    .line 7
    iget-object v3, p0, LZ8/d;->d:LC9/v0;

    .line 8
    .line 9
    iget-object p0, p0, LZ8/d;->e:Lb9/j;

    .line 10
    .line 11
    invoke-static {v0, v1, v2, v3, p0}, LZ8/e;->a(LZ8/e;LL8/m0;LZ8/a;LC9/v0;Lb9/j;)LC9/S;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
