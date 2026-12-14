.class public La1/t;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements La1/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        La1/t$a;
    }
.end annotation


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:La1/t$a;

.field private final c:LZ0/b;

.field private final d:LZ0/b;

.field private final e:LZ0/b;

.field private final f:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;La1/t$a;LZ0/b;LZ0/b;LZ0/b;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La1/t;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, La1/t;->b:La1/t$a;

    .line 7
    .line 8
    iput-object p3, p0, La1/t;->c:LZ0/b;

    .line 9
    .line 10
    iput-object p4, p0, La1/t;->d:LZ0/b;

    .line 11
    .line 12
    iput-object p5, p0, La1/t;->e:LZ0/b;

    .line 13
    .line 14
    iput-boolean p6, p0, La1/t;->f:Z

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public a(LS0/L;LS0/k;Lb1/b;)LU0/c;
    .locals 0

    .line 1
    new-instance p1, LU0/u;

    .line 2
    .line 3
    invoke-direct {p1, p3, p0}, LU0/u;-><init>(Lb1/b;La1/t;)V

    .line 4
    .line 5
    .line 6
    return-object p1
.end method

.method public b()LZ0/b;
    .locals 0

    .line 1
    iget-object p0, p0, La1/t;->d:LZ0/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, La1/t;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public d()LZ0/b;
    .locals 0

    .line 1
    iget-object p0, p0, La1/t;->e:LZ0/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public e()LZ0/b;
    .locals 0

    .line 1
    iget-object p0, p0, La1/t;->c:LZ0/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public f()La1/t$a;
    .locals 0

    .line 1
    iget-object p0, p0, La1/t;->b:La1/t$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public g()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, La1/t;->f:Z

    .line 2
    .line 3
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Trim Path: {start: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, La1/t;->c:LZ0/b;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, ", end: "

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, La1/t;->d:LZ0/b;

    .line 22
    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", offset: "

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object p0, p0, La1/t;->e:LZ0/b;

    .line 32
    .line 33
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    const-string p0, "}"

    .line 37
    .line 38
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0
.end method
