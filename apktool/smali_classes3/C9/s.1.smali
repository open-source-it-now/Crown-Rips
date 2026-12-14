.class public final LC9/s;
.super LC9/p0;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:LM8/h;


# direct methods
.method public constructor <init>(LM8/h;)V
    .locals 1

    .line 1
    const-string v0, "annotations"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LC9/p0;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LC9/s;->a:LM8/h;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic a(LC9/p0;)LC9/p0;
    .locals 0

    .line 1
    check-cast p1, LC9/s;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LC9/s;->d(LC9/s;)LC9/s;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public b()Lkotlin/reflect/d;
    .locals 0

    .line 1
    const-class p0, LC9/s;

    .line 2
    .line 3
    invoke-static {p0}, Lkotlin/jvm/internal/F;->b(Ljava/lang/Class;)Lkotlin/reflect/d;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public bridge synthetic c(LC9/p0;)LC9/p0;
    .locals 0

    .line 1
    check-cast p1, LC9/s;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LC9/s;->f(LC9/s;)LC9/s;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public d(LC9/s;)LC9/s;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    return-object p0

    .line 4
    :cond_0
    new-instance v0, LC9/s;

    .line 5
    .line 6
    iget-object p0, p0, LC9/s;->a:LM8/h;

    .line 7
    .line 8
    iget-object p1, p1, LC9/s;->a:LM8/h;

    .line 9
    .line 10
    invoke-static {p0, p1}, LM8/j;->a(LM8/h;LM8/h;)LM8/h;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-direct {v0, p0}, LC9/s;-><init>(LM8/h;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final e()LM8/h;
    .locals 0

    .line 1
    iget-object p0, p0, LC9/s;->a:LM8/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, LC9/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    check-cast p1, LC9/s;

    .line 8
    .line 9
    iget-object p1, p1, LC9/s;->a:LM8/h;

    .line 10
    .line 11
    iget-object p0, p0, LC9/s;->a:LM8/h;

    .line 12
    .line 13
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public f(LC9/s;)LC9/s;
    .locals 0

    .line 1
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return-object p0
.end method

.method public hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, LC9/s;->a:LM8/h;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
