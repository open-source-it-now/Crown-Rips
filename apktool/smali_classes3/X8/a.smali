.class LX8/a;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field private final a:LX8/k;

.field private final b:LL8/g;


# direct methods
.method public constructor <init>(LX8/k;LL8/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX8/a;->a:LX8/k;

    .line 5
    .line 6
    iput-object p2, p0, LX8/a;->b:LL8/g;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LX8/a;->a:LX8/k;

    .line 2
    .line 3
    iget-object p0, p0, LX8/a;->b:LL8/g;

    .line 4
    .line 5
    invoke-static {v0, p0}, LX8/c;->a(LX8/k;LL8/g;)LU8/E;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
