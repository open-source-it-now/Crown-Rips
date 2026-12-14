.class LB9/f$b;
.super LB9/f$j;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LB9/f;->c(Lkotlin/jvm/functions/Function0;Ljava/lang/Object;)LB9/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic d:Ljava/lang/Object;

.field final synthetic e:LB9/f;


# direct methods
.method constructor <init>(LB9/f;LB9/f;Lkotlin/jvm/functions/Function0;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LB9/f$b;->e:LB9/f;

    .line 2
    .line 3
    iput-object p4, p0, LB9/f$b;->d:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0, p2, p3}, LB9/f$j;-><init>(LB9/f;Lkotlin/jvm/functions/Function0;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private static synthetic a(I)V
    .locals 1

    .line 1
    const-string p0, "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$4"

    .line 2
    .line 3
    const-string v0, "recursionDetected"

    .line 4
    .line 5
    filled-new-array {p0, v0}, [Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "@NotNull method %s.%s must not return null"

    .line 10
    .line 11
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw v0
.end method


# virtual methods
.method protected c(Z)LB9/f$o;
    .locals 0

    .line 1
    iget-object p0, p0, LB9/f$b;->d:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-static {p0}, LB9/f$o;->d(Ljava/lang/Object;)LB9/f$o;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-static {p1}, LB9/f$b;->a(I)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-object p0
.end method
