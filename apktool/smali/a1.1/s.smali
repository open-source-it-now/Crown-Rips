.class public La1/s;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements La1/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        La1/s$b;,
        La1/s$c;
    }
.end annotation


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:LZ0/b;

.field private final c:Ljava/util/List;

.field private final d:LZ0/a;

.field private final e:LZ0/d;

.field private final f:LZ0/b;

.field private final g:La1/s$b;

.field private final h:La1/s$c;

.field private final i:F

.field private final j:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;LZ0/b;Ljava/util/List;LZ0/a;LZ0/d;LZ0/b;La1/s$b;La1/s$c;FZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La1/s;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, La1/s;->b:LZ0/b;

    .line 7
    .line 8
    iput-object p3, p0, La1/s;->c:Ljava/util/List;

    .line 9
    .line 10
    iput-object p4, p0, La1/s;->d:LZ0/a;

    .line 11
    .line 12
    iput-object p5, p0, La1/s;->e:LZ0/d;

    .line 13
    .line 14
    iput-object p6, p0, La1/s;->f:LZ0/b;

    .line 15
    .line 16
    iput-object p7, p0, La1/s;->g:La1/s$b;

    .line 17
    .line 18
    iput-object p8, p0, La1/s;->h:La1/s$c;

    .line 19
    .line 20
    iput p9, p0, La1/s;->i:F

    .line 21
    .line 22
    iput-boolean p10, p0, La1/s;->j:Z

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public a(LS0/L;LS0/k;Lb1/b;)LU0/c;
    .locals 0

    .line 1
    new-instance p2, LU0/t;

    .line 2
    .line 3
    invoke-direct {p2, p1, p3, p0}, LU0/t;-><init>(LS0/L;Lb1/b;La1/s;)V

    .line 4
    .line 5
    .line 6
    return-object p2
.end method

.method public b()La1/s$b;
    .locals 0

    .line 1
    iget-object p0, p0, La1/s;->g:La1/s$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()LZ0/a;
    .locals 0

    .line 1
    iget-object p0, p0, La1/s;->d:LZ0/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public d()LZ0/b;
    .locals 0

    .line 1
    iget-object p0, p0, La1/s;->b:LZ0/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public e()La1/s$c;
    .locals 0

    .line 1
    iget-object p0, p0, La1/s;->h:La1/s$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public f()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, La1/s;->c:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public g()F
    .locals 0

    .line 1
    iget p0, p0, La1/s;->i:F

    .line 2
    .line 3
    return p0
.end method

.method public h()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, La1/s;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public i()LZ0/d;
    .locals 0

    .line 1
    iget-object p0, p0, La1/s;->e:LZ0/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public j()LZ0/b;
    .locals 0

    .line 1
    iget-object p0, p0, La1/s;->f:LZ0/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public k()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, La1/s;->j:Z

    .line 2
    .line 3
    return p0
.end method
