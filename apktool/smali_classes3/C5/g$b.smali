.class LC5/g$b;
.super Ljava/util/AbstractSet;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LC5/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "b"
.end annotation


# instance fields
.field final synthetic a:LC5/g;


# direct methods
.method constructor <init>(LC5/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC5/g$b;->a:LC5/g;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/AbstractSet;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public clear()V
    .locals 0

    .line 1
    iget-object p0, p0, LC5/g$b;->a:LC5/g;

    .line 2
    .line 3
    invoke-virtual {p0}, LC5/g;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public contains(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Ljava/util/Map$Entry;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, LC5/g$b;->a:LC5/g;

    .line 6
    .line 7
    check-cast p1, Ljava/util/Map$Entry;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, LC5/g;->d(Ljava/util/Map$Entry;)LC5/g$e;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    return p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return p0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1

    .line 1
    new-instance v0, LC5/g$b$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LC5/g$b$a;-><init>(LC5/g$b;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public remove(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of v0, p1, Ljava/util/Map$Entry;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-object v0, p0, LC5/g$b;->a:LC5/g;

    .line 8
    .line 9
    check-cast p1, Ljava/util/Map$Entry;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, LC5/g;->d(Ljava/util/Map$Entry;)LC5/g$e;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-nez p1, :cond_1

    .line 16
    .line 17
    return v1

    .line 18
    :cond_1
    iget-object p0, p0, LC5/g$b;->a:LC5/g;

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    invoke-virtual {p0, p1, v0}, LC5/g;->g(LC5/g$e;Z)V

    .line 22
    .line 23
    .line 24
    return v0
.end method

.method public size()I
    .locals 0

    .line 1
    iget-object p0, p0, LC5/g$b;->a:LC5/g;

    .line 2
    .line 3
    iget p0, p0, LC5/g;->c:I

    .line 4
    .line 5
    return p0
.end method
