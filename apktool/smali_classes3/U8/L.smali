.class LU8/L;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field private final a:LU8/M;


# direct methods
.method public constructor <init>(LU8/M;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LU8/L;->a:LU8/M;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LU8/L;->a:LU8/M;

    .line 2
    .line 3
    check-cast p1, Lk9/c;

    .line 4
    .line 5
    invoke-static {p0, p1}, LU8/M;->b(LU8/M;Lk9/c;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
