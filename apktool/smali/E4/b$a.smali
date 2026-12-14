.class public final LE4/b$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LE4/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private a:LE4/e;


# direct methods
.method constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, LE4/b$a;->a:LE4/e;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public a()LE4/b;
    .locals 1

    .line 1
    new-instance v0, LE4/b;

    .line 2
    .line 3
    iget-object p0, p0, LE4/b$a;->a:LE4/e;

    .line 4
    .line 5
    invoke-direct {v0, p0}, LE4/b;-><init>(LE4/e;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public b(LE4/e;)LE4/b$a;
    .locals 0

    .line 1
    iput-object p1, p0, LE4/b$a;->a:LE4/e;

    .line 2
    .line 3
    return-object p0
.end method
