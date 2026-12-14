.class final LC5/g$c;
.super Ljava/util/AbstractSet;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LC5/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x10
    name = "c"
.end annotation


# instance fields
.field final synthetic a:LC5/g;


# direct methods
.method constructor <init>(LC5/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC5/g$c;->a:LC5/g;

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
    iget-object p0, p0, LC5/g$c;->a:LC5/g;

    .line 2
    .line 3
    invoke-virtual {p0}, LC5/g;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public contains(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LC5/g$c;->a:LC5/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LC5/g;->containsKey(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1

    .line 1
    new-instance v0, LC5/g$c$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LC5/g$c$a;-><init>(LC5/g$c;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public remove(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LC5/g$c;->a:LC5/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LC5/g;->h(Ljava/lang/Object;)LC5/g$e;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public size()I
    .locals 0

    .line 1
    iget-object p0, p0, LC5/g$c;->a:LC5/g;

    .line 2
    .line 3
    iget p0, p0, LC5/g;->c:I

    .line 4
    .line 5
    return p0
.end method
