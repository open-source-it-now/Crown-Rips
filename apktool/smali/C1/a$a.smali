.class LC1/a$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LH1/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LC1/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "a"
.end annotation


# instance fields
.field private final a:Ljava/util/List;

.field final synthetic b:LC1/a;


# direct methods
.method private constructor <init>(LC1/a;)V
    .locals 0

    .line 2
    iput-object p1, p0, LC1/a$a;->b:LC1/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LC1/a$a;->a:Ljava/util/List;

    return-void
.end method

.method synthetic constructor <init>(LC1/a;LC1/b;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LC1/a$a;-><init>(LC1/a;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/io/File;)V
    .locals 3

    .line 1
    iget-object v0, p0, LC1/a$a;->b:LC1/a;

    .line 2
    .line 3
    invoke-static {v0, p1}, LC1/a;->m(LC1/a;Ljava/io/File;)LC1/a$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v1, v0, LC1/a$c;->a:Ljava/lang/String;

    .line 10
    .line 11
    const-string v2, ".cnt"

    .line 12
    .line 13
    if-ne v1, v2, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, LC1/a$a;->a:Ljava/util/List;

    .line 16
    .line 17
    new-instance v1, LC1/a$b;

    .line 18
    .line 19
    iget-object v0, v0, LC1/a$c;->b:Ljava/lang/String;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    invoke-direct {v1, v0, p1, v2}, LC1/a$b;-><init>(Ljava/lang/String;Ljava/io/File;LC1/b;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {p0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public b(Ljava/io/File;)V
    .locals 0

    .line 1
    return-void
.end method

.method public c(Ljava/io/File;)V
    .locals 0

    .line 1
    return-void
.end method

.method public d()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LC1/a$a;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
