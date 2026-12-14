.class public Lmb/a;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/security/PrivateKey;
.implements Ljava/security/Key;


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field private transient a:Lfa/t;

.field private transient b:LVa/b;

.field private transient c:Lfa/C;


# direct methods
.method public constructor <init>(Lia/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1}, Lmb/a;->a(Lia/b;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private a(Lia/b;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lia/b;->i()Lfa/C;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iput-object v0, p0, Lmb/a;->c:Lfa/C;

    .line 6
    .line 7
    invoke-virtual {p1}, Lia/b;->m()Lja/a;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lja/a;->l()Lfa/e;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, LBa/h;->i(Ljava/lang/Object;)LBa/h;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, LBa/h;->k()Lja/a;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lja/a;->i()Lfa/t;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, Lmb/a;->a:Lfa/t;

    .line 28
    .line 29
    invoke-static {p1}, LXa/a;->b(Lia/b;)Lqa/a;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, LVa/b;

    .line 34
    .line 35
    iput-object p1, p0, Lmb/a;->b:LVa/b;

    .line 36
    .line 37
    return-void
.end method

.method private readObject(Ljava/io/ObjectInputStream;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->defaultReadObject()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readObject()Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, [B

    .line 9
    .line 10
    invoke-static {p1}, Lia/b;->k(Ljava/lang/Object;)Lia/b;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-direct {p0, p1}, Lmb/a;->a(Lia/b;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private writeObject(Ljava/io/ObjectOutputStream;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/io/ObjectOutputStream;->defaultWriteObject()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lmb/a;->getEncoded()[B

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    invoke-virtual {p1, p0}, Ljava/io/ObjectOutputStream;->writeObject(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lmb/a;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    check-cast p1, Lmb/a;

    .line 11
    .line 12
    iget-object v1, p0, Lmb/a;->a:Lfa/t;

    .line 13
    .line 14
    iget-object v3, p1, Lmb/a;->a:Lfa/t;

    .line 15
    .line 16
    invoke-virtual {v1, v3}, Lfa/y;->r(Lfa/y;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    iget-object p0, p0, Lmb/a;->b:LVa/b;

    .line 23
    .line 24
    invoke-virtual {p0}, LVa/b;->c()[B

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    iget-object p1, p1, Lmb/a;->b:LVa/b;

    .line 29
    .line 30
    invoke-virtual {p1}, LVa/b;->c()[B

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-static {p0, p1}, Lub/a;->c([B[B)Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    if-eqz p0, :cond_1

    .line 39
    .line 40
    return v0

    .line 41
    :cond_1
    return v2
.end method

.method public final getAlgorithm()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "SPHINCS-256"

    .line 2
    .line 3
    return-object p0
.end method

.method public getEncoded()[B
    .locals 5

    .line 1
    :try_start_0
    iget-object v0, p0, Lmb/a;->b:LVa/b;

    .line 2
    .line 3
    invoke-virtual {v0}, LVa/a;->b()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lmb/a;->b:LVa/b;

    .line 10
    .line 11
    iget-object p0, p0, Lmb/a;->c:Lfa/C;

    .line 12
    .line 13
    invoke-static {v0, p0}, LXa/b;->a(Lqa/a;Lfa/C;)Lia/b;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v0, Lja/a;

    .line 19
    .line 20
    sget-object v1, LBa/g;->r:Lfa/t;

    .line 21
    .line 22
    new-instance v2, LBa/h;

    .line 23
    .line 24
    new-instance v3, Lja/a;

    .line 25
    .line 26
    iget-object v4, p0, Lmb/a;->a:Lfa/t;

    .line 27
    .line 28
    invoke-direct {v3, v4}, Lja/a;-><init>(Lfa/t;)V

    .line 29
    .line 30
    .line 31
    invoke-direct {v2, v3}, LBa/h;-><init>(Lja/a;)V

    .line 32
    .line 33
    .line 34
    invoke-direct {v0, v1, v2}, Lja/a;-><init>(Lfa/t;Lfa/e;)V

    .line 35
    .line 36
    .line 37
    new-instance v1, Lia/b;

    .line 38
    .line 39
    new-instance v2, Lfa/n0;

    .line 40
    .line 41
    iget-object v3, p0, Lmb/a;->b:LVa/b;

    .line 42
    .line 43
    invoke-virtual {v3}, LVa/b;->c()[B

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-direct {v2, v3}, Lfa/n0;-><init>([B)V

    .line 48
    .line 49
    .line 50
    iget-object p0, p0, Lmb/a;->c:Lfa/C;

    .line 51
    .line 52
    invoke-direct {v1, v0, v2, p0}, Lia/b;-><init>(Lja/a;Lfa/e;Lfa/C;)V

    .line 53
    .line 54
    .line 55
    move-object p0, v1

    .line 56
    :goto_0
    invoke-virtual {p0}, Lfa/r;->getEncoded()[B

    .line 57
    .line 58
    .line 59
    move-result-object p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 60
    return-object p0

    .line 61
    :catch_0
    const/4 p0, 0x0

    .line 62
    return-object p0
.end method

.method public getFormat()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "PKCS#8"

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lmb/a;->a:Lfa/t;

    .line 2
    .line 3
    invoke-virtual {v0}, Lfa/t;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object p0, p0, Lmb/a;->b:LVa/b;

    .line 8
    .line 9
    invoke-virtual {p0}, LVa/b;->c()[B

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-static {p0}, Lub/a;->q([B)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    mul-int/lit8 p0, p0, 0x25

    .line 18
    .line 19
    add-int/2addr v0, p0

    .line 20
    return v0
.end method
