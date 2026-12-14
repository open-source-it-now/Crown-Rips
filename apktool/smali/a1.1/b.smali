.class public La1/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements La1/c;


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:LZ0/o;

.field private final c:LZ0/f;

.field private final d:Z

.field private final e:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;LZ0/o;LZ0/f;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La1/b;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, La1/b;->b:LZ0/o;

    .line 7
    .line 8
    iput-object p3, p0, La1/b;->c:LZ0/f;

    .line 9
    .line 10
    iput-boolean p4, p0, La1/b;->d:Z

    .line 11
    .line 12
    iput-boolean p5, p0, La1/b;->e:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public a(LS0/L;LS0/k;Lb1/b;)LU0/c;
    .locals 0

    .line 1
    new-instance p2, LU0/f;

    .line 2
    .line 3
    invoke-direct {p2, p1, p3, p0}, LU0/f;-><init>(LS0/L;Lb1/b;La1/b;)V

    .line 4
    .line 5
    .line 6
    return-object p2
.end method

.method public b()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, La1/b;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()LZ0/o;
    .locals 0

    .line 1
    iget-object p0, p0, La1/b;->b:LZ0/o;

    .line 2
    .line 3
    return-object p0
.end method

.method public d()LZ0/f;
    .locals 0

    .line 1
    iget-object p0, p0, La1/b;->c:LZ0/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public e()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, La1/b;->e:Z

    .line 2
    .line 3
    return p0
.end method

.method public f()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, La1/b;->d:Z

    .line 2
    .line 3
    return p0
.end method
