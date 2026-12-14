.class LC5/g$b$a;
.super LC5/g$d;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LC5/g$b;->iterator()Ljava/util/Iterator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic e:LC5/g$b;


# direct methods
.method constructor <init>(LC5/g$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC5/g$b$a;->e:LC5/g$b;

    .line 2
    .line 3
    iget-object p1, p1, LC5/g$b;->a:LC5/g;

    .line 4
    .line 5
    invoke-direct {p0, p1}, LC5/g$d;-><init>(LC5/g;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public c()Ljava/util/Map$Entry;
    .locals 0

    .line 1
    invoke-virtual {p0}, LC5/g$d;->b()LC5/g$e;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, LC5/g$b$a;->c()Ljava/util/Map$Entry;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
