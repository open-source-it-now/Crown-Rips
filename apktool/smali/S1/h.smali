.class public LS1/h;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LI1/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS1/h$a;
    }
.end annotation


# instance fields
.field private final a:Ljava/util/List;

.field private final b:Z


# direct methods
.method private constructor <init>(Ljava/util/List;Z)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    xor-int/lit8 v0, v0, 0x1

    .line 9
    .line 10
    const-string v1, "List of suppliers is empty!"

    .line 11
    .line 12
    invoke-static {v0, v1}, LI1/k;->c(ZLjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, LS1/h;->a:Ljava/util/List;

    .line 16
    .line 17
    iput-boolean p2, p0, LS1/h;->b:Z

    .line 18
    .line 19
    return-void
.end method

.method static bridge synthetic a(LS1/h;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LS1/h;->b:Z

    .line 2
    .line 3
    return p0
.end method

.method static bridge synthetic b(LS1/h;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LS1/h;->a:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static c(Ljava/util/List;Z)LS1/h;
    .locals 1

    .line 1
    new-instance v0, LS1/h;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LS1/h;-><init>(Ljava/util/List;Z)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public d()LS1/c;
    .locals 1

    .line 1
    new-instance v0, LS1/h$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LS1/h$a;-><init>(LS1/h;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p1, LS1/h;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_1
    check-cast p1, LS1/h;

    .line 12
    .line 13
    iget-object p0, p0, LS1/h;->a:Ljava/util/List;

    .line 14
    .line 15
    iget-object p1, p1, LS1/h;->a:Ljava/util/List;

    .line 16
    .line 17
    invoke-static {p0, p1}, LI1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, LS1/h;->d()LS1/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, LS1/h;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {p0}, LI1/i;->b(Ljava/lang/Object;)LI1/i$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "list"

    .line 6
    .line 7
    iget-object p0, p0, LS1/h;->a:Ljava/util/List;

    .line 8
    .line 9
    invoke-virtual {v0, v1, p0}, LI1/i$a;->b(Ljava/lang/String;Ljava/lang/Object;)LI1/i$a;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, LI1/i$a;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
