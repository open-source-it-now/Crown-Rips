.class Ly9/D;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field private final a:Ly9/K;

.field private final b:Lf9/o;

.field private final c:LA9/N;


# direct methods
.method public constructor <init>(Ly9/K;Lf9/o;LA9/N;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly9/D;->a:Ly9/K;

    .line 5
    .line 6
    iput-object p2, p0, Ly9/D;->b:Lf9/o;

    .line 7
    .line 8
    iput-object p3, p0, Ly9/D;->c:LA9/N;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Ly9/D;->a:Ly9/K;

    .line 2
    .line 3
    iget-object v1, p0, Ly9/D;->b:Lf9/o;

    .line 4
    .line 5
    iget-object p0, p0, Ly9/D;->c:LA9/N;

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, Ly9/K;->b(Ly9/K;Lf9/o;LA9/N;)LB9/j;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
