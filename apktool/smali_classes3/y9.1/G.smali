.class Ly9/G;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field private final a:Ly9/K;

.field private final b:Lm9/p;

.field private final c:Ly9/d;


# direct methods
.method public constructor <init>(Ly9/K;Lm9/p;Ly9/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly9/G;->a:Ly9/K;

    .line 5
    .line 6
    iput-object p2, p0, Ly9/G;->b:Lm9/p;

    .line 7
    .line 8
    iput-object p3, p0, Ly9/G;->c:Ly9/d;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Ly9/G;->a:Ly9/K;

    .line 2
    .line 3
    iget-object v1, p0, Ly9/G;->b:Lm9/p;

    .line 4
    .line 5
    iget-object p0, p0, Ly9/G;->c:Ly9/d;

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, Ly9/K;->e(Ly9/K;Lm9/p;Ly9/d;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
