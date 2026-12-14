.class final Lr6/b$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr6/b;->e()Lh7/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:LV6/s;

.field final synthetic b:Lr6/b;


# direct methods
.method constructor <init>(LV6/s;Lr6/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr6/b$a;->a:LV6/s;

    .line 2
    .line 3
    iput-object p2, p0, Lr6/b$a;->b:Lr6/b;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lk5/a;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lk5/a;->d()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-eq v0, v1, :cond_1

    .line 7
    .line 8
    const/4 p1, 0x3

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eq v0, p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lr6/b$a;->a:LV6/s;

    .line 13
    .line 14
    iget-object p0, p0, Lr6/b$a;->b:Lr6/b;

    .line 15
    .line 16
    const-string v0, "none"

    .line 17
    .line 18
    invoke-static {p0, v0, v1}, Lr6/b;->o(Lr6/b;Ljava/lang/String;Ljava/lang/Integer;)Ljava/util/Map;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-interface {p1, p0}, LV6/s;->h(Ljava/util/Map;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget-object p1, p0, Lr6/b$a;->a:LV6/s;

    .line 27
    .line 28
    iget-object p0, p0, Lr6/b$a;->b:Lr6/b;

    .line 29
    .line 30
    const-string v0, "in-progress"

    .line 31
    .line 32
    invoke-static {p0, v0, v1}, Lr6/b;->o(Lr6/b;Ljava/lang/String;Ljava/lang/Integer;)Ljava/util/Map;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-interface {p1, p0}, LV6/s;->h(Ljava/util/Map;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    iget-object v0, p0, Lr6/b$a;->a:LV6/s;

    .line 41
    .line 42
    iget-object p0, p0, Lr6/b$a;->b:Lr6/b;

    .line 43
    .line 44
    invoke-virtual {p1}, Lk5/a;->a()I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    const-string v1, "available"

    .line 53
    .line 54
    invoke-static {p0, v1, p1}, Lr6/b;->o(Lr6/b;Ljava/lang/String;Ljava/lang/Integer;)Ljava/util/Map;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-interface {v0, p0}, LV6/s;->h(Ljava/util/Map;)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lk5/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lr6/b$a;->a(Lk5/a;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    .line 8
    return-object p0
.end method
