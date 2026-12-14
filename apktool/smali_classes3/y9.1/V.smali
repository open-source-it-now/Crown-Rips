.class Ly9/V;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field private final a:Ly9/X;


# direct methods
.method public constructor <init>(Ly9/X;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly9/V;->a:Ly9/X;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/V;->a:Ly9/X;

    .line 2
    .line 3
    check-cast p1, Lf9/r;

    .line 4
    .line 5
    invoke-static {p0, p1}, Ly9/X;->d(Ly9/X;Lf9/r;)Lf9/r;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
