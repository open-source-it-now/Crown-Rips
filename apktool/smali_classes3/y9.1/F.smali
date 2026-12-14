.class Ly9/F;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field private final a:Ly9/K;

.field private final b:Z

.field private final c:Lf9/o;


# direct methods
.method public constructor <init>(Ly9/K;ZLf9/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly9/F;->a:Ly9/K;

    .line 5
    .line 6
    iput-boolean p2, p0, Ly9/F;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Ly9/F;->c:Lf9/o;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Ly9/F;->a:Ly9/K;

    .line 2
    .line 3
    iget-boolean v1, p0, Ly9/F;->b:Z

    .line 4
    .line 5
    iget-object p0, p0, Ly9/F;->c:Lf9/o;

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, Ly9/K;->d(Ly9/K;ZLf9/o;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
