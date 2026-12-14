.class Ly9/H;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field private final a:Ly9/K;

.field private final b:Ly9/N;

.field private final c:Lm9/p;

.field private final d:Ly9/d;

.field private final e:I

.field private final f:Lf9/v;


# direct methods
.method public constructor <init>(Ly9/K;Ly9/N;Lm9/p;Ly9/d;ILf9/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly9/H;->a:Ly9/K;

    .line 5
    .line 6
    iput-object p2, p0, Ly9/H;->b:Ly9/N;

    .line 7
    .line 8
    iput-object p3, p0, Ly9/H;->c:Lm9/p;

    .line 9
    .line 10
    iput-object p4, p0, Ly9/H;->d:Ly9/d;

    .line 11
    .line 12
    iput p5, p0, Ly9/H;->e:I

    .line 13
    .line 14
    iput-object p6, p0, Ly9/H;->f:Lf9/v;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v0, p0, Ly9/H;->a:Ly9/K;

    .line 2
    .line 3
    iget-object v1, p0, Ly9/H;->b:Ly9/N;

    .line 4
    .line 5
    iget-object v2, p0, Ly9/H;->c:Lm9/p;

    .line 6
    .line 7
    iget-object v3, p0, Ly9/H;->d:Ly9/d;

    .line 8
    .line 9
    iget v4, p0, Ly9/H;->e:I

    .line 10
    .line 11
    iget-object v5, p0, Ly9/H;->f:Lf9/v;

    .line 12
    .line 13
    invoke-static/range {v0 .. v5}, Ly9/K;->f(Ly9/K;Ly9/N;Lm9/p;Ly9/d;ILf9/v;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
