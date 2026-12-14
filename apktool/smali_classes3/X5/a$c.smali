.class public LX5/a$c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LX5/a$h;
.implements LX5/a$g;
.implements LX5/a$e;
.implements LX5/a$i;
.implements LX5/a$f;
.implements LX5/a$d;
.implements LX5/a$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LX5/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field private a:Le6/a;

.field private b:LX5/g;

.field private c:I

.field private d:Lcom/optimove/android/optistream/a;

.field private e:LX5/d;

.field private f:Landroid/content/Context;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Le6/a;)LX5/a$g;
    .locals 0

    .line 1
    iput-object p1, p0, LX5/a$c;->a:Le6/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public b(Landroid/content/Context;)LX5/a$b;
    .locals 0

    .line 1
    iput-object p1, p0, LX5/a$c;->f:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public build()LX5/a;
    .locals 8

    .line 1
    new-instance v0, LX5/a;

    .line 2
    .line 3
    iget-object v1, p0, LX5/a$c;->a:Le6/a;

    .line 4
    .line 5
    iget-object v2, p0, LX5/a$c;->b:LX5/g;

    .line 6
    .line 7
    iget v3, p0, LX5/a$c;->c:I

    .line 8
    .line 9
    iget-object v4, p0, LX5/a$c;->d:Lcom/optimove/android/optistream/a;

    .line 10
    .line 11
    iget-object v5, p0, LX5/a$c;->e:LX5/d;

    .line 12
    .line 13
    iget-object v6, p0, LX5/a$c;->f:Landroid/content/Context;

    .line 14
    .line 15
    const/4 v7, 0x0

    .line 16
    invoke-direct/range {v0 .. v7}, LX5/a;-><init>(Le6/a;LX5/g;ILcom/optimove/android/optistream/a;LX5/d;Landroid/content/Context;LX5/a$a;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method

.method public c(Lcom/optimove/android/optistream/a;)LX5/a$f;
    .locals 0

    .line 1
    iput-object p1, p0, LX5/a$c;->d:Lcom/optimove/android/optistream/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public d(LX5/g;)LX5/a$e;
    .locals 0

    .line 1
    iput-object p1, p0, LX5/a$c;->b:LX5/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public e(LX5/d;)LX5/a$d;
    .locals 0

    .line 1
    iput-object p1, p0, LX5/a$c;->e:LX5/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public f(I)LX5/a$h;
    .locals 0

    .line 1
    iput p1, p0, LX5/a$c;->c:I

    .line 2
    .line 3
    return-object p0
.end method
