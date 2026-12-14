.class Ls9/c;
.super Ljava/lang/Object;

# interfaces
.implements LM9/b$c;


# instance fields
.field private final a:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Ls9/c;->a:Z

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)Ljava/lang/Iterable;
    .locals 0

    .line 1
    iget-boolean p0, p0, Ls9/c;->a:Z

    .line 2
    .line 3
    check-cast p1, LL8/b;

    .line 4
    .line 5
    invoke-static {p0, p1}, Ls9/e;->d(ZLL8/b;)Ljava/lang/Iterable;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
