.class Ly9/b;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field private final a:Ly9/c;


# direct methods
.method public constructor <init>(Ly9/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly9/b;->a:Ly9/c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/b;->a:Ly9/c;

    .line 2
    .line 3
    check-cast p1, Lk9/c;

    .line 4
    .line 5
    invoke-static {p0, p1}, Ly9/c;->d(Ly9/c;Lk9/c;)LL8/N;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
