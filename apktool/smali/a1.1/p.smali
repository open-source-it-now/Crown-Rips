.class public La1/p;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements La1/c;


# instance fields
.field private final a:Z

.field private final b:Landroid/graphics/Path$FillType;

.field private final c:Ljava/lang/String;

.field private final d:LZ0/a;

.field private final e:LZ0/d;

.field private final f:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLandroid/graphics/Path$FillType;LZ0/a;LZ0/d;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La1/p;->c:Ljava/lang/String;

    .line 5
    .line 6
    iput-boolean p2, p0, La1/p;->a:Z

    .line 7
    .line 8
    iput-object p3, p0, La1/p;->b:Landroid/graphics/Path$FillType;

    .line 9
    .line 10
    iput-object p4, p0, La1/p;->d:LZ0/a;

    .line 11
    .line 12
    iput-object p5, p0, La1/p;->e:LZ0/d;

    .line 13
    .line 14
    iput-boolean p6, p0, La1/p;->f:Z

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public a(LS0/L;LS0/k;Lb1/b;)LU0/c;
    .locals 0

    .line 1
    new-instance p2, LU0/g;

    .line 2
    .line 3
    invoke-direct {p2, p1, p3, p0}, LU0/g;-><init>(LS0/L;Lb1/b;La1/p;)V

    .line 4
    .line 5
    .line 6
    return-object p2
.end method

.method public b()LZ0/a;
    .locals 0

    .line 1
    iget-object p0, p0, La1/p;->d:LZ0/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()Landroid/graphics/Path$FillType;
    .locals 0

    .line 1
    iget-object p0, p0, La1/p;->b:Landroid/graphics/Path$FillType;

    .line 2
    .line 3
    return-object p0
.end method

.method public d()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, La1/p;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public e()LZ0/d;
    .locals 0

    .line 1
    iget-object p0, p0, La1/p;->e:LZ0/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public f()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, La1/p;->f:Z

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
    const-string v1, "ShapeFill{color=, fillEnabled="

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    iget-boolean p0, p0, La1/p;->a:Z

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const/16 p0, 0x7d

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method
