.class LC9/f;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field private final a:LC9/u0;

.field private final b:LG9/r;

.field private final c:LG9/j;

.field private final d:LG9/j;


# direct methods
.method public constructor <init>(LC9/u0;LG9/r;LG9/j;LG9/j;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC9/f;->a:LC9/u0;

    .line 5
    .line 6
    iput-object p2, p0, LC9/f;->b:LG9/r;

    .line 7
    .line 8
    iput-object p3, p0, LC9/f;->c:LG9/j;

    .line 9
    .line 10
    iput-object p4, p0, LC9/f;->d:LG9/j;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LC9/f;->a:LC9/u0;

    .line 2
    .line 3
    iget-object v1, p0, LC9/f;->b:LG9/r;

    .line 4
    .line 5
    iget-object v2, p0, LC9/f;->c:LG9/j;

    .line 6
    .line 7
    iget-object p0, p0, LC9/f;->d:LG9/j;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, p0}, LC9/g;->b(LC9/u0;LG9/r;LG9/j;LG9/j;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
