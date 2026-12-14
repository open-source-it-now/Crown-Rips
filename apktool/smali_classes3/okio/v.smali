.class public final Lokio/v;
.super Lkotlin/collections/d;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/util/RandomAccess;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lokio/v$a;
    }
.end annotation


# static fields
.field public static final d:Lokio/v$a;


# instance fields
.field private final b:[Lokio/k;

.field private final c:[I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lokio/v$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lokio/v$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lokio/v;->d:Lokio/v$a;

    .line 8
    .line 9
    return-void
.end method

.method private constructor <init>([Lokio/k;[I)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lkotlin/collections/d;-><init>()V

    .line 3
    iput-object p1, p0, Lokio/v;->b:[Lokio/k;

    .line 4
    iput-object p2, p0, Lokio/v;->c:[I

    return-void
.end method

.method public synthetic constructor <init>([Lokio/k;[ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lokio/v;-><init>([Lokio/k;[I)V

    return-void
.end method

.method public static final varargs n([Lokio/k;)Lokio/v;
    .locals 1

    .line 1
    sget-object v0, Lokio/v;->d:Lokio/v$a;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lokio/v$a;->d([Lokio/k;)Lokio/v;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public final bridge contains(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lokio/k;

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
    check-cast p1, Lokio/k;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lokio/v;->f(Lokio/k;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public d()I
    .locals 0

    .line 1
    iget-object p0, p0, Lokio/v;->b:[Lokio/k;

    .line 2
    .line 3
    array-length p0, p0

    .line 4
    return p0
.end method

.method public bridge f(Lokio/k;)Z
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lkotlin/collections/b;->contains(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public g(I)Lokio/k;
    .locals 0

    .line 1
    iget-object p0, p0, Lokio/v;->b:[Lokio/k;

    .line 2
    .line 3
    aget-object p0, p0, p1

    .line 4
    .line 5
    return-object p0
.end method

.method public bridge synthetic get(I)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lokio/v;->g(I)Lokio/k;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final i()[Lokio/k;
    .locals 0

    .line 1
    iget-object p0, p0, Lokio/v;->b:[Lokio/k;

    .line 2
    .line 3
    return-object p0
.end method

.method public final bridge indexOf(Ljava/lang/Object;)I
    .locals 1

    .line 1
    instance-of v0, p1, Lokio/k;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, -0x1

    .line 6
    return p0

    .line 7
    :cond_0
    check-cast p1, Lokio/k;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lokio/v;->l(Lokio/k;)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final k()[I
    .locals 0

    .line 1
    iget-object p0, p0, Lokio/v;->c:[I

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge l(Lokio/k;)I
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lkotlin/collections/d;->indexOf(Ljava/lang/Object;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final bridge lastIndexOf(Ljava/lang/Object;)I
    .locals 1

    .line 1
    instance-of v0, p1, Lokio/k;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, -0x1

    .line 6
    return p0

    .line 7
    :cond_0
    check-cast p1, Lokio/k;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Lokio/v;->m(Lokio/k;)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public bridge m(Lokio/k;)I
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lkotlin/collections/d;->lastIndexOf(Ljava/lang/Object;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method
