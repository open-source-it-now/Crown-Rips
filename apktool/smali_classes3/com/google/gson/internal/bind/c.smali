.class final Lcom/google/gson/internal/bind/c;
.super Lcom/google/gson/r;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Lcom/google/gson/d;

.field private final b:Lcom/google/gson/r;

.field private final c:Ljava/lang/reflect/Type;


# direct methods
.method constructor <init>(Lcom/google/gson/d;Lcom/google/gson/r;Ljava/lang/reflect/Type;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/gson/r;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/gson/internal/bind/c;->a:Lcom/google/gson/d;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/gson/internal/bind/c;->b:Lcom/google/gson/r;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/google/gson/internal/bind/c;->c:Ljava/lang/reflect/Type;

    .line 9
    .line 10
    return-void
.end method

.method private e(Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/reflect/Type;
    .locals 0

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    const-class p0, Ljava/lang/Object;

    .line 4
    .line 5
    if-eq p1, p0, :cond_0

    .line 6
    .line 7
    instance-of p0, p1, Ljava/lang/reflect/TypeVariable;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    instance-of p0, p1, Ljava/lang/Class;

    .line 12
    .line 13
    if-eqz p0, :cond_1

    .line 14
    .line 15
    :cond_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_1
    return-object p1
.end method


# virtual methods
.method public b(LG5/a;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/gson/internal/bind/c;->b:Lcom/google/gson/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/google/gson/r;->b(LG5/a;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public d(LG5/c;Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/gson/internal/bind/c;->b:Lcom/google/gson/r;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/google/gson/internal/bind/c;->c:Ljava/lang/reflect/Type;

    .line 4
    .line 5
    invoke-direct {p0, v1, p2}, Lcom/google/gson/internal/bind/c;->e(Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/reflect/Type;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lcom/google/gson/internal/bind/c;->c:Ljava/lang/reflect/Type;

    .line 10
    .line 11
    if-eq v1, v2, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lcom/google/gson/internal/bind/c;->a:Lcom/google/gson/d;

    .line 14
    .line 15
    invoke-static {v1}, LF5/a;->b(Ljava/lang/reflect/Type;)LF5/a;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Lcom/google/gson/d;->k(LF5/a;)Lcom/google/gson/r;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    instance-of v1, v0, Lcom/google/gson/internal/bind/ReflectiveTypeAdapterFactory$b;

    .line 24
    .line 25
    if-nez v1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object p0, p0, Lcom/google/gson/internal/bind/c;->b:Lcom/google/gson/r;

    .line 29
    .line 30
    instance-of v1, p0, Lcom/google/gson/internal/bind/ReflectiveTypeAdapterFactory$b;

    .line 31
    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    move-object v0, p0

    .line 35
    :cond_1
    :goto_0
    invoke-virtual {v0, p1, p2}, Lcom/google/gson/r;->d(LG5/c;Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
