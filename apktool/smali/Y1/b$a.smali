.class public final LY1/b$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LY1/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private a:Ljava/util/List;

.field private b:LI1/n;

.field private c:LY1/h;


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

.method static bridge synthetic a(LY1/b$a;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LY1/b$a;->a:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method static bridge synthetic b(LY1/b$a;)LI1/n;
    .locals 0

    .line 1
    iget-object p0, p0, LY1/b$a;->b:LI1/n;

    .line 2
    .line 3
    return-object p0
.end method

.method static bridge synthetic c(LY1/b$a;)Lv2/g;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return-object p0
.end method

.method static bridge synthetic d(LY1/b$a;)LY1/h;
    .locals 0

    .line 1
    iget-object p0, p0, LY1/b$a;->c:LY1/h;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public e()LY1/b;
    .locals 2

    .line 1
    new-instance v0, LY1/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LY1/b;-><init>(LY1/b$a;LY1/c;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method
