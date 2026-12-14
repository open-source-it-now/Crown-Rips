.class LF8/T;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field private final a:LF8/X$a;

.field private final b:LF8/X;


# direct methods
.method public constructor <init>(LF8/X$a;LF8/X;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LF8/T;->a:LF8/X$a;

    .line 5
    .line 6
    iput-object p2, p0, LF8/T;->b:LF8/X;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LF8/T;->a:LF8/X$a;

    .line 2
    .line 3
    iget-object p0, p0, LF8/T;->b:LF8/X;

    .line 4
    .line 5
    invoke-static {v0, p0}, LF8/X$a;->t(LF8/X$a;LF8/X;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
