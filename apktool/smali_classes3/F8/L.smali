.class LF8/L;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field private final a:LC9/S;

.field private final b:LF8/X$a;

.field private final c:LF8/X;


# direct methods
.method public constructor <init>(LC9/S;LF8/X$a;LF8/X;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LF8/L;->a:LC9/S;

    .line 5
    .line 6
    iput-object p2, p0, LF8/L;->b:LF8/X$a;

    .line 7
    .line 8
    iput-object p3, p0, LF8/L;->c:LF8/X;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LF8/L;->a:LC9/S;

    .line 2
    .line 3
    iget-object v1, p0, LF8/L;->b:LF8/X$a;

    .line 4
    .line 5
    iget-object p0, p0, LF8/L;->c:LF8/X;

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, LF8/X$a;->n(LC9/S;LF8/X$a;LF8/X;)Ljava/lang/reflect/Type;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
